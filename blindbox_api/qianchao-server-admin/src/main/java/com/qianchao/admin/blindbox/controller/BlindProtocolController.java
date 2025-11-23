package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindProtocolPageParam;
import com.qianchao.admin.blindbox.vo.BlindProtocolPageVO;
import com.qianchao.admin.blindbox.vo.BlindProtocolVO;
import com.qianchao.blindbox.domain.BlindProtocol;
import com.qianchao.blindbox.service.IBlindProtocolService;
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

@Api(tags = "协议管理")
@RestController
@RequestMapping("/api/protocol")
public class BlindProtocolController {

    @Autowired
    private IBlindProtocolService blindProtocolService;

    @ApiOperation(value = "协议分页")
    @GetMapping("/list")
    public R<ApiPage<BlindProtocolPageVO>> list(@Validated BlindProtocolPageParam param) {
        Page<BlindProtocol> page = blindProtocolService.lambdaQuery()
                .eq(BlindProtocol::getStatus, 0)
                .ne(BlindProtocol::getId,4)
                .orderByDesc(BlindProtocol::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        return R.page(page, BlindProtocolPageVO.class);
    }

    @ApiOperation(value = "协议详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    @GetMapping(value = "/{id}")
    public R<BlindProtocolVO> getInfo(@PathVariable("id") Long id) {
        BlindProtocol blindProtocol = blindProtocolService.getById(id);
        return R.ok(BeanUtils.copy(blindProtocol, BlindProtocolVO.class));
    }
}
