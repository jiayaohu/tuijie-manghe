<?php


namespace App\Logic;
use App\Exceptions\CommonException;


use App\Models\User;
use Exception;
use Illuminate\Support\Arr;
use Illuminate\Support\Facades\DB;
use Illuminate\Support\Facades\Log;
use Illuminate\Support\Str;

class UserLogic{

    /**
     * 绑定微信手机号
     * @param User $user
     * @param string $encrypt
     * @param string $iv
     * @throws CommonException
     */
    public static function bindMobile(User $user, string $encrypt, string $iv) {
        $mp = WechatLogic::getMp();
        try {
            $result = $mp->encryptor->decryptData($user->session_key, $iv, $encrypt);
            Log::debug("解密数据: " . json_encode($result));
        } catch (Exception $exception) {
            Log::error(json_encode($exception->getMessage()));
            throw new CommonException("解密失败");

        }

        $phone = Arr::get($result, 'purePhoneNumber');
        if (empty($phone)) {
            throw new CommonException("解密失败,未获取到手机号");
        }

        if ($user->phone != $phone) { // 当且仅当手机号不相同时修改并记录日志
            if (!empty($user->phone)) {
                Log::info(sprintf("用户 %d 更换手机号 %s %s", $user->id, $user->phone, $phone));
            }

            $user->phone = $phone;
            $user->save();
        }

    }
    /**
     * 查找或创建 如果不存在则新建
     * @param string $openid 用户openid
     * @param array $attributes 额外参数
     * @return User
     * @throws Exception
     */
    public static function findOrCreateByOpenid(string $openid, $attributes = []) {
        $attributes['openid'] = $openid;
        try {
            DB::beginTransaction();
            $user = User::firstOrCreate(['openid' => $openid], $attributes);


            // fire user created event
//            if ($user->wasRecentlyCreated) {
//                event(new UserCreated($user));
//            }
            DB::commit();
        } catch (Exception $exception) {
            DB::rollBack();

            throw $exception;
        }

        return $user;
    }
    /**
     * 执行登录逻辑
     * @param User $user
     * @return string
     * @throws CommonException
     */
    public static function apiLogin(User $user) {
//        if($user->status== User::STATUS_DISABLE) {
//            throw new CommonException("当前用户已禁用");
//        }

        $token = \hash('sha256', Str::random(64));
        $user->forceFill([
            'api_token' => $token,
        ])->save();

        return $token;
    }
    public static function genCode(int $id) {
        $base = 65;
        $step = 26;
        $str = "";
        $q = $id + 10000000;

        while(true) {
            $r = $q % $step;
            $str = chr($r + $base) . $str;
            $q = (int) ($q / $step);
            if ($q === 0) {
                break;
            }
        }

        return $str;
    }
}
