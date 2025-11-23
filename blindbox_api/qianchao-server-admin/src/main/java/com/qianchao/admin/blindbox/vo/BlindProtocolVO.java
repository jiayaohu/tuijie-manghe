package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("协议VO")
public class BlindProtocolVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("标题")
    @Length(max = 50, message = "标题长度不能超过50")
    private String title;

    @ApiModelProperty("内容")
    private String content;

    @ApiModelProperty("封面")
    @Length(max = 500, message = "封面长度不能超过500")
    private String image;

    @ApiModelProperty("状态 0-启用 1-禁用")
    private Long status;
}