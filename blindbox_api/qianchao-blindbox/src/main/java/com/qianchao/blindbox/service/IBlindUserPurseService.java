package com.qianchao.blindbox.service;

import com.qianchao.blindbox.domain.BlindUserPurse;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户钱包Service接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
public interface IBlindUserPurseService extends IService<BlindUserPurse> {

    boolean withdrawals(BlindUserPurse blindUserPurse);

    Object recharge(BlindUserPurse blindUserPurse);
}
