package org.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.mapper.LogMapper;
import org.example.pojo.Log;
import org.example.utils.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class OperateLogAspect {

    @Autowired
    private LogMapper LogMapper;

    // 环绕通知
    @Around("@annotation(org.example.annotation.OperateLog)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 如果是日志服务的方法调用，直接执行不记录日志
        if (joinPoint.getTarget() instanceof LogMapper) {
            return joinPoint.proceed();
        }
        // 记录开始时间
        long startTime = System.currentTimeMillis();
        // 执行方法
        Object result = joinPoint.proceed();
        // 当前时间
        long endTime = System.currentTimeMillis();
        // 耗时
        long costTime = endTime - startTime;

        Log operateLog = new Log();
        operateLog.setOperateEmpId(getCurrentUserId()); // 需要实现 getCurrentUserId 方法
        System.out.println("-------------------------------------------------");
        System.out.println("当前用户ID：" + getCurrentUserId());
        operateLog.setOperateEmpName(getCurrentUserName());
        System.out.println("当前用户名称：" + getCurrentUserName());
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());
        operateLog.setMethodName(joinPoint.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
        // 修复空指针异常问题
        String returnValue = (result != null) ? result.toString() : "null";
        operateLog.setReturnValue(returnValue);
        operateLog.setCostTime(costTime);

        // 插入日志
        LogMapper.insertLog(operateLog);
        return result;
    }

    private Integer getCurrentUserId() {
        // 从SecurityContext或JWT中获取当前用户ID
        return CurrentHolder.getCurrentId();
    }

    private String getCurrentUserName() {

        return CurrentHolder.getCurrentName();
    }
}

