package com.qianchao.blindbox.service;

import com.alibaba.fastjson2.JSONObject;
import com.qianchao.blindbox.domain.BlindUser;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户Service接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
public interface IBlindUserService extends IService<BlindUser> {

    JSONObject handoffUser();
}
