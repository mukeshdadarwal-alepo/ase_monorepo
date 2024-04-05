/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.Random;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import org.apache.commons.lang.StringUtils;


/**
 * The class CommonUtils provides basic utility methods to convert integer value into a
 * valid ip address format and vice versa.
 */
public final class CommonUtils
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CommonUtils.class);
    /** The VALI d_ ip v4_ pattern. */
    private static Pattern validIp4Pattern;
    /** The VALI d_ ip v6_ pattern. */
    private static Pattern validIp6Pattern;
    /** The Constant ipv4Pattern. */
    private static final String IPV4PATTERN = "(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])";
    /** The Constant ipv6Pattern. */
    private static final String IPV6PATTERN = "([0-9a-f]{1,4}:){7}([0-9a-f]){1,4}";
    /** The Constant IP4STRING. */
    private static final String IP4STRING = "ipv4";
    /** The Constant IP6STRING. */
    private static final String IP6STRING = "ipv6";
    static
    {
        try
        {
            validIp4Pattern = Pattern.compile(IPV4PATTERN, Pattern.CASE_INSENSITIVE);
            validIp6Pattern = Pattern.compile(IPV6PATTERN, Pattern.CASE_INSENSITIVE);
        }
        catch (PatternSyntaxException e)
        {
            logger.error("Unable to compile pattern", e);
        }
    }


    /**
     * Instantiates a new common util.
     */
    private CommonUtils()
    {
    }

    /**
     * The Class CommonUtilsSingletonHelper.
     */
    private static class CommonUtilsSingletonHelper
    {

        /** The Constant INSTANCE. */
        private static final CommonUtils INSTANCE = new CommonUtils();
    }


    /**
     * Returns the instance of common util.
     * 
     * @return CommonUtils return instance of class
     */
    public static CommonUtils getInstance()
    {
        return CommonUtilsSingletonHelper.INSTANCE;
    }


    /**
     * Checks and returns the ip address.
     * 
     * @param ipAddress the ip address
     * @return the string
     */
    public String getIpAddressType(String ipAddress)
    {
        Matcher m1 = CommonUtils.validIp4Pattern.matcher(ipAddress);
        if (m1.matches())
        {
            return IP4STRING;
        }
        Matcher m2 = CommonUtils.validIp6Pattern.matcher(ipAddress);
        if (m2.matches())
        {
            return IP6STRING;
        }
        return null;
    }


    /**
     * Converts the integer value into a valid ip address format.
     * 
     * @param ipadreess1 the ipadreess1
     * @return the int value of Ip adress
     */
    public long convertStringIntoInt(String ipadreess1)
    {
        try
        {
            int ipaddress = 0;
            int index = 0;
            String[] splitContent = null;
            splitContent = ipadreess1.split("\\.");
            for (index = 0; index < (splitContent.length - 1); index++)
            {
                if (Integer.parseInt(splitContent[index]) <= 255 && Integer.parseInt(splitContent[index]) >= 0)
                {
                    ipaddress = (ipaddress | Integer.parseInt(splitContent[index])) << 8;
                }
            }
            ipaddress = ipaddress | Integer.parseInt(splitContent[index]);
            logger.trace("ipaddress----------------" + ipaddress);
            return ipaddress;
        }
        catch (Exception e)
        {
            logger.warn(e.getMessage());
            return -11;
        }
    }


    /**
     * Converts the ip address format into integer value.
     * 
     * @param ipaddress int value of ipadress
     * @return the String which contain valid ip format.
     */
    public String convertIpToString(long ipaddress)
    {
        try
        {
            long newIp = 0;
            String[] newtext = new String[4];
            for (int index = 0; index < 4; index++)
            {
                newIp = ipaddress >> (index * 8);
                newIp = newIp & 255;
                newtext[index] = String.valueOf(newIp);
            }
            StringBuilder ip = new StringBuilder();
            ip.append(newtext[3] + ".");
            ip.append(newtext[2] + ".");
            ip.append(newtext[1] + ".");
            ip.append(newtext[0]);
            return ip.toString();
        }
        catch (Exception e)
        {
            logger.debug(e);
            return StringPool.BLANK;
        }
    }


    /**
     * Converts the ip address to string format.
     * 
     * @param ipaddress the ipaddress
     * @return the string
     */
    public String convertIpToString(Long ipaddress)
    {
        if (ipaddress != null && ipaddress != 0)
        {
            return convertIpToString(ipaddress.longValue());
        }
        return StringPool.BLANK;
    }


    /**
     * Converts the ip address into long integer value.
     *
     * @param ipadreess1 the ipadreess1
     * @return the int value of Ip adress
     */
    public long convertIpIntoLong(String ipadreess1)
    {
        if (StringUtils.isEmpty(ipadreess1))
            return 0L;
        String addresType = getIpAddressType(ipadreess1);
        String[] splitContent = null;
        if (addresType != null)
        {
            if (addresType.equals(IP4STRING))
            {
                splitContent = ipadreess1.split("\\.");
            }
            else
            {
                splitContent = ipadreess1.split("\\:");
            }
            long ipaddress = 0;
            for (int index = 0; index < splitContent.length - 1; index++)
            {
                if (Integer.parseInt(splitContent[index]) <= 255 && Integer.parseInt(splitContent[index]) >= 0)
                {
                    ipaddress = (ipaddress | Integer.parseInt(splitContent[index])) << 8;
                }
            }
            return ipaddress | Integer.parseInt(splitContent[splitContent.length - 1]);
        }
        return -11;
    }


    /**
     * Returns the string map.
     * 
     * @param inputMap the input map
     * @return the string string map
     */
    public static Map<String, String> getStringStringMap(Map<String, Object> inputMap)
    {
        if (inputMap == null)
        {
            return new HashMap<String, String>();
        }
        Map<String, String> map = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        for (Entry<String, Object> entry : inputMap.entrySet())
        {
            if (entry.getValue() == null)
            {
                map.put(entry.getKey(), StringPool.BLANK);
            }
            else if (entry.getValue() instanceof String[])
            {
                map.put(entry.getKey(), StringUtils.join((String[]) entry.getValue(), ","));
            }
            else
            {
                map.put(entry.getKey(), entry.getValue() + StringPool.BLANK);
            }
        }
        return map;
    }


    /**
     * Converts the string array to string.
     * 
     * @param inputMap the input map
     * @return the map
     */
    public static Map<String, String> convertStringArrayTOString(Map<String, String[]> inputMap)
    {
        if (inputMap == null)
        {
            return new HashMap<String, String>();
        }
        Map<String, String> map = new HashMap<String, String>();
        for (Entry<String, String[]> entry : inputMap.entrySet())
        {
            if (entry.getValue() == null)
            {
                map.put(entry.getKey(), StringPool.BLANK);
            }
            else
            {
                map.put(entry.getKey(), StringUtils.join((String[]) entry.getValue(), ","));
            }
        }
        return map;
    }


    /**
     * Converts the string array to string.
     * 
     * @param inputMap the input map
     * @return the map
     */
    public static Map<String, String> convertObjectMapTOStringMap(Map<String, Object> inputMap)
    {
        if (inputMap == null)
        {
            return new HashMap<String, String>();
        }
        Map<String, String> map = new HashMap<String, String>();
        for (Entry<String, Object> entry : inputMap.entrySet())
        {
            if (entry.getValue() != null)
            {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return map;
    }


    /**
     * Converts the string array to string with only array's first element.
     * 
     * @param inputMap the input map
     * @return the map
     */
    public static Map<String, String> convertMapForFileUpload(Map<String, String[]> inputMap)
    {
        if (inputMap == null)
        {
            return new HashMap<String, String>();
        }
        Map<String, String> map = new HashMap<String, String>();
        for (Entry<String, String[]> entry : inputMap.entrySet())
        {
            if (entry.getValue()[0] == null)
            {
                map.put(entry.getKey(), StringPool.BLANK);
            }
            else
            {
                map.put(entry.getKey(), entry.getValue()[0]);
            }
        }
        return map;
    }


    public String convertBytesToGB_MB_KB(double total)
    {
        StringBuffer strBuffer = new StringBuffer();
        if (total >= 1024 * 1024 * 1024)
        {
            strBuffer.append((int) (total / (1024 * 1024 * 1024)) + " GB ");
            total = total % (1024 * 1024 * 1024);
        }
        if (total > 0)
        {
            strBuffer.append((int) (total / (1024 * 1024)) + " MB ");
            total = total % (1024 * 1024);
        }
        if (total > 0)
        {
            strBuffer.append((int) (total / (1024)) + " KB ");
        }
        if (strBuffer.toString().equals(""))
        {
            return "0 KB";
        }
        return strBuffer.toString();
    }


    public String convertSecondsToDays_Hrs_Min(double seconds)
    {
        StringBuffer strBuffer = new StringBuffer();
        if (seconds >= 60 * 60 * 24)
        {
            strBuffer.append((int) (seconds / (60 * 60 * 24)) + "D ");
            seconds = seconds % (60 * 60 * 24);
        }
        if (seconds >= 60 * 60)
        {
            strBuffer.append((int) (seconds / (60 * 60)) + "H ");
            seconds = seconds % (60 * 60);
        }
        if (seconds >= 60)
        {
            strBuffer.append((int) (seconds / (60)) + "M ");
            seconds = seconds % (60);
        }
        if (seconds > 0)
        {
            strBuffer.append((int) (seconds) + "S ");
        }
        if (strBuffer.toString().equals(""))
        {
            return "0S";
        }
        return strBuffer.toString();
    }


    /**
     * Returns the user locale.
     *
     * @return the user locale
     */
    public static Locale getUserLocale()
    {
        long userId = ServiceContextThreadLocal.getServiceContext().getUserId();
        try
        {
            // TODO : Handle default user
            User user = UserLocalServiceUtil.getUser(userId);
            return user.getLocale();
        }
        catch (PortalException e)
        {
            // e.printStackTrace();
        }
        return Locale.getDefault();
    }


    /**
     * 
     * @param min
     * @param max
     * @return the Random number with in provided Range in the form of Integer
     */
    public static int getRandomNumberInRange(int min, int max)
    {
        Random randomNumber = new Random();
        return randomNumber.ints(min, (max + 1)).limit(1).findFirst().getAsInt();
    }


    /**
     * configuring expiry time and converting
     * 
     * @param otpExpiry
     * @return
     */
    public static String convertTimeFormate(int otpExpiry)
    {
        String time = "";
        int minuts = otpExpiry / 60;
        int seconds = otpExpiry % 60;
        if (minuts != 0)
        {
            time = minuts + " min ";
        }
        if (seconds != 0)
        {
            time = time + seconds + " sec";
        }
        return time;
    }


    public String getPasswordPattern(String parameter)
    {
        String pattern = ConfUtil.getInstance().getKeyValue("CustomConfiguration", parameter, "Message.properties");
        logger.trace("pattern : " + pattern);
        return pattern;
    }


    public static boolean validIP(String ip)
    {
        try
        {
            if (ip == null || ip.isEmpty())
            {
                return false;
            }
            String[] parts = ip.split("\\.");
            if (parts.length != 4)
            {
                return false;
            }
            for (String s : parts)
            {
                int i = Integer.parseInt(s);
                if ((i < 0) || (i > 255))
                {
                    return false;
                }
            }
            return true;
        }
        catch (NumberFormatException nfe)
        {
            return false;
        }
    }


    // AAA-818 : Etisalat: GET Online Session based on UserIp(3 OCTETS)
    public static boolean valid3OctetIP(String ip)
    {
        try
        {
            if (ip == null || ip.isEmpty())
            {
                return false;
            }
            String[] parts = ip.split("\\.");
            if (parts.length != 3)
            {
                return false;
            }
            for (String s : parts)
            {
                int i = Integer.parseInt(s);
                if ((i < 0) || (i > 255))
                {
                    return false;
                }
            }
            return true;
        }
        catch (NumberFormatException nfe)
        {
            return false;
        }
    }


    /**
     * Description checks input string is valid Amount or not.
     * 
     * @return String return boolean value.
     * @author author : Amit Dharpawar Date : 16 Jan 2012
     */
    public boolean isVallidNumber(String input)
    {
        try
        {
            Long.parseLong(input);
            return true;
        }
        catch (NumberFormatException e)
        {
            // s is not numeric
            return false;
        }
    }


    public long ipToLong(String ipadreess1)
    {
        String addresType = getIpAddressType(ipadreess1);
        String[] splitContent = null;
        if (addresType != null)
        {
            if (addresType.equals(IP4STRING))
            {
                splitContent = ipadreess1.split("\\.");
            }
            else
            {
                splitContent = ipadreess1.split("\\:");
            }
            int ipaddress = 0;
            for (int index = 0; index < splitContent.length - 1; index++)
            {
                if (Integer.parseInt(splitContent[index]) <= 255 && Integer.parseInt(splitContent[index]) >= 0)
                {
                    ipaddress = (ipaddress | Integer.parseInt(splitContent[index])) << 8;
                }
            }
            logger.info("check ipaddress " + ipaddress);
            if (ipaddress < 0)
            {
                return Integer.toUnsignedLong(ipaddress | Integer.parseInt(splitContent[splitContent.length - 1]));
            }
            return ipaddress | Integer.parseInt(splitContent[splitContent.length - 1]);
        }
        return -11;
    }


    public static String getRPTFileExtension()
    {
        return Objects.requireNonNullElse(ConfUtil.getInstance().getKeyValue("BirtReport", "InvoiceType", ""), "pdf");
    }
}
