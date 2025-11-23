package com.qianchao.blindbox.service;

import com.qianchao.blindbox.domain.BlindCommodity;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 盲盒/卡券Service接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
public interface IBlindCommodityService extends IService<BlindCommodity> {

    Object payKq(BlindCommodity blindCommodity);

    Object lottery(Long typeId, Long releId,String provinceId, String cityId, String areaId,Long type);

    boolean refund(BlindCommodity blindCommodity);

    Object payMh();

    Object mhRefund(String orderNo);

    void updateBalance(Long id);
}
