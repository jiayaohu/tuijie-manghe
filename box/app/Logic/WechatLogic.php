<?php


namespace App\Logic;

use App\Exceptions\CommonException;

use EasyWeChat\MiniProgram\Application as MiniProgram;
use EasyWeChat\Payment\Application as Payment;
use Illuminate\Support\Arr;
use Illuminate\Support\Facades\Log;
use Overtrue\LaravelWeChat\Facade as EasyWeChat;
use Illuminate\Support\Facades\DB;

class WechatLogic{
    /**
     * 小程序登录
     * @param string $code
     * @param array $xinxi
     * @return array
     * @throws CommonException
     * @throws \EasyWeChat\Kernel\Exceptions\InvalidConfigException
     */
    public function mpLogin(string $code) {
        $session = self::getMp()->auth->session($code);
        //print_r($session);die;
        if (Arr::get($session, 'errcode') != 0) {
            Log::warning("微信小程序 登录失败: " . json_encode($session));
            throw new CommonException("登录失败");
        }

        return $session;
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
