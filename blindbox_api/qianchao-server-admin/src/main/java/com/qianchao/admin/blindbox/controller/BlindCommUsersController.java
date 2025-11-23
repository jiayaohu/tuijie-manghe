package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindCommUsersPageParam;
import com.qianchao.admin.blindbox.vo.BlindCommUsersPageVO;
import com.qianchao.admin.blindbox.vo.BlindCommUsersVO;
import com.qianchao.admin.blindbox.vo.BlindCommodityVO;
import com.qianchao.blindbox.domain.BlindBusiness;
import com.qianchao.blindbox.domain.BlindCommUsers;
import com.qianchao.blindbox.domain.BlindCommodity;
import com.qianchao.blindbox.domain.BlindUser;
import com.qianchao.blindbox.mapper.BlindCommUsersMapper;
import com.qianchao.blindbox.service.IBlindCommUsersService;
import com.qianchao.blindbox.service.IBlindCommodityService;
import com.qianchao.blindbox.service.IBlindUserService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Api(tags = "盲盒/卡券用户关联管理")
@RestController
@RequestMapping("/api/commUsers")
public class BlindCommUsersController {

    @Autowired
    private IBlindCommUsersService blindCommUsersService;

    @Autowired
    private BlindCommUsersMapper commUsersMapper;

    @Autowired
    private IBlindUserService userService;

    @Autowired
    private IBlindCommodityService commodityService;

    @ApiOperation(value = "盲盒/卡券用户关联分页")
    @GetMapping("/list")
//    public R<ApiPage<BlindCommUsersPageVO>> list(@Validated BlindCommUsersPageParam param) {
    public R list(@Validated BlindCommUsersPageParam param) {
        MPJLambdaWrapper<BlindCommUsers> wrapper = JoinWrappers.lambda(BlindCommUsers.class)
                .selectAll(BlindCommUsers.class)
                .select("t1.name as commodityName")
                .select("t1.price as price")
                .select("t1.lineation_price as lineationPrice")
                .select("t1.explain_video as explainVideo")
                .select("t1.cover_img as coverImg")
                .select("t2.address as businessAddress")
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
                .leftJoin(BlindCommodity.class, BlindCommodity::getId, BlindCommUsers::getReleId)
                .leftJoin(BlindBusiness.class, BlindBusiness::getId, BlindCommUsers::getBusId)
                .eq(BlindCommUsers::getStatus, param.getStatus())
                .eq(BlindCommUsers::getType, param.getType())
                .eq(BlindCommUsers::getUserId, SecurityUtils.getUserId())
                .orderByDesc(BlindCommUsers::getCreatedAt);
        Page<BlindCommUsers> page = commUsersMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
       if(page.getRecords() != null){
           page.getRecords().forEach(item ->{
               if(item.getCoverImg() != null){
                   item.setCoverImgList(Arrays.asList(item.getCoverImg().split(",")));
               }

           });
       }

//        List<Long> userIds = page.getRecords().stream().map(BlindCommUsers::getUserId).collect(Collectors.toList());
//        List<BlindUser> list = userService.lambdaQuery()
//                .in(BlindUser::getId, userIds)
//                .list();
//        return R.ok(BeanUtils.copyList(list, BlindUserVO.class));
        return R.page(page, BlindCommUsersPageVO.class);
    }

    @ApiOperation(value = "盲盒/卡券用户关联新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:users:add')")
    @Log(title = "盲盒/卡券用户关联", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindCommUsersVO vo) {
        BlindCommUsers blindCommUsers = BeanUtils.copy(vo, BlindCommUsers.class);
        return blindCommUsersService.save(blindCommUsers) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "盲盒/卡券用户关联修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:users:edit')")
    @Log(title = "盲盒/卡券用户关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindCommUsersVO vo) {
        BlindCommUsers blindCommUsers = BeanUtils.copy(vo, BlindCommUsers.class);
        return blindCommUsersService.updateById(blindCommUsers) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "盲盒/卡券用户关联详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:users:query')")
    @GetMapping(value = "/{id}")
    public R<BlindCommUsersVO> getInfo(@PathVariable("id") Long id) {
        BlindCommUsers blindCommUsers = blindCommUsersService.getById(id);
        return R.ok(BeanUtils.copy(blindCommUsers, BlindCommUsersVO.class));
    }

    @ApiOperation(value = "盲盒/卡券用户关联删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:users:remove')")
    @Log(title = "盲盒/卡券用户关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindCommUsersService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "卡券转送")
    @PostMapping("/transfer")
    public R transfer(@Validated @RequestBody BlindCommUsersVO vo) {
        return blindCommUsersService.transfer(vo.getId(),vo.getUserId()) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "卡券接收")
    @PostMapping("/harvest")
    public R harvest(@Validated @RequestBody BlindCommUsersVO vo) {
        return blindCommUsersService.harvest(vo.getUserId(),vo.getReleId(),vo.getRandomStr()) ? R.ok() : R.fail();
    }

    @GetMapping(value = "/userList")
    public R userList(@Validated BlindCommUsersPageParam param) {
        MPJLambdaWrapper<BlindCommUsers> wrapper = JoinWrappers.lambda(BlindCommUsers.class)
                .select("t1.user_name as userName")
                .select("t1.avatar as userAvatar")
                .select("t1.phone as userPhone")
                .select("CASE WHEN (SELECT user_name FROM blind_user WHERE id = t.user_id AND bus_rele_id IS NULL) IS NULL THEN CONCAT('店员-', t2.user_name)\n" +
                        "ELSE CONCAT('店长-', t2.user_name) END AS busUserName")
                .leftJoin(BlindUser.class, BlindUser::getId, BlindCommUsers::getUserId)
                .leftJoin(BlindUser.class,BlindUser::getId,BlindCommUsers::getUpdateUserId)
                .eq(BlindCommUsers::getStatus, param.getStatus())
                .eq(BlindCommUsers::getType, param.getType())
//                .eq(BlindCommUsers::getUserId, SecurityUtils.getUserId())
                .eq(BlindCommUsers::getReleId,param.getReleId())
                .orderByDesc(BlindCommUsers::getCreatedAt);
        Page<BlindCommUsers> page = commUsersMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);
        return R.page(page, BlindCommUsersPageVO.class);
    }

    @GetMapping(value = "/getInfo/{id}")
    public R<BlindCommodityVO> getCommodity(@PathVariable("id") Long id) {
        BlindCommUsers blindCommUsers = blindCommUsersService.getById(id);
        MPJLambdaWrapper<BlindCommodity> wrapper = JoinWrappers.lambda(BlindCommodity.class)
                .selectAll(BlindCommodity.class)
                .select("t1.name as businessName")
                .select("t1.address as businessAddress")
                .leftJoin(BlindBusiness.class, BlindBusiness::getId, BlindCommodity::getBusId)
                .eq(BlindCommodity::getId, blindCommUsers.getReleId());
        BlindCommodity blindCommodity = commodityService.getOne(wrapper);
        BlindCommodityVO copy = BeanUtils.copy(blindCommodity, BlindCommodityVO.class);
        copy.setKqNumber((int) commodityService.count(new LambdaQueryWrapper<BlindCommodity>().eq(BlindCommodity::getBusId, blindCommodity.getBusId()).eq(BlindCommodity::getType, 1).eq(BlindCommodity::getStatus, 0)));
        copy.setCoverImgList(Arrays.asList(copy.getCoverImg().split(",")));
        copy.setDetailImgList(Arrays.asList(copy.getDetailImg().split(",")));
        copy.setDhTime(blindCommUsers.getExchangeTime());
        copy.setLqTime(blindCommUsers.getCreatedAt());
        copy.setFwScore(blindCommUsers.getFwScore());
        copy.setHjScore(blindCommUsers.getHjScore());
        copy.setYzxScore(blindCommUsers.getYzxScore());
        return R.ok(copy);
    }

    /**
     * 已验券列表
     * @return
     */
    @GetMapping("/finishList")
    public R finishList(@Validated BlindCommUsersPageParam param) {
        String searchSql = "";
        if (StringUtils.isNotEmpty(param.getDateTime())) {
            Pattern pattern = Pattern.compile("(\\d{4}-\\d{2}-\\d{2})-(\\d{4}-\\d{2}-\\d{2})");
            Matcher matcher = pattern.matcher(param.getDateTime());
            if (matcher.matches()) {
                String startDate = matcher.group(1);
                String endDate = matcher.group(2);
                searchSql = "DATE_FORMAT(t.created_at, '%Y-%m-%d') >= '" + startDate + "' AND DATE_FORMAT(t.created_at, '%Y-%m-%d') <= '" + endDate + "'";
            }
        }
        MPJLambdaWrapper<BlindCommUsers> wrapper = JoinWrappers.lambda(BlindCommUsers.class)
                .selectAll(BlindCommUsers.class)
                .select("t1.name as commodityName")
                .select("t1.price as price")
                .leftJoin(BlindCommodity.class, BlindCommodity::getId, BlindCommUsers::getReleId)
                .eq(BlindCommUsers::getStatus, 1)
                .eq(BlindCommUsers::getBusId,param.getReleId())
                .eq(BlindCommUsers::getType, param.getType())
                .apply(StringUtils.isNotEmpty(searchSql), searchSql)
                .orderByDesc(BlindCommUsers::getCreatedAt);
        Page<BlindCommUsers> page = commUsersMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);

        return R.page(page, BlindCommUsersPageVO.class);
    }
}
