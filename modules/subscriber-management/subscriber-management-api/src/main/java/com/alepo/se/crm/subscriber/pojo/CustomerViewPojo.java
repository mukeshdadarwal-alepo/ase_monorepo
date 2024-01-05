package com.alepo.se.crm.subscriber.pojo;

import java.lang.reflect.Method;
import java.util.Date;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class CustomerViewPojo
{

    private static Log log = LogFactoryUtil.getLog(CustomerViewPojo.class);


    public CustomerViewPojo(long subscriberIndex)
    {
        try
        {
            this.subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            this.subscriber.setLockout(subscriber.getLockout() && subscriber.getLockoutTime().after(new Date()));
            this.subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            
        }
        catch (Exception e)
        {
            log.error("unable to fetch Subscriber / SubscriberDetail", e);
        }
    }


    public CustomerViewPojo(String subscriberId)
    {
        try
        {
            this.subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            this.subscriber.setLockout(subscriber.getLockout() && subscriber.getLockoutTime().after(new Date()));
            this.subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        }
        catch (Exception e)
        {
            log.error("unable to fetch Subscriber / SubscriberDetail", e);
        }
    }


    public Subscriber getSubscriber()
    {
        return subscriber;
    }


    public void setSubscriber(Subscriber subscriber)
    {
        this.subscriber = subscriber;
    }


    public SubscriberDetail getSubscriberDetail()
    {
        return subscriberDetail;
    }


    public void setSubscriberDetail(SubscriberDetail subscriberDetail)
    {
        this.subscriberDetail = subscriberDetail;
    }

    private Subscriber subscriber;
    private SubscriberDetail subscriberDetail;


    public Integer getTroubleTicketCount()
    {
       /** try
        {
            Class clazz = Class.forName("com.alepo.product.ase.service.TroubleTicketsLocalServiceUtil");
            Method method = clazz.getMethod("getTroubleTicketCount", long.class, int.class);
            Object obj = method.invoke(null, getSubscriber().getSubscriberIndex(), -1);
            return 0;
        }
        catch (Exception ex)
        {
            log.error(ex);
        }**/
        return 0;
    }


    public Integer getTroubleTicketOpenCount()
    {
        /**try
        {
            Class clazz = Class.forName("com.alepo.product.ase.service.TroubleTicketsLocalServiceUtil");
            Method method = clazz.getMethod("getOpenTroubleTicketCountOfSubscriber", long.class);
            Object obj = method.invoke(null, getSubscriber().getSubscriberIndex());
            return (Integer) obj;
        }
        catch (Exception ex)
        {
            log.error(ex);
        }**/
        return 0;
    }


    public boolean getIsRewardPointPolicyDefine()
    {
        try
        {
            boolean isRewardPolicyDefine = RewardPointPoliciesLocalServiceUtil.isRewardPointPolicyDefine(getSubscriber().getProductIndex());
            return isRewardPolicyDefine;
        }
        catch (SystemException e)
        {
            log.error(e);
        }
        return false;
    }


    public boolean getIsProfilePicAvailable()
    {
        /**try
        {
            return UserDocumentsLocalServiceUtil.isPhotoPresent(subscriber.getSubscriberIndex());
        }
        catch (SystemException e)
        {
            log.error(e);
        }**/
        return true;
    }


    public UserDocuments getProfilePicDocument()
    {
        return UserDocumentsLocalServiceUtil.getSubscriberPic(subscriber.getSubscriberIndex());
    }
}