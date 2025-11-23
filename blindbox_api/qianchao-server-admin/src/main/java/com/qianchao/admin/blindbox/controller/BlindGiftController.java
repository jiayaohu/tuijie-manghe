package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindGiftPageParam;
import com.qianchao.admin.blindbox.vo.BlindGiftPageVO;
import com.qianchao.admin.blindbox.vo.BlindGiftVO;
import com.qianchao.admin.blindbox.vo.BlindUserGiftVO;
import com.qianchao.blindbox.domain.BlindGift;
import com.qianchao.blindbox.domain.BlindUserGift;
import com.qianchao.blindbox.service.IBlindGiftService;
import com.qianchao.blindbox.service.IBlindUserGiftService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.common.utils.result.code.BlindOrderCode;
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

@Api(tags = "礼物管理")
@RestController
@RequestMapping("/api/gift")
public class BlindGiftController {

    @Autowired
    private IBlindGiftService blindGiftService;

    @Autowired
    private IBlindUserGiftService userGiftService;

    @ApiOperation(value = "礼物分页")
    @GetMapping("/list")
    public R<ApiPage<BlindGiftPageVO>> list(@Validated BlindGiftPageParam param) {
        Page<BlindGift> page = blindGiftService.lambdaQuery()
                .eq(BlindGift::getStatus,0)
                .orderByDesc(BlindGift::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindGiftPageVO.class);
    }

    @ApiOperation(value = "礼物新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:add')")
    @Log(title = "礼物", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindGiftVO vo) {
        BlindGift blindGift = BeanUtils.copy(vo, BlindGift.class);
        return blindGiftService.save(blindGift) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "礼物修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:edit')")
    @Log(title = "礼物", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindGiftVO vo) {
        BlindGift blindGift = BeanUtils.copy(vo, BlindGift.class);
        return blindGiftService.updateById(blindGift) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "礼物详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:gift:query')")
    @GetMapping(value = "/{id}")
    public R<BlindGiftVO> getInfo(@PathVariable("id") Long id) {
        BlindGift blindGift = blindGiftService.getById(id);
        return R.ok(BeanUtils.copy(blindGift, BlindGiftVO.class));
    }

    @ApiOperation(value = "礼物删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:gift:remove')")
    @Log(title = "礼物", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindGiftService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "是否有礼物")
    @GetMapping("/lotteryGift")
    public R lotteryGift(){
        return R.ok( blindGiftService.lotteryGift());
    }

    @ApiOperation(value = "领取礼物")
    @PostMapping(value = "/lqGift")
    public R lqGift(@Validated @RequestBody BlindUserGiftVO vo) {
        BlindUserGift blindUserGift = BeanUtils.copy(vo, BlindUserGift.class);
        BlindGift byId = blindGiftService.getById(blindUserGift.getGiftId());
        if(byId.getInventory() == 0){
            throw new CustomException(BlindOrderCode.GIFT_NUMBER_ERROR);
        }
        blindUserGift.setUserId(SecurityUtils.getUserId());
        userGiftService.save(blindUserGift);
        byId.setInventory(byId.getInventory() -1);
        return  blindGiftService.updateById(byId) ? R.ok() : R.fail();
    }
}
