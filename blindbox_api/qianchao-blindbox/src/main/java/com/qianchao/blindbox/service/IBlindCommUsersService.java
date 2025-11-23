package com.qianchao.blindbox.service;

import com.qianchao.blindbox.domain.BlindCommUsers;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 盲盒/卡券用户关联Service接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
public interface IBlindCommUsersService extends IService<BlindCommUsers> {

    boolean transfer(Long id, Long userId);

    boolean harvest(Long userId,Long releId,String randomStr);
}
