package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.qianchao.blindbox.mapper.BlindSettingMapper;
import com.qianchao.blindbox.domain.BlindSetting;
import com.qianchao.blindbox.service.IBlindSettingService;

/**
 * 公共设置Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-23
 */
@Service
public class BlindSettingServiceImpl extends ServiceImpl<BlindSettingMapper, BlindSetting> implements IBlindSettingService  {

}