package com.alepo.se.crm.billing.aspect;

import com.alepo.se.crm.billing.aspect.helper.AdviceHelper;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.SuppressAjWarnings;


// TODO:CRM - Check if this advice is working for all the methods
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class PostPaymentAspect
{

    @Pointcut("execution(* com.alepo.se.crm.billing.service.impl.PaymentsLocalServiceImpl.postPayment(..))")
    public void postPaymentPointCut()
    {
    }


    @Pointcut("execution(* com.alepo.se.crm.billing.service.impl.PaymentsLocalServiceImpl.agingPostPayment(..))")
    public void agingPostPaymentPointCut()
    {
    }


    @Pointcut("execution(* com.alepo.se.crm.billing.service.impl.PaymentsLocalServiceImpl.postPaymentByInvoice(..))")
    public void postPaymentByInvoicePointCut()
    {
    }


    @AfterReturning("postPaymentPointCut() || agingPostPaymentPointCut() || postPaymentByInvoicePointCut()")
    public void postPaymentAdvice(JoinPoint joinPoint) throws Throwable
    {
        AdviceHelper.postPaymentAdvice(joinPoint);
    }
}
