package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindUserGiftPageParam;
import com.qianchao.admin.blindbox.vo.BlindUserGiftPageVO;
import com.qianchao.admin.blindbox.vo.BlindUserGiftVO;
import com.qianchao.blindbox.domain.BlindGift;
import com.qianchao.blindbox.domain.BlindUserGift;
import com.qianchao.blindbox.service.IBlindUserGiftService;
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

@Api(tags = "用户领取礼物管理")
@RestController
@RequestMapping("/api/user/gift")
public class BlindUserGiftController {

    @Autowired
    private IBlindUserGiftService blindUserGiftService;

    @ApiOperation(value = "用户领取礼物分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindUserGiftPageVO>> list(@Validated BlindUserGiftPageParam param) {
        MPJLambdaWrapper<BlindUserGift> wrapper = JoinWrappers.lambda(BlindUserGift.class)
                .selectAll(BlindUserGift.class)
                .select("t1.name as giftName")
                .leftJoin(BlindGift.class,BlindGift::getId,BlindUserGift::getGiftId)
                .eq(BlindUserGift::getUserId, SecurityUtils.getUserId())
                .orderByDesc(BlindUserGift::getCreatedAt);

        Page<BlindUserGift> page = blindUserGiftService.page(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
        return R.page(page, BlindUserGiftPageVO.class);
    }

    @ApiOperation(value = "用户领取礼物新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:add')")
    @Log(title = "用户领取礼物", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindUserGiftVO vo) {
        BlindUserGift blindUserGift = BeanUtils.copy(vo, BlindUserGift.class);
        return blindUserGiftService.save(blindUserGift) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户领取礼物修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:edit')")
    @Log(title = "用户领取礼物", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindUserGiftVO vo) {
        BlindUserGift blindUserGift = BeanUtils.copy(vo, BlindUserGift.class);
        return blindUserGiftService.updateById(blindUserGift) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户领取礼物详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    @GetMapping(value = "/{id}")
    public R<BlindUserGiftVO> getInfo(@PathVariable("id") Long id) {
        MPJLambdaWrapper<BlindUserGift> wrapper = JoinWrappers.lambda(BlindUserGift.class)
                .selectAll(BlindUserGift.class)
                .select("t1.name as giftName")
                .select("t1.price as price")
                .select("t1.img as img")
                .leftJoin(BlindGift.class,BlindGift::getId,BlindUserGift::getGiftId)
                .eq(BlindUserGift::getId,id);
        BlindUserGift blindUserGift = blindUserGiftService.getOne(wrapper);
        return R.ok(BeanUtils.copy(blindUserGift, BlindUserGiftVO.class));
    }

    @ApiOperation(value = "用户领取礼物删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:gift:remove')")
    @Log(title = "用户领取礼物", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindUserGiftService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
