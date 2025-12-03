package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServiceStatusHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;

import org.aspectj.lang.JoinPoint;


/**
 * The ServiceStatusUpdateAdvice class provides aspects that are applied to service status
 * update operations. It is designed to offer cross-cutting features like logging,
 * authorization, or monitoring around the service status update methods within the
 * application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceStatusUpdateAdvice
{

    private static Log logger = LogFactoryUtil.getLog(ServiceStatusUpdateAdvice.class);


    /**
     * Provides advice for any pointcut that matches service status operations. This
     * method can be used to implement cross-cutting concerns such as logging, security
     * checks, or transaction management.
     *
     * @param jp The join point representing the point in the program execution where the
     *            advice is applied.
     *
     * @AIGeneratedComment.
     */
    public void serviceStatusAdvice(JoinPoint jp)
    {
        logger.debug("ServiceStatusAdvice method invoked");
        ServicesTransactions newservicesTransactions = (ServicesTransactions) jp.getArgs()[0];
        int OldState = 0, newState = 0;
        try
        {
            // Map<String, BaseModalComparator.Result> servicestransactionCompareResult =
            // BaseModalComparator
            // .compareWithOriginal(NewservicesTransactions, "ServicesTransactions");
            Map<String, Result> servicestransactionCompareResult = ServicesTransactionsLocalServiceUtil.compareWithOriginal(newservicesTransactions);
            for (Entry<String, Result> entry : servicestransactionCompareResult.entrySet())
            {
                if ("SERVICESTRANSACTIONS.STATE".equals(entry.getKey()))
                {
                    OldState = (int) entry.getValue().getOriginalValue();
                    newState = (int) entry.getValue().getCurrentValue();
                    logger.debug("key:" + entry.getKey() + ",value:" + entry.getValue().toString());
                }
            }
            if (OldState != newState)
            {
                Date date = new Date();
                if (DelegateHandlerThreadLocal.getThreadObect().getContext() != null)
                {
                    date = DelegateHandlerThreadLocal.getThreadObect().getContext().getDateStamp();
                }
                ServiceStatusHistory serviceStatusHistory = ServiceStatusHistoryLocalServiceUtil
                        .createServiceStatusHistory(CounterLocalServiceUtil.increment(ServiceStatusHistory.class.getName(), 1));
                serviceStatusHistory.setServiceTransactionIndex(newservicesTransactions.getServiceTransactionIndex());
                serviceStatusHistory.setSubscriberIndex(newservicesTransactions.getUserIndex());
                serviceStatusHistory.setOldStatus(OldState);
                serviceStatusHistory.setNewStatus(newState);
                serviceStatusHistory.setEventDate(date);
                ServiceStatusHistoryLocalServiceUtil.addServiceStatusHistory(serviceStatusHistory);
            }
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        catch (Throwable e)
        {
            logger.trace(e.getMessage());
        }
    }


    /**
     * Intercepts the method execution point to perform operations before the service
     * status is deleted. The method takes a JoinPoint as an argument, which allows for
     * further introspection of the intercepted method call.
     *
     * @param jp The join point providing the context where advice is executed.
     *
     * @AIGeneratedComment.
     */
    public void deleteServiceStatus(JoinPoint jp)
    {
        Long subscriberIndex = (Long) jp.getArgs()[0];
        logger.info("deleting entries of ServiceStatusHistory with subscriberIndex:" + subscriberIndex);
        try
        {
            String deleteQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER.SERVICE_STATUS_HISTORY.DELETE_BY_SUBSCRIBER");
            deleteQuery = deleteQuery.replace("${SUBSCRIBER_INDEX}", String.valueOf(subscriberIndex));
            int count = CustomQueryLocalServiceUtil.queryExecute(deleteQuery, null);
            logger.info("Total no of entries deleted :" + count);
        }
        catch (SystemException e)
        {
            logger.debug(e.getMessage());
        }
    }
}