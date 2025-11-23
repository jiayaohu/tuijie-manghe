package com.qianchao.admin.blindbox.controller;

import com.qianchao.admin.blindbox.vo.BlindBoxVO;
import com.qianchao.blindbox.domain.BlindBox;
import com.qianchao.blindbox.service.IBlindBoxService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Api(tags = "礼盒管理")
@RestController
@RequestMapping("/api/box")
public class BlindBoxController {

    @Autowired
    private IBlindBoxService blindBoxService;


    @GetMapping("/list")
    public R list() {
        return R.ok(blindBoxService.lambdaQuery().eq(BlindBox::getStatus,0).orderByAsc(BlindBox::getSort).list());
    }

    @ApiOperation(value = "礼盒详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:box:query')")
    @GetMapping(value = "/{id}")
    public R<BlindBoxVO> getInfo(@PathVariable("id") Long id) {
        BlindBox blindBox = blindBoxService.getById(id);
        return R.ok(BeanUtils.copy(blindBox, BlindBoxVO.class));
    }

    @ApiOperation(value = "礼盒删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:box:remove')")
    @Log(title = "礼盒", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindBoxService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
