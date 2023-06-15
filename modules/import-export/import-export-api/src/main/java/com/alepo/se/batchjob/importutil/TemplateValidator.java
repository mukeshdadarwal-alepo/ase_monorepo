package com.alepo.se.batchjob.importutil;

import java.util.Iterator;
import java.util.List;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class TemplateValidator
{

    private static Log logger = LogFactoryUtil.getLog(TemplateValidator.class);


    public static boolean validateDataFile(String metaData, List<String> fileData)
    {
        boolean returnValue = false;
        try
        {
            String[] metaColumns = metaData.split("\\,", -1);
            logger.debug("Meta Columns Length : " + metaColumns.length);
            for (Iterator iterator = fileData.iterator(); iterator.hasNext();)
            {
                String dataFile = (String) iterator.next();
                String[] dataToWrite = dataFile.split("\\,", -1);
                logger.debug("Data Values Length : " + dataToWrite.length);
                if ((metaColumns.length) == dataToWrite.length)
                {
                    returnValue = true;
                }
                else
                {
                    return false;
                }
            }
        }
        catch (Exception e)
        {
            logger.debug(e);
            logger.error(e);
            logger.warn(e.getMessage());
        }
        return returnValue;
    }
}
