package com.qianchao.blindbox.service;

import com.qianchao.blindbox.domain.BlindGift;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 礼物Service接口
 * 
 * @author qianchao
 * @date 2024-03-08
 */
public interface IBlindGiftService extends IService<BlindGift> {

    Object lotteryGift();
}
