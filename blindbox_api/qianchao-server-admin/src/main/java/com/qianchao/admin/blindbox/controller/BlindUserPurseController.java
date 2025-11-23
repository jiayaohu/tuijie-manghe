package com.qianchao.admin.blindbox.controller;

import com.qianchao.admin.blindbox.vo.BlindUserPurseVO;
import com.qianchao.blindbox.domain.BlindCommission;
import com.qianchao.blindbox.domain.BlindUserPurse;
import com.qianchao.blindbox.service.IBlindBusinessService;
import com.qianchao.blindbox.service.IBlindCommissionService;
import com.qianchao.blindbox.service.IBlindUserPurseService;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "用户钱包管理")
@RestController
@RequestMapping("/api/purse")
public class BlindUserPurseController {

    @Autowired
    private IBlindUserPurseService blindUserPurseService;

    @Autowired
    private IBlindBusinessService businessService;

    @Autowired
    private IBlindCommissionService commissionService;

    @ApiOperation(value = "用户钱包分页")
    @GetMapping("/getUserPurse")
    public R getUserPurse() {
        Long userId = SecurityUtils.getUserId();
        Integer loginType = SecurityUtils.getLoginUser().getLoginType();
        BlindUserPurse one = blindUserPurseService.lambdaQuery()
                .eq(BlindUserPurse::getUserId, userId)
                .eq(BlindUserPurse::getType, loginType)
                .one();
        BlindUserPurseVO copy = BeanUtils.copy(one, BlindUserPurseVO.class);
        if(StringUtils.isNotNull(copy)){
            List<BlindCommission> list = commissionService.lambdaQuery()
                    .eq(BlindCommission::getUserId, userId)
                    .eq(BlindCommission::getUserType, loginType)
                    .orderByDesc(BlindCommission::getCreatedAt).list();
            copy.setCommissionList(list);
        }
        return R.ok(copy != null ?copy : new BlindUserPurse());
    }

    @ApiOperation(value = "申请提现")
    @PostMapping("/withdrawals")
    public R addWithdrawals(@Validated @RequestBody BlindUserPurseVO vo) {
        BlindUserPurse blindUserPurse = BeanUtils.copy(vo, BlindUserPurse.class);
        return blindUserPurseService.withdrawals(blindUserPurse) ? R.ok().msg("申请成功") : R.fail().msg("申请失败");
    }

    @ApiOperation(value = "充值")
    @PostMapping("/recharge")
    public R recharge(@Validated @RequestBody BlindUserPurseVO vo) {
        BlindUserPurse blindUserPurse = BeanUtils.copy(vo, BlindUserPurse.class);
        return R.ok(blindUserPurseService.recharge(blindUserPurse));
    }

}
