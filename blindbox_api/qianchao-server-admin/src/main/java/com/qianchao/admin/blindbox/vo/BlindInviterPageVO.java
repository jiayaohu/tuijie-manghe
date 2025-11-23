package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("用户邀请分页展示VO")
public class BlindInviterPageVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("邀请人id")
    private Long userId;

    @ApiModelProperty("被邀请人id")
    private Long inviterUserId;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    @ApiModelProperty("推荐人是否为代理(0否，1是)")
    private Long recType;

    @ApiModelProperty("用户昵称")
    private String userName;

    @ApiModelProperty("用户头像")
    private String userAvatar;
}