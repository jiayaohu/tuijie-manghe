package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindSettingPageParam;
import com.qianchao.admin.blindbox.vo.BlindSettingPageVO;
import com.qianchao.admin.blindbox.vo.BlindSettingVO;
import com.qianchao.blindbox.domain.BlindSetting;
import com.qianchao.blindbox.service.IBlindSettingService;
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

@Api(tags = "公共设置管理")
@RestController
@RequestMapping("/api/setting")
public class BlindSettingController {

    @Autowired
    private IBlindSettingService blindSettingService;

    @ApiOperation(value = "公共设置分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:setting:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindSettingPageVO>> list(@Validated BlindSettingPageParam param) {
        Page<BlindSetting> page = blindSettingService.lambdaQuery()
                .like(StringUtils.isNotBlank(param.getTitle()), BlindSetting::getTitle, param.getTitle())
                .eq(param.getType() != null, BlindSetting::getType, param.getType())
                .like(StringUtils.isNotBlank(param.getAlias()), BlindSetting::getAlias, param.getAlias())
                .eq(StringUtils.isNotBlank(param.getValue()), BlindSetting::getValue, param.getValue())
                .eq(param.getCreatedAt() != null, BlindSetting::getCreatedAt, param.getCreatedAt())
                .eq(param.getUpdatedAt() != null, BlindSetting::getUpdatedAt, param.getUpdatedAt())
                .eq(param.getDeletedAt() != null, BlindSetting::getDeletedAt, param.getDeletedAt())
                .orderByDesc(BlindSetting::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindSettingPageVO.class);
    }

    @ApiOperation(value = "公共设置新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:setting:add')")
    @Log(title = "公共设置", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindSettingVO vo) {
        BlindSetting blindSetting = BeanUtils.copy(vo, BlindSetting.class);
        return blindSettingService.save(blindSetting) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "公共设置修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:setting:edit')")
    @Log(title = "公共设置", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindSettingVO vo) {
        BlindSetting blindSetting = BeanUtils.copy(vo, BlindSetting.class);
        return blindSettingService.updateById(blindSetting) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "公共设置详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:setting:query')")
    @GetMapping(value = "/{id}")
    public R<BlindSettingVO> getInfo(@PathVariable("id") String id) {
        BlindSetting blindSetting = blindSettingService.getById(id);
        return R.ok(BeanUtils.copy(blindSetting, BlindSettingVO.class));
    }

    @ApiOperation(value = "公共设置删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:setting:remove')")
    @Log(title = "公共设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable String[] ids) {
        return blindSettingService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
