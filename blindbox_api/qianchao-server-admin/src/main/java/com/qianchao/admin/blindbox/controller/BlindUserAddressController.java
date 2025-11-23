package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindUserAddressPageParam;
import com.qianchao.admin.blindbox.vo.BlindUserAddressPageVO;
import com.qianchao.admin.blindbox.vo.BlindUserAddressVO;
import com.qianchao.blindbox.domain.BlindUserAddress;
import com.qianchao.blindbox.service.IBlindUserAddressService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Api(tags = "用户地址管理")
@RestController
@RequestMapping("/api/address")
public class BlindUserAddressController {

    @Autowired
    private IBlindUserAddressService blindUserAddressService;

    @ApiOperation(value = "用户地址分页")
    @GetMapping("/list")
    public R<ApiPage<BlindUserAddressPageVO>> list(@Validated BlindUserAddressPageParam param) {
        Page<BlindUserAddress> page = blindUserAddressService.lambdaQuery()
                .eq(BlindUserAddress::getUserId, SecurityUtils.getUserId())
                .eq(StringUtils.isNotNull(param.getIsDefault()),BlindUserAddress::getIsDefault,1)
                .orderByDesc(BlindUserAddress::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindUserAddressPageVO.class);
    }

    @ApiOperation(value = "用户地址新增")
    @Log(title = "用户地址", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindUserAddressVO vo) {
        BlindUserAddress blindUserAddress = BeanUtils.copy(vo, BlindUserAddress.class);
        blindUserAddress.setUserId(SecurityUtils.getUserId());
        return blindUserAddressService.save(blindUserAddress) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户地址修改")
    @Log(title = "用户地址", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindUserAddressVO vo) {
        BlindUserAddress blindUserAddress = BeanUtils.copy(vo, BlindUserAddress.class);
        return blindUserAddressService.updateById(blindUserAddress) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户地址详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    @GetMapping(value = "/{id}")
    public R<BlindUserAddressVO> getInfo(@PathVariable("id") Long id) {
        BlindUserAddress blindUserAddress = blindUserAddressService.getById(id);
        return R.ok(BeanUtils.copy(blindUserAddress, BlindUserAddressVO.class));
    }

    @ApiOperation(value = "用户地址删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @Log(title = "用户地址", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindUserAddressService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
