<?php


namespace App\Logic;

use App\Exceptions\CommonException;
use App\Models\User;
use EasyWeChat\MiniProgram\Application as MiniProgram;
use EasyWeChat\Payment\Application as Payment;
use Illuminate\Support\Arr;
use Illuminate\Support\Facades\Log;
use Overtrue\LaravelWeChat\Facade as EasyWeChat;

class WechatLogic{
    /**
     * 小程序登录
     * @param string $code
     * @param array $xinxi
     * @return array
     * @throws CommonException
     * @throws \EasyWeChat\Kernel\Exceptions\InvalidConfigException
     */
    public function mpLogin(string $code,array $xinxi) {
        $session = self::getMp()->auth->session($code);

        if (Arr::get($session, 'errcode') != 0) {
            Log::warning("微信小程序 登录失败: " . json_encode($session));
            throw new CommonException("登录失败");
        }

        $user = UserLogic::findOrCreateByOpenid($session['openid'],$xinxi);
        $user->session_key = Arr::get($session, 'session_key', '');

        $token = UserLogic::apiLogin($user);

        $response['api_token'] = $token;

        $response['is_phone'] = $user->phone?1:0;

        return $response;
    }
    /**
     * @return MiniProgram
     */
    public static function getMp() {
        return EasyWeChat::miniProgram();
    }

    /**
     * @return Payment
     */
    public static function getPayment() {
        return EasyWeChat::payment();
    }
}
