package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.*;
import com.qianchao.blindbox.mapper.*;
import com.qianchao.blindbox.service.IBlindCommodityService;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.core.redis.RedisCache;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.OrderNoUtils;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.pay.WxPayUtils;
import com.qianchao.common.utils.result.code.BlindCommodityCode;
import com.qianchao.common.utils.result.code.BlindOrderCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.IntStream;

/**
 * 盲盒/卡券Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindCommodityServiceImpl extends ServiceImpl<BlindCommodityMapper, BlindCommodity> implements IBlindCommodityService  {

    @Autowired
    private BlindCommodityMapper commodityMapper;

    @Autowired
    private BlindInviterMapper inviterMapper;

    @Autowired
    private BlindOrderMapper orderMapper;

    @Autowired
    private BlindCommSendMapper commSendMapper;

    @Autowired
    private BlindCommUsersMapper commUsersMapper;

    @Autowired
    private BlindBusinessMapper businessMapper;

    @Autowired
    private BlindUserMapper userMapper;

    @Autowired
    private BlindSettingMapper settingMapper;

    @Autowired
    private BlindUserPurseMapper userPurseMapper;

    @Autowired
    private BlindCommissionMapper commissionMapper;

    @Autowired
    private RedisCache redisCache;
    @Override
    @Transactional(rollbackFor = CustomException.class)
    public Object payKq(BlindCommodity blindCommodity) {
        BlindCommodity one = commodityMapper.selectById(blindCommodity.getId());
        if(StringUtils.isNull(one)){
            throw new CustomException(BlindCommodityCode.COMMODITY_NULL_ERROR);
        }
        if(one.getType().equals(0L)){
            throw new CustomException(BlindCommodityCode.MH_PAY_ERROR);
        }
        if(one.getStatus().equals(1L)){
            throw new CustomException(BlindCommodityCode.COMMODITY_STATUS_ERROR);
        }
        Long userId = SecurityUtils.getUserId();
        //查询用户邀请人

        BigDecimal price = one.getPrice();
        BlindInviter blindInviter = inviterMapper.selectOne(new LambdaQueryWrapper<BlindInviter>().eq(BlindInviter::getInviterUserId, userId).eq(BlindInviter::getRecType, 0));
        BlindOrder order = new BlindOrder();
        order.setCityId(one.getCityId());
        order.setReleId(one.getReleId());
        if(StringUtils.isNotNull(blindInviter)){
            order.setRecId(blindInviter.getUserId());
        }
        order.setUserId(userId);
        order.setBusId(one.getBusId());
        order.setCommId(one.getId());
        order.setPayType(1L);
        order.setPrice(price);
        order.setType(one.getType());
        String orderNum = OrderNoUtils.getOrderNum("KQ");
        order.setOrderNo(orderNum);

        orderMapper.insert(order);

//        price = new BigDecimal("0.01");

        return WxPayUtils.payOrder(price, orderNum, one.getName(),SecurityUtils.getLoginUser().getOpenId(), "1");
    }

    @Override
    public Object payMh() {
        Long userId = SecurityUtils.getUserId();
        //查询用户邀请人
        BlindInviter blindInviter = inviterMapper.selectOne(new LambdaQueryWrapper<BlindInviter>().eq(BlindInviter::getInviterUserId, userId).eq(BlindInviter::getRecType, 0));
        BlindOrder order = new BlindOrder();
        if(StringUtils.isNotNull(blindInviter)){
            order.setRecId(blindInviter.getUserId());
        }
        BlindSetting blindSetting = settingMapper.selectById(17);
        BigDecimal price = new BigDecimal(blindSetting.getValue());
        order.setUserId(userId);
        order.setPayType(1L);
        order.setPrice(price);
        order.setType(2L);
        String orderNum = OrderNoUtils.getOrderNum("MH");
        order.setOrderNo(orderNum);

        orderMapper.insert(order);
//        price = new BigDecimal("0.01");
        Map map = new HashMap<>();
        map.put("orderNo",orderNum);
        map.put("wxOrder",WxPayUtils.payOrder(price, orderNum, "抽盲盒",SecurityUtils.getLoginUser().getOpenId(), "0"));
        return map;
    }

    @Override
    public Object mhRefund(String orderNo) {
        BlindOrder blindOrder = orderMapper.selectOne(new LambdaQueryWrapper<BlindOrder>().eq(BlindOrder::getOrderNo, orderNo));
        if(StringUtils.isNull(blindOrder)){
            throw new CustomException(BlindOrderCode.ORDER_NULL_ERROR);
        }
        if(!blindOrder.getStatus().equals(1L)){
            throw new CustomException(BlindOrderCode.ORDER_STATUS_ERROR);
        }
//        blindOrder.setPrice(new BigDecimal("0.01"));
        String res = WxPayUtils.refundOrder(orderNo, blindOrder.getPrice());
        if(!res.equals("SUCCESS") && !res.equals("PROCESSING")){
            throw new CustomException(BlindOrderCode.ORDER_REFUND_ERROR);
        }
        return "退款成功";
    }

    @Override
    public void updateBalance(Long id) {
        BlindCommodity blindCommodity = commodityMapper.selectById(id);
        blindCommodity.setStatus(1L);
        //0为盲盒
        if(blindCommodity.getType().equals(0L)){
            //结余金额
            BigDecimal price = blindCommodity.getPrepayPrice().subtract(blindCommodity.getUsedPrice());
            blindCommodity.setReturnPrice(price);


            BlindBusiness blindBusiness = businessMapper.selectById(blindCommodity.getBusId());
            BlindUser blindUser = userMapper.selectOne(new LambdaQueryWrapper<BlindUser>().eq(BlindUser::getReleId, blindBusiness.getId()).eq(BlindUser::getBusReleId, 0));

            //插入结余金额
            if(price.compareTo(new BigDecimal("0")) > 0){
                BlindCommission blindCommission = new BlindCommission(blindUser.getId(),1L,price,1L,blindUser.getId(),DateUtils.getNowDate());
                commissionMapper.insert(blindCommission);
                //钱包

                BlindUserPurse userPurse = userPurseMapper.selectOne(new LambdaQueryWrapper<BlindUserPurse>().eq(BlindUserPurse::getUserId, blindUser.getId()).eq(BlindUserPurse::getType, 1L));

                if(StringUtils.isNull(userPurse)){
                    userPurse = new BlindUserPurse(price,price,blindUser.getId(), 1L, blindUser.getId(), DateUtils.getNowDate());
                    userPurseMapper.insert(userPurse);
                }else {
                    userPurse.setBalance(userPurse.getBalance().add(price));
                    userPurse.setUpdateUserId(blindUser.getId());
                    userPurse.setUpdatedAt(DateUtils.getNowDate());
                    userPurseMapper.updateById(userPurse);
                }
            }
        }
        commodityMapper.updateById(blindCommodity);

    }

    /**
     *
     * @param typeId 盲盒分类
     * @param releId 商圈id
     * @param provinceId 省
     * @param cityId 市
     * @param areaId 区
     * @param type 用来区分是否为微信付款
     * @return
     */
    @Override

    public Object lottery(Long typeId, Long releId,String provinceId, String cityId, String areaId,Long type) {
        Long userId = SecurityUtils.getUserId();

        List<BlindCommSend> blindCommSends = commSendMapper.selectList(new LambdaQueryWrapper<BlindCommSend>().eq(BlindCommSend::getRecUserId, userId).eq(BlindCommSend::getStatus, 0).orderByAsc(BlindCommSend::getCreatedAt));
        BlindUser blindUser = userMapper.selectById(userId);
        int num = blindCommSends.size();
        BlindCommodity commodity;
        //为0抽盲盒，否是赠送的盲盒
        if(num ==0){
            Integer mhNumber = blindUser.getMhNumber();
            if(mhNumber != 0){
                blindUser.setMhNumber(mhNumber -1);
                userMapper.updateById(blindUser);
            }
            //抽盲盒逻辑
            commodity = extracted(typeId,releId,provinceId,cityId,areaId);
            if(StringUtils.isNull(commodity)){
                throw new CustomException(BlindCommodityCode.MH_LOTTERY_ZERO_ERROR);
            }

            //插入盲盒用户关联表
            BlindCommUsers blindCommUsers = new BlindCommUsers(userId,commodity.getId(),commodity.getBusId(),commodity.getType(),userId,DateUtils.getNowDate());
            commUsersMapper.insert(blindCommUsers);
            commodity.setUserKqId(blindCommUsers.getId());
        }else{
            BlindCommSend commSend = blindCommSends.get(0);
            commSend.setStatus(1L);
            commSend.setUpdatedAt(DateUtils.getNowDate());
            commSend.setUpdateUserId(userId);
            commSendMapper.updateById(commSend);

            List<BlindCommUsers> blindCommUsersList = commUsersMapper.selectList(new LambdaQueryWrapper<BlindCommUsers>().eq(BlindCommUsers::getUserId, commSend.getSendUserId()).eq(BlindCommUsers::getReleId, commSend.getReleId()).eq(BlindCommUsers::getStatus, 3).eq(BlindCommUsers::getType, 0));
            BlindCommUsers blindCommUsers = blindCommUsersList.get(0);
            blindCommUsers.setUserId(userId);
            blindCommUsers.setStatus(0L);
            commUsersMapper.updateById(blindCommUsers);
            commodity = commodityMapper.selectById(commSend.getReleId());

            commodity = getRandomBlindCommodity(null, commodity,1);
            commodity.setUserKqId(blindCommUsers.getId());
        }
        if(StringUtils.isNotNull(type)){
            extracted(blindUser.getRecId(), commodity,0L);
        }
        return commodity;

    }

    /**
     * 计算提成
     * @param tjrId 推荐人id
     * @param commodity 推荐商品
     * @param logType 记录类别
     */
    public void extracted(Long tjrId, BlindCommodity commodity,Long logType) {

        String[] kmhAliasList = {"rate1","rate2","rate3"};
        String[] dmhAliasList = {"rate4","rate5","rate6"};
        String[] dkqAliasList = {"rate7","rate8","rate9"};

        String[] list={};

        BigDecimal price = commodity.getPrice();
        //为5的时候是兑换盲盒，盲盒是3块钱

        switch (logType.intValue()){
            case 5:
                BlindSetting blindSetting = settingMapper.selectById(11);
                price =new BigDecimal(blindSetting.getValue());
                list = dmhAliasList;
                break;
            case 0:
                list = kmhAliasList;
                break;
            case 2:
                list = dkqAliasList;
                break;
        }
        /*===============普通用户提成================= */
        //如果用户有推荐人
        if(StringUtils.isNotNull(tjrId)){
            //计算提成
           getBigDecimal(price, list[0], tjrId, 0,logType);
        }

        /*===============代理提成================= */
        BlindBusiness blindBusiness = businessMapper.selectById(commodity.getBusId());

        if(StringUtils.isNotNull(blindBusiness)){
            BlindUser businessRec = userMapper.selectById(blindBusiness.getRecId());
            //计算提成
            getBigDecimal(price, list[1], businessRec.getId(), 2,logType);
            //如果下级为空，说明是总代理
            if(!businessRec.getBrokerReleId().equals(0L)){
                //计算提成
                getBigDecimal(price, list[2], businessRec.getBrokerReleId(), 2,logType);
            }
        }

        //商家兑换
        if(logType.equals(2L)){
            BlindUser blindUser = userMapper.selectOne(new LambdaQueryWrapper<BlindUser>().eq(BlindUser::getReleId,blindBusiness.getId()).eq(BlindUser::getBusReleId,0));
            getBigDecimal(price, "rate10", blindUser.getId(), 1,logType);
        }

    }

    /**
     * 获取提成比例
     * @param price 商品金额
     * @param alias 提成比例
     * @param tjrId 推荐人id
     * @param userType 推荐身份0用户，1商家，2代理
     * @param logType 记录类别（0发布盲盒，1盲盒结余，2兑换卡券
     * @return
     */
    private boolean getBigDecimal(BigDecimal price,String alias,Long tjrId,Integer userType,Long logType) {
        //获取提成比例
        BlindSetting rate4 = settingMapper.selectOne(new LambdaQueryWrapper<BlindSetting>().eq(BlindSetting::getAlias, alias));
        //计算提成
        BigDecimal decimal = price.multiply(new BigDecimal(rate4.getValue())).divide(BigDecimal.valueOf(100));

        //插入钱包
        BlindUserPurse blindUserPurse = userPurseMapper.selectOne(new LambdaQueryWrapper<BlindUserPurse>().eq(BlindUserPurse::getUserId, tjrId).eq(BlindUserPurse::getType, userType));
        if(StringUtils.isNull(blindUserPurse)){
            blindUserPurse = new BlindUserPurse(decimal,decimal,tjrId, userType.longValue(), tjrId, DateUtils.getNowDate());
            userPurseMapper.insert(blindUserPurse);
        }else{
            blindUserPurse.setAmount(blindUserPurse.getAmount().add(decimal));
            blindUserPurse.setBalance(blindUserPurse.getBalance().add(decimal));
            userPurseMapper.updateById(blindUserPurse);
        }
        BlindCommission blindCommission = new BlindCommission(tjrId,logType,decimal,userType.longValue(),tjrId,DateUtils.getNowDate());
        return commissionMapper.insert(blindCommission) > 0;
    }

    @Transactional(rollbackFor = CustomException.class)
    public BlindCommodity extracted(Long typeId, Long releId,String provinceId, String cityId, String areaId) {
        String sex =null;
        Long userId = null;
        try {
            LoginUser loginUser = SecurityUtils.getLoginUser();
            sex = loginUser.getUser().getSex();
            userId = loginUser.getUserId();
        } catch (Exception e) {
            e.toString();
        }

        //查询所有商家
        List<BlindBusiness> blindBusinesses = businessMapper.selectList(new LambdaQueryWrapper<BlindBusiness>()
                .eq(BlindBusiness::getAuthStatus, 0)
                .eq(StringUtils.isNotEmpty(provinceId),BlindBusiness::getProvinceId,provinceId)
                .eq(StringUtils.isNotEmpty(cityId),BlindBusiness::getCityId,cityId)
                .eq(StringUtils.isNotEmpty(areaId),BlindBusiness::getAreaId,areaId)
                .eq(BlindBusiness::getStatus, 0));

        if(blindBusinesses.size() == 0){
            throw new CustomException(BlindCommodityCode.MH_LOTTERY_ZERO_ERROR);
        }

        //查询最后一次抽盲盒次数
        BlindCommUsers blindCommUsers = commUsersMapper.selectOne(new LambdaQueryWrapper<BlindCommUsers>()
                .eq(BlindCommUsers::getUserId, userId)
                .eq(BlindCommUsers::getType, 0)
                .orderByDesc(BlindCommUsers::getCreatedAt)
                .last("LIMIT 1"));

        BlindBusiness business = null;
        int index = -1;
        List<BlindCommodity> blindCommodities = new ArrayList<>();
        //如果之前没有抽过奖，就从0开始获取
        if (StringUtils.isNull(blindCommUsers)) {
            blindCommodities = getBlindCommodities(sex, blindBusinesses,typeId,releId);
        } else {
            index = IntStream.range(0, blindBusinesses.size())
                    .filter(i -> blindBusinesses.get(i).getId() == blindCommUsers.getBusId())
                    .findFirst()
                    .orElse(-1);

            if (index != -1) {
                index = (index + 1) % blindBusinesses.size();
                business = blindBusinesses.get(index);
                blindCommodities = getBlindCommodities(sex, business,typeId,releId);

                if (blindCommodities.isEmpty()) {
                    // 没有找到商品，继续获取下一个 business 对象，直到找到具有商品的 business 或达到特定条件
                    for (int i = (index + 1) % blindBusinesses.size(); i != index; i = (i + 1) % blindBusinesses.size()) {
                        business = blindBusinesses.get(i);
                        blindCommodities = getBlindCommodities(sex, business,typeId,releId);

                        if (!blindCommodities.isEmpty()) {
                            break;
                        }
                    }
                }
            }else{
                blindCommodities = getBlindCommodities(sex, blindBusinesses,typeId,releId);
            }
        }

        return getRandomBlindCommodity(blindCommodities,null,2);
    }

    /**
     * 获取到商家，获取商家的盲盒
     * @param sex
     * @param blindBusinesses
     * @param typeId
     * @param releId
     * @return
     */
    private List<BlindCommodity> getBlindCommodities(String sex, List<BlindBusiness> blindBusinesses,Long typeId, Long releId) {
        List<BlindCommodity> blindCommodities;
        BlindBusiness business;
        business = blindBusinesses.get(0);
        blindCommodities = getBlindCommodities(sex, business,typeId,releId);

        // 没有找到商品，继续获取下一个 business 对象，直到找到具有商品的 business 或达到特定条件

            for (int i = 0; i < blindBusinesses.size(); i++) {
                business = blindBusinesses.get(i);
                blindCommodities = getBlindCommodities(sex, business,typeId,releId);
                if (!blindCommodities.isEmpty()) {
                    break;
                }
            }
        if (blindCommodities.size() == 0) {
            throw new CustomException(BlindCommodityCode.MH_LOTTERY_ZERO_ERROR);
        }
        return blindCommodities;
    }

    /**
     * 查询商家的盲盒
     * @param sex
     * @param business
     * @param typeId
     * @param releId
     * @return
     */
    private List<BlindCommodity> getBlindCommodities(String sex, BlindBusiness business,Long typeId, Long releId) {
//        LambdaQueryWrapper<BlindCommodity> eq = new LambdaQueryWrapper<BlindCommodity>()
//                .eq(BlindCommodity::getBusId, business.getId())
//                .eq(BlindCommodity::getAuditStatus, 1)
//                .eq(BlindCommodity::getStatus, 0)
//                .eq(StringUtils.isNotNull(typeId),BlindCommodity::getTypeId, typeId)
//                .eq(StringUtils.isNotNull(releId),BlindCommodity::getReleId, releId);
//        if(StringUtils.isNotNull(sex)){
//            eq.ne(BlindCommodity::getSex, sex.equals("0") ? "2" : "1");
//        }
        if(StringUtils.isNotNull(sex)){
            sex = sex.equals("0") ? "1" : "2";
        }

        return commodityMapper.selectMhList(business.getId(),typeId,releId,sex);
    }

    /**
     * 随机获取任意一条数据
     * @param blindCommodities
     * @return
     */
    public BlindCommodity getRandomBlindCommodity(List<BlindCommodity> blindCommodities, BlindCommodity commodity,Integer type) {

        if(type == 2){
            Random random = new Random();
            int randomIndex = random.nextInt(blindCommodities.size());
            commodity = blindCommodities.get(randomIndex);
            commodity.setSentNum(commodity.getSentNum() +1);
            //已用金额 +1
            BlindSetting blindSetting = settingMapper.selectById(13);
            commodity.setUsedPrice(commodity.getUsedPrice().add(new BigDecimal(blindSetting.getValue())));
        }


        commodityMapper.updateById(commodity);
        return commodity;
    }

    @Override
    @Transactional(rollbackFor = CustomException.class)
    public boolean refund(BlindCommodity blindCommodity) {
        BlindCommUsers blindCommUsers = commUsersMapper.selectById(blindCommodity.getId());
        String orderNo = blindCommUsers.getOrderNo();
        BlindOrder blindOrder = orderMapper.selectOne(new LambdaQueryWrapper<BlindOrder>().eq(BlindOrder::getOrderNo,orderNo));
        if(StringUtils.isNull(blindOrder)){
            throw new CustomException(BlindOrderCode.ORDER_NULL_ERROR);
        }
        if(!blindOrder.getType().equals(1L)){
            throw new CustomException(BlindOrderCode.ORDER_STATUS_ERROR);
        }
        if(!blindOrder.getStatus().equals(1L)){
            throw new CustomException(BlindOrderCode.ORDER_STATUS_ERROR);
        }

        blindCommodity = commodityMapper.selectById(blindCommUsers.getReleId());

        if(DateUtils.calculationBirthday(DateUtils.dateTime(blindCommodity.getExpiredTime())) == 0){
            throw new CustomException(BlindOrderCode.ORDER_STATUS_ERROR);
        }

//        blindOrder.setPrice(new BigDecimal("0.01"));
        String res = WxPayUtils.refundOrder(orderNo, blindOrder.getPrice());
        if(res.equals("SUCCESS") || res.equals("PROCESSING")){
            blindCommUsers.setStatus(2L);
            commUsersMapper.updateById(blindCommUsers);
            blindCommodity.setReturnNum(blindCommodity.getReturnNum() + 1);
            blindCommodity.setSentNum(blindCommodity.getSentNum() - 1);
            commodityMapper.updateById(blindCommodity);
            blindOrder.setStatus(3L);
            blindOrder.setRefundTime(DateUtils.getNowDate());
            orderMapper.updateById(blindOrder);
        }else{
            return false;
        }
        return true;
    }


}