/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.rc.processor.base.RatingErrorKeys;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class RatingChargingUtils converts the data and time into bytes and seconds
 * respectively and vice versa.
 *
 * @author alepo Kailas Chougule
 */
public final class RatingChargingUtils
{

    /** The Constant _log. */
    private final static Log _log = LogFactoryUtil.getLog(RatingChargingUtils.class);


    /**
     * Instantiates a new rating charging util.
     */
    private RatingChargingUtils()
    {
    }


    /**
     * Converts the data and time into bytes and seconds respectively.
     *
     * @param quota the quota
     * @param quotaUnit the quota unit
     * @return the double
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
     * Checks and validates service option dependency. It also checks whether rate plan or
     * chargeable event is configured in the service option.
     *
     * @param validateString the validate string
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void validateServiceOptionDependencies(String validateString) throws AlepoRollBackException
    {
        try
        {
            String query = "select RATINGTOKENS from serviceoptions where ratingtokens != ''";
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            for (Object ratingTokens : items)
            {
                String[] dataArray = String.valueOf(ratingTokens).split(",");
                for (String data : dataArray)
                {
                    String[] dataString = data.split("=");
                    if (validateString.equals(dataString[0]) || validateString.equals(dataString[1]))
                    {
                        _log.debug(validateString + " is associated with RatingToken--" + String.valueOf(ratingTokens));
                        throw new AlepoRollBackException(RatingErrorKeys.KEY_SERVICEOPTIONS_DEPENDENT);
                    }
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
     * Converts the bytes and seconds into data and time respectively.
     *
     * @param quota the quota
     * @param quotaUnit the quota unit
     * @return the double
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
