package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindCommission;
import com.qianchao.blindbox.domain.BlindOrder;
import com.qianchao.blindbox.mapper.BlindCommissionMapper;
import com.qianchao.blindbox.mapper.BlindOrderMapper;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.OrderNoUtils;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.pay.WxPayUtils;
import com.qianchao.common.utils.result.code.BlindUserPurseCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.qianchao.blindbox.mapper.BlindUserPurseMapper;
import com.qianchao.blindbox.domain.BlindUserPurse;
import com.qianchao.blindbox.service.IBlindUserPurseService;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * 用户钱包Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindUserPurseServiceImpl extends ServiceImpl<BlindUserPurseMapper, BlindUserPurse> implements IBlindUserPurseService  {

    @Autowired
    private BlindUserPurseMapper userPurseMapper;

    @Autowired
    private BlindCommissionMapper commissionMapper;

    @Autowired
    private BlindOrderMapper orderMapper;

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public boolean withdrawals(BlindUserPurse blindUserPurse) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        BlindUserPurse one = userPurseMapper.selectOne(new LambdaQueryWrapper<BlindUserPurse>().eq(BlindUserPurse::getUserId, loginUser.getUserId()).eq(BlindUserPurse::getType, loginUser.getLoginType()));
        BlindCommission blindCommission = commissionMapper.selectOne(new LambdaQueryWrapper<BlindCommission>()
                .eq(BlindCommission::getUserId, loginUser.getUserId())
                .eq(BlindCommission::getUserType, loginUser.getLoginType())
                .eq(BlindCommission::getType, 3)
                .eq(BlindCommission::getStatus, 0));

        if(StringUtils.isNotNull(blindCommission)){
            throw new CustomException(BlindUserPurseCode.COMMISSION_NOT_NULL_ERROR);
        }
        if(StringUtils.isNull(one)){
            throw new CustomException(BlindUserPurseCode.USER_PURSE_NULL_ERROR);
        }
        if(blindUserPurse.getBalance().compareTo(new BigDecimal("0.1")) < 0){
            throw new CustomException(BlindUserPurseCode.USER_AMOUNT_LESS_ZERO_ERROR);
        }
        if(blindUserPurse.getBalance().compareTo(new BigDecimal("200")) > 0){
            throw new CustomException(BlindUserPurseCode.USER_AMOUNT_FIX_MAX_ERROR);
        }
        if(blindUserPurse.getBalance().compareTo(one.getBalance()) > 0){
            throw new CustomException(BlindUserPurseCode.USER_AMOUNT_MAX_ERROR);
        }



        blindCommission = new BlindCommission(loginUser.getUserId(),3L,0L,blindUserPurse.getBalance(),Long.valueOf(loginUser.getLoginType()));
        blindCommission.setCreatedAt(DateUtils.getNowDate());
        blindCommission.setCreateUserId(loginUser.getUserId());
        commissionMapper.insert(blindCommission);

        //TODO:后台做减
//        one.setBalance(one.getBalance().subtract(blindUserPurse.getBalance()));
//        userPurseMapper.updateById(one);

        return true;
    }

    @Override
    public Object recharge(BlindUserPurse blindUserPurse) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        Long userId = loginUser.getUserId();
        if(blindUserPurse.getBalance().compareTo(new BigDecimal("200")) < 0){
            throw new CustomException(BlindUserPurseCode.RECHARGE_MIN_ERROR);
        }
        BlindOrder order = new BlindOrder();

        order.setUserId(userId);
        order.setPayType(1L);
        order.setPrice(blindUserPurse.getBalance());
        order.setType(3L);
        order.setUserType(1L);
        String orderNum = OrderNoUtils.getOrderNum("CZ");
        order.setOrderNo(orderNum);

        orderMapper.insert(order);
        return WxPayUtils.payOrder(blindUserPurse.getBalance(),orderNum,"充值",loginUser.getOpenId(),"3");
    }
}