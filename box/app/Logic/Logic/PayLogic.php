<?php


namespace App\Logic;

use App\Exceptions\CommonException;
use App\Models\Order;


use Yansongda\Pay\Pay;
use Yansongda\Supports\Collection;

class PayLogic{

    /**
     * @param int $order_id
     * @param string $openid
     * @return Collection
     */
    public static function weChatPay(int $order_id, string $openid){
        $order = Order::findOrFail($order_id);


//        dd($order_id);
        $order = [
            'out_trade_no' => $order->order_num,
            'description' => $order->type==1?'购买联系方式':'发布需求',
            'amount' => [
                'total' => 1,
                'currency' => 'CNY',
            ],
            'payer' => [
                'openid' => $openid,
            ]
        ];

        return  self::wechat()->mini($order);


    }


    public static function weChat(){


        return Pay::wechat(config('pay'));
    }
}
