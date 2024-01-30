package com.alepo.se.crm.reseller.aspect;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.advice.helper.ResellerAdviceHelper;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.SuppressAjWarnings;


// TODO:CRM - Check if this advice is working for all the methods
/**
 * The class AffiliateSubscriberAdvice maintains the cross cutting concerns of affiliate
 * subscribers, manages addition, removal and update of affiliate subscribers.
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AffiliateSubscriberAdvice
{

    /**
     * Cross cutting concern to add a new subscriber affiliate.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @param affiliateSubscriber the affiliate subscriber
     * @param affiliateSubscriberDetail the affiliate subscriber detail
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Before("execution(* com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.createAffiliates(..))")
    public void addSubscriberAffiliate(JoinPoint joinPoint)
    {
        Affiliates affiliates = (Affiliates) joinPoint.getArgs()[0];
        AffiliateSubscriber affiliateSubscriber = (AffiliateSubscriber) joinPoint.getArgs()[1];
        AffiliateSubscriberDetail affiliateSubscriberDetail = (AffiliateSubscriberDetail) joinPoint.getArgs()[2];
        ResellerAdviceHelper.addSubscriberAffiliate(affiliates, affiliateSubscriber, affiliateSubscriberDetail);
    }


    /**
     * Cross cutting concern to update the affiliate subscriber.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @param affiliateSubscriber the affiliate subscriber
     * @param affiliateSubscriberDetail the affiliate subscriber detail
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Before("execution(* com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.updateAffiliates(..))")
    public void updateAffiliateSubscriber(JoinPoint joinPoint) throws AlepoRollBackException
    {
        Affiliates affiliate = (Affiliates) joinPoint.getArgs()[0];
        AffiliateSubscriber affiliateSubscriber = (AffiliateSubscriber) joinPoint.getArgs()[1];
        AffiliateSubscriberDetail affiliateSubscriberDetail = (AffiliateSubscriberDetail) joinPoint.getArgs()[2];
        ResellerAdviceHelper.updateAffiliateSubscriber(affiliate, affiliateSubscriber, affiliateSubscriberDetail);
    }


    /**
     * Cross cutting concern to delete an affiliate subscriber.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @AfterReturning(
            pointcut = "execution(* com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.deleteAffiliates(com.alepo.se.crm.reseller.model.Affiliates))",
            returning = "affiliate")
    public void deleteAffiliateSubscriber(JoinPoint jp, Affiliates affiliate) throws AlepoRollBackException
    {
        ResellerAdviceHelper.deleteAffiliateSubscriber(affiliate);
    }
}