package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindCommodityPageParam;
import com.qianchao.admin.blindbox.vo.BlindBannerVO;
import com.qianchao.admin.blindbox.vo.BlindCommodityPageVO;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.BlindCommSendMapper;
import com.qianchao.blindbox.mapper.BlindCommodityMapper;
import com.qianchao.blindbox.service.IBlindBannerService;
import com.qianchao.blindbox.service.IBlindBusinessService;
import com.qianchao.blindbox.service.IBlindCommodityService;
import com.qianchao.blindbox.service.IBlindTypeService;
import com.qianchao.common.core.domain.model.LoginUser;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Api(tags = "轮播图管理")
@RestController
@RequestMapping("/api/home")
public class BlindHomeController {

    @Autowired
    private IBlindBannerService blindBannerService;

    @Autowired
    private IBlindBusinessService blindBusinessService;

    @Autowired
    private IBlindTypeService blindTypeService;

    @Autowired
    private BlindCommSendMapper commSendMapper;

    @Autowired
    private IBlindCommodityService commodityService;

    @Autowired
    private BlindCommodityMapper commodityMapper;

    @ApiOperation(value = "轮播图")
    @GetMapping("/bannerList")
    public R bannerList() {
        return R.ok(blindBannerService.list(new LambdaQueryWrapper<BlindBanner>().eq(BlindBanner::getStatus,0).orderByAsc(BlindBanner::getSort)));
    }
    @ApiOperation(value = "轮播图详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    @GetMapping(value = "/banner/{id}")
    public R<BlindBannerVO> getInfo(@PathVariable("id") Long id) {
        BlindBanner blindBanner = blindBannerService.getById(id);
        return R.ok(BeanUtils.copy(blindBanner, BlindBannerVO.class));
    }

    @ApiOperation(value = "转送记录")
    @GetMapping("/sendList")
    public R sendList() {
        MPJLambdaWrapper<BlindCommSend> wrapper = JoinWrappers.lambda(BlindCommSend.class)
                .selectAll(BlindCommSend.class)
                .select("t1.user_name as userName")
                .leftJoin(BlindUser.class, BlindUser::getId, BlindCommSend::getSendUserId)
                .eq(BlindCommSend::getStatus,0)
                .eq(BlindCommSend::getRecUserId, SecurityUtils.getUserId());
        return R.ok(commSendMapper.selectList(wrapper));
    }

    @ApiOperation(value = "首页入驻滚动条")
    @GetMapping("/bussList")
    public R bussList() {
        List<String> collect = blindBusinessService.list(new LambdaQueryWrapper<BlindBusiness>()
                .select(BlindBusiness::getName)
                .eq(BlindBusiness::getAuthStatus, 0)
                .eq(BlindBusiness::getStatus, 0)
                .orderByDesc(BlindBusiness::getCreatedAt)).stream().map(BlindBusiness::getName).collect(Collectors.toList());
        return R.ok(collect);
    }

    @ApiOperation(value = "分类")
    @GetMapping("/typeList")
    public R typeList() {
        List<BlindType> list = blindTypeService.lambdaQuery()
                .eq(BlindType::getStatus,0)
                .orderByAsc(BlindType::getSort).list();
        return R.ok(list);
    }

    @ApiOperation(value = "分类列表")
    @GetMapping("/type/list")
    public R<ApiPage<BlindCommodityPageVO>> getTypeId(@Validated BlindCommodityPageParam param) {
        String sex =null;
        try {
            LoginUser loginUser = SecurityUtils.getLoginUser();
            sex = loginUser.getUser().getSex();
        } catch (Exception e) {
            e.toString();
        }
        MPJLambdaWrapper<BlindCommodity> wrapper = JoinWrappers.lambda(BlindCommodity.class)
                .selectAll(BlindCommodity.class)
                .select("t1.name as businessName")
                .select("t1.address as businessAddress")
                .select("( SELECT  count(id) FROM blind_comm_users WHERE rele_id = t.id and `status` =1) AS score ")
                .select("\tROUND((\n" +
                        "\tSELECT\n" +
                        "\t\t6371 * ACOS(\n" +
                        "\t\t\tCOS(\n" +
                        "\t\t\t\tRADIANS( latitude )) * COS(\n" +
                        "\t\t\t\tRADIANS( "+ param.getLatitude() + " )) * COS(\n" +
                        "\t\t\t\tRADIANS( longitude ) - RADIANS( "+ param.getLongitude() + " )) + SIN(\n" +
                        "\t\t\t\tRADIANS( latitude )) * SIN(\n" +
                        "\t\t\tRADIANS( "+ param.getLatitude() + " ))) e FROM blind_business  \n" +
                        "\tWHERE\n" +
                        "\t\tid = t.bus_id \n" +
                        "\t),2) AS distance ")
                .leftJoin(BlindBusiness.class, BlindBusiness::getId, BlindCommodity::getBusId)
                .eq(BlindCommodity::getStatus, 0)
                .eq(BlindCommodity::getType, 1)
                .eq(BlindCommodity::getDelFlag,0)
                .eq(StringUtils.isNotEmpty(param.getCityId()), BlindCommodity::getCityId,param.getCityId())
                .eq(StringUtils.isNotEmpty(param.getProvinceId()), BlindCommodity::getProvinceId,param.getProvinceId())
                .eq(StringUtils.isNotEmpty(param.getAreaId()), BlindCommodity::getAreaId,param.getAreaId())
                .eq(param.getReleId() != null, BlindCommodity::getReleId,param.getReleId())
                .eq(param.getTypeId() != null, BlindCommodity::getTypeId,param.getTypeId())
                .eq(param.getBusId() != null, BlindCommodity::getBusId,param.getBusId());

        if(StringUtils.isNotNull(param.getIsRanking())){
            wrapper.orderByDesc("score");

        }

        if(StringUtils.isNotEmpty(param.getLatitude())){
            wrapper.orderByAsc("distance");
        }
        if(StringUtils.isNotEmpty(sex)){
            assert sex != null;
            wrapper.ne(BlindCommodity::getSex, sex.equals("0") ? "1" : "2");
        }
        Page<BlindCommodity> page = commodityMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
        page.getRecords().forEach(item ->{
            item.setUrlList(Arrays.asList(item.getCoverImg().split(",")));
        });
        return R.page(page,BlindCommodityPageVO.class);
    }
}
