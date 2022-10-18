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
 * The class LicenseExpiryNotificationSender triggers different notification messages
 * about license expiry by calculating number of days between license expiration date and
 * current date
 *
 * @author Hussain Rana
 */
public final class LicenseExpiryNotificationSender implements Serializable
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(LicenseExpiryNotificationSender.class);
    private static LicenseExpiryNotificationSender instance_ = null;
    /** The license expiration strings. */
    private static Locale locale = CommonUtils.getUserLocale();
    private static String beforeLicenseExpirationMessage = LanguageUtil.get(locale, "BEFORE_LICENSEEXPIRATION_MESSAGE");
    private static String graceLicenseExpirationMessage = LanguageUtil.get(locale, "GRACE_LICENSEEXPIRATION_MESSAGE");
    private static String afterLicenseExpirationMessage = LanguageUtil.get(locale, "AFTER_LICENSEEXPIRATION_MESSAGE");


    public static LicenseExpiryNotificationSender getInstance()
    {
        if (instance_ == null)
        {
            instance_ = new LicenseExpiryNotificationSender();
        }
        return instance_;
    }


    /*
     * @sendNotification sends Notification to all the Co-admins about license expiration
     * 
     * @param eventName the eventName
     * 
     * @param eventType the eventType
     */
    public void sendNotification(String eventName, String eventType)
    {
        if (eventType.equalsIgnoreCase("email"))
        {
            sendEmail(eventName);
        }
    }


    /*
     * @sendEmail sends email to all the Co-admins about license expiration
     * 
     * @param eventName the eventName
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


    /*
     * @isValidTime checks if it is the valid time to send license expiry notification
     * 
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


    /*
     * @getMessageToSend makes appropriate message by checking No of days difference
     * between current date and license expiration date
     * 
     * @returns String the message
     */
    @Deprecated
    public String getMessageToSend()
    {
        String message = "";
        Long days = 0L;
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date expirationDate = LicenseValidator.getInstance().getLicenseObject().getExpirationDate();
        logger.trace("expirationDate: " + expirationDate);
        String newExpiryDateString = dateFormat.format(calaculateDate(expirationDate));
        String expirationDateString = dateFormat.format(expirationDate);
        logger.trace("expirationDateString: " + expirationDateString);
        logger.trace("newExpiryDateString: " + newExpiryDateString);
        days = calaculateExpirationDays(expirationDate);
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


    @Deprecated
    private Date calaculateDate(Date expirationDate)
    {
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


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


    /*
     * @getEmailToString fetches email addresses of all the Co-admins present in the
     * system
     * 
     * @returns String the emailaddresses String
     */
    private String getEmailToString()
    {
        String query = "select emailAddress from user_ Join users_roles on users_roles.userid = user_.userid   join role_ on role_.roleid = users_roles.roleid where role_.name=\"Co-Admin\" and role_.subtype=\"System Admin\"";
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
