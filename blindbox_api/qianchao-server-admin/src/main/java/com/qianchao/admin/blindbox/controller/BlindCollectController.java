package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindCollectPageParam;
import com.qianchao.admin.blindbox.vo.BlindCollectPageVO;
import com.qianchao.admin.blindbox.vo.BlindCollectVO;
import com.qianchao.blindbox.domain.BlindBusiness;
import com.qianchao.blindbox.domain.BlindCollect;
import com.qianchao.blindbox.domain.BlindCommUsers;
import com.qianchao.blindbox.mapper.BlindCollectMapper;
import com.qianchao.blindbox.service.IBlindCollectService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Api(tags = "收藏管理")
@RestController
@RequestMapping("/api/collect")
public class BlindCollectController {

    @Autowired
    private IBlindCollectService blindCollectService;

    @Autowired
    private BlindCollectMapper collectMapper;

    @ApiOperation(value = "收藏分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:collect:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindCollectPageVO>> list(@Validated BlindCollectPageParam param) {
        MPJLambdaWrapper<BlindCollect> wrapper = JoinWrappers.lambda(BlindCollect.class)
                .selectAll(BlindCollect.class)
                .select("t1.name as businessName")
                .select("t1.address as businessAddress")
                .select("t1.img as coverImg")
                .leftJoin(BlindBusiness.class, BlindBusiness::getId, BlindCollect::getReleId)
                .eq(BlindCollect::getStatus, 0)
                .eq(BlindCollect::getUserId, SecurityUtils.getUserId())
                .orderByDesc(BlindCommUsers::getCreatedAt);
        Page<BlindCollect> page = collectMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
        page.getRecords().forEach(item ->{
            item.setCoverImgList(Arrays.asList(item.getCoverImg().split(",")));
        });
        return R.page(page, BlindCollectPageVO.class);
    }

    @ApiOperation(value = "收藏新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:collect:add')")
    @Log(title = "收藏", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindCollectVO vo) {
        BlindCollect blindCollect = BeanUtils.copy(vo, BlindCollect.class);
        blindCollect.setUserId(SecurityUtils.getUserId());
        BlindCollect one = blindCollectService.getOne(new LambdaQueryWrapper<BlindCollect>().eq(BlindCollect::getUserId, SecurityUtils.getUserId()).eq(BlindCollect::getReleId, blindCollect.getReleId()));
        if(StringUtils.isNull(one)){
            return blindCollectService.save(blindCollect) ? R.ok() : R.fail();
        }else{
            one.setStatus(one.getStatus().equals(0L) ? 1L :0L);
            return blindCollectService.updateById(one) ? R.ok() : R.fail();
        }
    }

}
