package com.itheima.exception;

import com.itheima.pojo.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.DuplicateFormatFlagsException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 处理重复键异常（如唯一约束违反）
    @ExceptionHandler(DuplicateKeyException.class)
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("违反唯一约束异常: {}", e.getMessage());
        String msg = e.getMessage();
        int index = msg.indexOf("Duplicate entry");
        if (index != -1) {
            // 获取错误信息
            String errorMsg = msg.substring(index);
            // 分割错误信息
            String[] arr = errorMsg.split(" ");
            if (arr.length > 2) {
                // 提供更友好的错误提示
                String field = arr[2].replace("'", "");
                if (field.contains("username")) {
                    return Result.error("用户名已存在，请更换其他用户名");
                } else if (field.contains("no")) {
                    return Result.error("编号已存在，请检查编号是否正确");
                } else if (field.contains("name")) {
                    return Result.error("名称已存在，请更换其他名称");
                } else if (field.contains("phone")) {
                    return Result.error("手机号已存在，请检查手机号是否正确");
                } else {
                    return Result.error(field + "已存在，请修改后重试");
                }
            }
        }
        return Result.error("数据已存在，请检查后重试");
    }

    // 处理路径变量缺失异常
    @ExceptionHandler(MissingPathVariableException.class)
    public Result handleMissingPathVariableException(MissingPathVariableException e) {
        log.error("路径变量缺失异常: {}", e.getMessage());
        return Result.error("请求地址不完整，请检查链接是否正确");
    }

    // 处理请求参数缺失异常
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Result handleMissingServletRequestParameterException(MissingServletRequestParameterException e) {
        log.error("请求参数缺失异常: {}", e.getMessage());
        return Result.error("缺少必要的参数: " + e.getParameterName() + "，请检查后重试");
    }

    // 处理参数类型不匹配异常
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        log.error("参数类型不匹配异常: {}", e.getMessage());
        String paramName = e.getName();
        if ("id".equals(paramName)) {
            return Result.error("ID格式不正确，请输入正确的数字ID");
        } else if ("page".equals(paramName) || "pageSize".equals(paramName)) {
            return Result.error("分页参数格式不正确，请输入正确的数字");
        } else if ("gender".equals(paramName) || "job".equals(paramName)) {
            return Result.error("选择项参数格式不正确，请重新选择");
        } else {
            return Result.error("参数 " + paramName + " 格式不正确，请检查后重试");
        }
    }

    // 处理请求体无法读取/解析异常
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.error("请求体解析异常: {}", e.getMessage());
        // 检查是否是JSON格式错误
        if (e.getMessage().contains("JSON")) {
            return Result.error("数据格式不正确，请检查输入的数据是否符合要求");
        }
        return Result.error("请求数据格式不正确，请按照正确的格式提交");
    }

    // 处理数据绑定验证异常
    @ExceptionHandler({org.springframework.validation.BindException.class, MethodArgumentNotValidException.class})
    public Result handleValidationException(Exception e) {
        log.error("数据验证异常: {}", e.getMessage());
        StringBuilder errorMsg = new StringBuilder("输入信息有误: ");

        if (e instanceof org.springframework.validation.BindException) {
            org.springframework.validation.BindException bindException = (org.springframework.validation.BindException) e;
            bindException.getBindingResult().getFieldErrors().forEach(error -> {
                String field = error.getField();
                String message = error.getDefaultMessage();
                // 提供更友好的字段名
                String friendlyFieldName = getFriendlyFieldName(field);
                errorMsg.append(friendlyFieldName).append(message).append("; ");
            });
        } else if (e instanceof MethodArgumentNotValidException) {
            MethodArgumentNotValidException validException = (MethodArgumentNotValidException) e;
            validException.getBindingResult().getFieldErrors().forEach(error -> {
                String field = error.getField();
                String message = error.getDefaultMessage();
                // 提供更友好的字段名
                String friendlyFieldName = getFriendlyFieldName(field);
                errorMsg.append(friendlyFieldName).append(message).append("; ");
            });
        }

        return Result.error(errorMsg.toString());
    }

    // 处理通用异常
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("服务器发生异常: ", e);
        // 对于生产环境，不暴露具体的异常信息给前端
        return Result.error("系统繁忙，请稍后重试");
    }

    // 将技术性字段名转换为用户友好的字段名
    private String getFriendlyFieldName(String field) {
        switch (field) {
            case "name": return "名称";
            case "username": return "用户名";
            case "password": return "密码";
            case "phone": return "手机号";
            case "idCard": return "身份证号";
            case "email": return "邮箱";
            case "age": return "年龄";
            case "gender": return "性别";
            case "job": return "职位";
            case "entryDate": return "入职日期";
            case "salary": return "薪资";
            case "deptId": return "部门";
            case "degree": return "学历";
            case "graduationDate": return "毕业时间";
            case "clazzId": return "班级";
            case "beginDate": return "开始日期";
            case "endDate": return "结束日期";
            case "masterId": return "班主任";
            case "subject": return "学科";
            case "no": return "编号";
            case "address": return "地址";
            default: return field;
        }
    }
}




