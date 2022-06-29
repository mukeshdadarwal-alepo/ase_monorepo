/*
 * Alepo Copyright
 */
package com.alepo.product.importutil;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.alepo.product.ase.model.BatchImportLogs;
import com.alepo.product.ase.model.BatchImportedRecords;
import com.alepo.product.ase.service.BatchImportLogsLocalServiceUtil;
import com.alepo.product.ase.service.BatchImportedRecordsLocalServiceUtil;
import com.alepo.product.importutil.vo.BatchImportData;
import com.liferay.counter.service.CounterLocalServiceUtil;


// TODO: Auto-generated Javadoc
/**
 * The class StatusReporter is used to log status report of the import process.
 * 
 */
public class StatusReporter implements Runnable
{

    /** The successlogger_. */
    private final Logger successlogger_ = Logger.getLogger("SUCCESS_LOGGER");
    
    /** The failure logger_. */
    private final Logger failureLogger_ = Logger.getLogger("FAILURE_LOGGER");
    
    /** The logger. */
    private final Logger logger = Logger.getLogger(StatusReporter.class);
    
    /** The record count_. */
    private final AtomicInteger recordCount_ = new AtomicInteger(0);
    
    /** The failed count_. */
    private final AtomicInteger failedCount_ = new AtomicInteger(0);
    
    /** The success count_. */
    private final AtomicInteger successCount_ = new AtomicInteger(0);
    
    /** The start time_. */
    private final Date startTime_;
    
    /** The import data. */
    private final BatchImportData importData;


    /**
     * Instantiates a new status reporter. It will initialize from current start time.
     *
     * @param importData the import data
     */
    public StatusReporter(BatchImportData importData)
    {
        this.importData = importData;
        this.startTime_ = new Date();
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run()
    {
        logStatus();
    }


    /**
     * Logs the status in below format.
     * 
     * ------------------------------------------- Batch Import Id : API Command : Start
     * Time : Current Time : Pending Queue Size : Success Count : Failed Count : Current
     * TPS : Processing Time : -------------------------------------------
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
            logger.fatal(builder.toString());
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
            logger.error(e);
        }
    }


    /**
     * Logs the record.
     */
    public void logRecord()
    {
        recordCount_.incrementAndGet();
    }


    /**
     * Logs and maintains the success count.
     *
     * @param dataset the dataset
     */
    public void logSuccess(String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        successlogger_.debug(recordData);
        successCount_.incrementAndGet();
        logRecord(0, "Imported successfully", recordData);
    }

    public void logSuccess(long errorCode, String errorMsg,String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        successlogger_.debug(recordData);
        successCount_.incrementAndGet();
        logRecord(errorCode, errorMsg, recordData);
    }
    
    /**
     * Logs and maintains the failure count.
     *
     * @param errorCode the error code
     * @param errorMsg the error msg
     * @param dataset the dataset
     */
    public void logFailure(long errorCode, String errorMsg, String[] dataset)
    {
        String recordData = StringUtils.join(dataset, "|");
        failureLogger_.fatal(recordData);
        failedCount_.incrementAndGet();
        logRecord(errorCode, errorMsg, recordData);
    }


    /**
     * Logs the record.
     *
     * @param errorCode the error code
     * @param errorMsg the error msg
     * @param recordData the record data
     */
    private void logRecord(long errorCode, String errorMsg, String recordData)
    {
        try
        {
            BatchImportedRecords record = BatchImportedRecordsLocalServiceUtil.createBatchImportedRecords(CounterLocalServiceUtil
                    .increment(BatchImportedRecords.class.getName()));
            record.setErrorCode(String.valueOf(errorCode));
            record.setErrorMessage(errorMsg);
            record.setRecordData(recordData);
            record.setBatchImportLogIndex(importData.getBatchImportLogObj().getBatchImportLogIndex());
            BatchImportedRecordsLocalServiceUtil.addBatchImportedRecords(record);
        }
        catch (Exception ex)
        {
            logger.error(ex);
        }
    }


    /**
     * Returns the duration breakdown.
     *
     * @param millis the millis
     * @return the duration breakdown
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
