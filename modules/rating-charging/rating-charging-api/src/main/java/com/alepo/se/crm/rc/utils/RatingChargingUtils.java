package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


/**
 * Provides utility methods for rating and charging operations within a telecommunication
 * system. This final class includes static methods for converting quota units, validating
 * service options, and other related tasks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class RatingChargingUtils
{

    private final static Log _log = LogFactoryUtil.getLog(RatingChargingUtils.class);


    /**
     * Private constructor to prevent instantiation of this utility class.
     * RatingChargingUtils is a collection of static methods and should not be
     * instantiated.
     *
     * @AIGeneratedComment.
     */
    private RatingChargingUtils()
    {
    }


    /**
     * Converts a quota value from one unit to another based on the provided quota unit.
     * This method is commonly used when adjusting quota values between different
     * measurement scales.
     *
     * @param quota The quota value to be converted.
     * @param quotaUnit The unit of the quota that determines the conversion scale.
     * @return The converted quota value.
     *
     * @AIGeneratedComment.
     */
    public static double convertQuota(double quota, int quotaUnit)
    {
        double quota1 = quota;
        if (quotaUnit == 0)
        {
            quota1 = TimeConversionUtil.getInstance().convertHoursIntoSeconds(quota);
        }
        else if (quotaUnit == 1)
        {
            quota1 = TimeConversionUtil.getInstance().convertMinutesIntoSeconds(quota);
        }
        else if (quotaUnit == 3)
        {
            quota1 = DataConversionUtil.getInstance().convertKBintoBytes(quota);
        }
        else if (quotaUnit == 4)
        {
            quota1 = DataConversionUtil.getInstance().convertMBintoBytes(quota);
        }
        return quota1;
    }


    /**
     * Validates the dependencies of service options based on a validation string. This
     * method ensures that all necessary conditions are met before proceeding with service
     * option operations.
     *
     * @param validateString The string containing the validation rules.
     * @throws AlepoRollBackException if the validation fails and a rollback is required.
     *
     * @AIGeneratedComment.
     */
    public static void validateServiceOptionDependencies(String validateString) throws AlepoRollBackException
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.SERVICE_OPTIONS.SELECT_RATING_TOKENS");
            for (Object token : CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null))
            {
                String tokenStr = String.valueOf(token);
                boolean isMatch = false;
                // Handle JSON format
                if (tokenStr.trim().startsWith("{"))
                {
                    // Look for exact match with "Name":"validateString" followed by a
                    // delimiter
                    isMatch = tokenStr.matches(".*\"Name\":\"" + validateString + "\".*");
                }
                // Handle key=value format
                else
                {
                    String[] dataArray = tokenStr.split(",");
                    for (String data : dataArray)
                    {
                        if (data.contains("="))
                        {
                            String[] dataString = data.split("=");
                            if (dataString.length == 2 && (validateString.equals(dataString[0]) || validateString.equals(dataString[1])))
                            {
                                isMatch = true;
                                break;
                            }
                        }
                    }
                }
                if (isMatch)
                {
                    _log.debug(validateString + " is associated with RatingToken--" + tokenStr);
                    throw new AlepoRollBackException(RatingErrorKeys.KEY_SERVICEOPTIONS_DEPENDENT);
                }
            }
        }
        catch (SystemException e)
        {
            _log.trace(e);
            _log.error(e.getMessage());
        }
    }


    /**
     * Converts a quota value from a smaller unit to a larger unit based on the provided
     * quota unit. This method is typically used to convert quota units like bytes to
     * kilobytes, megabytes, etc.
     *
     * @param quota The quota value in the smaller unit.
     * @param quotaUnit The unit of the quota to be converted to a larger unit.
     * @return The quota value converted to the larger unit.
     *
     * @AIGeneratedComment.
     */
    public static double convertQuotaSmallUnitToBigUnit(double quota, int quotaUnit)
    {
        double quota1 = quota;
        if (quotaUnit == 0)
        {
            quota1 = TimeConversionUtil.getInstance().convertSecondsIntoHours(quota);
        }
        else if (quotaUnit == 1)
        {
            quota1 = TimeConversionUtil.getInstance().convertSecondsIntoMinutes(quota);
        }
        else if (quotaUnit == 3)
        {
            quota1 = DataConversionUtil.getInstance().convertBytesIntoKB(quota);
        }
        else if (quotaUnit == 4)
        {
            quota1 = DataConversionUtil.getInstance().convertBytesIntoMB(quota);
        }
        return quota1;
    }
}