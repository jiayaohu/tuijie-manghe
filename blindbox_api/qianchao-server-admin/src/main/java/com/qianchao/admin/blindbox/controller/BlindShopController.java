package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindShopPageParam;
import com.qianchao.admin.blindbox.vo.BlindShopPageVO;
import com.qianchao.admin.blindbox.vo.BlindShopVO;
import com.qianchao.blindbox.domain.BlindShop;
import com.qianchao.blindbox.service.IBlindShopService;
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
import java.util.List;

@Api(tags = "商圈管理")
@RestController
@RequestMapping("/api/shop")
public class BlindShopController {

    @Autowired
    private IBlindShopService blindShopService;

    @ApiOperation(value = "商圈分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:shop:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindShopPageVO>> list(@Validated BlindShopPageParam param) {
        Page<BlindShop> page = blindShopService.lambdaQuery()
                .like(StringUtils.isNotBlank(param.getName()), BlindShop::getName, param.getName())
                .eq(param.getStatus() != null, BlindShop::getStatus, param.getStatus())
                .eq(param.getCityId() != null, BlindShop::getCityId, param.getCityId())
                .orderByDesc(BlindShop::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindShopPageVO.class);
    }

    @ApiOperation(value = "商圈新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:shop:add')")
    @Log(title = "商圈", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindShopVO vo) {
        BlindShop blindShop = BeanUtils.copy(vo, BlindShop.class);
        return blindShopService.save(blindShop) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "商圈修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:shop:edit')")
    @Log(title = "商圈", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindShopVO vo) {
        BlindShop blindShop = BeanUtils.copy(vo, BlindShop.class);
        return blindShopService.updateById(blindShop) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "商圈详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:shop:query')")
    @GetMapping(value = "/{id}")
    public R<BlindShopVO> getInfo(@PathVariable("id") Long id) {
        BlindShop blindShop = blindShopService.getById(id);
        return R.ok(BeanUtils.copy(blindShop, BlindShopVO.class));
    }

    @ApiOperation(value = "商圈删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:shop:remove')")
    @Log(title = "商圈", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindShopService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }


    @ApiOperation(value = "商圈分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:shop:list')")
    @GetMapping("/shopList")
    public R listOfCityId(@Validated BlindShopVO param) {
        List<BlindShop> list = blindShopService.lambdaQuery()
//                .eq(StringUtils.isNotBlank(param.getProvinceId()), BlindShop::getProvinceId, param.getProvinceId())
//                .eq(StringUtils.isNotBlank(param.getCityId()), BlindShop::getCityId, param.getCityId())
                .eq(StringUtils.isNotBlank(param.getAreaId()), BlindShop::getAreaId, param.getAreaId())
                .eq(BlindShop::getStatus,0)
                .orderByDesc(BlindShop::getCreatedAt)
                .list();

        return R.ok(BeanUtils.copyList(list,BlindShopPageVO.class));
    }
}
