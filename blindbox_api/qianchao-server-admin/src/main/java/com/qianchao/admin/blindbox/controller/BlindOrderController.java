package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindOrderPageParam;
import com.qianchao.admin.blindbox.vo.BlindOrderPageVO;
import com.qianchao.admin.blindbox.vo.BlindOrderVO;
import com.qianchao.blindbox.domain.BlindOrder;
import com.qianchao.blindbox.service.IBlindOrderService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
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

@Api(tags = "订单管理")
@RestController
@RequestMapping("/blindbox/order")
public class BlindOrderController {

    @Autowired
    private IBlindOrderService blindOrderService;

    @ApiOperation(value = "订单分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:order:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindOrderPageVO>> list(@Validated BlindOrderPageParam param) {
        Page<BlindOrder> page = blindOrderService.lambdaQuery()
                .eq(param.getCityId() != null, BlindOrder::getCityId, param.getCityId())
                .eq(param.getReleId() != null, BlindOrder::getReleId, param.getReleId())
                .eq(param.getRecId() != null, BlindOrder::getRecId, param.getRecId())
                .eq(param.getUserId() != null, BlindOrder::getUserId, param.getUserId())
                .eq(param.getBusId() != null, BlindOrder::getBusId, param.getBusId())
                .eq(param.getCommId() != null, BlindOrder::getCommId, param.getCommId())
                .eq(param.getPayTime() != null, BlindOrder::getPayTime, param.getPayTime())
                .eq(param.getStatus() != null, BlindOrder::getStatus, param.getStatus())
                .eq(param.getRefundTime() != null, BlindOrder::getRefundTime, param.getRefundTime())
                .orderByDesc(BlindOrder::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindOrderPageVO.class);
    }

    @ApiOperation(value = "订单新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:order:add')")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindOrderVO vo) {
        BlindOrder blindOrder = BeanUtils.copy(vo, BlindOrder.class);
        return blindOrderService.save(blindOrder) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "订单修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindOrderVO vo) {
        BlindOrder blindOrder = BeanUtils.copy(vo, BlindOrder.class);
        return blindOrderService.updateById(blindOrder) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "订单详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:order:query')")
    @GetMapping(value = "/{id}")
    public R<BlindOrderVO> getInfo(@PathVariable("id") Long id) {
        BlindOrder blindOrder = blindOrderService.getById(id);
        return R.ok(BeanUtils.copy(blindOrder, BlindOrderVO.class));
    }

    @ApiOperation(value = "订单删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:order:remove')")
    @Log(title = "订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindOrderService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }
}
