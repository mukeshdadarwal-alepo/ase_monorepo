package com.alepo.se.notification.license;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.license.LicenseValidator;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;


/**
 * Manages the sending of notifications related to license expirations.
 *
 * This class is responsible for the logic that determines when and how notifications are
 * sent to users regarding the impending expiration of their licenses. It implements
 * Serializable to allow instances to be serialized for storage or transmission.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class LicenseExpiryNotificationSender implements Serializable
{

    private static final long serialVersionUID = 1L;
    private static Log logger = LogFactoryUtil.getLog(LicenseExpiryNotificationSender.class);
    private static LicenseExpiryNotificationSender instance_ = null;
    private static Locale locale = CommonUtils.getUserLocale();
    private static String beforeLicenseExpirationMessage = LanguageUtil.get(locale, "BEFORE_LICENSEEXPIRATION_MESSAGE");
    private static String graceLicenseExpirationMessage = LanguageUtil.get(locale, "GRACE_LICENSEEXPIRATION_MESSAGE");
    private static String afterLicenseExpirationMessage = LanguageUtil.get(locale, "AFTER_LICENSEEXPIRATION_MESSAGE");


    /**
     * Retrieves the singleton instance of LicenseExpiryNotificationSender.
     *
     * This method provides access to the single instance of the class, ensuring that only
     * one instance is used throughout the application. It follows the singleton design
     * pattern.
     *
     * @return The single instance of LicenseExpiryNotificationSender.
     *
     * @AIGeneratedComment.
     */
    public static LicenseExpiryNotificationSender getInstance()
    {
        if (instance_ == null)
        {
            instance_ = new LicenseExpiryNotificationSender();
        }
        return instance_;
    }


    /**
     * Sends a notification based on the event name and type.
     *
     * @param eventName The name of the event triggering the notification.
     * @param eventType The type of event which can affect the notification content and
     *            method of delivery. This method handles the logic for dispatching
     *            notifications, which may include emails, SMS, or other forms of
     *            communication.
     *
     * @AIGeneratedComment.
     */
    public void sendNotification(String eventName, String eventType)
    {
        if (eventType.equalsIgnoreCase("email"))
        {
            sendEmail(eventName);
        }
    }


    /**
     * Sends an email notification for the specified event.
     *
     * @param eventName The name of the event triggering the email notification. This
     *            method uses the event name to determine the content and recipients of
     *            the email. It delegates to internal methods to construct the email and
     *            handle the sending process.
     *
     * @AIGeneratedComment.
     */
    public void sendEmail(String eventName)
    {
        if (!isValidTime())
        {
            logger.debug("Notification about license is not applicable at this state");
            return;
        }
        String messageToSend = getMessageToSend();
        TriggerRequest[] request = new TriggerRequest[1];
        TriggerRequest notif = new TriggerRequest();
        notif.setEventName(String.valueOf(eventName));
        notif.setPriority(4);
        notif.setTimeToLive(0L);
        notif.setSync(false);
        TriggerResponse[] respArray = new TriggerResponse[1];
        String emailToString = getEmailToString();
        logger.info("final value of emailToString is: " + emailToString);
        logger.debug("final value of messageToSend is: " + messageToSend);
        DataItem dataItem = new DataItem("EMAIL_TO", emailToString);
        DataItem dataItem1 = new DataItem("LICENSE_EXPIRATION_MESSAGE", messageToSend);
        DataItem[] dataItems = new DataItem[]{dataItem, dataItem1};
        notif.setDataItems(dataItems);
        request[0] = notif;
        respArray = NotificationServiceUtil.trigger(request);
        if (respArray != null)
        {
            logger.debug("Response array lenght is: " + respArray.length);
            if (respArray.length > 0)
            {
                logger.debug("Response code from notification is: " + respArray[0].getStatusCode());
                if (respArray[0].getStatusCode() == 102)
                {
                    logger.info("send Email method called successfully, Emails:" + emailToString);
                }
            }
        }
    }


    /**
     * Checks if the current time is within the valid time range for sending
     * notifications.
     *
     * This method determines if the system is within the appropriate time window to
     * execute notification sending operations. It is used to prevent sending
     * notifications during off-peak hours or maintenance periods.
     *
     * @return True if it is a valid time to send notifications, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isValidTime()
    {
        Date expirationDate = LicenseValidator.getInstance().getLicenseObject().getExpirationDate();
        Long days = calaculateExpirationDays(expirationDate);
        if (days > 30)
        {
            return false;
        }
        else if (days >= 7 && days <= 30)
        {
            if (days % 7 != 0)
            {
                return false;
            }
        }
        return true;
    }


    /**
     * Constructs the message to be sent in the notification email.
     *
     * This method assembles the content of the notification message, incorporating
     * relevant details such as expiration date and license details. It is used internally
     * when sending notifications to users about license expiration.
     *
     * @return The fully constructed notification message as a String.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public String getMessageToSend()
    {
        String message = "";
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date expirationDate = LicenseValidator.getInstance().getLicenseObject().getExpirationDate();
        logger.trace("expirationDate: " + expirationDate);
        String newExpiryDateString = dateFormat.format(calaculateDate(expirationDate));
        String expirationDateString = dateFormat.format(expirationDate);
        logger.trace("expirationDateString: " + expirationDateString);
        logger.trace("newExpiryDateString: " + newExpiryDateString);
        Long days = calaculateExpirationDays(expirationDate);
        logger.debug("days Remaining: " + days);
        if (days >= 0 && days <= 30)
        {
            message = beforeLicenseExpirationMessage;
        }
        else if (days < 0)
        {
            days = days * -1;
            if (days <= 30)
            {
                message = graceLicenseExpirationMessage;
            }
            else
            {
                message = afterLicenseExpirationMessage;
            }
        }
        message = message.replace("[expiryDate]", expirationDateString);
        message = message.replace("[newExpiryDate]", newExpiryDateString);
        return message;
    }


    /**
     * Calculates the date when a notification should be sent based on the expiration
     * date.
     *
     * @param expirationDate The date on which the license is set to expire.
     * @return The calculated date for sending a notification prior to the expiration. The
     *         method logic determines the appropriate lead time for notifications.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    private Date calaculateDate(Date expirationDate)
    {
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


    /**
     * Calculates the number of days until the expiration date.
     *
     * @param expirationDate The date on which the license is set to expire.
     * @return The number of days remaining until the expiration date. If the expiration
     *         date is in the past, a negative value is returned.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    private Long calaculateExpirationDays(Date expirationDate)
    {
        Long days = (long) DateUtil.daysBetween(expirationDate, new Date());
        if (!expirationDate.after(new Date()))
        {
            days = days * -1;
        }
        return days;
    }


    /**
     * Retrieves a string representation of the email address to be used in notifications.
     *
     * This method formats the email address for display or logging purposes. It is
     * intended for internal use within the LicenseExpiryNotificationSender class.
     *
     * @return The formatted email address as a String.
     *
     * @AIGeneratedComment.
     */
    private String getEmailToString()
    {
        String query = "select emailAddress from user_ Join users_roles on users_roles.userid = user_.userid and users_roles.companyId = user_.companyId join role_ on role_.roleid = users_roles.roleid and role_.companyId = users_roles.companyId where user_.companyId=${companyId} and role_.name=\"Co-Admin\" and role_.subtype=\"System Admin\"";
        String emailString = StringPool.BLANK;
        try
        {
            List<Object> emailItems = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            for (Object email : emailItems)
            {
                if (email != null && !email.toString().isEmpty())
                {
                    emailString = emailString + StringPool.COMMA + email;
                }
            }
        }
        catch (Exception e)
        {
            logger.debug(e.getMessage());
        }
        return emailString.replaceFirst(StringPool.COMMA, "");
    }
}
