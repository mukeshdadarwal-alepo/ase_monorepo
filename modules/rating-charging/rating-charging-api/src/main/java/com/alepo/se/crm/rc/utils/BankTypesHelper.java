package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Enumerates the different categories of bank types.
 *
 * This enumeration defines the various categories used within the BankTypesHelper class.
 * It is used to ensure consistent handling of predefined bank type categories.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
enum BankCategory {
    Time, Wallet, DataVolume, RingTones, SMS, MMS, CallerTune, BonusPoints
}


/**
 * The BankTypesHelper class provides utility methods for handling bank type categories.
 *
 * This class includes methods to parse and manipulate bank type information, such as
 * retrieving values based on category keys, removing spaces from strings, and obtaining
 * unit and value information from category values.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BankTypesHelper
{

    private static BankTypesHelper bankTypesHelper;
    private Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
    private String newStr = "";
    private static Log _logger = LogFactoryUtil.getLog(BankTypesHelper.class);


    /**
     * Provides a singleton instance of the BankTypesHelper class. This method ensures
     * that only one instance of the BankTypesHelper class is created, following the
     * singleton design pattern.
     *
     * @return The singleton instance of the BankTypesHelper class.
     *
     * @AIGeneratedComment.
     */
    public static BankTypesHelper getInstance()
    {
        if (bankTypesHelper == null)
        {
            bankTypesHelper = new BankTypesHelper();
        }
        return bankTypesHelper;
    }


    /**
     * Removes all spaces from the provided string. This method is used to sanitize the
     * input string by eliminating spaces, possibly for formatting or storage reasons.
     *
     * @param str The string from which spaces are to be removed.
     * @return The string with all spaces removed.
     *
     * @AIGeneratedComment.
     */
    public String removeSpace(String str)
    {
        try
        {
            newStr = str.replaceAll(" ", "");
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper remove space in Category Value.....");
            _logger.info(e.getMessage());
        }
        return newStr;
    }


    /**
     * Fetches the category value corresponding to the provided category key. This method
     * looks up the category value using the categoryKey and returns it.
     *
     * @param categoryKey The key for which the category value is to be retrieved.
     * @return The category value corresponding to the given key, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public String getCategoryValue(String categoryKey)
    {
        String categoryValue = "";
        try
        {
            _logger.debug("Category Value......" + categoryKey);
            categoryValue = bankCategoryMap.get(categoryKey);
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper get Category Value.....");
            _logger.info(e.getMessage());
        }
        return categoryValue;
    }


    /**
     * Retrieves the bank type, unit, and value from a given category value. This method
     * parses the categoryValue string to extract the bank type, unit, and associated
     * value as separate elements of an array.
     *
     * @param categoryValue The string containing the category value to be parsed.
     * @return An array of strings where the first element is the bank type, the second is
     *         the unit, and the third is the value.
     *
     * @AIGeneratedComment.
     */
    public String[] getBankTypeUnitAndValue(String categoryValue)
    {
        String[] unitValue = {"", "0"};
        try
        {
            _logger.debug("Get Unit Value....." + categoryValue);
            newStr = removeSpace(categoryValue);
            switch (BankCategory.valueOf(newStr))
            {
                case Time :
                    unitValue[0] = "(DD:HH:MM:SS)";
                    unitValue[1] = "00:00:00";
                    break;
                case Wallet :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                case DataVolume :
                    unitValue[0] = "(GB:MB:KB)";
                    unitValue[1] = "00:00:00";
                    break;
                case RingTones :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                case SMS :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                case MMS :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                case CallerTune :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                case BonusPoints :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
                default :
                    unitValue[0] = "";
                    unitValue[1] = "0";
                    break;
            }
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper get Unit type Value and default.....");
        }
        return unitValue;
    }


    /**
     * Converts a value from a larger unit to a smaller unit within a given category.
     *
     * @param categoryValue The category indicating the type of units involved (e.g.,
     *            'weight', 'volume').
     * @param value The string representing the value in the larger unit.
     * @return The numerical value in the smaller unit.
     *
     * @AIGeneratedComment.
     */
    public long convertBigUnitToSmallUnit(String categoryValue, String value)
    {
        long convertedValue = 0;
        try
        {
            _logger.debug("Convert Unit For....." + categoryValue + "  and Value......" + value);
            newStr = removeSpace(categoryValue);
            switch (BankCategory.valueOf(newStr))
            {
                case Time :
                    convertedValue = convertDdHhMmToSecond(value);
                    break;
                case Wallet :
                    convertedValue = Long.parseLong(value);
                    break;
                case DataVolume :
                    convertedValue = convertGbMbKbToByte(value);
                    break;
                case RingTones :
                    convertedValue = Long.parseLong(value);
                    break;
                case SMS :
                    convertedValue = Long.parseLong(value);
                    break;
                case MMS :
                    convertedValue = Long.parseLong(value);
                    break;
                case CallerTune :
                    convertedValue = Long.parseLong(value);
                    break;
                case BonusPoints :
                    convertedValue = Long.parseLong(value);
                    break;
                default :
                    convertedValue = Long.parseLong(value);
                    break;
            }
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper Convert Big Unit block.....");
        }
        return convertedValue;
    }


    /**
     * Converts a numerical value from a smaller unit to a larger unit within a given
     * category. This method handles long integer values.
     *
     * @param categoryValue The category indicating the type of units involved (e.g.,
     *            'weight', 'volume').
     * @param value The value in the smaller unit.
     * @return A string representing the value in a larger unit.
     *
     * @AIGeneratedComment.
     */
    public String convertSmallUnitToBigUnit(String categoryValue, long value)
    {
        String convertedValue = "0";
        try
        {
            _logger.debug("Convert Unit For....." + categoryValue + "  and Value......" + value);
            newStr = removeSpace(categoryValue);
            switch (BankCategory.valueOf(newStr))
            {
                case Time :
                    convertedValue = convertSecondToDdHhMm(value);
                    break;
                case Wallet :
                    convertedValue = String.valueOf(value);
                    break;
                case DataVolume :
                    convertedValue = convertByteToGbMbKb(value);
                    break;
                case RingTones :
                    convertedValue = String.valueOf(value);
                    break;
                case SMS :
                    convertedValue = String.valueOf(value);
                    break;
                case MMS :
                    convertedValue = String.valueOf(value);
                    break;
                case CallerTune :
                    convertedValue = String.valueOf(value);
                    break;
                case BonusPoints :
                    convertedValue = String.valueOf(value);
                    break;
                default :
                    convertedValue = String.valueOf(value);
                    break;
            }
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper Convert Small Unit block.....");
        }
        return convertedValue;
    }


    /**
     * Converts a numerical value from a smaller unit to a larger unit within a given
     * category.
     *
     * @param categoryValue The category indicating the type of units involved (e.g.,
     *            'weight', 'volume').
     * @param value The value in the smaller unit.
     * @return A string representing the value in a larger unit.
     *
     * @AIGeneratedComment.
     */
    public String convertSmallUnitToBigUnit(String categoryValue, double value)
    {
        String convertedValue = "0";
        try
        {
            _logger.debug("Convert Unit For....." + categoryValue + "  and double Value......" + value);
            newStr = removeSpace(categoryValue);
            switch (BankCategory.valueOf(newStr))
            {
                case Time :
                    convertedValue = convertSecondToDdHhMm((long) value);
                    break;
                case Wallet :
                    convertedValue = String.valueOf(value);
                    break;
                case DataVolume :
                    convertedValue = convertByteToGbMbKb((long) value);
                    break;
                case RingTones :
                    convertedValue = String.valueOf(value);
                    break;
                case SMS :
                    convertedValue = String.valueOf(value);
                    break;
                case MMS :
                    convertedValue = String.valueOf(value);
                    break;
                case CallerTune :
                    convertedValue = String.valueOf(value);
                    break;
                case BonusPoints :
                    convertedValue = String.valueOf(value);
                    break;
                default :
                    convertedValue = String.valueOf(value);
                    break;
            }
        }
        catch (Exception e)
        {
            _logger.info("Error BankTypesHelper Convert Small Unit block.....");
        }
        return convertedValue;
    }


    /**
     * Converts a time duration in seconds to a string in the format DD:HH:MM.
     *
     * @param secondNo The number of seconds.
     * @return A string representing the time duration in days, hours, and minutes.
     *
     * @AIGeneratedComment.
     */
    public String convertSecondToDdHhMm(long secondNo)
    {
        long sec_numb = secondNo;
        long days = Double.valueOf(Math.floor(sec_numb / 86400)).longValue();
        long hours = Double.valueOf(Math.floor((sec_numb - (days * 86400)) / 3600)).longValue();
        long minutes = Double.valueOf(Math.floor((sec_numb - (days * 86400) - (hours * 3600)) / 60)).longValue();
        long second = Double.valueOf(Math.floor(sec_numb - (days * 86400) - (hours * 3600) - (minutes * 60))).longValue();
        String strHours, strMinutes, strSecond = "0";
        if (hours < 10)
        {
            strHours = "0" + hours;
        }
        else
        {
            strHours = String.valueOf(hours);
        }
        if (minutes < 10)
        {
            strMinutes = "0" + minutes;
        }
        else
        {
            strMinutes = String.valueOf(minutes);
        }
        if (second < 10)
        {
            strSecond = "0" + second;
        }
        else
        {
            strSecond = String.valueOf(second);
        }
        String time = days + ":" + strHours + ":" + strMinutes + ":" + strSecond;
        return time;
    }


    /**
     * Converts a time string in the format DD:HH:MM to the total number of seconds.
     *
     * @param inputTime The time string in the format of days, hours, and minutes.
     * @return The total number of seconds represented by the input string.
     *
     * @AIGeneratedComment.
     */
    public long convertDdHhMmToSecond(String inputTime)
    {
        long days = 0;
        long hours = 0;
        long minutes = 0;
        String[] pieces;
        pieces = inputTime.split(":");
        days = GetterUtil.getLong(pieces[0]) * 86400;
        hours = GetterUtil.getLong(pieces[1]) * 3600;
        minutes = GetterUtil.getLong(pieces[2]) * 60;
        long second = minutes + hours + days;
        return second;
    }


    /**
     * Converts a data volume in bytes to a human-readable string in GB, MB, or KB.
     *
     * @param byteData The data volume in bytes.
     * @return A string representing the data volume in a larger unit.
     *
     * @AIGeneratedComment.
     */
    public String convertByteToGbMbKb(long byteData)
    {
        long byte_data = byteData;
        long gbData = Double.valueOf(Math.floor(byte_data / 1073741824)).longValue();
        long mbData = Double.valueOf(Math.floor((byte_data - (gbData * 1073741824)) / 1048576)).longValue();
        long kbData = Double.valueOf(Math.floor((byte_data - (gbData * 1073741824) - (mbData * 1048576)) / 1024)).longValue();
        String strGBData, strMBData, strKBData;
        strGBData = String.valueOf(gbData);
        strMBData = String.valueOf(mbData);
        strKBData = String.valueOf(kbData);
        // Initializes a StringBuilder instance for constructing strings.
        StringBuilder dataBuilder = new StringBuilder();
        String data = "";
        dataBuilder.append(strGBData).append(StringPool.COLON).append(strMBData).append(StringPool.COLON).append(strKBData);
        if (byteData < 0)
        {
            // removing negative sign from all and prepending at start
            data = "-" + dataBuilder.toString().replaceAll("-", "");
        }
        else
        {
            data = dataBuilder.toString();
        }
        return data;
    }


    /**
     * Converts a string representing data volume in GB, MB, or KB to its equivalent in
     * bytes.
     *
     * @param inputVolume The data volume as a string.
     * @return The equivalent number of bytes.
     *
     * @AIGeneratedComment.
     */
    public long convertGbMbKbToByte(String inputVolume)
    {
        long gbData = 0;
        long mbData = 0;
        long kbData = 0;
        String[] pieces;
        pieces = inputVolume.split(":");
        gbData = GetterUtil.getLong(pieces[0]) * 1024 * 1024 * 1024;
        mbData = GetterUtil.getLong(pieces[1]) * 1024 * 1024;
        kbData = GetterUtil.getLong(pieces[2]) * 1024;
        long byteData = kbData + mbData + gbData;
        return byteData;
    }


    /**
     * Converts the deducted amount from banks into a standardized string format.
     *
     * @param inputValue The string representing the deducted amount from the bank.
     * @return A formatted string representing the deducted amount.
     *
     * @AIGeneratedComment.
     */
    public String convertBanksDedcuted(String inputValue)
    {
        if (!StringUtils.isEmpty(inputValue))
        {
            _logger.debug("banksdeducted inputValue ::" + inputValue);
            StringBuffer sb = new StringBuffer();
            // split bank and data eg: 11:4096.000000,
            String[] dataValues = inputValue.split(",");
            if (dataValues.length > 0)
            {
                for (int i = 0; i < dataValues.length; i++)
                {
                    String[] getSingleValue = dataValues[i].split(":");
                    String bankName = getBankName(getSingleValue);
                    double data = Double.parseDouble(getSingleValue[1]);
                    long byteData = (long) data;
                    String strData = convertByteToGbMbKb(byteData);
                    if (sb.length() > 0)
                    {
                        sb.append(",");
                        sb.append(bankName + StringPool.COLON + strData);
                    }
                    else
                    {
                        sb.append(bankName + StringPool.COLON + strData);
                    }
                }
            }
            _logger.debug("after conversion banksdeducted inputValue ::" + sb.toString());
            return sb.toString();
        }
        else
        {
            return "";
        }
    }


    /**
     * Retrieves the bank name from an array of values.
     *
     * @param getSingleValue An array containing bank related information.
     * @return The name of the bank if present in the array, otherwise null.
     *
     * @AIGeneratedComment.
     */
    private String getBankName(String[] getSingleValue)
    {
        String bankName = "";
        try
        {
            bankName = BankTypesLocalServiceUtil.getBankTypes(Long.parseLong(getSingleValue[0])).getBankName();
        }
        catch (NumberFormatException e)
        {
            _logger.debug("Bank not found with index:: " + getSingleValue[0]);
            bankName = getSingleValue[0];
        }
        catch (PortalException e)
        {
            _logger.debug("Bank not found with index:: " + getSingleValue[0]);
            bankName = getSingleValue[0];
        }
        catch (SystemException e)
        {
            _logger.debug("Bank not found with index:: " + getSingleValue[0]);
            bankName = getSingleValue[0];
        }
        return bankName;
    }
}