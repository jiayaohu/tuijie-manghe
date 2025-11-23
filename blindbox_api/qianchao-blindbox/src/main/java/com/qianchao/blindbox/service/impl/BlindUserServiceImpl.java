package com.qianchao.blindbox.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindUser;
import com.qianchao.blindbox.mapper.BlindUserMapper;
import com.qianchao.blindbox.service.IBlindUserService;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.result.code.BlindUserCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindUserServiceImpl extends ServiceImpl<BlindUserMapper, BlindUser> implements IBlindUserService  {

    @Autowired
    private BlindUserMapper userMapper;

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public JSONObject handoffUser() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        BlindUser blindUser = userMapper.selectById(loginUser.getUserId());
        Integer loginType = loginUser.getLoginType();
        if(loginType == 0 && blindUser.getBusStatus().equals(1L)){
            throw new CustomException(BlindUserCode.USER_STATUS_PROHIBIT);
        }
        loginType = (loginType != 0) ? 0 : Math.toIntExact(blindUser.getUserType());

        boolean userPerm  = false;
        if(loginType == 1){
            userPerm = blindUser.getBusReleId() != null;
        }if(loginType ==2){
            userPerm = blindUser.getBrokerReleId() != null;
        }

        JSONObject result = new JSONObject();
        result.put("userType",loginType);
        result.put("userPerm",userPerm);
        return result;
    }
}