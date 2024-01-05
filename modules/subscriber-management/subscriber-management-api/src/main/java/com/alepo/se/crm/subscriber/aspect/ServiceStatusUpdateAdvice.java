package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServiceStatusHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;

import org.aspectj.lang.JoinPoint;


/**
 * 
 * The class ServiceStatusUpdateAdvice inserts an status change entry in
 * ServiceStatusHistory when status of any service gets changed as well as delete the
 * entries when subscriber gets deleted.
 *
 */
public class ServiceStatusUpdateAdvice
{

    private static Log logger = LogFactoryUtil.getLog(ServiceStatusUpdateAdvice.class);


    /**
     * @method serviceStatusAdvice This method inserts an status change entry in
     *         ServiceStatusHistory when status of any service gets changed
     * @param jp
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
     * @method deleteServiceStatus This method will delete all the entries corresponding
     *         to the subscriber getting deleted
     * @param jp
     */
    public void deleteServiceStatus(JoinPoint jp)
    {
        Long subscriberIndex = (Long) jp.getArgs()[0];
        logger.info("deleting entries of ServiceStatusHistory with subscriberIndex:" + subscriberIndex);
        try
        {
            int count = CustomQueryLocalServiceUtil.queryExecute("delete from ServiceStatusHistory where SUBSCRIBERINDEX =" + subscriberIndex, null);
            logger.info("Total no of entries deleted :" + count);
        }
        catch (SystemException e)
        {
            logger.debug(e.getMessage());
        }
    }
}