package com.qianchao.common.config;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.api.impl.WxMaServiceImpl;
import cn.binarywang.wx.miniapp.config.impl.WxMaDefaultConfigImpl;
import cn.binarywang.wx.miniapp.config.impl.WxMaRedisConfigImpl;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.core.notification.NotificationConfig;
import com.wechat.pay.java.core.util.IOUtil;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.JsapiServiceExtension;
import com.wechat.pay.java.service.refund.RefundService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;


@Configuration
public class WxConfig {
    @Value("${wx.wxa.appId}")
    private String appId;
    @Value("${wx.wxa.appSecret}")
    private String appSecret;
    @Value("${wx.wxa.certP12}")
    private String privateClientP12;
    @Value("${wx.wxa.certPem}")
    private String privateClientPem;
    /** 商户API私钥路径 */
    @Value("${wx.wxa.keyPem}")
    private String privateKeyPath;
    /** 商户号 */
    @Value("${wx.wxa.merchantId}")
    private String merchantId;
    /** 商户证书序列号 */
    @Value("${wx.wxa.serialNumber}")
    private String merchantSerialNumber;
    /** 商户APIV2密钥 */
    @Value("${wx.wxa.apiV2}")
    private String apiV2Key;
    /** 商户APIV3密钥 */
    @Value("${wx.wxa.apiV3}")
    private String apiV3Key;
    @Value("${spring.redis.host}")
    private String redisHost;
    @Value("${spring.redis.port}")
    private int port;
    @Value("${spring.redis.timeout}")
    private int timeOut;

    @Bean
    public JsapiService jsApi() {
        try {

            ClassPathResource classPathResource = new ClassPathResource(privateKeyPath);
            InputStream inputStream=classPathResource.getInputStream();
            Config config = new RSAAutoCertificateConfig.Builder()
//                .merchantId(merchantId)
//                .privateKeyFromPath(privateKeyPath)
//                .merchantSerialNumber(merchantSerialNumber)
//                .apiV3Key(apiV3Key)
                    .merchantId(merchantId)
//                .privateKeyFromPath(ClassLoader.getSystemResource(privateKeyPath).getPath())
                    .privateKey(IOUtil.toString(inputStream))
                    .merchantSerialNumber(merchantSerialNumber)
                    .apiV3Key(apiV3Key)
                    .build();
            return new JsapiService.Builder().config(config).build();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Bean
    public JsapiServiceExtension jsApiExtension() {
        try {
            ClassPathResource classPathResource = new ClassPathResource(privateKeyPath);
            InputStream inputStream=classPathResource.getInputStream();
            Config config = new RSAAutoCertificateConfig.Builder()
                    .merchantId(merchantId)
    //                .privateKeyFromPath(ClassLoader.getSystemResource(privateKeyPath).getPath())
                    .privateKey(IOUtil.toString(inputStream))
                    .merchantSerialNumber(merchantSerialNumber)
                    .apiV3Key(apiV3Key)
                    .build();
            return new JsapiServiceExtension.Builder().config(config).build();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    public RefundService refundService() {
try {

    ClassPathResource classPathResource = new ClassPathResource(privateKeyPath);
    InputStream inputStream=classPathResource.getInputStream();

    Config config = new RSAAutoCertificateConfig.Builder()
            .merchantId(merchantId)
//                .privateKeyFromPath(ClassLoader.getSystemResource(privateKeyPath).getPath())
            .privateKey(IOUtil.toString(inputStream))
            .merchantSerialNumber(merchantSerialNumber)
            .apiV3Key(apiV3Key)
            .build();
    return new RefundService.Builder().config(config).build();
} catch (IOException e) {
    throw new RuntimeException(e);
}
    }

    @Bean
    public WxMaService wxMaService() {
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        JedisPool jedisPool = new JedisPool(poolConfig, redisHost, port, timeOut);
        WxMaDefaultConfigImpl config = new WxMaRedisConfigImpl(jedisPool);
        config.setAppid(appId);
        config.setSecret(appSecret);
        WxMaService service = new WxMaServiceImpl();
        service.setWxMaConfig(config);
        return service;
    }

    @Bean
    public NotificationConfig rsaNotificationConfig() {

        try {
            ClassPathResource classPathResource = new ClassPathResource(privateKeyPath);
            InputStream inputStream=classPathResource.getInputStream();

            return new RSAAutoCertificateConfig.Builder()
                    .merchantId(merchantId)
//                .privateKeyFromPath(ClassLoader.getSystemResource(privateKeyPath).getPath())
                    .privateKey(IOUtil.toString(inputStream))
                    .merchantSerialNumber(merchantSerialNumber)
                    .apiV3Key(apiV3Key)
                    .build();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    /**
     * 获取私钥。
     *
     * @param content 私钥文件信息
     * @return 私钥对象
     */
    private PrivateKey getPrivateKey(String content) throws IOException {
        try {
            String privateKey = content.replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");
            KeyFactory kf = KeyFactory.getInstance("RSA");
            return kf.generatePrivate(
                    new PKCS8EncodedKeySpec(Base64.getDecoder().decode(privateKey)));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("当前Java环境不支持RSA", e);
        } catch (InvalidKeySpecException e) {
            throw new RuntimeException("无效的密钥格式");
        }
    }

}
