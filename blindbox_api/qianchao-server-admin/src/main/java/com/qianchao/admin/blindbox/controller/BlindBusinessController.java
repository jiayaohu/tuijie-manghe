package com.qianchao.admin.blindbox.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindBusinessPageParam;
import com.qianchao.admin.blindbox.vo.BlindBusinessPageVO;
import com.qianchao.admin.blindbox.vo.BlindBusinessVO;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.BlindBusinessMapper;
import com.qianchao.blindbox.service.IBlindBusinessService;
import com.qianchao.blindbox.service.IBlindCollectService;
import com.qianchao.blindbox.service.IBlindCommUsersService;
import com.qianchao.blindbox.service.IBlindCommodityService;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Api(tags = "商家管理")
@RestController
@RequestMapping("/api/business")
public class BlindBusinessController {

    @Autowired
    private IBlindBusinessService blindBusinessService;
    @Autowired
    private IBlindCommodityService blindCommodityService;

    @Autowired
    private IBlindCommodityService commodityService;
    ;

    @Autowired
    private IBlindCollectService collectService;

    @Autowired
    private IBlindCommUsersService commUsersService;

    @Autowired
    private BlindBusinessMapper businessMapper;

    @ApiOperation(value = "商家分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:business:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindBusinessPageVO>> list(@Validated BlindBusinessPageParam param) {
        MPJLambdaWrapper<BlindBusiness> wrapper = JoinWrappers.lambda(BlindBusiness.class)
                .selectAll(BlindBusiness.class)
                .select("t1.name as cityName")
                .select("t2.name as areaName")
                .select("t3.name as shopName")
                .leftJoin(BlindCity.class, BlindCity::getId, BlindBusiness::getCityId)
                .leftJoin(BlindCity.class, BlindCity::getId, BlindBusiness::getAreaId)
                .leftJoin(BlindShop.class, BlindShop::getId, BlindBusiness::getReleId)
                .eq(BlindBusiness::getRecId, StringUtils.isNull(param.getRecId()) ? SecurityUtils.getUserId() : param.getRecId())
                .orderByDesc(BlindBusiness::getCreatedAt);
        Page<BlindBusiness> page = businessMapper.selectPage(new Page<>(param.getPageNum(), param.getPageSize()), wrapper);

        return R.page(page, BlindBusinessPageVO.class);
    }

    @ApiOperation(value = "商家新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:business:add')")
    @Log(title = "商家", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@Validated @RequestBody BlindBusinessVO vo) {
        BlindBusiness blindBusiness = BeanUtils.copy(vo, BlindBusiness.class);
        return blindBusinessService.add(blindBusiness) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "商家修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:business:edit')")
    @Log(title = "商家", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindBusinessVO vo) {
        BlindBusiness blindBusiness = BeanUtils.copy(vo, BlindBusiness.class);
        if(StringUtils.isNotEmpty(blindBusiness.getLicenceImg())){
            blindBusiness.setAuthStatus(0L);
        }
        return blindBusinessService.updateById(blindBusiness) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "商家详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:business:query')")
    @GetMapping(value = "/{id}")
    public R<BlindBusinessVO> getInfo(@PathVariable("id") Long id) {
        MPJLambdaWrapper<BlindBusiness> wrapper = JoinWrappers.lambda(BlindBusiness.class)
                .selectAll(BlindBusiness.class)
                .select("t1.name as cityName")
                .select("t2.name as areaName")
                .select("t3.name as shopName")
                .leftJoin(BlindCity.class, BlindCity::getId, BlindBusiness::getCityId)
                .leftJoin(BlindCity.class, BlindCity::getId, BlindBusiness::getAreaId)
                .leftJoin(BlindShop.class, BlindShop::getId, BlindBusiness::getReleId)
                .eq(BlindBusiness::getId, id)
                .orderByDesc(BlindBusiness::getCreatedAt);
        BlindBusiness blindBusiness = businessMapper.selectOne(wrapper);
        // 查询商家的盲盒/卡券 销售/兑换量
        List<BlindCommodity> list = blindCommodityService.lambdaQuery()
                .eq(BlindCommodity::getBusId, id)
                .list();
        // 区分盲盒
        List<BlindCommodity> boxs = list.stream().filter(t -> t.getType() == 0).collect(Collectors.toList());
        Long boxSentNumSum = 0L;
        Long boxReturnNumSum = 0L;
        if (boxs != null && boxs.size() > 0) {
            boxSentNumSum = boxs.stream().mapToLong(BlindCommodity::getSentNum).sum();  // 销售量
            boxReturnNumSum = boxs.stream().mapToLong(BlindCommodity::getRedeNum).sum(); // 兑换量
        }
        // 区分卡券
        List<BlindCommodity> cards = list.stream().filter(t -> t.getType() == 1).collect(Collectors.toList());
        Long cardSentNumSum = 0L;
        Long cardReturnNumSum = 0L;
        if (boxs != null && cards.size() > 0) {
            cardSentNumSum = cards.stream().mapToLong(BlindCommodity::getSentNum).sum();  // 销售量
            cardReturnNumSum =cards.stream().mapToLong(BlindCommodity::getRedeNum).sum(); // 兑换量
        }

        BlindBusinessVO copy = BeanUtils.copy(blindBusiness, BlindBusinessVO.class);
        copy.setBoxExchange(boxReturnNumSum);
        copy.setBoxSales(boxSentNumSum);
        copy.setCardExchange(cardReturnNumSum);
        copy.setCardSales(cardSentNumSum);
        Map map = extracted(id);
        copy.setFwScore(new BigDecimal(map.get("fwScore").toString()));
        copy.setHjScore(new BigDecimal(map.get("hjScore").toString()));
        copy.setYzxScore(new BigDecimal(map.get("yzxScore").toString()));
        copy.setScore(new BigDecimal(map.get("score").toString()));
        return R.ok(copy);
    }

    private Map extracted(Long id) {
        List<BlindCommUsers> commUsersList = commUsersService.lambdaQuery().eq(BlindCommUsers::getBusId, id).isNotNull(BlindCommUsers::getFwScore).eq(BlindCommUsers::getStatus,1).list();
        Map<String, Object> scoreMap = new HashMap<>();
        scoreMap.put("fwScore","0");
        scoreMap.put("hjScore","0");
        scoreMap.put("yzxScore","0");
        scoreMap.put("score","0");
        if(commUsersList.size()> 0){
            BigDecimal fwScore = commUsersList.stream().map(BlindCommUsers::getFwScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(commUsersList.size()), 2, BigDecimal.ROUND_HALF_UP);
            BigDecimal hjScore = commUsersList.stream().map(BlindCommUsers::getHjScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(commUsersList.size()), 2, BigDecimal.ROUND_HALF_UP);
            BigDecimal yzxScore = commUsersList.stream().map(BlindCommUsers::getYzxScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(commUsersList.size()), 2, BigDecimal.ROUND_HALF_UP);
            scoreMap.put("fwScore",fwScore);
            scoreMap.put("hjScore",hjScore);
            scoreMap.put("yzxScore",yzxScore);
            scoreMap.put("score",(fwScore.add(hjScore).add(yzxScore)).divide(BigDecimal.valueOf(3), 2, BigDecimal.ROUND_HALF_UP));
        }
        return scoreMap;
    }

    @ApiOperation(value = "商家删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:business:remove')")
    @Log(title = "商家", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindBusinessService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "商家详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:business:query')")
    @GetMapping(value = "/getInfo/{id}")
    public R<BlindBusinessVO> getIdInfo(@PathVariable("id") Long id) {
        BlindBusiness blindBusiness = blindBusinessService.getById(id);
        BlindBusinessVO copy = BeanUtils.copy(blindBusiness, BlindBusinessVO.class);
        BlindCollect one = collectService.getOne(new LambdaQueryWrapper<BlindCollect>().eq(BlindCollect::getReleId, copy.getId()).eq(BlindCollect::getUserId, SecurityUtils.getUserId()).eq(BlindCollect::getStatus, 0));
        if (com.qianchao.common.utils.StringUtils.isNotNull(one)) {
            copy.setIsCollect(1);
        }
        if(StringUtils.isNotEmpty(blindBusiness.getImg())){
            copy.setImgList(Arrays.asList(blindBusiness.getImg().split(",")));
        }
        if(StringUtils.isNotEmpty(blindBusiness.getLicenceImg())){
            copy.setLicenceImgList(Arrays.asList(blindBusiness.getLicenceImg().split(",")));
        }
        Map map = extracted(id);
        copy.setFwScore(new BigDecimal(map.get("fwScore").toString()));
        copy.setHjScore(new BigDecimal(map.get("hjScore").toString()));
        copy.setYzxScore(new BigDecimal(map.get("yzxScore").toString()));
        copy.setScore(new BigDecimal(map.get("score").toString()));
        copy.setKqNumber((int) commodityService.count(new LambdaQueryWrapper<BlindCommodity>().eq(BlindCommodity::getBusId, copy.getId()).eq(BlindCommodity::getType, 1).eq(BlindCommodity::getStatus, 0)));
        return R.ok(copy);
    }
}
