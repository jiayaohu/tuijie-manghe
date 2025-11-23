package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindCommissionPageParam;
import com.qianchao.admin.blindbox.vo.BlindCommissionPageVO;
import com.qianchao.admin.blindbox.vo.BlindCommissionVO;
import com.qianchao.blindbox.domain.BlindCommission;
import com.qianchao.blindbox.service.IBlindCommissionService;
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

@Api(tags = "提成金额记录管理")
@RestController
@RequestMapping("/blindbox/commission")
public class BlindCommissionController {

    @Autowired
    private IBlindCommissionService blindCommissionService;

    @ApiOperation(value = "提成金额记录分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:commission:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindCommissionPageVO>> list(@Validated BlindCommissionPageParam param) {
        Page<BlindCommission> page = blindCommissionService.lambdaQuery()
//                .eq(param.getUserId() != null, BlindCommission::getUserId, param.getUserId())
//                .eq(param.getType() != null, BlindCommission::getType, param.getType())
//                .eq(param.getStatus() != null, BlindCommission::getStatus, param.getStatus())
//                .eq(param.getPrice() != null, BlindCommission::getPrice, param.getPrice())
//                .eq(param.getUserType() != null, BlindCommission::getUserType, param.getUserType())
                .eq(BlindCommission::getUserId, SecurityUtils.getUserId())
                .orderByDesc(BlindCommission::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindCommissionPageVO.class);
    }

    @ApiOperation(value = "提成金额记录新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:commission:add')")
    @Log(title = "提成金额记录", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindCommissionVO vo) {
        BlindCommission blindCommission = BeanUtils.copy(vo, BlindCommission.class);
        return blindCommissionService.save(blindCommission) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "提成金额记录修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:commission:edit')")
    @Log(title = "提成金额记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindCommissionVO vo) {
        BlindCommission blindCommission = BeanUtils.copy(vo, BlindCommission.class);
        return blindCommissionService.updateById(blindCommission) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "提成金额记录详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:commission:query')")
    @GetMapping(value = "/{id}")
    public R<BlindCommissionVO> getInfo(@PathVariable("id") Long id) {
        BlindCommission blindCommission = blindCommissionService.getById(id);
        return R.ok(BeanUtils.copy(blindCommission, BlindCommissionVO.class));
    }

    @ApiOperation(value = "提成金额记录删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:commission:remove')")
    @Log(title = "提成金额记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindCommissionService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
