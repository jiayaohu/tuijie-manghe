<?php

namespace App\Http\Controllers\Api;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;
use Yansongda\Pay\Pay;
use Illuminate\Support\Facades\Log;
class WechatController{

   /**
     * Display a listing of the resource.
     * 支付回调
     * @return \Illuminate\Http\Response
     */
    function pay($data){

        //print_r($data);
        $order = [
            'out_trade_no' => $data['ordernum'],
            'description' => $data['description'],
            'amount' => [
                'total' => $data['price']*100,
                //'total' => 1,
                'currency' => 'CNY',
            ],
            'payer' => [
                'openid' => $data['openid'],
            ]
        ];

        $result = Pay::wechat(config('pay'))->mini($order);
        // print_r($result);die;
        return $result;
    }



    /**
     * Display a listing of the resource.
     * 退款
     * @return \Illuminate\Http\Response
     */
    public  function delpay($data){

       $order = [
            'out_trade_no' => $data->ordernum,
            'out_refund_no' => $data->ordernum,
            'notify_url' => config('app.url').'/api/wechat/notifyCallbacks',
            'amount' => [
                'refund' => $data->price*100,
                'total' => $data->price*100,
                'currency' => 'CNY',
            ],
        ];

        //'refund' => $data->price*100,
        //'total' => $data->price*100,

        $result = Pay::wechat(config('pay'))->refund($order);
        return $result;
    }

    //退款
    public function notifyCallbacks()
    {
        $pay = Pay::wechat(config('pay'));
        // Log::debug('订单信息');

        $data = $pay->callback(); // 是的，验签就这么简单！
        $arr = json_decode($data,true);
        Log::debug('ceshi',$arr);

        if ($arr['summary'] == '退款成功') {

            $date = date('Y-m-d H:i:s');
            $update = DB::table('order')->where('ordernum',$arr['resource']['ciphertext']['out_trade_no'])->update(['status' => 5,'delpay_at' => $date,'pay_status'=>2]);
        }

        //return $pay->success()->send();// laravel 框架中请直接 `return $pay->success()`
        return $pay->success();
    }

    //支付成功的回调
    public function notifyCallback()
    {
        $pay = Pay::wechat(config('pay'));
        Log::debug('订单信息');
        try {

            $data = $pay->callback(); // 是的，验签就这么简单！

            $date = date('Y-m-d H:i:s');
            $arr = json_decode($data,true);
            //dd($arr);die;
            Log::debug('ceshi',$arr);
            $attach = $arr['resource']['ciphertext']['attach'];
            if($attach !='罚金'){
                Log::debug('ceshi',[111111111]);
                $order = DB::table('order')->where('ordernum',$arr['resource']['ciphertext']['out_trade_no'])->first();

                if (!$order) {
                    return 'fail';
                }

                if($order->pay_status != 1){

                    DB::table('order')->where('ordernum',$order->ordernum)->update(['status' => 3,'pay_type'=>1,'pay_status'=>1,'pay_time' => $date]);

                }else{
                    // 告知微信支付此订单已处理
                    return app('wechat_pay')->success();
                }
            }else{
                Log::debug('ceshi',[22222222222222]);
                $penalty = DB::table('penalty')->where('ordernum',$arr['resource']['ciphertext']['out_trade_no'])->first();
                if (!$penalty) {
                    return 'fail';
                }
                if($penalty->status != 1){
                    Log::debug('ceshi',[3333333333333333]);
                    DB::table('penalty')->where('ordernum',$penalty->ordernum)->update(['status' => 1,'type'=>1,'pay_time' => $date]);

                }else{
                    // 告知微信支付此订单已处理
                    return app('wechat_pay')->success();
                }
            }
            return $pay->success();

            //Log::debug('Wechat notify1', $data->all());
        } catch (\Exception $e) {
            //echo 22222;
            //Log::debug('错误信息');
        }

        //return $pay->success()->send();// laravel 框架中请直接 `return $pay->success()`
        return $pay->success();
    }

}
