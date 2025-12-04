package com.alepo.se.crm.subscriber.activity.billing.utils;

import com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.billing.impl.BillingCommandLineExecutorImpl;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The BillUtil class provides utility methods for billing operations.
 *
 * This class includes methods for processing billing data, handling billing responses,
 * and performing other billing-related functions that are commonly required across
 * different parts of the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillUtil
{

    private static Log logger = LogFactoryUtil.getLog(BillingCommandLineExecutorImpl.class);


    /**
     * Refreshes a list of objects by invoking the primary key method specified. This
     * method is used to update a collection of objects, ensuring they have the most
     * recent data, usually by re-fetching them from the database using their primary key.
     *
     * @param objList The list of objects to be refreshed.
     * @param pkMethodName The name of the method used to retrieve the primary key of each
     *            object.
     * @return A list of refreshed objects.
     *
     * @AIGeneratedComment.
     */
    // of old object and primary key method name, to fetch the primary key and primary key
    public List<Object> refreshObject(List<Object> objList, String pkMethodName)
    {
        List<Object> refressObjectList = new ArrayList<Object>();
        Session session = TransactionHandlerLocalServiceUtil.getSession();
        try
        {
            for (Object obj : objList)
            {
                session.evict(obj);
                Method method = obj.getClass().getMethod(pkMethodName);
                Long index = (Long) (method.invoke(obj));
                refressObjectList.add(session.load(obj.getClass(), index));
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return refressObjectList;
    }


    /**
     * Splits the billing response string into a map of status codes and their
     * corresponding messages. This method is used to parse the response received from a
     * billing system and extract meaningful status information that can be used for
     * further processing.
     *
     * @param billingResponse The billing response string to be split.
     * @return A map where the keys are status codes and the values are the corresponding
     *         messages.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, String> splitBillingStatusString(String billingResponse)
    {
        Map<String, String> billingResponseMap = new HashMap<String, String>();
        String billingResponseArry[] = billingResponse.split(",");
        logger.debug("billIndex" + billingResponseArry[0]);
        String BillIndex = null, discountBankTypeIndex = null, discountBankValue = null;
        if (billingResponseArry.length > 1)
        {
            logger.debug(" :: Discount Bank" + billingResponseArry[1]);
            String discountString[] = billingResponseArry[1].split(":");
            discountBankTypeIndex = discountString[0];
            discountBankValue = discountString[1];
            billingResponseMap.put("discountBankTypeIndex", discountBankTypeIndex);
            billingResponseMap.put("discountBankValue", discountBankValue);
        }
        String billIndexArray[] = billingResponseArry[0].split(":");
        BillIndex = billIndexArray[1];
        billingResponseMap.put("BillIndex", BillIndex);
        return billingResponseMap;
    }


    /**
     * Refreshes the subscriber object in the system by the given subscriber ID. This
     * method is typically used to reload or update the subscriber's information from the
     * database to reflect any recent changes.
     *
     * @param subscriberId The unique identifier of the subscriber to be refreshed.
     *
     * @AIGeneratedComment.
     */
    public static void refreshSubscriberObject(String subscriberId)
    {
        if (StringUtils.isEmpty(subscriberId))
        {
            return;
        }
        Session session = TransactionHandlerLocalServiceUtil.getSession();
        try
        {
            Subscriber user = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (user != null)
            {
                session.evict(user);
                DelegateHandlerThreadLocal.getThreadObect().getContext().setValue(Subscriber.class.getName(),
                        SubscriberLocalServiceUtil.getSubscriber(user.getSubscriberIndex()));
                SubscriberDetail userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(user.getSubscriberIndex());
                if (userDetails != null)
                {
                    session.evict(userDetails);
                    DelegateHandlerThreadLocal.getThreadObect().getContext().setValue(SubscriberDetail.class.getName(),
                            SubscriberDetailLocalServiceUtil.getSubscriberDetail(user.getSubscriberIndex()));
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
    }
}
