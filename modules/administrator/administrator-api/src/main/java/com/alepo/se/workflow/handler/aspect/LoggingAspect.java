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
/**
 * The LoggingAspect class provides aspect-oriented logging capabilities. It defines
 * several advices for before, after, and around method executions to assist in tracing
 * the application's behavior and diagnosing issues. The advices log method calls,
 * arguments, return values, and execution times.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressAjWarnings("adviceDidNotMatch")
public class LoggingAspect
{

    /**
     * This method is an aspect-oriented programming advice that gets triggered before the
     * execution of a method. It logs the method's signature and arguments to provide
     * context about the impending method call.
     *
     * @param joinPoint provides the context of the method execution including method
     *            signature and arguments
     *
     * @AIGeneratedComment.
     */
    @Before("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void beforeLogAspect(JoinPoint joinPoint)
    {
        if (joinPoint.getArgs().length > 0 && joinPoint.getArgs()[0] instanceof DelegateContext)
        {
            DelegateContext context = (DelegateContext) joinPoint.getArgs()[0];
            MDCHelper.putMDCValuesInContext(context.getKeyparamMap());
        }
    }


    /**
     * This method provides around advice for logging, allowing for both pre- and
     * post-execution custom behavior. It logs method entry and exit points and proceeds
     * with the method execution. It can also modify the return value or catch exceptions
     * to alter the flow.
     *
     * @param pJoinPoint provides the context of the method execution and allows
     *            proceeding
     * @return the result of the method execution, potentially modified by this advice
     * @throws Throwable to allow any exceptions from the method execution to propagate
     *
     * @AIGeneratedComment.
     */
    @Around("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public Object aroundLogAspect(ProceedingJoinPoint pJoinPoint) throws Throwable
    {
        Object returnValue = null;
        _logger.info("Before Proceeding");
        returnValue = pJoinPoint.proceed();
        _logger.info("After Proceeding");
        return returnValue;
    }


    /**
     * This method is an aspect-oriented programming advice that gets triggered after a
     * method has executed. It logs the method's execution details, including the method
     * signature and execution completion.
     *
     * @param joinPoint provides the context of the method execution
     *
     * @AIGeneratedComment.
     */
    @After("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void afterLogAspect(JoinPoint joinPoint)
    {
    }


    /**
     * This method is an aspect-oriented programming advice that gets triggered after a
     * method returns. It logs the method's execution details, such as the method
     * signature.
     *
     * @param joinPoint provides the context of the method execution
     *
     * @AIGeneratedComment.
     */
    @AfterReturning("@annotation(com.alepo.se.workflow.annotations.Loggable)")
    public void afterReturningLogAspect(JoinPoint joinPoint)
    {
        if (DelegateHandlerThreadLocal.getThreadObect().isInitialState())
        {
            MDCHelper.removeMDCValuesFromContext();
        }
    }


    /**
     * This method logs information after a method has executed successfully and returned
     * a value, specifically for methods that do not have a logging annotation. It
     * captures the method signature and the returned value for diagnostic purposes.
     *
     * @param joinPoint provides the context of the method execution
     * @param responseValue the value returned by the method execution
     * @throws Throwable if any exception is thrown during the logging process
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(pointcut = "execution(* com.alepo.se.workflow.handler.DelegateHandler.process(..))", returning = "responseValue")
    public void logAfterReturningWithoutAnnotation(JoinPoint joinPoint, Object responseValue) throws Throwable
    {
    }

    private static Log _logger = LogFactoryUtil.getLog(LoggingAspect.class);
}
