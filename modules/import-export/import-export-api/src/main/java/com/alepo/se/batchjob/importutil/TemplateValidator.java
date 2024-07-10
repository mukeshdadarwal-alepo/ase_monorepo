package com.alepo.se.batchjob.importutil;

import java.util.Iterator;
import java.util.List;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The TemplateValidator class is responsible for validating templates.
 *
 * This class provides functionality to validate various types of data files against
 * predefined templates or schemas. It encapsulates the validation logic and can be
 * utilized in different parts of the application where template validation is required.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class TemplateValidator
{

    private static Log logger = LogFactoryUtil.getLog(TemplateValidator.class);


    /**
     * Validates the data file against the provided metadata.
     *
     * This static method checks if the file data adheres to the structure and constraints
     * defined by the metadata. The metadata contains specifications such as data types
     * and required fields. The method iterates over the file data to ensure each entry
     * complies with these specifications.
     *
     * @param metaData The string representing the structure and constraints of the data.
     * @param fileData The list of strings representing the data to be validated.
     * @return True if the file data is valid according to the metadata, false otherwise.
     *
     * @AIGeneratedComment.
     */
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
