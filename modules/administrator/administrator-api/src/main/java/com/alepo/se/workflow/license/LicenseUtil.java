package com.alepo.se.workflow.license;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.DateUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


/**
 * The LicenseUtil class, provides utility functions for managing software licenses.
 *
 * This class includes methods for calculating expiration dates, determining grace
 * periods, and constructing license-related messages. It is designed to be used by other
 * parts of the system that require information about software license status or need to
 * perform actions based on that status.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LicenseUtil
{

    private static Log logger = LogFactoryUtil.getLog(LicenseUtil.class);
    //


    /**
     * Constructs the message to be sent regarding license status. This method generates a
     * string message that may include warnings about impending license expiration,
     * confirmation of valid license, or notifications of expiration. The exact content of
     * the message will depend on the current license status and business rules.
     *
     * @return The constructed message regarding the license status.
     *
     * @AIGeneratedComment.
     */
    public static String getMessageToSend()
    {
        String beforeLicenseExpirationMessage = LanguageUtil.get(CommonUtils.getUserLocale(), "BEFORE_LICENSEEXPIRATION_MESSAGE");
        String graceLicenseExpirationMessage = LanguageUtil.get(CommonUtils.getUserLocale(), "GRACE_LICENSEEXPIRATION_MESSAGE");
        String afterLicenseExpirationMessage = LanguageUtil.get(CommonUtils.getUserLocale(), "AFTER_LICENSEEXPIRATION_MESSAGE");
        //
        String message = "";
        try
        {
            Long days = 0L;
            SimpleDateFormat dateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format"));
            Date expirationDate = LicenseValidator.getInstance().getExpirationDate();
            logger.trace("expirationDate: " + expirationDate);
            String newExpiryDateString = dateFormat.format(calaculateDate(expirationDate));
            String expirationDateString = dateFormat.format(expirationDate);
            logger.trace("expirationDateString: " + expirationDateString);
            logger.trace("newExpiryDateString: " + newExpiryDateString);
            days = calaculateExpirationDays(expirationDate);
            logger.trace("days Remaining: " + days);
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
        }
        catch (Exception e)
        {
            logger.error("Failed to read license!" + e.getMessage());
        }
        return message;
    }


    /**
     * Retrieves the grace period expiration date for a license. This method calculates
     * the date when the grace period of a license ends, which is generally after the
     * official expiration date. It is used to provide a buffer period for the license
     * holder to renew their license without service interruption.
     *
     * @return The calculated grace period expiration date.
     *
     * @AIGeneratedComment.
     */
    public static Date getGraceExpiryDate()
    {
        Date expirationDate = LicenseValidator.getInstance().getExpirationDate();
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


    /**
     * Calculates a new date based on the expiration date. This method is used to
     * determine a future or past date relative to the expiration date provided. The
     * actual logic for the calculation should be described in more detail within the
     * method's implementation.
     *
     * @param expirationDate The reference date from which to calculate the new date.
     * @return The calculated date as a result of the business logic applied to the
     *         expirationDate.
     *
     * @AIGeneratedComment.
     */
    private static Date calaculateDate(Date expirationDate)
    {
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


    /**
     * Calculates the number of days until the license expiration date. This method
     * computes the difference in days between the current date and the expiration date
     * provided. If the expiration date is before the current date, it will return a
     * negative number representing the number of days past expiration.
     *
     * @param expirationDate The date on which the license is set to expire.
     * @return The number of days until expiration, or negative if expired.
     *
     * @AIGeneratedComment.
     */
    private static Long calaculateExpirationDays(Date expirationDate)
    {
        Long days = (long) DateUtil.daysBetween(expirationDate, new Date());
        if (!expirationDate.after(new Date()))
        {
            days = days * -1;
        }
        return days;
    }
}
