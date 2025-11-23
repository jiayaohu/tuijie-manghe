package com.qianchao.blindbox.service.impl;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianchao.blindbox.domain.BlindInviter;
import com.qianchao.blindbox.domain.BlindUser;
import com.qianchao.blindbox.mapper.BlindInviterMapper;
import com.qianchao.blindbox.mapper.BlindUserMapper;
import com.qianchao.blindbox.service.IBlindLoginService;
import com.qianchao.common.core.domain.entity.SysUser;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.result.code.BlindUserCode;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-12-18 10:35
 */
@Service
public class BlindLoginServiceImpl implements IBlindLoginService {
    @Autowired
    private WxMaService wxMaService;

    @Autowired
    private BlindUserMapper userMapper;

    @Autowired
    private BlindInviterMapper inviterMapper;
    @Override
    @Transactional(rollbackFor = CustomException.class)
    public SysUser wxLogin(String code,String recId) {
        try {
            WxMaJscode2SessionResult jsCode2SessionResult = wxMaService.jsCode2SessionInfo(code);
            String openid = jsCode2SessionResult.getOpenid();
            BlindUser blindUser = userMapper.selectOne(new LambdaQueryWrapper<BlindUser>().eq(BlindUser::getOpenId, openid));
            if(StringUtils.isNull(blindUser)){
                blindUser = new BlindUser();
                blindUser.setOpenId(openid);
                blindUser.setUserType(0L);
                blindUser.setUserName(UUID.randomUUID().toString().replace("-", "").substring(0, 6));
                //默认头像
                blindUser.setAvatar("2023/12/21/avatar.png");
                blindUser.setLoginType(0L);
                blindUser.setCreateUserId(1L);
                blindUser.setCreatedAt(DateUtils.getNowDate());

                userMapper.insert(blindUser);

                if (StringUtils.isNotEmpty(recId)) {
                    if(StringUtils.isNotNull(userMapper.selectById(recId))){
                        blindUser.setRecId(Long.valueOf(recId));
                        userMapper.updateById(blindUser);
                        BlindInviter inviter = new BlindInviter(Long.valueOf(recId), blindUser.getId(), 0L);
                        inviterMapper.insert(inviter);
                    }
                }
            }else{
                if (blindUser.getStatus() == 1) throw new CustomException(BlindUserCode.USER_STATUS_PROHIBIT);
                blindUser.setLoginType(0L);
                blindUser.setUpdateUserId(blindUser.getId());
                blindUser.setCreatedAt(DateUtils.getNowDate());
                userMapper.updateById(blindUser);
            }
            SysUser user = new SysUser();
            user.setUserId(blindUser.getId());
            user.setPhonenumber(StringUtils.isNotEmpty(blindUser.getPhone()) ? blindUser.getPhone() : "");
            user.setUserName(blindUser.getUserName());
            user.setAvatar(blindUser.getAvatar());
            user.setPassword("1");//没用
            user.setOpenId(openid);
            user.setSex(String.valueOf(blindUser.getSex()));
            return user;
        } catch (WxErrorException e) {
//            throw new CustomException(BlindUserCode.USER_LOGIN_FAIL);
            throw new CustomException(e.getError().getErrorCode(),e.getError().getErrorMsg());
        }

    }
}
