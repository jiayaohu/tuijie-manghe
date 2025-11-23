package com.qianchao.admin.blindbox.controller;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.BlindBusinessMapper;
import com.qianchao.blindbox.mapper.BlindCommUsersMapper;
import com.qianchao.blindbox.mapper.BlindCommissionMapper;
import com.qianchao.blindbox.service.IBlindLoginService;
import com.qianchao.blindbox.service.IBlindLotteryImgService;
import com.qianchao.blindbox.service.IBlindSettingService;
import com.qianchao.blindbox.service.IBlindUserService;
import com.qianchao.common.annotation.Anonymous;
import com.qianchao.common.constant.CacheConstants;
import com.qianchao.common.core.domain.entity.SysUser;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.core.redis.RedisCache;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.result.code.BlindUserCode;
import com.qianchao.framework.web.service.TokenService;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-12-18 10:27
 */
@RestController
@RequestMapping("/api")
public class BlindLoginController {

    @Autowired
    private IBlindLoginService loginService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private IBlindUserService userService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private BlindBusinessMapper businessMapper;

    @Autowired
    private BlindCommUsersMapper commUsersMapper;

    @Autowired
    private BlindCommissionMapper commissionMapper;

    @Autowired
    private IBlindLotteryImgService lotteryImgService;

    @Autowired
    private IBlindSettingService settingService;

    @GetMapping("/login")
    @ApiOperation("小程序统一认证登录")
    @Anonymous
    public R wxLogin(@RequestParam(value = "code") String code,@RequestParam(value = "recId") String recId) {
        SysUser user = loginService.wxLogin(code,recId);
        LoginUser loginUser = new LoginUser(user.getUserId(), user,0,user.getOpenId());
        JSONObject result = new JSONObject();
        result.put("token", tokenService.createToken(loginUser));
        result.put("userType",0);
        return R.ok(result).msg("登陆成功");
    }

    @GetMapping("/userDetail")
    @ApiOperation("用户信息详情")
    public R getUserDetail() {
        Long userId = SecurityUtils.getUserId();
        Object cacheObject = redisCache.getCacheObject(CacheConstants.MH_MF_NUMBER + userId);
        BlindUser byId = userService.getById(userId);
        if(byId.getStatus().equals(1L)){
            throw new CustomException(BlindUserCode.USER_STATUS_PROHIBIT);
        }
        if(SecurityUtils.getLoginUser().getLoginType() ==1){
            BlindBusiness blindBusiness = businessMapper.selectById(byId.getReleId());
            byId.setUserName(blindBusiness.getNickName());

            //查询商家收益信息
            MPJLambdaWrapper<BlindCommUsers> wrapper = JoinWrappers.lambda(BlindCommUsers.class)
                    .selectAll(BlindCommUsers.class)
                    .select("t1.price as price")
                    .leftJoin(BlindCommodity.class, BlindCommodity::getId, BlindCommUsers::getReleId)
                    .eq(BlindCommUsers::getBusId,byId.getReleId());
            List<BlindCommUsers> list = commUsersMapper.selectList(wrapper);
            BigDecimal kqPrice = list.stream().filter(commUser -> commUser.getType().equals(1L) && commUser.getStatus().equals(1L)).map(BlindCommUsers::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal mhPrice = list.stream().filter(commUser -> commUser.getType().equals(0L)).map(BlindCommUsers::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String,Object> map = new HashMap<>();
            map.put("sumPrice",kqPrice.add(mhPrice));
            map.put("kqPrice",list.stream().filter(commUser -> commUser.getType().equals(1L) && commUser.getStatus().equals(1L)).map(BlindCommUsers::getPrice).count());
            map.put("mhPrice",list.stream().filter(commUser -> commUser.getType().equals(0L)).map(BlindCommUsers::getPrice).count());
            byId.setBrokerEarnings(map);
        }

        if(SecurityUtils.getLoginUser().getLoginType() ==2){
            //查询当前代理提成记录
            List<BlindCommission> list = commissionMapper.selectList(new LambdaQueryWrapper<BlindCommission>().eq(BlindCommission::getUserId,userId).eq(BlindCommission::getUserType, 2).ne(BlindCommission::getType, 3));

            Map<String,Object> map = new HashMap<>();
            BigDecimal kqPrice = list.stream().filter(commission -> commission.getType().equals(2L)).map(BlindCommission::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            //盲盒包含开和兑
            BigDecimal mhPrice = list.stream().filter(commission -> commission.getType().equals(5L) || commission.getType().equals(0L)).map(BlindCommission::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            map.put("sumPrice",kqPrice.add(mhPrice));
            map.put("kqPrice",kqPrice);
            map.put("mhPrice",mhPrice);
            map.put("busCount",businessMapper.selectList(new LambdaQueryWrapper<BlindBusiness>().eq(BlindBusiness::getRecId,userId)).stream().count());
            byId.setBrokerEarnings(map);
        }

        byId.setIsZh("0");
        if(!byId.getBrokerReleId().equals(0L) || !byId.getBusReleId().equals(0L)){
            byId.setIsZh("1");
        }


        if(cacheObject == null) {
           redisCache.setCacheObject(CacheConstants.MH_MF_NUMBER + userId, "", DateUtils.remainingMinutes(), TimeUnit.MINUTES);
           int num = 1;
           if(StringUtils.isNotEmpty(byId.getBirthday())){
               if(DateUtils.calculationBirthday(byId.getBirthday()) == 0){
                   num++;
               }
           }
            userService.lambdaUpdate().eq(BlindUser::getId,userId).set(BlindUser::getMhNumber,num).update();
            byId.setMhNumber(num);
       }

        List<BlindLotteryImg> list = lotteryImgService.lambdaQuery().eq(BlindLotteryImg::getStatus, 0).list();
        for(int i=0; i<list.size();i++){
            //生日
            if (StringUtils.isNotEmpty(byId.getBirthday())&& DateUtils.calculationBirthday(byId.getBirthday()) == 0) {
                byId.setLotteryImg(list.stream().filter(img -> img.getType().equals(1L)).collect(Collectors.toList()).get(0));
                break;
            }
            //节日
            else if (!list.get(i).getContent().equals("0") && DateUtils.calculationBirthday(list.get(i).getContent()) == 0) {
                byId.setLotteryImg(list.stream().filter(img -> img.getType().equals(2L)).collect(Collectors.toList()).get(0));
                break;
            }else{
                byId.setLotteryImg(list.stream().filter(img -> img.getType().equals(0L)).collect(Collectors.toList()).get(0));
            }
        }

        //抽盲盒金额
        byId.setMhPrice(new BigDecimal(settingService.getById(17).getValue()));
        return R.ok(byId);
    }

    @PutMapping("/handoff")
    public R handoff() {
        JSONObject obj = userService.handoffUser();
        LoginUser loginUser = SecurityUtils.getLoginUser();
        loginUser.setLoginType((Integer) obj.get("userType"));
        tokenService.refreshToken(loginUser);
        return R.ok(obj);
    }

}
