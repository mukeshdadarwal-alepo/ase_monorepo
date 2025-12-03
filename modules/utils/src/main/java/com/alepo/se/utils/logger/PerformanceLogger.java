package com.alepo.se.utils.logger;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The PerformanceLogger class is responsible for logging performance metrics of system
 * operations.
 *
 * It provides several overloaded methods to log various levels of detail about command
 * execution times, return codes, and messages. This helps in monitoring and debugging the
 * performance of the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PerformanceLogger
{

    private static Log logger_ = LogFactoryUtil.getLog(PerformanceLogger.class);


    /**
     * Logs the processing time for operations within the specified class. This is the
     * most basic form of performance logging provided by this class, focusing on the
     * duration of processing.
     *
     * @param className The class in which the operation is executed.
     * @param processingTime The time taken to process the operation in milliseconds.
     *
     * @AIGeneratedComment.
     */
    public static void logPerformance(Class<?> className, long processingTime)
    {
        try
        {
            StringBuilder msg = new StringBuilder(100);
            msg.append("[Class=").append(className.getSimpleName())
               .append("] -  Total Processing Time:").append(processingTime).append(" ms.");
            logger_.info(msg.toString());
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while logging output: " + e.getMessage(), e);
        }
    }


    /**
     * Logs the processing time for a given command executed within the specified class.
     * This method is a simplified version focusing solely on the time aspect of
     * performance monitoring.
     *
     * @param className The class in which the command is executed.
     * @param commandName The name of the command being logged.
     * @param processingTime The time taken to process the command in milliseconds.
     *
     * @AIGeneratedComment.
     */
    public static void logPerformance(Class<?> className, String commandName, long processingTime)
    {
        try
        {
            StringBuilder msg = new StringBuilder(150);
            msg.append("[Class=").append(className.getSimpleName())
               .append(", CommandName=").append(commandName)
               .append("] -  Total Processing Time:").append(processingTime).append(" ms.");
            logger_.info(msg.toString());
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while logging output: " + e.getMessage(), e);
        }
    }


    /**
     * Logs performance metrics for a given command executed within the specified class.
     * This overloaded method captures essential performance data including processing
     * time, return code, and return message.
     *
     * @param className The class in which the command is executed.
     * @param commandName The name of the command being logged.
     * @param processingTime The time taken to process the command in milliseconds.
     * @param returnCode The code indicating the result of the command execution.
     * @param returnMessage A message describing the outcome of the command execution.
     *
     * @AIGeneratedComment.
     */
    public static void logPerformance(Class<?> className, String commandName, long processingTime, long returnCode, String returnMessage)
    {
        try
        {
            StringBuilder msg = new StringBuilder(200);
            msg.append("[Class=").append(className.getSimpleName())
               .append(", CommandName=").append(commandName)
               .append(", ReturnCode=").append(returnCode)
               .append(", ReturnMessage=").append(returnMessage)
               .append("] -  Total Processing Time:").append(processingTime).append(" ms.");
            logger_.info(msg.toString());
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while logging output: " + e.getMessage(), e);
        }
    }


    /**
     * Logs performance metrics for a given command executed within the specified class.
     * This method includes user index, processing time, return code, return message, and
     * status key to provide detailed monitoring of the command execution.
     *
     * @param className The class in which the command is executed.
     * @param commandName The name of the command being logged.
     * @param userIndex The index or identifier of the user who initiated the command.
     * @param processingTime The time taken to process the command in milliseconds.
     * @param returnCode The code indicating the result of the command execution.
     * @param returnMessage A message describing the outcome of the command execution.
     * @param statusKey A key representing the status of the command execution for
     *            tracking purposes.
     *
     * @AIGeneratedComment.
     */
    public static void logPerformance(Class<?> className, String commandName, Object userIndex, long processingTime, long returnCode,
            String returnMessage, String statusKey)
    {
        try
        {
            // Use StringBuilder instead of StringBuffer for better performance
            StringBuilder buff = new StringBuilder(250);
            buff.append("Class=").append(className.getSimpleName())
                .append(", CommandName=").append(commandName);
            if (userIndex != null)
            {
                buff.append(", UserIndex=").append(userIndex);
            }
            buff.append(", ReturnCode=").append(returnCode)
                .append(", ReturnMessage=").append(returnMessage)
                .append(", StatusKey=").append(statusKey);
            
            StringBuilder msg = new StringBuilder(300);
            msg.append("[").append(buff).append("] -  Total Processing Time:")
               .append(processingTime).append(" ms.");
            logger_.info(msg.toString());
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while logging output: " + e.getMessage(), e);
        }
    }
}
