package com.alepo.crm.provisioning.client;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;


public abstract class AbstractClientFactory
{

    Log logger = LogFactoryUtil.getLog(AbstractClientFactory.class);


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
