package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindGift;
import com.qianchao.blindbox.mapper.BlindGiftMapper;
import com.qianchao.blindbox.mapper.BlindSettingMapper;
import com.qianchao.blindbox.service.IBlindGiftService;
import com.qianchao.common.constant.CacheConstants;
import com.qianchao.common.core.redis.RedisCache;
import com.qianchao.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 礼物Service业务层处理
 *
 * @author qianchao
 * @date 2024-03-08
 */
@Service
public class BlindGiftServiceImpl extends ServiceImpl<BlindGiftMapper, BlindGift> implements IBlindGiftService  {

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private BlindSettingMapper settingMapper;

    @Override
    public Object lotteryGift() {
        Object object = redisCache.getCacheObject(CacheConstants.GIFT_NUMBER);
        int num =1;
        if(StringUtils.isNotNull(object)){
            num =Integer.parseInt(object.toString()) + 1;
        }
        else{
            redisCache.setCacheObject(CacheConstants.GIFT_NUMBER,num);
        }
        String value = settingMapper.selectById(18).getValue();
        if(num == Integer.parseInt(value)){
            redisCache.deleteObject(CacheConstants.GIFT_NUMBER);
            return true;
        }
        if(num > Integer.parseInt(value)){
            redisCache.setCacheObject(CacheConstants.GIFT_NUMBER,num);
        }
        return false;
    }
}