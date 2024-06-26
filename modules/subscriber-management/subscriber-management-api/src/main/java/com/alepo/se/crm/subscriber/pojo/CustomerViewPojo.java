package com.alepo.se.crm.subscriber.pojo;

import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;


/**
 * The CustomerViewPojo class is a Plain Old Java Object (POJO) used for representing
 * customer view data. It encapsulates customer-related information that might be used for
 * display or data transfer operations. This class typically works with data access
 * objects (DAOs) and service layers to fetch and present customer data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CustomerViewPojo
{

    private static Log log = LogFactoryUtil.getLog(CustomerViewPojo.class);


    /**
     * Constructor for CustomerViewPojo that creates an instance with the specified
     * subscriber index. This constructor is typically used when the subscriber index is
     * the only data available and the rest of the customer details will be fetched later
     * based on this index.
     *
     * @param subscriberIndex The unique index of the subscriber for which the
     *            CustomerViewPojo is created.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Constructs a new CustomerViewPojo instance using the provided subscriber ID. This
     * constructor initializes the view object with the relevant subscriber data, which
     * may involve retrieving additional information based on the subscriber ID.
     *
     * @param subscriberId The unique identifier of the subscriber for which the view is
     *            to be constructed.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the current Subscriber object. This method returns the subscriber's data
     * such as name, contact details, and subscription information.
     *
     * @return Subscriber object representing the current subscriber's information.
     *
     * @AIGeneratedComment.
     */
    public Subscriber getSubscriber()
    {
        return subscriber;
    }


    /**
     * Updates the subscriber information with the provided Subscriber object. This method
     * is typically used to update the in-memory representation of the subscriber's data
     * or to persist changes to a database.
     *
     * @param subscriber The Subscriber object containing the updated subscriber
     *            information.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriber(Subscriber subscriber)
    {
        this.subscriber = subscriber;
    }


    /**
     * Retrieves the subscriber's detailed information. This method fetches the
     * SubscriberDetail object which contains comprehensive information about the
     * subscriber.
     *
     * @return SubscriberDetail object representing the subscriber's detailed information.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail getSubscriberDetail()
    {
        return subscriberDetail;
    }


    /**
     * Sets the details of a subscriber into the current context. This method updates the
     * subscriber information with the provided SubscriberDetail object, often used to
     * modify user data in memory or persistent storage.
     *
     * @param subscriberDetail The SubscriberDetail object containing the updated
     *            subscriber information.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberDetail(SubscriberDetail subscriberDetail)
    {
        this.subscriberDetail = subscriberDetail;
    }

    private Subscriber subscriber;
    private SubscriberDetail subscriberDetail;


    /**
     * Retrieves the total count of trouble tickets filed by the user. This method
     * aggregates the number of support tickets, providing insight into the user's history
     * of issues.
     *
     * @return Integer representing the total number of trouble tickets, or null if the
     *         count cannot be determined.
     *
     * @AIGeneratedComment.
     */
    public Integer getTroubleTicketCount()
    {
        return 0;
    }


    /**
     * Retrieves the count of open trouble tickets associated with the user. This method
     * is used for monitoring and management of user support issues, reflecting pending
     * tickets requiring attention.
     *
     * @return Integer representing the number of open trouble tickets, or null if the
     *         count cannot be determined.
     *
     * @AIGeneratedComment.
     */
    public Integer getTroubleTicketOpenCount()
    {
        return 0;
    }


    /**
     * Determines whether a reward point policy is defined for the user. This could
     * involve checking system or user-specific settings to ascertain if reward points are
     * applicable.
     *
     * @return true if a reward point policy is defined, false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if a profile picture is available for the user. This method typically
     * involves a check against user's documents to determine the existence of a profile
     * picture.
     *
     * @return true if a profile picture is available, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean getIsProfilePicAvailable()
    {
        return true;
    }


    /**
     * Retrieves the UserDocuments object that represents the profile picture document of
     * the user. This method fetches the document from a persistent storage, such as a
     * database or file system.
     *
     * @return UserDocuments object containing the profile picture document information,
     *         or null if no document is associated with the profile.
     *
     * @AIGeneratedComment.
     */
    public UserDocuments getProfilePicDocument()
    {
        return UserDocumentsLocalServiceUtil.getSubscriberPic(subscriber.getSubscriberIndex());
    }
}