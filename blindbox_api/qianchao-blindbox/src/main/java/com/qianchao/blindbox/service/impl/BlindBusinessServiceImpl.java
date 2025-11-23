package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindBusiness;
import com.qianchao.blindbox.domain.BlindInviter;
import com.qianchao.blindbox.domain.BlindUser;
import com.qianchao.blindbox.mapper.BlindBusinessMapper;
import com.qianchao.blindbox.mapper.BlindInviterMapper;
import com.qianchao.blindbox.mapper.BlindUserMapper;
import com.qianchao.blindbox.mapper.BlindUserPurseMapper;
import com.qianchao.blindbox.service.IBlindBusinessService;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.result.code.BlindUserCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 商家Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindBusinessServiceImpl extends ServiceImpl<BlindBusinessMapper, BlindBusiness> implements IBlindBusinessService  {

    @Autowired
    private BlindBusinessMapper businessMapper;

    @Autowired
    private BlindUserMapper userMapper;

    @Autowired
    private BlindInviterMapper inviterMapper;

    @Autowired
    private BlindUserPurseMapper userPurseMapper;

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public boolean add(BlindBusiness blindBusiness) {
        Long userId = SecurityUtils.getUserId();
        blindBusiness.setRecId(userId);
        businessMapper.insert(blindBusiness);
        String managerPhone = blindBusiness.getManagerPhone();

        BlindUser blindUser = userMapper.selectOne(new LambdaQueryWrapper<BlindUser>().eq(BlindUser::getPhone, managerPhone));
       //用户
        if(StringUtils.isNull(blindUser)){
            blindUser = new BlindUser();
            blindUser.setUserType(1L);
            blindUser.setUserName(blindBusiness.getContact());
            blindUser.setPhone(managerPhone);
            blindUser.setAvatar("2023/12/21/avatar.png");
            blindUser.setReleId(blindBusiness.getId());
            userMapper.insert(blindUser);
        }else{
            blindUser.setUserType(1L);
            blindUser.setReleId(blindBusiness.getId());
            userMapper.updateById(blindUser);
        }

        //邀请表
        BlindInviter blindInviter = inviterMapper.selectOne(new LambdaQueryWrapper<BlindInviter>().eq(BlindInviter::getUserId, userId).eq(BlindInviter::getInviterUserId, blindUser.getId()).eq(BlindInviter::getRecType, 1));
        if(StringUtils.isNotNull(blindInviter)){
            throw new CustomException(BlindUserCode.INVITER_USER_ERROR);
        }
        blindInviter = new BlindInviter(userId,blindUser.getId(),1L);
        inviterMapper.insert(blindInviter);
        return true;
    }
}