package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 城市对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_city")
public class BlindCity {

    /**
     * 区划代码
     */
    private String id;

    /**
     * 父级区划代码
     */
    private String pid;

    /**
     * 名称
     */
    private String name;

    /**
     * 名称拼音
     */
    private String pinyin;

    /**
     * 简称
     */
    private String sname;

    /**
     * 行政区划代码（街道无区划代码）
     */
    private String code;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 维度
     */
    private String latitude;

    /**
     * 全路径
     */
    private String longName;

    /**
     * 等级（0：国家 1：省份 2：城市 3：区县 4：乡镇街道）
     */
    private String level;


}