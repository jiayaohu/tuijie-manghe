package com.qianchao.admin.blindbox.controller;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.qianchao.admin.blindbox.param.BlindCommodityPageParam;
import com.qianchao.admin.blindbox.vo.BlindCommodityPageVO;
import com.qianchao.admin.blindbox.vo.BlindCommodityVO;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.BlindCommodityMapper;
import com.qianchao.blindbox.service.*;
import com.qianchao.blindbox.service.impl.BlindCommodityServiceImpl;
import com.qianchao.common.annotation.Anonymous;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.core.redis.RedisCache;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.exception.job.TaskException;
import com.qianchao.common.utils.*;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.common.utils.pay.WxPayUtils;
import com.qianchao.common.utils.result.code.BlindBusinessCode;
import com.qianchao.common.utils.result.code.BlindCommodityCode;
import com.qianchao.common.utils.spring.SpringUtils;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import com.qianchao.quartz.domain.SysJob;
import com.qianchao.quartz.service.ISysJobService;
import com.qianchao.quartz.util.CronUtils;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayWithRequestPaymentResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Slf4j
@Api(tags = "盲盒/卡券管理")
@RestController
@RequestMapping("/api/commodity")
public class BlindCommodityController {

    @Autowired
    private IBlindCommodityService blindCommodityService;
    @Autowired
    private IBlindCommUsersService commUsersService;
    @Autowired
    private IBlindOrderService orderService;
    @Autowired
    private IBlindBusinessService businessService;
    @Autowired
    private IBlindUserService userService;
    @Autowired
    private RedisCache redisCache;

    @Autowired
    private IBlindUserPurseService userPurseService;

    @Autowired
    private IBlindCommissionService commissionService;

    @Autowired
    private BlindCommodityMapper commodityMapper;

    @Autowired
    private IBlindSettingService settingService;

    @Autowired
    private ISysJobService jobService;

    @ApiOperation(value = "盲盒/卡券分页")
    @GetMapping("/list")
    public R<ApiPage<BlindCommodityPageVO>> list(@Validated BlindCommodityPageParam param) {
        BlindUser byId = userService.getById(SecurityUtils.getUserId());
//        if (com.qianchao.common.utils.StringUtils.isNotNull(byId.getBrokerReleId()) || com.qianchao.common.utils.StringUtils.isNotNull(byId.getBusReleId())) {
//            throw new CustomException(BlindUserCode.NO_INQUIRE_ACCOUNT_PERMISSION);
//        }
        Page<BlindCommodity> page = blindCommodityService.lambdaQuery()
                .eq(BlindCommodity::getBusId,byId.getReleId())
                .eq(param.getType() != null, BlindCommodity::getType, param.getType())
                .eq(BlindCommodity::getDelFlag,0)
                .orderByDesc(BlindCommodity::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        page.getRecords().forEach(item ->{
            item.setCoverImg(Arrays.asList(item.getCoverImg().split(",")).get(0));
        });
        return R.page(page, BlindCommodityPageVO.class);
    }

    @ApiOperation(value = "盲盒/卡券新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:commodity:add')")
    @Log(title = "盲盒/卡券", businessType = BusinessType.INSERT)
    @PostMapping
    @Transactional(rollbackFor = CustomException.class)
    public R add(@Validated @RequestBody BlindCommodityVO vo) throws SchedulerException, TaskException {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        Long userId = loginUser.getUserId();
        // 获取商家信息
        Long releId = userService.getById(userId).getReleId();
        BlindBusiness byId = businessService.getById(releId);
        if (com.qianchao.common.utils.StringUtils.isNull(byId)) {
            throw new CustomException(BlindBusinessCode.NO_BUSINESS_INFO);
        }
        if (byId.getAuthStatus().equals(1L)) {
            throw new CustomException(BlindBusinessCode.BUSINESS_STATUS_CHECKING);
        }
        vo.setCityId(byId.getCityId());
        vo.setProvinceId(byId.getProvinceId());
        vo.setAreaId(byId.getAreaId());
        vo.setBusId(byId.getId());
        vo.setReleId(byId.getReleId());
        if(StringUtils.isNotNull(vo.getSex())){
            vo.setSex(vo.getSex().equals(0L) ? 1L : 2L);
        }
        BlindCommodity blindCommodity = BeanUtils.copy(vo, BlindCommodity.class);

        if (vo.getType() == 0) {

            // 创建盲盒订单
            //预支付金额
            BigDecimal prepayPrice = blindCommodity.getPrepayPrice();
            BlindSetting setting = settingService.getById(12);

            if((blindCommodity.getHairNum() * Integer.parseInt(setting.getValue())) != Integer.valueOf(String.valueOf(prepayPrice)) ){
                throw new CustomException(BlindCommodityCode.MH_PRICE_ERROR);
            }

            BlindOrder order = new BlindOrder();
            String orderNum = OrderNoUtils.getOrderNum("SX");
            order.setOrderNo(orderNum);
            order.setCityId(byId.getCityId());
            order.setReleId(byId.getReleId());
            order.setRecId(Long.valueOf(byId.getRecId()));
            order.setUserId(userId);
            order.setBusId(releId);

            order.setPrice(prepayPrice);
            order.setPayType(vo.getPayType());
            order.setUserType(loginUser.getLoginType().longValue());
            order.setType(vo.getType());
            PrepayWithRequestPaymentResponse extension = null;
            if (vo.getPayType().equals(0L)){
                //查询余额
                BlindUserPurse userPurse = userPurseService.getOne(new LambdaQueryWrapper<BlindUserPurse>().eq(BlindUserPurse::getUserId, userId).eq(BlindUserPurse::getType, 1));
                if(StringUtils.isNull(userPurse)){
                    throw new CustomException(BlindCommodityCode.USER_PURSE_BALANCE_ERROR);
                }
                BlindCommission commission = commissionService.getOne(new LambdaQueryWrapper<BlindCommission>()
                        .eq(BlindCommission::getUserId, userId)
                        .eq(BlindCommission::getUserType, loginUser.getLoginType())
                        .eq(BlindCommission::getType, 3)
                        .eq(BlindCommission::getStatus, 0));

                if(userPurse.getBalance().compareTo(prepayPrice) < 0){
                    throw new CustomException(BlindCommodityCode.USER_PURSE_BALANCE_ERROR);
                }
                if(StringUtils.isNotNull(commission)){
                    if(userPurse.getBalance().subtract(commission.getPrice()).compareTo(prepayPrice) < 0){
                        throw new CustomException(BlindCommodityCode.USER_PURSE_BALANCE_ERROR);
                    }
                }
                //修改
                userPurse.setBalance(userPurse.getBalance().subtract(prepayPrice));
                userPurseService.updateById(userPurse);

                BlindCommission blindCommission = new BlindCommission(userId,0L,prepayPrice,loginUser.getLoginType().longValue(),userId,DateUtils.getNowDate());
                commissionService.save(blindCommission);

                order.setPayTime(new Date());
                order.setStatus(1L);
                blindCommodity.setPrice(new BigDecimal("1"));
                blindCommodity.setCreatedAt(DateUtils.getNowDate());
                blindCommodity.setCreateUserId(userId);
                blindCommodityService.save(blindCommodity);
                Long id = blindCommodity.getId();  // 盲盒/卡券 id
                order.setCommId(id);
            }else {
                order.setStatus(0L);
//                prepayPrice = new BigDecimal("0.01");
                extension = WxPayUtils.payOrder(prepayPrice, orderNum, "上新盲盒",SecurityUtils.getLoginUser().getOpenId(), "2");
                redisCache.setCacheObject(orderNum,blindCommodity,5, TimeUnit.MINUTES);
            }
            orderService.save(order);
            return StringUtils.isNull(extension) ? R.ok() : R.ok(extension);
        }else{
            blindCommodity.setCreatedAt(DateUtils.getNowDate());
            blindCommodity.setCreateUserId(userId);
            blindCommodityService.save(blindCommodity);
            SysJob sysJob = new SysJob("上新"+ (vo.getType().equals(0L) ? "盲盒": "卡券"), "DEFAULT", "ryTask.mhCreate('" + blindCommodity.getId() + "')", CronUtils.getCron(blindCommodity.getExpiredTime()), "1", "0", "0");
            jobService.insertJob(sysJob);
        }
        return R.ok();
    }

    @ApiOperation(value = "盲盒/卡券修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:commodity:edit')")
    @Log(title = "盲盒/卡券", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindCommodityVO vo) {
        BlindCommodity blindCommodity = BeanUtils.copy(vo, BlindCommodity.class);
        return blindCommodityService.updateById(blindCommodity) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "盲盒/卡券详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    @GetMapping(value = "/{id}")
    public R<BlindCommodityVO> getInfo(@PathVariable("id") Long id) {
        MPJLambdaWrapper<BlindCommodity> wrapper = JoinWrappers.lambda(BlindCommodity.class)
                .selectAll(BlindCommodity.class)
                .select("t1.name as businessName")
                .select("t1.address as businessAddress")
                .leftJoin(BlindBusiness.class,BlindBusiness::getId,BlindCommodity::getBusId)
                .eq(BlindCommodity::getId,id);
        BlindCommodity blindCommodity = blindCommodityService.getOne(wrapper);
        BlindCommodityVO copy = BeanUtils.copy(blindCommodity, BlindCommodityVO.class);
        copy.setKqNumber((int) blindCommodityService.count(new LambdaQueryWrapper<BlindCommodity>().eq(BlindCommodity::getBusId,blindCommodity.getBusId()).eq(BlindCommodity::getType,1).eq(BlindCommodity::getStatus,0)));
        copy.setCoverImgList(Arrays.asList(copy.getCoverImg().split(",")));
        copy.setDetailImgList(Arrays.asList(copy.getDetailImg().split(",")));
        return R.ok(copy);
    }

    @ApiOperation(value = "盲盒/卡券删除")
    @ApiImplicitParam(name = "id", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @Log(title = "盲盒/卡券", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public R remove(@PathVariable Long id) {
        BlindCommodity blindCommodity = new BlindCommodity();
        blindCommodity.setDelFlag(1L);
        blindCommodity.setId(id);
        return blindCommodityService.updateById(blindCommodity) ? R.ok().msg("删除成功") : R.fail().msg("删除失败");
    }


    @ApiOperation(value = "获取 盲盒/卡券 二维码")
    @GetMapping(value = "/getCode/{id}")
    public void getCode(@PathVariable("id") Long id, HttpServletResponse response) {
        BlindCommUsers byId = commUsersService.getById(id);
        BlindCommodity blindCommodity = blindCommodityService.getById(byId.getReleId());
        // 生成 盲盒/卡券 加密密码
        Long id1 = blindCommodity.getId();
        Long updateUserId = blindCommodity.getUpdateUserId();
        Date createTime = blindCommodity.getCreatedAt();
        String sign = UUID.randomUUID().toString();

        blindCommodity.setUserId(SecurityUtils.getUserId());
        blindCommodity.setUserKqId(byId.getId());
        String pwd = id1.toString() + createTime.getTime() + updateUserId;
        // 对 盲盒/卡券 信息进行加密处理
        String encrypt = AesUtils.encrypt(JSONObject.toJSONString(blindCommodity), pwd);
        //  将加密内容转成 base64
        String string = Base64.getEncoder().encodeToString(encrypt.getBytes(StandardCharsets.UTF_8));
        //  对 base64 输出成 图片
        BufferedImage image;
        // 禁止图像缓存
        response.setHeader("Pragma", "No-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);
        response.setContentType("image/jpeg");
        JSONObject json = new JSONObject();
        json.put("params",string);
        json.put("state",pwd);
        redisCache.setCacheObject(sign,json.toString(),5, TimeUnit.MINUTES);
        String res = Base64.getEncoder().encodeToString(sign.getBytes(StandardCharsets.UTF_8));
        image = QRCodeUtil.createImage(res);
        // 创建二进制的输出流
        try (ServletOutputStream sos = response.getOutputStream()) {
            // 将图像输出到Servlet输出流中。
            ImageIO.write(image, "jpeg", sos);
        } catch (IOException e) {
            throw new CustomException(BlindCommodityCode.QR_CODE_ERROR);
        }
    }

    // verification
    @ApiOperation(value = "核销 盲盒/卡券 二维码")
    @GetMapping(value = "/verifyCode/{content}")
    @Transactional(rollbackFor = CustomException.class)
    public R verifyCode(@PathVariable String content){
        // 对加密信息的 base64 进行解析
        byte[] decode = Base64.getDecoder().decode(content.getBytes(StandardCharsets.UTF_8));
        String dateStr = new String(decode);
        String resParams = redisCache.getCacheObject(dateStr);
        if(StringUtils.isNull(resParams)){
            throw new CustomException(BlindCommodityCode.QR_CODE_EXPIRED_ERROR);
        }
        // 解析数据信息
        JSONObject json = JSONObject.parseObject(resParams);
        String detail = json.get("params").toString();
        String state = json.get("state").toString();
//        String string = json.get("sign").toString();
        // 对加密信息的 base64 进行解析
        byte[] resByte = Base64.getDecoder().decode(detail.getBytes(StandardCharsets.UTF_8));
        String res = new String(resByte);
        // 对加密信息进行解密
        String decrypt = AesUtils.decrypt(res, state);
        // 对数据格式化处理
        BlindCommodity object = JSONObject.parseObject(decrypt,BlindCommodity.class);

        // 查询  盲盒/卡券 是否已过期
        if (object.getExpiredTime().getTime() < System.currentTimeMillis()) {
            throw new CustomException(BlindCommodityCode.QR_CODE_EXPIRED_ERROR);
        }
        BlindUser byId = userService.getById(SecurityUtils.getUserId());
        if(!byId.getReleId().equals(object.getBusId())){
            throw new CustomException(BlindCommodityCode.BUS_NULL_ERROR);
        }
        // 查询 盲盒/卡券 是否已被使用
        BlindCommUsers commUsers = commUsersService.getById(object.getUserKqId());
        if (StringUtils.isNull(commUsers)) {
            throw new CustomException(BlindCommodityCode.QR_CODE_READ_ERROR);
        }
        if (commUsers.getStatus().equals(1L)) {
            throw new CustomException(BlindCommodityCode.QR_CODE_USED_ERROR);
        }
        // 查询成功，对 盲盒/卡券 进行核销
        boolean update = commUsersService.lambdaUpdate()
                .eq(BlindCommUsers::getId, commUsers.getId())
                .set(BlindCommUsers::getStatus, 1)
                .set(BlindCommUsers::getExchangeTime, DateUtils.getNowDate())
                .set(BlindCommUsers::getUpdatedAt, DateUtils.getNowDate())
                .set(BlindCommUsers::getUpdateUserId, SecurityUtils.getUserId())
                .update();

        BlindCommodity blindCommodity = commodityMapper.selectById(object.getId());
        blindCommodity.setRedeNum(blindCommodity.getRedeNum() +1);
        //已用金额 +1
        BlindSetting setting = settingService.getById(11);
        blindCommodity.setUsedPrice(blindCommodity.getUsedPrice().add(new BigDecimal(setting.getValue())));
        commodityMapper.updateById(blindCommodity);

        BlindUser user = userService.getById(commUsers.getUserId());

        SpringUtils.getBean(BlindCommodityServiceImpl.class).extracted(user.getRecId(), object,object.getType().equals(1L)? 2L : 5L);
        return update ? R.ok(commUsers.getId()) : R.fail();
    }

    @ApiOperation(value = "获取评价")
    @GetMapping(value = "/getComment")
    public R getCommentById(@Validated BlindCommodityPageParam param){
        Map<String,Object> map = new HashMap<>();
        List<BlindCommUsers> list = commUsersService.lambdaQuery().eq(BlindCommUsers::getBusId, param.getId()).isNotNull(BlindCommUsers::getFwScore).eq(BlindCommUsers::getStatus,1).list();
        Page<BlindCommUsers> page = commUsersService.lambdaQuery().eq(BlindCommUsers::getBusId, param.getId()).isNotNull(BlindCommUsers::getFwScore).eq(BlindCommUsers::getStatus,1).orderByDesc(BlindCommUsers::getCreatedAt).page(new Page<>(param.getPageNum(), param.getPageSize()));
        Map<String, Object> scoreMap = new HashMap<>();
        BigDecimal scoreSum = new BigDecimal("0");
        if(list.size()> 0){
            BigDecimal fwScore = list.stream().map(BlindCommUsers::getFwScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(list.size()), 2, BigDecimal.ROUND_HALF_UP);
            BigDecimal hjScore = list.stream().map(BlindCommUsers::getHjScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(list.size()), 2, BigDecimal.ROUND_HALF_UP);
            BigDecimal yzxScore = list.stream().map(BlindCommUsers::getYzxScore).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(list.size()), 2, BigDecimal.ROUND_HALF_UP);
            scoreMap.put("fwScore",fwScore);
            scoreMap.put("hjScore",hjScore);
            scoreMap.put("yzxScore",yzxScore);
            scoreSum = (fwScore.add(hjScore).add(yzxScore)).divide(BigDecimal.valueOf(3), 2, BigDecimal.ROUND_HALF_UP);
        }
        map.put("list",page.getRecords());
        map.put("score",scoreMap);
        map.put("scoreSum",scoreSum);
        return R.ok(map);
    }

    @ApiOperation(value = "买卡券")
    @PostMapping(value = "/payKq")
    public R payKq(@Validated @RequestBody BlindCommodityVO vo) {
        BlindCommodity blindCommodity = BeanUtils.copy(vo, BlindCommodity.class);
        return R.ok(blindCommodityService.payKq(blindCommodity));
    }

    @ApiOperation(value = "买盲盒")
    @PostMapping(value = "/payMh")
    public R payMh() {
        return R.ok(blindCommodityService.payMh());
    }


    @ApiOperation(value = "抽盲盒")
    @GetMapping(value = "/lottery")
    public R lottery(@Validated BlindCommodityVO vo) {
        return R.ok(blindCommodityService.lottery(vo.getTypeId(),vo.getReleId(),vo.getProvinceId(),vo.getCityId(),vo.getAreaId(),vo.getType()));
    }


    @ApiOperation(value = "退款")
    @PostMapping(value = "/refund")
    public R refund(@Validated @RequestBody BlindCommodityVO vo) {
        BlindCommodity blindCommodity = BeanUtils.copy(vo, BlindCommodity.class);
        return R.ok(blindCommodityService.refund(blindCommodity));
    }

    @ApiOperation(value = "盲盒退款")
    @GetMapping(value = "/mhRefund")
    public R mhRefund(@RequestParam("orderNo") String orderNo) {
        return R.ok(blindCommodityService.mhRefund(orderNo));
    }

    @GetMapping(value = "/csRefund")
    @Anonymous
    public R csRefund() {
        String[] str = {
                        "SX20231229171518609"
        };

        for(String str1 : str){
            try {
                Thread.sleep(3000);
                String res = WxPayUtils.refundOrder(str1, new BigDecimal("40"));
                System.out.println(str1);
            } catch (InterruptedException e) {
                System.out.println(e.toString());
            }
        }
        return R.ok();
    }

    @ApiOperation(value = "兑换结果")
    @GetMapping(value = "/exchange")
    public R exchange(@RequestParam(value = "id") String id) {
        BlindCommUsers byId = commUsersService.getById(id);
        BlindCommodity commodity = blindCommodityService.getById(byId.getReleId());

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("img",Arrays.asList(commodity.getCoverImg().split(",")).get(0));
        jsonObject.put("price",commodity.getPrice());
        jsonObject.put("name",commodity.getName());
        jsonObject.put("expiredTime",commodity.getExpiredTime());
        jsonObject.put("lqTime",byId.getCreatedAt());
        jsonObject.put("dhTime",byId.getExchangeTime());
        jsonObject.put("userName",userService.getById(byId.getUserId()).getUserName());
        jsonObject.put("dhUserName",userService.getById(SecurityUtils.getUserId()).getUserName());
        return R.ok(jsonObject);
    }



}
