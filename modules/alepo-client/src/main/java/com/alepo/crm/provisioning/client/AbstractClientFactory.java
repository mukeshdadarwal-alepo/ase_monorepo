package com.alepo.crm.provisioning.client;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;


/**
 * The AbstractClientFactory class, provides a template for creating families of related
 * or dependent objects without specifying their concrete classes.
 * 
 * This abstract class defines methods for creating various types of client objects.
 * Concrete factories will extend this class and implement these methods to generate
 * objects of specific classes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public abstract class AbstractClientFactory
{

    Log logger = LogFactoryUtil.getLog(AbstractClientFactory.class);


    /**
     * Formats a date string from one format to another. This method is used to convert
     * date strings between different formats. It takes the original date string and the
     * desired input and output formats to return the reformatted date string.
     *
     * @param originalDate The date string to be formatted.
     * @param inputFormat The current format of the date string.
     * @param outputDateFormat The desired format to which the date string should be
     *            converted.
     * @return The newly formatted date string.
     *
     * @AIGeneratedComment.
     */
    public String formatDate(String originalDate, String inputFormat, String outputDateFormat)
    {
        try
        {
            SimpleDateFormat inDf = new SimpleDateFormat(inputFormat);
            SimpleDateFormat df = new SimpleDateFormat(outputDateFormat);
            return df.format(inDf.parse(originalDate));
        }
        catch (Exception e)
        {
            logger.error(e);
            return originalDate;
        }
    }


    /**
     * Converts a dotted string format IP address to its long representation. This method
     * is used for transforming an IPv4 address in its conventional dot-decimal notation
     * into a string that represents its corresponding long integer value.
     *
     * @param ipAddress The IPv4 address in dot-decimal notation.
     * @return The string representation of the IP address as a long integer.
     *
     * @AIGeneratedComment.
     */
    public String convertIPToLong(String ipAddress)
    {
        try
        {
            int ipaddress = 0;
            int index = 0;
            String[] splitContent = null;
            splitContent = ipAddress.split("\\.");
            for (index = 0; index < (splitContent.length - 1); index++)
            {
                if (Integer.parseInt(splitContent[index]) <= 255 && Integer.parseInt(splitContent[index]) >= 0)
                    ipaddress = (ipaddress | Integer.parseInt(splitContent[index])) << 8;
            }
            ipaddress = (ipaddress | Integer.parseInt(splitContent[index]));
            return String.valueOf(ipaddress);
        }
        catch (NumberFormatException e)
        {
            logger.debug(e);
            return String.valueOf(0);
        }
        catch (Exception e)
        {
            logger.debug(e);
            return String.valueOf(-11);
        }
    }


    /**
     * Converts a long representation of an IP address to its dotted string format. This
     * method takes a string that represents a long integer (the IP in its numeric form)
     * and converts it to a human-readable IPv4 address in the standard dot-decimal
     * notation.
     *
     * @param longIPAddress The string representation of the long integer IP address.
     * @return The dotted string format of the IPv4 address.
     *
     * @AIGeneratedComment.
     */
    public String convertLongToIP(String longIPAddress)
    {
        try
        {
            long newIp = 0;
            String[] newtext = new String[4];
            for (int i = 0; i < 4; i++)
            {
                newIp = Long.parseLong(longIPAddress) >> (i * 8);
                newIp = newIp & 255;
                newtext[i] = String.valueOf(newIp);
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
            return "";
        }
    }
}
