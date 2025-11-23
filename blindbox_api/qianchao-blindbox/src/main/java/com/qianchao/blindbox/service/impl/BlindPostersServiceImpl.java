package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qianchao.blindbox.domain.BlindPosters;
import org.springframework.stereotype.Service;
import com.qianchao.blindbox.mapper.BlindPostersMapper;
import com.qianchao.blindbox.service.IBlindPostersService;

/**
 * 邀请海报Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindPostersServiceImpl extends ServiceImpl<BlindPostersMapper, BlindPosters> implements IBlindPostersService {

}