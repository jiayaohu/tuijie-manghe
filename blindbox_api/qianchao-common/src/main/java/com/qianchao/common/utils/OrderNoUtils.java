package com.qianchao.common.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-10-24 14:10
 */
public class OrderNoUtils {
    /**
     * 生成订单号（25位）：时间（精确到毫秒）+用户id
     */
    public static synchronized String getOrderNum(String type) {
        //时间（精确到毫秒）
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
        String localDate = LocalDateTime.now().format(ofPattern);
        return type + localDate;
    }

}
