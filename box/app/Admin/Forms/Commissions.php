<?php

namespace App\Admin\Forms;

use Dcat\Admin\Models\Administrator;
use Dcat\Admin\Traits\LazyWidget;
use Dcat\Admin\Widgets\Form;
use Dcat\Admin\Contracts\LazyRenderable;
use Illuminate\Support\Facades\DB;
use Dcat\Admin\Admin;
use Yansongda\Pay\Pay;
use Exception;
use Yansongda\Supports\Collection;
use App\Admin\Plugins\NewTransferPlugin;
class Commissions extends Form implements LazyRenderable
{
    use LazyWidget; // 使用异步加载功能
    /**
     * Handle the form request.
     *
     * @param array $input
     *
     * @return mixed
     */
    public function handle(array $input)
    {

        $id = $this->payload['id'];
        $commission= DB::table('blind_commission')->find($id);
        if(!$commission){
            return $this->response()->error('记录不存在')->refresh();
        }
        $user = DB::table('blind_user')->find($commission->user_id);
        //print_r($user);
        if(!$user || !$user->open_id){
            return $this->response()->error('账户有误')->refresh();
        }
        $balance = DB::table('blind_user_purse')->where([['user_id',$commission->user_id],['type',$commission->user_type]])->first();
        // 如果审核拒绝，只需要更新状态，不需要转账
        if($input['status'] == 2) {
            DB::table('blind_commission')->where('id',$id)->update(['status'=>$input['status']]);
            return $this->response()->success('审核成功')->refresh();
        }

        // 审核通过，需要转账
        if(!$balance || $commission->price > $balance->balance){
            return $this->response()->error('余额不足')->refresh();
        }

        DB::beginTransaction();
        try {
            // 统一金额单位：将元转换为分（微信API要求金额单位为分）
            $transferAmount = (int)round($commission->price * 100);
            
            // 验证金额是否有效
            // 转账金额下限：1毛 = 0.1元 = 10分
            if($transferAmount < 10){
                DB::rollBack();
                return $this->response()->error('转账金额不能低于0.1元')->refresh();
            }

            // 根据 type 字段区分使用旧版还是新版接口
            // 如果 type 存在且为旧版本标识，使用旧版批量转账接口
            // 否则使用新版商家转账接口
            $is_new = true;
            if(!$is_new){
                // 使用旧版批量转账接口
                $result = $this->callOldTransferApi($commission, $user, $transferAmount, $id);
                
                // 旧版接口成功判断：返回 batch_id
                $success = false;
                if($result && isset($result['batch_id']) && $result['batch_id']){
                    $success = true;
                }

                if($success){
                    DB::table('blind_commission')->where('id',$id)->update(['status'=>$input['status']]);
                    DB::table('blind_user_purse')->where('id',$balance->id)->decrement('balance',$commission->price);
                    DB::commit();
                    return $this->response()->success('审核成功')->refresh();
                }else{
                    DB::rollBack();
                    $errorMsg = '转账失败';
                    if(isset($result['message'])){
                        $errorMsg = $result['message'];
                    }elseif(isset($result['code'])){
                        $errorMsg = '错误代码: '.$result['code'];
                        if(isset($result['detail']['message'])){
                            $errorMsg .= ' - '.$result['detail']['message'];
                        }
                    }
                    return $this->response()->error('审核失败：'.$errorMsg)->refresh();
                }
            } else {
                // 使用新版商家转账接口
                $result = $this->callNewTransferApi($commission, $user, $transferAmount, $id);

                // 新版接口成功判断：返回 transfer_bill_no 且 state 为 WAIT_USER_CONFIRM 或其他成功状态
                $success = false;
                if($result && isset($result['transfer_bill_no']) && in_array($result['state'] ?? '', ['ACCEPTED', 'PROCESSING', 'WAIT_USER_CONFIRM', 'TRANSFERING', 'SUCCESS'])){
                    $success = true;
                }

                if($success){
                    DB::table('blind_commission')->where('id',$id)->update(['status'=>$input['status']]);
                    //审核成功需要用户同意才能到账 这里不扣钱 值修改审核成功状态
                    //DB::table('blind_user_purse')->where('id',$balance->id)->decrement('balance',$commission->price);
                    DB::commit();
                    return $this->response()->success('审核成功')->refresh();
                }else{
                    DB::rollBack();
                    $errorMsg = '转账失败';
                    if(isset($result['message'])){
                        $errorMsg = $result['message'];
                    }elseif(isset($result['code'])){
                        $errorMsg = '错误代码: '.$result['code'];
                        if(isset($result['detail']['message'])){
                            $errorMsg .= ' - '.$result['detail']['message'];
                        }
                    }
                    return $this->response()->error('审核失败：'.$errorMsg)->refresh();
                }
            }

        }catch (Exception $e) {
            DB::rollBack();
            return $this->response()->error('审核失败：'.$e->getMessage())->refresh();
        }
    }

    /**
     * Build a form here.
     */
    public function form()
    {
       // Since v1.6.5 弹出确认弹窗
        $this->confirm('您确定要提交表单吗');
        $this->text('price','审核')->disable();
        $this->radio('status','审核')->options([1=>'同意',2=>'拒绝'])->default(1);
    }

    // 返回表单数据，如不需要可以删除此方法
    public function default()
    {
        $id = $this->payload['id'] ?? 0;
        $commission= DB::table('blind_commission')->find($id);
        return [
            'price' => $commission->price
        ];
    }

    /**
     * 调用旧版批量转账接口
     * 接口：v3/transfer/batches
     */
    private function callOldTransferApi($commission, $user, $transferAmount, $id)
    {
        try {
            // 根据 user_type 生成不同的 batch_name
            $batchName = '盲盒';
            if($commission->user_type == 2){
                $batchName .= '代理';
            } elseif($commission->user_type == 1){
                $batchName .= '商家';
            } else {
                $batchName .= '普通用户';
            }
            $batchName .= '提现';

            $order = [
                'out_batch_no' => time().$id,  // 商户批次单号
                'batch_name' => $batchName,  // 批次名称
                'batch_remark' => '提现',  // 批次备注
                'total_amount' => $transferAmount,  // 转账总金额（分）
                'total_num' => 1,  // 转账总笔数
                'transfer_detail_list' => [
                    [
                        'out_detail_no' => time().$id,  // 商户明细单号
                        'transfer_amount' => $transferAmount,  // 转账金额（分）
                        'transfer_remark' => '提现',  // 转账备注
                        'openid' => $user->open_id,  // 用户OpenID
                    ],
                ],
            ];

            $result = Pay::wechat(config('pay'))->transfer($order);
            
            // 旧版接口返回的是字符串，需要解析
            if(is_string($result)){
                $result = json_decode($result, true);
            }
            
            // 转换为数组格式
            if($result instanceof Collection){
                $result = $result->toArray();
            }

            return $result;

        } catch (Exception $e) {
            // 如果调用失败，返回错误信息
            return [
                'code' => 'TRANSFER_ERROR',
                'message' => $e->getMessage()
            ];
        }
    }

    /**
     * 调用新版商家转账接口
     * 文档：https://pay.weixin.qq.com/doc/v3/merchant/4012716434
     */
    private function callNewTransferApi($commission, $user, $transferAmount, $id)
    {
        try {
            $config = config('pay.wechat.default');
            
            // 新版接口参数 - 仅支持转账场景1005（佣金报酬）
            $transferSceneId = '1005';  // 固定使用转账场景1005：佣金报酬
            
            // 转账场景1005（佣金报酬）的报备信息
            // ⚠️ 重要：转账场景报备信息必须与商户平台申请的场景字段要求完全匹配
            // 文档：https://pay.weixin.qq.com/doc/v3/merchant/4013774588
            // 转账场景1005必需字段：岗位类型、报酬说明（两条信息）
            $transferSceneReportInfos = [
                [
                    'info_type' => '岗位类型',  // ⚠️ 必须与文档完全一致
                    'info_content' => env('WECHAT_TRANSFER_JOB_TYPE', '盲盒代理'),  // 岗位类型，最多32个字符
                ],
                [
                    'info_type' => '报酬说明',  // ⚠️ 必须与文档完全一致
                    'info_content' => '佣金提现',  // 报酬说明，最多32个字符
                ],
            ];
            
            $order = [
                'appid' => "wx90e322a000720cc8",  // 微信转账使用的AppID
                'out_bill_no' => time().$id,  // 商户单号
                'transfer_scene_id' => $transferSceneId,  // 转账场景ID
                'openid' => $user->open_id,  // 收款用户OpenID
                'transfer_amount' => $transferAmount,  // 金额单位：分（整数）
                'transfer_remark' => '盲盒提现',  // 转账备注
                'transfer_scene_report_infos' => $transferSceneReportInfos,  // 转账场景报备信息
                'notify_url' => $config['notify_url'] ?? env('APP_URL', '').'api/wechat/transferNotifyCallback',  // 转账回调通知地址（使用config中的配置）
            ];

            // 转账金额 >= 2000元时，必须传入收款用户姓名（需要加密）
            if($transferAmount >= 200000 && !empty($user->user_name ?? '')){
                // 注意：如果有用户姓名，需要使用微信支付公钥加密
                // 这里先不加密，如果接口要求再处理
                // $order['user_name'] = encrypt_user_name($user->user_name);
            }

            // 调用新版接口
            return $this->executeNewTransferApi($order, $config);
            
        } catch (Exception $e) {
            // 如果调用失败，返回错误信息
            return [
                'code' => 'TRANSFER_ERROR',
                'message' => $e->getMessage()
            ];
        }
    }

    /**
     * 执行新版商家转账API调用
     * 文档：https://pay.weixin.qq.com/doc/v3/merchant/4012716434
     * 接口路径：/v3/fund-app/mch-transfer/transfer-bills
     */
    private function executeNewTransferApi($order, $config)
    {
        try {
            $wechat = Pay::wechat(config('pay'));
            
            // 使用 pay() 方法调用新版接口
            // 插件链：PreparePlugin -> NewTransferPlugin -> RadarSignPlugin -> LaunchPlugin -> ParserPlugin
            $plugins = [
                \Yansongda\Pay\Plugin\Wechat\PreparePlugin::class,
                NewTransferPlugin::class,  // 自定义新版转账插件
                \Yansongda\Pay\Plugin\Wechat\RadarSignPlugin::class,
                \Yansongda\Pay\Plugin\Wechat\LaunchPlugin::class,
                \Yansongda\Pay\Plugin\ParserPlugin::class,
            ];

            // 构建参数
            // PreparePlugin 会将所有不以 _ 开头的键值对转换为 payload（请求体）
            // 配置信息应该在 Pay::wechat() 时已经传入，这里只需要传递 order 数据
            $params = $order;
            
            // 使用 pay() 方法调用
            $result = $wechat->pay($plugins, $params);
            
            // 转换为数组
            if($result instanceof Collection){
                return $result->toArray();
            }
            
            return $result;
            
        } catch (\Yansongda\Pay\Exception\InvalidResponseException $e) {
            // 捕获响应解析错误，获取详细错误信息
            // InvalidResponseException 的 extra 属性包含 ['body' => $body, 'response' => $response]
            $raw = is_array($e->extra) ? $e->extra : [];
            $body = $raw['body'] ?? '';
            $response = $raw['response'] ?? null;
            
            // 如果响应体包含错误信息，尝试解析
            if($response instanceof \Psr\Http\Message\ResponseInterface) {
                $statusCode = $response->getStatusCode();
                $responseBody = (string)$response->getBody();
                
                // 尝试解析JSON错误信息
                $errorData = json_decode($responseBody, true);
                if($errorData && isset($errorData['code'])) {
                    return $errorData;
                }
                
                // 如果解析失败，返回原始响应体
                $body = $responseBody ?: $body;
            }
            
            // 如果沙盒环境且响应无法解析，可能是沙盒不支持新版接口
            $config = config('pay.wechat.default');
            $isSandbox = ($config['mode'] ?? null) === \Yansongda\Pay\Pay::MODE_SANDBOX;
            
            if($isSandbox && empty($body)) {
                return [
                    'code' => 'SANDBOX_NOT_SUPPORT',
                    'message' => '沙盒环境可能不支持新版商家转账接口，建议切换到正式环境'
                ];
            }
            
            // 返回详细的错误信息
            return [
                'code' => 'UNPACK_RESPONSE_ERROR',
                'message' => $e->getMessage(),
                'detail' => [
                    'response_body' => mb_substr($body, 0, 500),  // 只返回前500个字符
                    'status_code' => $response instanceof \Psr\Http\Message\ResponseInterface ? $response->getStatusCode() : null,
                    'is_sandbox' => $isSandbox,
                    'tip' => $isSandbox ? '提示：沙盒环境可能不支持新版接口，建议切换到正式环境' : ''
                ]
            ];
        } catch (Exception $e) {
            // 其他异常
            return [
                'code' => 'NEW_TRANSFER_ERROR',
                'message' => $e->getMessage(),
                'exception_type' => get_class($e),
                'file' => $e->getFile(),
                'line' => $e->getLine()
            ];
        }
    }

}
