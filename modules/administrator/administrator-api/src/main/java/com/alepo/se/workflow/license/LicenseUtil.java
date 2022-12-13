package com.alepo.se.workflow.license;

import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.DateUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class LicenseUtil
{

    private static Log logger = LogFactoryUtil.getLog(LicenseUtil.class);
    //


    /*
     * @getMessageToSend makes appropriate message by checking No of days difference
     * between current date and license expiration date
     * 
     * @returns String the message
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
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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


    public static Date getGraceExpiryDate()
    {
        Date expirationDate = LicenseValidator.getInstance().getExpirationDate();
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


    private static Date calaculateDate(Date expirationDate)
    {
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, 30);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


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
