package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindCommSend;
import com.qianchao.blindbox.domain.BlindCommUsers;
import com.qianchao.blindbox.domain.BlindCommodity;
import com.qianchao.blindbox.mapper.BlindCommSendMapper;
import com.qianchao.blindbox.mapper.BlindCommUsersMapper;
import com.qianchao.blindbox.mapper.BlindCommodityMapper;
import com.qianchao.blindbox.service.IBlindCommUsersService;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.result.code.BlindCommUsersCode;
import com.qianchao.common.utils.result.code.BlindCommodityCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 盲盒/卡券用户关联Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindCommUsersServiceImpl extends ServiceImpl<BlindCommUsersMapper, BlindCommUsers> implements IBlindCommUsersService  {

    @Autowired
    private BlindCommSendMapper commSendMapper;

    @Autowired
    private BlindCommUsersMapper commUsersMapper;

    @Autowired
    private BlindCommodityMapper commodityMapper;

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public boolean transfer(Long id, Long userId) {
        BlindCommUsers blindCommUsers = commUsersMapper.selectById(id);
        if(StringUtils.isNull(blindCommUsers)){
            throw new CustomException(BlindCommUsersCode.KQ_USERS_TYPE_ERROR);
        }
        if(!blindCommUsers.getStatus().equals(0L)){
            throw new CustomException(BlindCommUsersCode.KQ_USERS_STATUS_ERROR);
        }
        if(blindCommUsers.getType().equals(0L)){
            blindCommUsers.setStatus(3L);
            commUsersMapper.updateById(blindCommUsers);
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public boolean harvest(Long userId,Long releId,String randomStr) {
        BlindCommodity one = commodityMapper.selectById(releId);
        if(StringUtils.isNull(one)){
            throw new CustomException(BlindCommodityCode.COMMODITY_NULL_ERROR);
        }
        if(one.getStatus().equals(1L)){
            throw new CustomException(BlindCommodityCode.COMMODITY_STATUS_ERROR);
        }
        if(Long.valueOf(randomStr).equals(SecurityUtils.getUserId())){
            throw new CustomException(BlindCommodityCode.HARVEST_USER_ERROR);
        }
        BlindCommSend blindCommSend = commSendMapper.selectOne(new LambdaQueryWrapper<BlindCommSend>().eq(BlindCommSend::getRandomStr, randomStr));
        if(StringUtils.isNotNull(blindCommSend)){
            throw new CustomException(BlindCommodityCode.MH_HARVEST_ERROR);
        }
        blindCommSend = new BlindCommSend(userId,SecurityUtils.getUserId(),releId,randomStr);

        if(one.getType().equals(1L)){
            BlindCommUsers blindCommUsers = new BlindCommUsers();
            blindCommUsers.setId(Long.valueOf(randomStr));
            blindCommUsers.setStatus(0L);
            blindCommUsers.setUserId(SecurityUtils.getUserId());
            return commUsersMapper.updateById(blindCommUsers) > 0;
        }

        return commSendMapper.insert(blindCommSend) > 0;
    }
}