package com.qianchao.admin.blindbox.controller;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.service.*;
import com.qianchao.common.annotation.Anonymous;
import com.qianchao.common.config.WxConfig;
import com.qianchao.common.core.redis.RedisCache;
import com.qianchao.common.exception.job.TaskException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.pay.VerdureRequestWrapper;
import com.qianchao.quartz.domain.SysJob;
import com.qianchao.quartz.service.ISysJobService;
import com.qianchao.quartz.util.CronUtils;
import com.wechat.pay.java.core.notification.NotificationParser;
import com.wechat.pay.java.service.partnerpayments.app.model.Transaction;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-12-19 15:14
 */
@Slf4j
@Anonymous
@RestController
@RequestMapping("/api")
public class NotifyApiController {
    @Autowired
    private WxConfig wxConfig;

    @Autowired
    private IBlindOrderService orderService;

    @Autowired
    private IBlindCommUsersService commUsersService;

    @Autowired
    private IBlindCommodityService commodityService;

    @Autowired
    private IBlindCommissionService commissionService;

    @Autowired
    private IBlindUserPurseService userPurseService;

    @Autowired
    private IBlindSettingService settingService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private ISysJobService jobService;
    /**
     * 微信回调
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/notify/wxCallback")
    public Map<String, String> wxCallback(HttpServletRequest request, HttpServletResponse response) {
        Map<String, String[]> requestParams1 = request.getParameterMap();
        try (ServletInputStream inputStream = request.getInputStream()) {
            String notifyData = IOUtils.toString(inputStream);
            JSONObject jsonObject = JSONObject.parseObject(notifyData);
            log.info(">>>>>>>>> 【微信支付回调】>>>>>>>>>>> notifyData:{}", notifyData);
            VerdureRequestWrapper requestWrapper = new VerdureRequestWrapper(request);
            String signature = request.getHeader("Wechatpay-Signature");
            String timestamp = request.getHeader("Wechatpay-Timestamp");
            String signType = request.getHeader("Wechatpay-Signature-Type");
            String serial = request.getHeader("Wechatpay-Serial");
            String nonce = request.getHeader("Wechatpay-Nonce");

            // 构造 RequestParam
            com.wechat.pay.java.core.notification.RequestParam requestParam = new com.wechat.pay.java.core.notification.RequestParam.Builder()
                    .serialNumber(serial)
                    .nonce(nonce)
                    .signature(signature)
                    .timestamp(timestamp)
                    .body(requestWrapper.getRequestParams())
                    .build();

            NotificationParser parser = new NotificationParser(wxConfig.rsaNotificationConfig());
            try {
                switch (jsonObject.get("event_type").toString()) {
                    case "TRANSACTION.SUCCESS": // 支付通知
                        // 以支付通知回调为例，验签、解密并转换成 Transaction
                        Transaction transaction = parser.parse(requestParam, Transaction.class);
                        log.info("微信通知接收解密处理信息", JSON.toJSONString(transaction));
                        notify(transaction.getOutTradeNo(),transaction.getAttach());
                        break;
                    case "REFUND.SUCCESS":
                        break;
                }

            } catch (Exception e) {
                log.error("微信通知接收解密处理时发生异常", e);
                Map<String, String> res = new HashMap<>();
                res.put("code", "FAIL");
                res.put("message", e.getMessage());
                return res;
            }

        } catch (Exception e) {
            log.error(">>>>>>>>> 【微信支付回调】发生异常 request: {}, e: ", request, e);
        }
        Map<String, String> res = new HashMap<>();
        res.put("code", "SUCCESS");
        res.put("message", "成功");
        return res;

    }

    private void notify(String outTradeNo,String type) {
        //查询订单
        Date nowDate = DateUtils.getNowDate();
        BlindOrder one = orderService.getOne(new LambdaQueryWrapper<BlindOrder>().eq(BlindOrder::getOrderNo, outTradeNo));
        one.setStatus(1L);
        one.setPayTime(DateUtils.getNowDate());

        //type 1买卡券，2上新盲盒，3充值
        if(type.equals("1")){
            BlindCommUsers blindCommUsers = new BlindCommUsers(one.getUserId(),one.getCommId(),one.getBusId(),one.getType(),one.getUserId(),DateUtils.getNowDate());
            blindCommUsers.setOrderNo(outTradeNo);
            blindCommUsers.setCreateUserId(one.getUserId());
            blindCommUsers.setCreatedAt(nowDate);
            commUsersService.save(blindCommUsers);

            BlindCommodity blindCommodity = commodityService.getById(one.getCommId());

            //20231226发行量已满，下架
            if(Objects.equals(blindCommodity.getHairNum(), blindCommodity.getSentNum() + 1)){
                blindCommodity.setStatus(1L);
            }

            blindCommodity.setSentNum(blindCommodity.getSentNum() + 1);
            blindCommodity.setUpdateUserId(one.getUserId());
            blindCommodity.setUpdatedAt(nowDate);
            commodityService.update(blindCommodity,new LambdaQueryWrapper<BlindCommodity>().eq(BlindCommodity::getId,one.getCommId()));
        }
        if(type.equals("2")){
           /* BlindCommission blindCommission = new BlindCommission(one.getUserId(),0L,one.getPrice(),one.getUserType(),one.getUserId(),DateUtils.getNowDate());
            commissionService.save(blindCommission);*/
            BlindCommodity commodity = redisCache.getCacheObject(outTradeNo);
            BlindSetting byId = settingService.getById(11);
            commodity.setPrice(new BigDecimal(byId.getValue()));
            commodity.setCreatedAt(DateUtils.getNowDate());
            commodity.setCreateUserId(one.getUserId());
            commodityService.save(commodity);

            try {
                SysJob sysJob = new SysJob("上新"+ (commodity.getType().equals(0L) ? "盲盒": "卡券"), "DEFAULT", "ryTask.mhCreate('" + commodity.getId() + "')", CronUtils.getCron(commodity.getExpiredTime()), "1", "0", "0");
                jobService.insertJob(sysJob);
            } catch (SchedulerException | TaskException e) {
                throw new RuntimeException(e);
            }
        }
        if(type.equals("3")){
            BlindCommission blindCommission = new BlindCommission(one.getUserId(),4L,one.getPrice(),one.getUserType(),one.getUserId(),DateUtils.getNowDate());
            commissionService.save(blindCommission);

            BlindUserPurse userPurse = userPurseService.getOne(new LambdaQueryWrapper<BlindUserPurse>().eq(BlindUserPurse::getUserId, one.getUserId()).eq(BlindUserPurse::getType, one.getUserType()));
            if(StringUtils.isNull(userPurse)){
                userPurse = new BlindUserPurse(one.getPrice(),one.getPrice(),one.getUserId(), one.getUserType(), one.getUserId(), DateUtils.getNowDate());
                userPurseService.save(userPurse);
            }else {
                userPurse.setBalance(userPurse.getBalance().add(one.getPrice()));
                userPurse.setAmount(userPurse.getAmount().add(one.getPrice()));
                userPurse.setUpdateUserId(one.getUserId());
                userPurse.setUpdatedAt(DateUtils.getNowDate());
                userPurseService.updateById(userPurse);
            }
        }
        orderService.updateById(one);
    }
}
