package com.itheima.aop;

import com.itheima.mapper.OperateLogsMapper;
import com.itheima.pojo.OperateLogs;
import com.itheima.utils.CurrentHolder;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component

public class OperateLogAspect {

    private static final Logger log = LoggerFactory.getLogger(OperateLogAspect.class);
    //属性注入
    @Autowired
    private OperateLogsMapper operateLogMapper;

    /**
     * 环绕通知记录操作日志
     */
    @Around("@annotation(com.itheima.anno.Log)")
    public Object recordOperateLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Exception exception = null;

        try {
            // 执行目标方法
            result = joinPoint.proceed();
            return result;
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            // 记录操作日志
            this.saveOperateLog(joinPoint, result, System.currentTimeMillis() - startTime, exception);
        }
    }

    /**
     * 保存操作日志
     */
    private void saveOperateLog(ProceedingJoinPoint joinPoint, Object result, long costTime, Exception exception) {
        try {
            OperateLogs operateLog = new OperateLogs();

            // 操作人ID（根据实际业务获取）
            operateLog.setOperateEmpId(this.getCurrentUserId());

            // 操作时间
            operateLog.setOperateTime(LocalDateTime.now());

            // 目标类名
            operateLog.setClassName(joinPoint.getTarget().getClass().getName());

            // 方法名
            operateLog.setMethodName(joinPoint.getSignature().getName());

            // 方法参数
            operateLog.setMethodParams(this.parseMethodParams(joinPoint.getArgs()));

            // 返回值
            operateLog.setReturnValue(this.parseReturnValue(result));

            // 执行时长
            operateLog.setCostTime(costTime);

            // 保存日志
            operateLogMapper.insert(operateLog);

            log.info("保存操作日志成功: {}", operateLog);
        } catch (Exception e) {
            log.error("保存操作日志失败: ", e);
        }
    }

    /**
     * 解析方法参数
     */
    private String parseMethodParams(Object[] args) {
        if (args == null || args.length == 0) {
            return "";
        }

        try {
            StringBuilder params = new StringBuilder();
            for (Object arg : args) {
                if (arg != null) {
                    String paramStr = arg.toString();
                    // 防止参数过长超出数据库限制
                    if (paramStr.length() > 500) {
                        paramStr = paramStr.substring(0, 500) + "...";
                    }
                    params.append(paramStr).append("; ");
                }
            }
            return params.toString();
        } catch (Exception e) {
            return "参数解析失败";
        }
    }

    /**
     * 解析返回值
     */
    private String parseReturnValue(Object result) {
        if (result == null) {
            return "";
        }

        try {
            String resultStr = result.toString();
            // 防止返回值过长超出数据库限制
            if (resultStr.length() > 2000) {
                resultStr = resultStr.substring(0, 2000) + "...";
            }
            return resultStr;
        } catch (Exception e) {
            return "返回值解析失败";
        }
    }

    /**
     * 获取当前操作人ID（根据实际业务实现）
     * 这里提供几种常见的获取用户ID的方式
     */
    private Integer getCurrentUserId() {
        // 方式1：从Spring Security中获取当前用户
        /*
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof UserDetails) {
                // 根据实际UserDetails实现获取用户ID
                // return ((CustomUserDetails) authentication.getPrincipal()).getUserId();
            }
        } catch (Exception e) {
            log.warn("从Security上下文获取用户ID失败: ", e);
        }
        */

        // 方式2：从ThreadLocal中获取（如果使用了自定义的用户上下文）
        // return UserContext.getUserId();

        // 方式3：从请求头或Cookie中获取
        /*
        try {
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            if (requestAttributes != null) {
                HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
                // 从请求头获取用户ID
                String userId = request.getHeader("user-id");
                if (userId != null) {
                    return Integer.valueOf(userId);
                }
            }
        } catch (Exception e) {
            log.warn("从请求中获取用户ID失败: ", e);
        }
        */

        // 临时返回默认值，实际使用时请根据业务实现
        return CurrentHolder.getCurrentId();
    }
}

