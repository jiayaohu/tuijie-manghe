<?php


namespace App\Logic;


use App\Exceptions\CommonException;
use Illuminate\Support\Facades\Log;

/**
 * 短信配置到broadcasting中实际使用体验会更好
 * Class Sms
 * @package App\Logic
 */
class SmsLogic
{
    protected static $wsdl = "https://dx.ipyy.net/webservice.asmx?wsdl";

    /**
     * @param string $mobile
     * @param string $content
     * @return int
     * @throws CommonException
     */
    public static function send(string $mobile, string $content) {
        return self::actionSend($mobile, $content);
    }

    /**
     * @param array $mobiles
     * @param string $content
     * @return int
     * @throws CommonException
     */
    public static function batchSend(array $mobiles, string $content) {
        $mobile = implode(",", $mobiles);
        return self::actionSend($mobile, $content);
    }

    /**
     * 发送短信
     * @param string $mobiles
     * @param string $content
     * @param string $ext_number
     * @param string $send_time
     * @return int 成功过条数
     * @throws CommonException
     */
    private static function actionSend(string $mobiles, string $content, $ext_number = "", $send_time=null) {
        Log::info(sprintf("短信通知 m: %s ext: %s content: %s time: %s", $mobiles, $ext_number, $content, is_null($send_time) ? "立即" : $send_time));
        $username = config('ipyy.username');
        $password = config('ipyy.password');
        try {
            $client = new \SoapClient(self::$wsdl);
        } catch (\SoapFault $e) {
            Log::error(sprintf("SOAP客户端初始化失败 %s", (string) $e));
            throw new CommonException("短信发送失败，请稍后再试");
        }



        $sms=array(
            'Msisdns'=>$mobiles,
            'SMSContent'=>$content,
            'ExtNumber'=>$ext_number,
        );
        if($send_time!=null && $send_time!=''){
            $sms['PlanSendTime']=$send_time;
        }

        $body=array(
            'userName'=>$username,
            'password'=>$password,
            'sms'=>$sms
        );
        $result=$client->__call("SendSms", array($body));
        if(is_soap_fault($result))
        {
            Log::error(sprintf("短信发送失败 code: %s msg: %s", $result->faultcode, $result->faultstring));
            throw new CommonException("发送失败");
        } else {
            $send_result = $result->SendSmsResult;
            Log::info(sprintf("短信发送结果 状态: %s 余额: %s 成功条数： %s 描述： %s", $send_result->StatusCode, $send_result->Amount, $send_result->SuccessCounts, $send_result->Description));
            return $send_result->SuccessCounts;
        }
    }
}
