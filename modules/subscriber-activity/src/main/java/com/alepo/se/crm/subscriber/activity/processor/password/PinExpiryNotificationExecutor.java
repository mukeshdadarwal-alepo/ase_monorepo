package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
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
 * The PinExpiryNotificationExecutor class is responsible for sending notifications to
 * subscribers about their PIN expiry.
 *
 * This class implements the Runnable interface, allowing it to be executed by a thread.
 * It processes a list of subscribers and their PIN expiry information, sending
 * notifications based on a specified validity period.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PinExpiryNotificationExecutor implements Runnable
{

    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    /**
     * Stores the subscriber PIN expiry data. This list holds arrays of objects containing
     * subscriber details and their respective PIN expiry dates.
     *
     * @AIGeneratedComment.
     */
    private List<Object[]> subscriberPinExpiry = new ArrayList<>();
    /**
     * Formatter for parsing dates in the 'yyyy-MM-dd' pattern. This formatter is used to
     * standardize the date format across the notification system.
     *
     * @AIGeneratedComment.
     */
    private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    private long validity = 0;
    private long companyId;


    /**
     * Constructs a PinExpiryNotificationExecutor with the specified subscriber PIN expiry
     * data and validity period.
     *
     * @param subscriberPinExpiry A list of subscriber data including PIN expiry
     *            information.
     * @param validity The validity period in milliseconds within which the notifications
     *            should be sent before expiry.
     *
     * @AIGeneratedComment.
     */
    public PinExpiryNotificationExecutor(List<Object[]> subscriberPinExpiry, long validity, long companyId)
    {
        super();
        this.subscriberPinExpiry = subscriberPinExpiry;
        this.validity = validity;
        this.companyId = companyId;
    }


    /**
     * The entry point for the executor when run in a thread. This method is called when
     * the executor is executed in a thread, leading to the processing of subscribers and
     * sending of notifications.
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
     * Fetches subscribers' details and initiates the process of sending notifications.
     * This method iterates through the list of subscribers and their PIN expiry dates,
     * and triggers the notification for each subscriber accordingly.
     *
     * @AIGeneratedComment.
     */
    public void fetchSubscriberAndSendNotification()
    {
        try
        {
            for (Object[] subscriberData : subscriberPinExpiry)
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
     * Sends a notification to the user identified by userIndex about the impending
     * expiry.
     *
     * @param userIndex The index of the user to whom the notification should be sent.
     * @param expiry The date when the user's PIN will expire.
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
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("sendPinExpiryNotification");
            ctx.setValue("firstname", subscriberDetails.getFirstName());
            ctx.setValue("lastname", subscriberDetails.getLastName());
            ctx.setValue("expirydate", expiryDate);
            ctx.setValue("email", subscriberDetails.getEmail());
            ctx.setValue("mobile", subscriberDetails.getMobile());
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
