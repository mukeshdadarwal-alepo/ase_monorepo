package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * Handles the execution of sending password expiry notifications to subscribers.
 *
 * This class implements the Runnable interface, allowing instances to be executed by a
 * thread. It is responsible for managing a list of subscribers with expiring passwords
 * and sending notifications to them at a specified time before the expiry date.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PasswordExpiryNotificationExecutor implements Runnable
{

    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    /**
     * A list to hold subscriber information and their respective password expiry dates.
     *
     * Each element in the list is an Object array containing subscriber details, with one
     * of the objects representing the date on which the subscriber's password will
     * expire.
     *
     * @AIGeneratedComment.
     */
    private List<Object[]> subscriberPasswordExpiry = new ArrayList<>();
    /**
     * A formatter for formatting dates in the standard 'yyyy-MM-dd' pattern.
     *
     * This formatter is used to convert Date objects into a string representation that
     * follows the ISO 8601 format for date (year-month-day).
     *
     * @AIGeneratedComment.
     */
    private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    private long validity = 0;
    private long companyId;


    /**
     * Constructs a PasswordExpiryNotificationExecutor with the provided subscriber data
     * and validity period.
     *
     * @param subscriberPasswordExpiry A list of subscriber information along with their
     *            password expiry dates.
     * @param validity The number of days before a password is set to expire when a
     *            notification should be sent.
     *
     * @AIGeneratedComment.
     */
    public PasswordExpiryNotificationExecutor(List<Object[]> subscriberPasswordExpiry, long validity, long companyId)
    {
        super();
        this.subscriberPasswordExpiry = subscriberPasswordExpiry;
        this.validity = validity;
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when the executor is started.
     *
     * This method is called when the thread is started and it initiates the process of
     * fetching subscribers and sending notifications about password expiry.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            fetchSubscriberAndSendNotification();
        }
        finally
        {
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Fetches subscribers with expiring passwords and triggers the notification sending
     * process.
     *
     * This method iterates through the list of subscribers and their respective password
     * expiry dates, and invokes sendNotification for each subscriber to notify them about
     * their upcoming password expiry.
     *
     * @AIGeneratedComment.
     */
    public void fetchSubscriberAndSendNotification()
    {
        try
        {
            for (Object[] subscriberData : subscriberPasswordExpiry)
            {
                LOGGER.debug("User Id :" + subscriberData[0]);
                sendNotification(Long.valueOf(Integer.toString((Integer) subscriberData[0])), (Date) subscriberData[1]);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error while sending notifications");
            LOGGER.error(e);
        }
    }


    /**
     * Sends a password expiry notification to the user identified by userIndex.
     *
     * @param userIndex The index of the user to whom the notification will be sent.
     * @param expiry The date on which the user's password will expire.
     *
     * @AIGeneratedComment.
     */
    private void sendNotification(Long userIndex, Date expiry)
    {
        try
        {
            String expiryDate = LocalDate.parse(formatter.format(expiry)).plusDays(validity).toString();
            LOGGER.debug("Sending Notification for " + userIndex + " with expiry date " + expiryDate);
            SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("sendPasswordExpiryNotification");
            ctx.setValue("firstname", subscriberDetails.getFirstName());
            ctx.setValue("lastname", subscriberDetails.getLastName());
            ctx.setValue("expirydate", expiryDate);
            ctx.setValue("email", subscriberDetails.getEmail());
            ctx.setValue("mobile", subscriberDetails.getMobile());
            ctx.setValue("subscriberIndex", userIndex);
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            LOGGER.debug("Response:" + response);
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error("Error while fetching subscriber data for subscriber id:" + userIndex);
            LOGGER.error(e);
        }
    }
}
