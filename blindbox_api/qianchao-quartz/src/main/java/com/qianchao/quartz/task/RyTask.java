package com.qianchao.quartz.task;

import com.qianchao.blindbox.service.IBlindCommodityService;
import com.qianchao.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 定时任务调度测试
 * 
 * @author jyc
 */
@Component("ryTask")
public class RyTask {

    @Autowired
    private IBlindCommodityService blindCommodityService;

    public void ryMultipleParams(String s, Boolean b, Long l, Double d, Integer i) {
        System.out.println(StringUtils.format("执行多参方法： 字符串类型{}，布尔类型{}，长整型{}，浮点型{}，整形{}", s, b, l, d, i));
    }

    public void ryParams(String params) {
        System.out.println("执行有参方法：" + params);
    }

    public void ryNoParams() {
        System.out.println("执行无参方法");
    }

    /**
     * 更新卡券状态
     * @param params
     */
    public void mhCreate(String params){
        Long id = Long.valueOf(params);
        blindCommodityService.updateBalance(id);
    }
}
