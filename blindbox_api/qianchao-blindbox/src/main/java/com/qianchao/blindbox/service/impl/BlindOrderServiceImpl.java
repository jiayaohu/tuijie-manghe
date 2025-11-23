package com.qianchao.blindbox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.qianchao.blindbox.mapper.BlindOrderMapper;
import com.qianchao.blindbox.domain.BlindOrder;
import com.qianchao.blindbox.service.IBlindOrderService;

/**
 * 订单Service业务层处理
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Service
public class BlindOrderServiceImpl extends ServiceImpl<BlindOrderMapper, BlindOrder> implements IBlindOrderService  {

}