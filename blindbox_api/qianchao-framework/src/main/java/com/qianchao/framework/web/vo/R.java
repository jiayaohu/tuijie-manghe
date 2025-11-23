package com.qianchao.framework.web.vo;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qianchao.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.collections4.CollectionUtils;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

@Data
@AllArgsConstructor
@ApiModel("全局统一响应对象")
public class R<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final int SUCCESS = 200;
    private static final String SUCCESS_MSG = "成功";

    private static final int ERROR = 500;
    private static final String ERROR_MSG = "失败";

    @ApiModelProperty(value = "响应码", example = "200")
    private int code;
    @ApiModelProperty(value = "响应消息", example = "成功")
    private String msg;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @ApiModelProperty(value = "响应数据")
    private T data;

    public static R ok() {
        return new R(SUCCESS, SUCCESS_MSG, null);
    }

    public static <T> R<T> ok(T data) {
        return new R(SUCCESS, SUCCESS_MSG, data);
    }

    public static <T> R<T> ok(T data, String msg) {
        return new R(SUCCESS, msg, data);
    }

    public static R fail() {
        return new R(ERROR, ERROR_MSG, null);
    }

    public static R fail(String msg) {
        return new R(ERROR, msg, null);
    }

    public static R fail(int code, String msg) {
        return new R(code, msg, null);
    }

    public R code(int code) {
        this.code = code;
        return this;
    }

    public R msg(String msg) {
        this.msg = msg;
        return this;
    }

    public R data(T data) {
        this.data = data;
        return this;
    }

    public static <T, S> R<ApiPage<T>> page(Page<S> page, Class<T> tClass) {
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return R.ok(new ApiPage<>(Collections.emptyList(), page.getTotal()));
        }
        List<T> records = BeanUtils.copyList(page.getRecords(), tClass);
        ApiPage<T> apiPage = new ApiPage<>(records, page.getTotal());
        return R.ok(apiPage);
    }
}
