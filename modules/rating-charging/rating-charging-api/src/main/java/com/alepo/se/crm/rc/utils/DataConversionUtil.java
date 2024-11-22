package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


/**
 * The DataConversionUtil class provides methods for converting data sizes between
 * different units. It includes methods for converting bytes to kilobytes, megabytes, and
 * vice versa. The class follows the singleton design pattern to ensure that only one
 * instance is used throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class DataConversionUtil
{

    private static final String MISCGROUP = "[Misc]";
    private static final String KBIS1000 = "KbIs1000";
    /**
     * The singleton instance of DataConversionUtil class, initialized on class loading.
     *
     * @AIGeneratedComment.
     */
    private static final DataConversionUtil convertData = new DataConversionUtil();
    private final Log logger = LogFactoryUtil.getLog(DataConversionUtil.class);


    /**
     * Private constructor for the DataConversionUtil class to prevent instantiation. The
     * class follows the singleton pattern and should be accessed via the getInstance()
     * method.
     *
     * @AIGeneratedComment.
     */
    private DataConversionUtil()
    {
    }


    /**
     * Provides access to the singleton instance of the DataConversionUtil class.
     *
     * @return The singleton instance of DataConversionUtil.
     *
     * @AIGeneratedComment.
     */
    public static DataConversionUtil getInstance()
    {
        return convertData;
    }


    /**
     * Converts a value in kilobytes (KB) to bytes using the standard conversion rate
     * where 1 KB equals 1024 bytes.
     *
     * @param kb The value in kilobytes to convert.
     * @return The equivalent value in bytes.
     *
     * @AIGeneratedComment.
     */
    public double convertKBintoBytes(double kb)
    {
        double bytes;
        Map<String, String> objMap = ConfUtil.getInstance().getKeyValues(MISCGROUP, StringPool.BLANK);
        String str = objMap.get(KBIS1000);
        int value = Integer.parseInt(str);
        if (value == 0)
        {
            bytes = kb * (1024.0);
        }
        else
        {
            bytes = kb * (1000.0);
        }
        logger.debug("Data in Byte format : " + bytes);
        return bytes;
    }


    /**
     * Converts a value in megabytes (MB) to bytes using the standard conversion rate
     * where 1 MB equals 1024^2 bytes.
     *
     * @param mb The value in megabytes to convert.
     * @return The equivalent value in bytes.
     *
     * @AIGeneratedComment.
     */
    public double convertMBintoBytes(double mb)
    {
        double bytes;
        Map<String, String> objMap = ConfUtil.getInstance().getKeyValues(MISCGROUP, StringPool.BLANK);
        String str = objMap.get(KBIS1000);
        int value = Integer.parseInt(str);
        if (value == 0)
        {
            bytes = mb * (1024.0 * 1024);
        }
        else
        {
            bytes = mb * (1000000.0);
        }
        logger.debug("Data in Byte format : " + bytes);
        return bytes;
    }


    /**
     * Converts a value in bytes to megabytes (MB) using the standard conversion rate
     * where 1 MB equals 1024^2 bytes.
     *
     * @param bytes The value in bytes to convert.
     * @return The equivalent value in megabytes.
     *
     * @AIGeneratedComment.
     */
    public double convertBytesIntoMB(double bytes)
    {
        double mb = 0.0;
        Map<String, String> objMap = ConfUtil.getInstance().getKeyValues(MISCGROUP, StringPool.BLANK);
        String str = objMap.get(KBIS1000);
        int value = Integer.parseInt(str);
        if (value == 0)
        {
            mb = bytes / (1024.0 * 1024);
        }
        else
        {
            mb = bytes / (1000000.0);
        }
        logger.debug("Data in MB format : " + mb);
        return mb;
    }


    /**
     * Converts a value in bytes to kilobytes (KB) using the standard conversion rate
     * where 1 KB equals 1024 bytes.
     *
     * @param bytes The value in bytes to convert.
     * @return The equivalent value in kilobytes.
     *
     * @AIGeneratedComment.
     */
    public double convertBytesIntoKB(double bytes)
    {
        double kb = 0.0;
        Map<String, String> objMap = ConfUtil.getInstance().getKeyValues(MISCGROUP, StringPool.BLANK);
        String str = objMap.get(KBIS1000);
        int value = Integer.parseInt(str);
        if (value == 0)
        {
            kb = bytes / (1024.0);
        }
        else
        {
            kb = bytes / (1000.0);
        }
        logger.debug("Data in KB format : " + kb);
        return kb;
    }


    /**
     * Displays the quota based on the unit provided. The quota is converted into the
     * specified unit before being displayed.
     *
     * @param quota The quota to be shown.
     * @param quotaUnit The unit in which the quota will be displayed.
     * @return The quota value converted into the specified unit.
     *
     * @AIGeneratedComment.
     */
    public double showQuota(double quota, int quotaUnit)
    {
        double quota1 = quota;
        if (quotaUnit == 4)
        {
            quota1 = DataConversionUtil.getInstance().convertBytesIntoMB(quota);
        }
        else if (quotaUnit == 3)
        {
            quota1 = DataConversionUtil.getInstance().convertBytesIntoKB(quota);
        }
        else if (quotaUnit == 0)
        {
            quota1 = TimeConversionUtil.getInstance().convertSecondsIntoHours(quota);
        }
        else if (quotaUnit == 1)
        {
            quota1 = TimeConversionUtil.getInstance().convertSecondsIntoMinutes(quota);
        }
        return quota1;
    }
}