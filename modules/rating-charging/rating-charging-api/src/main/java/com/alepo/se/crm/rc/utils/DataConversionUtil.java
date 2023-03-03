/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class DataConversionUtil converts data into different units. For example, GB to
 * Bytes, Bytes to MB.
 * 
 */
public final class DataConversionUtil
{

    /** The Constant MISCGROUP. */
    private static final String MISCGROUP = "[Misc]";
    /** The Constant KBIS1000. */
    private static final String KBIS1000 = "KbIs1000";
    /** The Constant convertData. */
    private static final DataConversionUtil convertData = new DataConversionUtil();
    /** The logger. */
    private final Log logger = LogFactoryUtil.getLog(DataConversionUtil.class);


    /**
     * Instantiates a new data conversion util.
     */
    private DataConversionUtil()
    {
    }


    /**
     * Returns the single instance of data conversion util.
     *
     * @return single instance of DataConversionUtil
     */
    public static DataConversionUtil getInstance()
    {
        return convertData;
    }


    /**
     * Converts the data from KB to Bytes.
     *
     * @param kb the kb
     * @return the double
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
     * Converts the data from MB to Bytes.
     *
     * @param mb the mb
     * @return the double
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
     * Converts the data from Bytes to MB.
     *
     * @param bytes the bytes
     * @return the double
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
     * Converts the data from Bytes to KB.
     *
     * @param bytes the bytes
     * @return the double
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
     * Converts the data and time into respective units.
     *
     * @param quota the quota
     * @param quotaUnit the quota unit
     * @return the double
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
