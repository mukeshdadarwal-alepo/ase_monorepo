package com.alepo.se.crm.subscriber.aspect;

import org.aspectj.lang.JoinPoint;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author hussain.rana
 * 
 *         All the lucene indexing related operations on subscriber is being invoked here
 */
public class SubscriberIndexerAdvice
{

    /** The Constant LOGGER. */
    private static final Log logger = LogFactoryUtil.getLog(SubscriberIndexerAdvice.class.getName());


    /**
     * @param jp
     * @throws SystemException
     */
    public void reIndexSubscriberDetail(JoinPoint jp) throws SystemException
    {
        SubscriberDetail subDetail = (SubscriberDetail) jp.getArgs()[0];
        logger.debug("reIndexSubscriberDetail invoked");
        try
        {
            SubscriberDetailLocalServiceUtil.reIndex(subDetail);
        }
        catch (Exception e)
        {
            logger.debug("Indexing failure for Subscriber detail Index = " + subDetail.getUserIndex());
            logger.error(e);
            logger.debug(e.getCause());
        }
    }


    /**
     * @param jp
     * @throws SystemException
     */
    public void reIndexSubscriber(JoinPoint jp) throws SystemException
    {
        Subscriber sub = (Subscriber) jp.getArgs()[0];
        logger.debug("reIndexSubscriber invoked");
        try
        {
            SubscriberLocalServiceUtil.reIndex(sub);
        }
        catch (Exception e)
        {
            logger.trace("Indexing failure for Subscriber = " + sub.getSubscriberId());
            logger.error(e);
            logger.debug(e.getCause());
        }
    }
}