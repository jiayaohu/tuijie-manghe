package com.qianchao.blindbox.mapper;

import com.qianchao.blindbox.domain.BlindCommodity;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 盲盒/卡券Mapper接口
 * 
 * @author qianchao
 * @date 2023-12-18
 */
@Mapper
public interface BlindCommodityMapper extends BaseMapper<BlindCommodity> {

    List<BlindCommodity> selectMhList(@Param("id") Long id,@Param("typeId") Long typeId,@Param("releId") Long releId,@Param("sex") String sex);
}
