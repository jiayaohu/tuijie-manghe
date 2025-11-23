package com.qianchao.blindbox.service;

import com.qianchao.blindbox.domain.BlindBusiness;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 商家Service接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
public interface IBlindBusinessService extends IService<BlindBusiness> {

    boolean add(BlindBusiness blindBusiness);
}
