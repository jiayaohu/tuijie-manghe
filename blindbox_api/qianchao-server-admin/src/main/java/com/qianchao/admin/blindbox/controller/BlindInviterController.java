package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindInviterPageParam;
import com.qianchao.admin.blindbox.vo.BlindInviterPageVO;
import com.qianchao.admin.blindbox.vo.BlindInviterVO;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.BlindInviterMapper;
import com.qianchao.blindbox.service.IBlindInviterService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Api(tags = "用户邀请管理")
@RestController
@RequestMapping("/api/inviter")
public class BlindInviterController {

    @Autowired
    private IBlindInviterService blindInviterService;

    @Autowired
    private BlindInviterMapper inviterMapper;

    @ApiOperation(value = "用户邀请分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:inviter:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindInviterPageVO>> list(@Validated BlindInviterPageParam param) {
        //loginType 1普通， 2商家 3代理
        Integer loginType = SecurityUtils.getLoginUser().getLoginType();
        MPJLambdaWrapper<BlindInviter> wrapper = JoinWrappers.lambda(BlindInviter.class)
                .selectAll(BlindInviter.class)
                .select("t1.user_name as userName")
                .select("t1.avatar as userAvatar")
                .leftJoin(BlindUser.class,BlindUser::getId,BlindInviter::getInviterUserId)
                .eq(BlindInviter::getUserId, SecurityUtils.getUserId())
                .eq(BlindInviter::getRecType,loginType != 0 ? 1 : 0)
                .orderByDesc(BlindInviter::getCreatedAt);
        Page<BlindInviter> page = inviterMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
        return R.page(page, BlindInviterPageVO.class);
    }

    @ApiOperation(value = "用户邀请新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:inviter:add')")
    @Log(title = "用户邀请", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindInviterVO vo) {
        BlindInviter blindInviter = BeanUtils.copy(vo, BlindInviter.class);
        return blindInviterService.save(blindInviter) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户邀请修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:inviter:edit')")
    @Log(title = "用户邀请", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindInviterVO vo) {
        BlindInviter blindInviter = BeanUtils.copy(vo, BlindInviter.class);
        return blindInviterService.updateById(blindInviter) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户邀请详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:inviter:query')")
    @GetMapping(value = "/{id}")
    public R<BlindInviterVO> getInfo(@PathVariable("id") Long id) {
        BlindInviter blindInviter = blindInviterService.getById(id);
        return R.ok(BeanUtils.copy(blindInviter, BlindInviterVO.class));
    }

    @ApiOperation(value = "用户邀请删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:inviter:remove')")
    @Log(title = "用户邀请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindInviterService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
