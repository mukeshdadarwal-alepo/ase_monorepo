package com.alepo.se.batchjob.importutil;

import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.model.BatchImportedRecords;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.batchjob.service.BatchImportedRecordsLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang.StringUtils;


/**
 * The StatusReporter class provides functionality to report the status of a batch import
 * operation. It implements the Runnable interface, allowing it to be run in a separate
 * thread. The class maintains counters for successful, failed, and total records
 * processed, and uses these to report on the progress and outcome of the import
 * operation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class StatusReporter implements Runnable
{

    /**
     * A thread-safe counter to keep track of the total number of records processed. It is
     * initialized to 0 and is incremented for each record that is attempted to be
     * imported, regardless of success or failure.
     *
     * @AIGeneratedComment.
     */
    private final AtomicInteger recordCount_ = new AtomicInteger(0);
    /**
     * A thread-safe counter to keep track of the number of failed import operations. It
     * is initialized to 0 and is incremented whenever an import operation fails.
     *
     * @AIGeneratedComment.
     */
    private final AtomicInteger failedCount_ = new AtomicInteger(0);
    /**
     * A thread-safe counter to keep track of the number of successful import operations.
     * It is initialized to 0 and is incremented as each record is successfully processed.
     *
     * @AIGeneratedComment.
     */
    private final AtomicInteger successCount_ = new AtomicInteger(0);
    private final Date startTime_;
    private final BatchImportData importData;


    /**
     * Constructs a new StatusReporter with the provided batch import data. The import
     * data is expected to contain information that the StatusReporter will use to report
     * on the status of the import operation.
     *
     * @param importData The batch import data containing information for status
     *            reporting.
     *
     * @AIGeneratedComment.
     */
    public StatusReporter(BatchImportData importData)
    {
        this.importData = importData;
        this.startTime_ = new Date();
    }


    /**
     * Executes the primary operation of the StatusReporter when run in a separate thread.
     * This method is the entry point for the Runnable interface and will typically report
     * or log the status of the import operation by examining the success, failure, and
     * total record counts maintained by this class.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        logStatus();
    }


    /**
     * Logs the current status of the application or a specific process.
     *
     * This method should capture the necessary details to reflect the current state for
     * monitoring or debugging purposes.
     *
     * @AIGeneratedComment.
     */
    public void logStatus()
    {
        try
        {
            Date current = new Date();
            long currentTPS = recordCount_.get();
            long elapsedTime = current.getTime() - startTime_.getTime();
            if (elapsedTime > 0)
            {
                try
                {
                    currentTPS = (failedCount_.get() + successCount_.get()) / ((current.getTime() - startTime_.getTime()) / 1000);
                }
                catch (Exception ex)
                {
                    currentTPS = 0;
                }
            }
            /**
             * Initializes a StringBuilder with a specific capacity of 345 characters.
             *
             * This may be used when constructing strings that are intermediate in size
             * and when the capacity is known to optimize memory usage.
             *
             * @AIGeneratedComment.
             */
            StringBuilder builder = new StringBuilder(345);
            builder.append("\n-------------------------------------------------------------------\nBatch Import Id    : ");
            builder.append(importData.getBatchImportLogObj().getBatchImportLogIndex());
            builder.append("\nAPI Command        : ").append(importData.getCommandName());
            builder.append("\nStart Time         : ").append(startTime_);
            builder.append("\nCurrent Time       : ").append(current);
            builder.append("\nPending Queue Size : ").append(recordCount_.get() - (failedCount_.get() + successCount_.get()));
            builder.append("\nSuccess Count      : ").append(successCount_);
            builder.append("\nFailed Count       : ").append(failedCount_);
            builder.append("\nCurrent TPS        : ").append(currentTPS);
            builder.append("\nProcessing Time    : ").append(getDurationBreakdown(current.getTime() - startTime_.getTime()));
            builder.append("\n-------------------------------------------------------------------");
            /**
             * Initializes a StringBuilder with a specific capacity of 740 characters.
             *
             * This is typically used for constructing database update queries or
             * statements that are expected to be large in size.
             *
             * @AIGeneratedComment.
             */
            StringBuilder dbUpdateBuf = new StringBuilder(740);
            dbUpdateBuf.append("<table class='statusTable taglib-search-iterator'>");
            dbUpdateBuf.append("<tr><td  class='statusLabel'>Command        </td><td class='statusval'> ");
            dbUpdateBuf.append(importData.getCommandName() + "</td></tr>");
            dbUpdateBuf.append("<tr><td  class='statusLabel'>Start Time         </td><td class='statusval'> " + startTime_ + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Current Time       </td><td class='statusval'> " + current + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Pending Queue Size </td><td class='statusval'> "
                    + (recordCount_.get() - (failedCount_.get() + successCount_.get())) + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Success Count      </td><td class='statusval'> " + successCount_ + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Failed Count       </td><td class='statusval'> " + failedCount_ + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Current TPS        </td><td class='statusval'> " + currentTPS + "</td></tr>");
            dbUpdateBuf.append("<tr><td class='statusLabel'>Processing Time    </td><td class='statusval'> "
                    + getDurationBreakdown(current.getTime() - startTime_.getTime()) + "</td></tr>");
            dbUpdateBuf.append("</table>");
            BatchImportLogs batchImportLogObj = importData.getBatchImportLogObj();
            batchImportLogObj.setImportInfo(dbUpdateBuf.toString());
            BatchImportLogsLocalServiceUtil.updateBatchImportLogs(batchImportLogObj);
        }
        catch (Exception e)
        {
            // logger.error(e);
        }
    }


    /**
     * Logs a generic record with no specific information.
     *
     * This method might be used to log a simple occurrence or event without additional
     * data.
     *
     * @AIGeneratedComment.
     */
    public void logRecord()
    {
        recordCount_.incrementAndGet();
    }


    /**
     * Logs a success event with a dataset indicating the successful operation.
     *
     * @param dataset An array of strings with data pertinent to the success event.
     *
     * @AIGeneratedComment.
     */
    public void logSuccess(String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        // successlogger_.debug(recordData);
        successCount_.incrementAndGet();
        logRecord(0, "Imported successfully", recordData);
    }


    /**
     * Logs a success event with a specific error code, error message, and a dataset
     * indicating the successful operation.
     *
     * @param errorCode The error code that might correspond to a success type.
     * @param errorMsg A message that might give additional context about the success.
     * @param dataset An array of strings with data pertinent to the success event.
     *
     * @AIGeneratedComment.
     */
    public void logSuccess(long errorCode, String errorMsg, String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        // successlogger_.debug(recordData);
        successCount_.incrementAndGet();
        logRecord(errorCode, errorMsg, recordData);
    }


    /**
     * Logs a failure event containing an error code, error message, and a dataset related
     * to the event.
     *
     * @param errorCode The error code indicating the type of failure.
     * @param errorMsg The message describing the failure.
     * @param dataset An array of strings containing data related to the failure event.
     *
     * @AIGeneratedComment.
     */
    public void logFailure(long errorCode, String errorMsg, String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        // failureLogger_.fatal(recordData);
        failedCount_.incrementAndGet();
        logRecord(errorCode, errorMsg, recordData);
    }


    /**
     * Logs a record with an error code, error message, and additional record data.
     *
     * @param errorCode The error code associated with the record.
     * @param errorMsg The error message detailing the issue.
     * @param recordData Additional data relevant to the record being logged.
     *
     * @AIGeneratedComment.
     */
    private void logRecord(long errorCode, String errorMsg, String recordData)
    {
        try
        {
            BatchImportedRecords record = BatchImportedRecordsLocalServiceUtil
                    .createBatchImportedRecords(CounterLocalServiceUtil.increment(BatchImportedRecords.class.getName()));
            record.setErrorCode(String.valueOf(errorCode));
            record.setErrorMessage(errorMsg);
            record.setRecordData(recordData);
            record.setBatchImportLogIndex(importData.getBatchImportLogObj().getBatchImportLogIndex());
            BatchImportedRecordsLocalServiceUtil.addBatchImportedRecords(record);
        }
        catch (Exception ex)
        {
            // logger.error(ex);
        }
    }


    /**
     * Converts a duration in milliseconds to a human-readable breakdown of hours,
     * minutes, seconds, and milliseconds.
     *
     * @param millis The duration in milliseconds to convert.
     * @return A string representing the duration broken down into larger time units.
     *
     * @AIGeneratedComment.
     */
    private String getDurationBreakdown(long millis)
    {
        long resultMillis = millis;
        if (resultMillis < 0)
        {
            resultMillis = 1;
        }
        long days = TimeUnit.MILLISECONDS.toDays(resultMillis);
        resultMillis -= TimeUnit.DAYS.toMillis(days);
        long hours = TimeUnit.MILLISECONDS.toHours(resultMillis);
        resultMillis -= TimeUnit.HOURS.toMillis(hours);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(resultMillis);
        resultMillis -= TimeUnit.MINUTES.toMillis(minutes);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(resultMillis);
        /**
         * Initializes a StringBuilder with a specific capacity of 41 characters.
         *
         * This is typically used to construct a string efficiently when the exact size is
         * known in advance to avoid resizing.
         *
         * @AIGeneratedComment.
         */
        StringBuilder sb = new StringBuilder(41);
        if (days > 0)
        {
            sb.append(days);
            if (days > 1)
            {
                sb.append(" Days ");
            }
            else
            {
                sb.append(" Day ");
            }
        }
        if (hours > 0)
        {
            sb.append(hours);
            if (hours > 1)
            {
                sb.append(" Hours ");
            }
            else
            {
                sb.append(" Hour ");
            }
        }
        if (minutes > 0)
        {
            sb.append(minutes);
            sb.append(" Minutes ");
        }
        if (seconds > 0)
        {
            sb.append(seconds);
            sb.append(" Seconds");
        }
        if (StringUtils.isEmpty(sb.toString()))
        {
            sb.append(resultMillis);
            sb.append(" MilliSeconds");
        }
        return sb.toString();
    }
}
