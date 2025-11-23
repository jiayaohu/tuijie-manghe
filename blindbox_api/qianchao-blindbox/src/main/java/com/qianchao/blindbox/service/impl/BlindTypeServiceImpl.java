package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.qianchao.blindbox.mapper.BlindTypeMapper;
import com.qianchao.blindbox.domain.BlindType;
import com.qianchao.blindbox.service.IBlindTypeService;

/**
 * 分类Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindTypeServiceImpl extends ServiceImpl<BlindTypeMapper, BlindType> implements IBlindTypeService  {

}