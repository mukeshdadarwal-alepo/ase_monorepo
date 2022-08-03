/*
 * Alepo Copyright
 */
package com.alepo.se.utils.logger;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The class PerformanceLogger is used to log the performance on the basis of input
 * parameters.
 */
public class PerformanceLogger
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(PerformanceLogger.class);


    /**
     * Logs the performance.
     * 
     * @param className the class name
     * @param processingTime the processing time
     */
    public static void logPerformance(Class<?> className, long processingTime)
    {
        try
        {
            logger_.info("[Class=" + className.getSimpleName() + "] -  Total Processing Time:" + processingTime + " ms.");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occured while logging output " + e.getMessage());
        }
    }


    /**
     * Logs the performance.
     * 
     * @param className the class name
     * @param commandName the command name
     * @param processingTime the processing time
     */
    public static void logPerformance(Class<?> className, String commandName, long processingTime)
    {
        try
        {
            logger_.info(
                    "[Class=" + className.getSimpleName() + ", CommandName=" + commandName + "] -  Total Processing Time:" + processingTime + " ms.");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occured while logging output" + e.getMessage());
        }
    }


    /**
     * Logs the performance.
     * 
     * @param className the class name
     * @param commandName the command name
     * @param processingTime the processing time
     * @param returnCode the return code
     * @param returnMessage the return message
     */
    public static void logPerformance(Class<?> className, String commandName, long processingTime, long returnCode, String returnMessage)
    {
        try
        {
            logger_.info("[Class=" + className.getSimpleName() + ", CommandName=" + commandName + ", ReturnCode=" + returnCode + ", ReturnMessage="
                    + returnMessage + "] -  Total Processing Time:" + processingTime + " ms.");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occured while logging output" + e.getMessage());
        }
    }


    /**
     * Logs the performance.
     * 
     * @param className the class name
     * @param commandName the command name
     * @param userIndex the user index
     * @param processingTime the processing time
     * @param returnCode the return code
     * @param returnMessage the return message
     */
    public static void logPerformance(Class<?> className, String commandName, Object userIndex, long processingTime, long returnCode,
            String returnMessage, String statusKey)
    {
        try
        {
            StringBuffer buff = new StringBuffer();
            buff.append("Class=" + className.getSimpleName());
            buff.append(", CommandName=" + commandName);
            if (userIndex != null)
            {
                buff.append(", UserIndex=" + userIndex);
            }
            buff.append(", ReturnCode=" + returnCode);
            buff.append(", ReturnMessage=" + returnMessage);
            buff.append(", StatusKey=" + statusKey);
            logger_.info("[" + buff.toString() + "] -  Total Processing Time:" + processingTime + " ms.");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occured while logging output" + e.getMessage());
        }
    }
}
