package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindTypePageParam;
import com.qianchao.admin.blindbox.vo.BlindTypePageVO;
import com.qianchao.admin.blindbox.vo.BlindTypeVO;
import com.qianchao.blindbox.domain.BlindType;
import com.qianchao.blindbox.service.IBlindTypeService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Api(tags = "分类管理")
@RestController
@RequestMapping("/blindbox/type")
public class BlindTypeController {

    @Autowired
    private IBlindTypeService blindTypeService;

    @ApiOperation(value = "分类分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:type:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindTypePageVO>> list(@Validated BlindTypePageParam param) {
        Page<BlindType> page = blindTypeService.lambdaQuery()
                .like(StringUtils.isNotBlank(param.getName()), BlindType::getName, param.getName())
                .eq(param.getStatus() != null, BlindType::getStatus, param.getStatus())
                .orderByDesc(BlindType::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindTypePageVO.class);
    }

    @ApiOperation(value = "分类新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:type:add')")
    @Log(title = "分类", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindTypeVO vo) {
        BlindType blindType = BeanUtils.copy(vo, BlindType.class);
        return blindTypeService.save(blindType) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "分类修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:type:edit')")
    @Log(title = "分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindTypeVO vo) {
        BlindType blindType = BeanUtils.copy(vo, BlindType.class);
        return blindTypeService.updateById(blindType) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "分类详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:type:query')")
    @GetMapping(value = "/{id}")
    public R<BlindTypeVO> getInfo(@PathVariable("id") Long id) {
        BlindType blindType = blindTypeService.getById(id);
        return R.ok(BeanUtils.copy(blindType, BlindTypeVO.class));
    }

    @ApiOperation(value = "分类删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:type:remove')")
    @Log(title = "分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindTypeService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
