package com.alepo.se.workflow.handler.aspect;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.SuppressAjWarnings;


@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class LoggingAspect
{

    @Before("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void beforeLogAspect(JoinPoint joinPoint)
    {
        if (joinPoint.getArgs().length > 0 && joinPoint.getArgs()[0] instanceof DelegateContext)
        {
            DelegateContext context = (DelegateContext) joinPoint.getArgs()[0];
            MDCHelper.putMDCValuesInContext(context.getKeyparamMap());
        }
    }


    @Around("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public Object aroundLogAspect(ProceedingJoinPoint pJoinPoint) throws Throwable
    {
        Object returnValue = null;
        _logger.info("Before Proceeding");
        returnValue = pJoinPoint.proceed();
        _logger.info("After Proceeding");
        return returnValue;
    }


    @After("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void afterLogAspect(JoinPoint joinPoint)
    {
    }


    @AfterReturning("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void afterReturningLogAspect(JoinPoint joinPoint)
    {
        if (DelegateHandlerThreadLocal.getThreadObect().isInitialState())
        {
            MDCHelper.removeMDCValuesFromContext();
        }
    }


    @AfterReturning(pointcut = "execution(* com.alepo.se.workflow.handler.DelegateHandler.process(..))", returning = "responseValue")
    public void logAfterReturningWithoutAnnotation(JoinPoint joinPoint, Object responseValue) throws Throwable
    {
    }

    private static Log _logger = LogFactoryUtil.getLog(LoggingAspect.class);
}
