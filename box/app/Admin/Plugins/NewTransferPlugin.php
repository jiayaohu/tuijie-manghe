<?php

namespace App\Admin\Plugins;

use Yansongda\Pay\Plugin\Wechat\GeneralPlugin;
use Yansongda\Pay\Rocket;

/**
 * 新版商家转账插件
 * 接口路径：/v3/fund-app/mch-transfer/transfer-bills
 */
class NewTransferPlugin extends GeneralPlugin
{
    protected function doSomething(Rocket $rocket): void
    {
        // 不需要额外处理
    }

    protected function getUri(Rocket $rocket): string
    {
        // 新版接口路径
        return 'v3/fund-app/mch-transfer/transfer-bills';
    }

    protected function getPartnerUri(Rocket $rocket): string
    {
        // 新版接口不支持服务商模式，返回相同路径
        return $this->getUri($rocket);
    }
}

