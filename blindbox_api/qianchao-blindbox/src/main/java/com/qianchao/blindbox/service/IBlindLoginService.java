package com.qianchao.blindbox.service;

import com.qianchao.common.core.domain.entity.SysUser;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-12-18 10:35
 */
public interface IBlindLoginService {
    SysUser wxLogin(String code,String recId);
}
