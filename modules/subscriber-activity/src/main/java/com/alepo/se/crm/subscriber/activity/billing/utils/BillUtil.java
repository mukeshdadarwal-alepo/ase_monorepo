/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.utils;

import com.alepo.se.crm.subscriber.activity.billing.impl.BillingCommandLineExecutorImpl;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.kernel.bean.PortalBeanLocatorUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


// TODO: Auto-generated Javadoc
/**
 * The class BillUtil executes billing command line executor impl class to handle operations related to billing. 
 */
public class BillUtil
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(BillingCommandLineExecutorImpl.class);


    
    /**
     * Refreshes the object and fetches it from database.
     *
     * @param objList the obj list
     * @param pkMethodName the pk method name
     * @return the list
     */
    // of old object and primary key method name, to fetch the primary key and primary key
    public List<Object> refreshObject(List<Object> objList, String pkMethodName)
    {
        List<Object> refressObjectList = new ArrayList<Object>();
        SessionFactory factory = (SessionFactory) PortalBeanLocatorUtil.getBeanLocator().locate("liferaySessionFactory");
        Session session = factory.openSession();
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
        finally
        {
            try
            {
                factory.closeSession(session);
            }
            catch (Exception e)
            {
                logger.error(e);
            }
        }
        return refressObjectList;
    }


    /**
     * Splits the billing status string.
     *
     * @param billingResponse the billing response
     * @return Map<String,String>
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
     * Refreshes the subscriber object.
     *
     * @param subscriberId the subscriber id
     */
    public static void refreshSubscriberObject(String subscriberId)
    {
        if (StringUtils.isEmpty(subscriberId))
        {
            return;
        }
        SessionFactory factory = (SessionFactory) PortalBeanLocatorUtil.getBeanLocator().locate("liferaySessionFactory");
        Session session = factory.openSession();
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
        finally
        {
            try
            {
                factory.closeSession(session);
            }
            catch (Exception e)
            {
            }
        }
    }
}
