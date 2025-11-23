package com.qianchao.framework.web.exception;

import com.qianchao.common.constant.HttpStatus;
import com.qianchao.common.core.domain.AjaxResult;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.exception.DemoModeException;
import com.qianchao.common.exception.ServiceException;
import com.qianchao.framework.web.vo.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 全局异常处理器
 *
 * @author jyc
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 权限校验异常
     */
    @ExceptionHandler(AccessDeniedException.class)
    public AjaxResult handleAccessDeniedException(AccessDeniedException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}',权限校验失败'{}'", requestURI, e.getMessage());
        return AjaxResult.error(HttpStatus.FORBIDDEN, "没有权限，请联系管理员授权");
    }

    @ExceptionHandler({BindException.class, MethodArgumentNotValidException.class})
    public R handleBindException(BindException e, HttpServletRequest request) {
        List<String> failMessage = e.getBindingResult().getFieldErrors().stream().map(item -> item.getField() + item.getDefaultMessage()).collect(Collectors.toList());
        log.error("请求地址'{}'，参数校验失败:{}", request.getRequestURI(), failMessage, e);
        return R.fail("数据校验失败，请输入合法值：" + failMessage.get(0)).data(failMessage);
    }

    /**
     * 校验异常[Body为null]
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public R handleConstraintViolationException(ConstraintViolationException e) {
        log.error("参数校验失败[]", e.getMessage());
        return R.fail(HttpStatus.BAD_REQUEST, String.format("[%s]", e.getMessage()));
    }

    /**
     * MVC反序列化异常
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R handleHttpMessageNotReadableException(HttpMessageNotReadableException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}',反序列化失败'{}'", requestURI, e.getMessage());
        return R.fail(HttpStatus.BAD_REQUEST, "请检查参数名称和请求方式");
    }

    /**
     * 请求方式不支持
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public R handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}',不支持'{}'请求", requestURI, e.getMethod());
        return R.fail(e.getMessage());
    }

    /**
     * 业务异常
     */
    @ExceptionHandler(ServiceException.class)
    public R handleServiceException(ServiceException e, HttpServletRequest request) {
        log.error("请求地址'{}',发生业务异常.", request.getRequestURI(), e);
        String message = org.apache.commons.lang3.StringUtils.isNotBlank(e.getMessage()) ? e.getMessage() : "系统异常，请联系管理员！";
        return e.getCode() == null ? R.fail(message) : R.fail(e.getCode(), message);
    }

    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public R handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        log.error("请求地址'{}',发生未知异常.", request.getRequestURI(), e);
        return R.fail("系统异常，请联系管理员！");
    }

    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public R handleException(Exception e, HttpServletRequest request) {
        log.error("请求地址'{}',发生系统异常.", request.getRequestURI(), e);
        return R.fail("系统异常，请联系管理员！");
    }

    /**
     * 自定义异常返回
     */
    @ExceptionHandler(CustomException.class)
    public R handleCustomException(CustomException e, HttpServletRequest request) {
        log.error("请求地址'{}',发生系统异常.", request.getRequestURI(), e);
        return R.fail(e.getCode(), e.getMessage());
    }

    /**
     * 演示模式异常
     */
    @ExceptionHandler(DemoModeException.class)
    public AjaxResult handleDemoModeException(DemoModeException e) {
        return AjaxResult.error("演示模式，不允许操作");
    }
}
