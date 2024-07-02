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
 * Provides advice methods for cross-cutting concerns related to affiliate subscriber
 * operations. This class contains methods that are applied around key join points such as
 * adding, updating, or deleting an affiliate subscriber, to enforce additional logic like
 * authorization, logging, or transaction management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AffiliateSubscriberAdvice
{

    /**
     * Adds a new affiliate subscriber to the system. The method is designed to be invoked
     * around a pointcut for create operations, providing the opportunity for necessary
     * preprocessing or postprocessing related to the addition of a new affiliate.
     *
     * @param joinPoint The join point that encapsulates information about the advised
     *            method call.
     *
     * @AIGeneratedComment.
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
     * Updates an affiliate subscriber's information in the system. This method is called
     * around the pointcut for update operations, allowing for additional processing
     * before or after the main update logic.
     *
     * @param joinPoint The join point encapsulating the context of the call.
     * @throws AlepoRollBackException if an error occurs that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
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
     * Deletes an affiliate subscriber from the system. This method is invoked around the
     * pointcut defined for deletion operations to perform any necessary pre or post
     * processing.
     *
     * @param jp The join point providing the context where the advice is executed.
     * @param affiliate The affiliate that needs to be deleted.
     * @throws AlepoRollBackException if the deletion process encounters any rollback
     *             scenario.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut 3= "execution(* com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.deleteAffiliates(com.alepo.se.crm.reseller.model.Affiliates))",
            returning = "affiliate")
    public void deleteAffiliateSubscriber(JoinPoint jp, Affiliates affiliate) throws AlepoRollBackException
    {
        ResellerAdviceHelper.deleteAffiliateSubscriber(affiliate);
    }
}