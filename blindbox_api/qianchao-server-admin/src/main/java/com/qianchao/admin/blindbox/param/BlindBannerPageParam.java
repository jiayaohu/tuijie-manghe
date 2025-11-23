package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-15
 */
@Data
@ApiModel("轮播图分页查询参数")
public class BlindBannerPageParam extends PageParam {

    @ApiModelProperty("图片")
    @Length(max = 1000, message = "图片长度不能超过1000")
    private String imgUrl;

    @ApiModelProperty("标题")
    @Length(max = 255, message = "标题长度不能超过255")
    private String title;

    @ApiModelProperty("状态")
    private String status;

    @ApiModelProperty("排序")
    private Integer sort;

}
