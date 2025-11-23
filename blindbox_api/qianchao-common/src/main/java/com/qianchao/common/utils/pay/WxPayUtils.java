package com.qianchao.common.utils.pay;

import com.qianchao.common.config.WxConfig;
import com.wechat.pay.java.service.payments.jsapi.model.Amount;
import com.wechat.pay.java.service.payments.jsapi.model.Payer;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayWithRequestPaymentResponse;
import com.wechat.pay.java.service.refund.model.AmountReq;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.refund.model.Refund;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class WxPayUtils implements InitializingBean {

    @Autowired
    private WxConfig wxConfig;

    @Value("${wx.wxa.appId}")
    public String app_id;
    @Value("${wx.wxa.merchantId}")
    public String merchant_id;
    @Value("${wx.wxa.callback}")
    public String callback;
    private static WxConfig config = new WxConfig();
    private static String appId ;
    private static String merchantId ;
    private static String callbackUrl ;


    @Override
    public void afterPropertiesSet() throws Exception {
        config = wxConfig;
        appId = app_id;
        merchantId = merchant_id;
        callbackUrl = callback;
    }


    /**
     *  下单
     * @param total 总金额
     * @param orderNo 订单号
     * @param title 标题
     * @param type 类型 1 购买， 2上新
     * @return 预支付交易会话标识
     */
    public static PrepayWithRequestPaymentResponse payOrder(BigDecimal total, String orderNo, String title, String openId,String type){
        title = "推荐盲盒-" + title;
        // 设置货币及金额
        Amount amount = new Amount();
        amount.setTotal(total.multiply(new BigDecimal("100")).intValue());
        amount.setCurrency("CNY");
        PrepayRequest request = new PrepayRequest();
        request.setAmount(amount);  //
        request.setOutTradeNo(orderNo);
        request.setAppid(appId);
        request.setMchid(merchantId);
        request.setDescription(title);
        request.setNotifyUrl(callbackUrl);
        request.setAttach(type);
        Payer payer = new Payer();
        payer.setOpenid(openId);
        request.setPayer(payer);
        return config.jsApiExtension().prepayWithRequestPayment(request);
    }

    /**
     * 退款
     * @param orderNo 订单号
     * @param amount 金额
     */
    public static String refundOrder(String orderNo,BigDecimal amount){
        CreateRequest request = new CreateRequest();
        AmountReq wxAmount = new AmountReq();
        long total = amount.multiply(new BigDecimal("100")).longValue();
        wxAmount.setRefund(total);
        wxAmount.setTotal(total);
        wxAmount.setCurrency("CNY");
        request.setAmount(wxAmount);
        request.setOutTradeNo(orderNo);
        request.setOutRefundNo(orderNo);
        Refund refund = config.refundService().create(request);
        return refund.getStatus().toString();
    }

}
