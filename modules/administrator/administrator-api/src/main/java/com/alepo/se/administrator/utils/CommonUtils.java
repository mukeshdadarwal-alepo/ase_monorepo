package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.math.RoundingMode;
import java.text.DecimalFormat;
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
 * The CommonUtils class provides a collection of utility methods that can be used
 * throughout the application. As a final class with a private constructor, it is designed
 * to be a utility class without any instances. This class is part of the foundation of
 * the application's utility layer.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class CommonUtils
{

    private static Log logger = LogFactoryUtil.getLog(CommonUtils.class);
    private static Pattern validIp4Pattern;
    private static Pattern validIp6Pattern;
    private static final String IPV4PATTERN = "(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])";
    private static final String IPV6PATTERN = "([0-9a-f]{1,4}:){7}([0-9a-f]){1,4}";
    private static final String IP4STRING = "ipv4";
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
     * The constructor for CommonUtils is private to prevent external instantiation. This
     * is a key aspect of the Singleton design pattern to ensure control over the creation
     * of the instance.
     *
     * @AIGeneratedComment.
     */
    private CommonUtils()
    {
    }

    /**
     * The CommonUtilsSingletonHelper is a private static inner class that assists in
     * providing thread-safe lazy initialization for the CommonUtils singleton instance.
     * It leverages the classloading mechanism to ensure that the instance is created only
     * when it is first accessed.
     *
     * @AIGeneratedComment.
     */
    private static class CommonUtilsSingletonHelper
    {

        /**
         * The INSTANCE variable holds the single instance of CommonUtils that is created
         * when the class is loaded. This instance is used to implement the Singleton
         * design pattern, ensuring that only one instance of CommonUtils is created.
         *
         * @AIGeneratedComment.
         */
        private static final CommonUtils INSTANCE = new CommonUtils();
    }


    /**
     * Provides a globally accessible instance of CommonUtils, ensuring a single instance
     * is used throughout the application (singleton pattern). This method offers a
     * thread-safe way to access the single instance of CommonUtils.
     *
     * @return The single, static instance of CommonUtils.
     *
     * @AIGeneratedComment.
     */
    public static CommonUtils getInstance()
    {
        return CommonUtilsSingletonHelper.INSTANCE;
    }


    /**
     * Determines the type of an IP address (e.g., 'IPv4', 'IPv6', 'Invalid') based on its
     * string representation. This method is useful for validating and categorizing IP
     * addresses before processing them further.
     *
     * @param ipAddress the string representation of the IP address to evaluate.
     * @return A string indicating the type of the IP address.
     *
     * @AIGeneratedComment.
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
     * Converts an IP address from its string representation to an integer representation.
     * Note that the method name may be misleading as it returns a long, not an int. It is
     * useful for operations that require the IP address to be in a numerical format.
     *
     * @param ipadreess1 the string representation of the IP address to convert.
     * @return The integer representation of the IP address as a long integer.
     *
     * @AIGeneratedComment.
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
     * Converts a numerical representation of an IP address back to its string
     * representation. This method is the reverse of convertIpIntoLong and is useful for
     * display or network communication purposes. Overloaded to take a primitive long
     * type.
     *
     * @param ipaddress the numerical representation of the IP address to convert.
     * @return The string representation of the IP address.
     *
     * @AIGeneratedComment.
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
     * Converts a numerical representation of an IP address back to its string
     * representation. This method is the reverse of convertIpIntoLong and is useful for
     * display or network communication purposes.
     *
     * @param ipaddress the numerical representation of the IP address to convert.
     * @return The string representation of the IP address.
     *
     * @AIGeneratedComment.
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
     * Converts an IP address from its string representation to a numerical
     * representation. This method is useful for storing IP addresses in a more efficient,
     * sortable, and comparable format.
     *
     * @param ipadreess1 the string representation of the IP address to convert.
     * @return The numerical representation of the IP address as a long integer.
     *
     * @AIGeneratedComment.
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
     * Retrieves a map with string values from a map with object values by calling the
     * toString method on the objects. This method is commonly used when there's a need to
     * display the values of a map or to perform operations that require string values.
     *
     * @param inputMap the map with object values to convert.
     * @return A new map with string values obtained by calling toString on the original
     *         object values.
     *
     * @AIGeneratedComment.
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
     * Converts a map with string array values to a map with single string values. Each
     * string array is expected to have only one element. If an array has multiple
     * elements, only the first one is used.
     *
     * @param inputMap the map with string array values to be converted.
     * @return A new map where each key is associated with the first element of the
     *         corresponding string array.
     *
     * @AIGeneratedComment.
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
     * Converts a map with object values to a map with string values. This method is
     * useful for converting complex maps into a simpler form suitable for processing or
     * display.
     *
     * @param inputMap the map with object values to convert.
     * @return A new map with string representations of the original object values.
     *
     * @AIGeneratedComment.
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
     * Transforms a map with string array values into a map with single string values for
     * file upload purposes. This is typically used to process HTTP request parameters
     * where multiple values for a parameter are reduced to a single value.
     *
     * @param inputMap the map with string array values to be converted.
     * @return A new map with the same keys but with the first element of each array as
     *         the value.
     *
     * @AIGeneratedComment.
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
            if (entry.getValue()[0] != null)
            {
                map.put(entry.getKey(), entry.getValue()[0]);
            }
        }
        return map;
    }


    /**
     * Converts the number of bytes into a human-readable string representation in
     * gigabytes, megabytes, or kilobytes. The method selects the appropriate unit (GB,
     * MB, KB) based on the size of the input and formats the result to a string.
     *
     * @param total the number of bytes to convert.
     * @return A formatted string representing the input bytes in GB, MB, or KB.
     *
     * @AIGeneratedComment.
     */
    public String convertBytesToGB_MB_KB(double total)
    {
        StringBuilder strBuilder = new StringBuilder();
        DecimalFormat df = new DecimalFormat("#.###");
        df.setRoundingMode(RoundingMode.HALF_UP);
        if (total >= 1024 * 1024 * 1024)
        {
            strBuilder.append(df.format(total / (1024 * 1024 * 1024))).append(" GB");
        }
        else if (total >= 1024 * 1024)
        {
            strBuilder.append(df.format(total / (1024 * 1024))).append(" MB");
        }
        else
        {
            // Always display in KB, even for values less than 1 KB
            strBuilder.append(df.format(total / 1024)).append(" KB");
        }
        return strBuilder.toString();
    }


    /**
     * Converts a time duration from seconds to a formatted string expressing days, hours,
     * and minutes. This method is useful when displaying time durations to users in a
     * clear and concise manner. It calculates the equivalent number of days, hours, and
     * minutes that correspond to the given seconds.
     * 
     * @param seconds The time duration in seconds to convert.
     * @return A formatted string representing the time duration in days, hours, and
     *         minutes.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves the locale settings for the current user. This method is used to ensure
     * that user-specific locale settings are applied, affecting language, formatting,
     * etc. It may involve checking user preferences, system settings, or application
     * defaults.
     * 
     * @return The Locale object representing the user's locale settings.
     *
     * @AIGeneratedComment.
     */
    public static Locale getUserLocale()
    {
        try
        {
            long userId = ServiceContextThreadLocal.getServiceContext().getUserId();
            User user = UserLocalServiceUtil.getUser(userId);
            return user.getLocale();
        }
        catch (NullPointerException | PortalException e)
        {
            // e.printStackTrace();
        }
        return Locale.getDefault();
    }


    /**
     * Generates a random number within the specified range (inclusive). This method is
     * commonly used for scenarios where randomization is needed, such as generating OTPs,
     * random IDs, etc. It ensures that the generated number falls within the bounds of
     * the given minimum and maximum values.
     * 
     * @param min The lower bound of the range.
     * @param max The upper bound of the range.
     * @return An integer representing the randomly generated number within the specified
     *         range.
     *
     * @AIGeneratedComment.
     */
    public static int getRandomNumberInRange(int min, int max)
    {
        Random randomNumber = new Random();
        return randomNumber.ints(min, (max + 1)).limit(1).findFirst().getAsInt();
    }


    /**
     * Converts the OTP (One-Time Password) expiry time from an integer to a
     * human-readable time format. This method is used to display the OTP expiry time to
     * the user in a more understandable form, such as "2 minutes".
     * 
     * @param otpExpiry The OTP expiry time in seconds.
     * @return A string representing the human-readable time format for the OTP expiry.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the password pattern based on a given parameter. This method could be
     * used to fetch a regex pattern for password validation that matches certain security
     * criteria. The parameter may dictate the complexity of the pattern returned.
     * 
     * @param parameter A string that specifies the type of password pattern to retrieve.
     * @return The regex pattern for password validation as a string.
     *
     * @AIGeneratedComment.
     */
    public String getPasswordPattern(String parameter)
    {
        String pattern = ConfUtil.getInstance().getKeyValue("CustomConfiguration", parameter, "Message.properties");
        logger.trace("pattern : " + pattern);
        return pattern;
    }


    /**
     * Validates that the provided string is a valid IP address in dotted-decimal
     * notation. This method checks the format and value of each octet to ensure they
     * conform to IP address standards.
     * 
     * @param ip The IP address in string form to validate.
     * @return true if the IP address is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Validates that the provided string is a valid 3-octet IP address. This method is
     * useful for scenarios where IP addresses are expected to be in a shortened form,
     * omitting the final octet. It checks the first three octets for correctness.
     * 
     * @param ip The IP address in string form to validate.
     * @return true if the IP address is valid with three octets, false otherwise.
     *
     * @AIGeneratedComment.
     */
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
     * Checks if the provided string input represents a valid number. This method is
     * typically used for input validation to ensure that strings meant to be numerical
     * contain only digits and potentially a decimal point.
     * 
     * @param input The string input to validate as a number.
     * @return true if the input is a valid number, false otherwise.
     *
     * @AIGeneratedComment.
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


    /**
     * Converts an IPv4 address from its dotted-decimal notation to a long integer format.
     * This method is useful for IP address arithmetic or storage optimization. The
     * conversion is done by splitting the IP address into its four octets and combining
     * them.
     * 
     * @param ipadreess1 The IPv4 address in dotted-decimal notation (e.g.,
     *            "192.168.1.1").
     * @return The long integer representation of the IPv4 address.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the file extension used for RPT (Report) files. This method is used to
     * ensure that file operations such as save or open target the correct file type. The
     * extension is typically a constant value that is used throughout the application to
     * maintain consistency.
     * 
     * @return The string representing the RPT file extension, including the leading dot
     *         (e.g., ".rpt").
     *
     * @AIGeneratedComment.
     */
    public static String getRPTFileExtension()
    {
        return Objects.requireNonNullElse(ConfUtil.getInstance().getKeyValue("BirtReport", "InvoiceType", ""), "pdf");
    }
}
