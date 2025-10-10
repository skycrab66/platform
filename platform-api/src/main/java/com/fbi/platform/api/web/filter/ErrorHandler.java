package com.fbi.platform.api.web.filter;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fbi.platform.common.enums.StatusCode;
import com.fbi.platform.common.exception.NestedRuntimeException;
import com.fbi.platform.common.response.PlatformResponse;
import com.fbi.platform.common.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindException;
import org.springframework.validation.beanvalidation.MethodValidationPostProcessor;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import javax.validation.ConstraintViolationException;
import java.util.stream.Collectors;

/**
 * Created by yihaibo on 2025/9/08.
 */
@ControllerAdvice
@ResponseBody
@Component
public class ErrorHandler {
    private final static Logger logger = LoggerFactory.getLogger(ErrorHandler.class);

    /**
     * @Valid 注解只能通过@RequestBody实现
     * @Validated 注解可实现参数直接校验，如@PathVariable
     */
    @Bean
    public MethodValidationPostProcessor methodValidationPostProcessor() {
        return new MethodValidationPostProcessor();
    }

    @ExceptionHandler(NestedRuntimeException.class)
    public PlatformResponse handlerBusinessException(NestedRuntimeException e) {
        logger.error(e.getCode(), e);
        Response resp = Response.create(e);
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(JsonMappingException.class)
    public PlatformResponse handlerException(JsonMappingException e) {
        logger.error(StatusCode.JSON_FORMAT_ERROR.getCode(), e);
        Response resp = Response.create(StatusCode.JSON_FORMAT_ERROR);
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public PlatformResponse handlerException(HttpMessageNotReadableException e) {
        logger.error(StatusCode.JSON_FORMAT_ERROR.getCode(), e);
        Response resp = Response.create(StatusCode.JSON_FORMAT_ERROR);
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(JsonParseException.class)
    public PlatformResponse handlerException(JsonParseException e) {
        logger.error(StatusCode.JSON_FORMAT_ERROR.getCode(), e);
        Response resp = Response.create(StatusCode.JSON_FORMAT_ERROR);
        return PlatformResponse.of(resp);
    }

    /**
     * @Valid 校验失败处理
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public PlatformResponse handlerException(MethodArgumentNotValidException e) {
        logger.error(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL.getCode(), e);
        String errMsg = getNotValidExceptionErrMsg(e);
        Response resp = Response.create(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL, errMsg);
        return PlatformResponse.of(resp);
    }

    private String getNotValidExceptionErrMsg(MethodArgumentNotValidException e) {
        String errMsg = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + f.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return errMsg;
    }

    /**
     * BindException 处理 (用于@ModelAttribute 或 表单数据绑定)
     */
    @ExceptionHandler(BindException.class)
    public PlatformResponse handlerException(BindException e) {
        logger.error(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL.getCode(), e);
        String errMsg = getBindExceptionErrMsg(e);
        Response resp = Response.create(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL, errMsg);
        return PlatformResponse.of(resp);
    }

    private String getBindExceptionErrMsg(BindException e) {
        String errMsg = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage() + " (实际值: " + f.getRejectedValue() + ")")
                .collect(Collectors.joining(", "));
        return errMsg;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public PlatformResponse handlerException(IllegalArgumentException e) {
        logger.error(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL.getCode(), e);
        Response resp = Response.create(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL, e.getMessage());
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public PlatformResponse handlerException(MethodArgumentTypeMismatchException e) {
        logger.error(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL.getCode(), e);
        Response resp = Response.create(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL, e.getName());
        return PlatformResponse.of(resp);
    }

    /**
     * @Validated 校验失败处理
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public PlatformResponse handle(ConstraintViolationException e) {
        logger.error(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL.getCode(), e);
        String errMsg = getConstraintViolationExceptionErrMsg(e);
        Response resp = Response.create(StatusCode.PARAMEMTER_VALIDATE_ILLEGAL, errMsg);
        return PlatformResponse.of(resp);
    }

    private String getConstraintViolationExceptionErrMsg(ConstraintViolationException e) {
        String errMsg = e.getConstraintViolations().stream()
                .map(c -> String.format("异常值(%s)%s", c.getInvalidValue(), c.getMessage()))
                .collect(Collectors.joining(", "));
        return errMsg;
    }

    /**
     * request参数缺失处理，如RequestParam注解的参数
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public PlatformResponse handle(MissingServletRequestParameterException e) {
        logger.error(StatusCode.PARAM_IS_EMPTY.getCode(), e);
        Response resp = Response.create(StatusCode.PARAM_IS_EMPTY, e.getParameterName());
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(InvalidFormatException.class)
    public PlatformResponse handlerException(InvalidFormatException e) {
        logger.error("错误", e);
        Response resp = Response.create(StatusCode.DATA_FORMAT_ERROR);
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public PlatformResponse handlerException(DataIntegrityViolationException e) {
        logger.error(StatusCode.DB_VIOLATION_ERROR.getCode(), e);
        Response resp = Response.create(StatusCode.DB_VIOLATION_ERROR);
        return PlatformResponse.of(resp);
    }

    @ExceptionHandler(Exception.class)
    public PlatformResponse handlerException(Exception e) {
        logger.error(StatusCode.SERVICE_RUN_ERROR.getCode(), e);
        Response resp = Response.create(StatusCode.SERVICE_RUN_ERROR);
        return PlatformResponse.of(resp);
    }
}

