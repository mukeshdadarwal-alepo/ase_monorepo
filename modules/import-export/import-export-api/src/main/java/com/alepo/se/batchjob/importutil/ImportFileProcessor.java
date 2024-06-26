/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil;

import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.CommonUtils;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang.StringUtils;


/**
 * The class ImportFileProcessor contains methods to import the data file and access the
 * data.
 */
public class ImportFileProcessor implements Runnable
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(ImportFileProcessor.class);
    /** The template data list_. */
    private List<String> templateDataList_ = new ArrayList<String>();
    /** The status reporter_. */
    private StatusReporter statusReporter_;
    /** The import data. */
    private BatchImportData importData;
    /** The is cancelled. */
    private volatile boolean isCancelled = false;
    /** The import executor. */
    ExecutorService importExecutor;
    /** The status executor. */
    ScheduledExecutorService statusExecutor = Executors.newSingleThreadScheduledExecutor();
    //
    UserThreadObject userThreadObject;
    private static final String START_IP = "StartIp";
    private static final String END_IP = "EndIp";
    private static final String IP = "Ip";
    private static final String DEFAULT_GATEWAY = "DefaultGateway";


    /**
     * Instantiates a new import file processor.
     *
     * @param data the data
     * @param companyId the company id
     */
    public ImportFileProcessor(BatchImportData data, UserThreadObject userThreadObject)
    {
        this.importData = data;
        importExecutor = Executors.newFixedThreadPool(importData.getNumberOfThreads());
        this.userThreadObject = userThreadObject;
    }


    /**
     * Cancels the import process.
     *
     * @throws Exception the exception
     */
    public void cancelImport() throws Exception
    {
        setCancelled(true);
        importExecutor.shutdownNow();
        statusExecutor.shutdownNow();
        logImportStatus(3, "Import Process Cancelled.");
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    public void run()
    {
        statusReporter_ = new StatusReporter(importData);
        String keyToOverride[] = importData.getOverrideValue() != null && StringUtils.isNotEmpty(importData.getOverrideValue())
                ? importData.getOverrideValue().split(":")
                : null;
        boolean isOverrideAllowed = keyToOverride != null && keyToOverride.length == 2;
        int overridePosition = -1;
        statusExecutor.scheduleAtFixedRate(statusReporter_, 10, 5, TimeUnit.SECONDS);
        logger_.info("Import Executor Initialized with [" + importData.getNumberOfThreads() + "] threads. Also statusExecutor Initialized");
        List<Integer> ipColumnIndices = new ArrayList<>();
        try
        {
            BatchImportLogs batchImportLogObj = importData.getBatchImportLogObj();
            batchImportLogObj.setStatus(1);
            batchImportLogObj.setImportInfo("Import Started");
            BatchImportLogsLocalServiceUtil.updateBatchImportLogs(batchImportLogObj);
            if (importData.getImportFile().exists())
            {
                FileInputStream fileInputStream = new FileInputStream(importData.getImportFile());
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                boolean first = true;
                BufferedReader br = new BufferedReader(new InputStreamReader(dataInputStream, Charset.defaultCharset()));
                String line = null;
                String delimiter = ConfUtil.getInstance().getKeyValue("[ImportTemplates]", "Delimiter", "admin.conf");
                while ((line = br.readLine()) != null)
                {
                    if (!isCancelled())
                    {
                        if (first)
                        {
                            first = false;
                            int index = 0;
                            String[] columns = line.split("\\|", -1);
                            for (String str : columns)
                            {
                                String item = str.replace("@", "").trim();
                                if (START_IP.equalsIgnoreCase(item) || END_IP.equalsIgnoreCase(item)
                                        || IP.equalsIgnoreCase(item) || DEFAULT_GATEWAY.equalsIgnoreCase(item)) {
                                    ipColumnIndices.add(index);
                                }
                                if (isOverrideAllowed && item.equals(keyToOverride[0]))
                                {
                                    logger_.info("Import override match found at " + templateDataList_.size());
                                    overridePosition = templateDataList_.size();
                                }
                                templateDataList_.add(item);
                                index++;
                            }
                            if (isOverrideAllowed && overridePosition == -1)
                            {
                                templateDataList_.add(keyToOverride[0]);
                            }
                            logger_.info("Import Header [" + templateDataList_ + "]");
                        }
                        else
                        {
                            if (isOverrideAllowed && overridePosition == -1)
                            {
                                if (line.endsWith("|"))
                                {
                                    line = line + keyToOverride[1];
                                }
                                else
                                {
                                    line = line + "|" + keyToOverride[1];
                                }
                            }
                            String[] columns = line.split("\\" + delimiter, -1);
                            if (isOverrideAllowed && overridePosition != -1)
                            {
                                columns[overridePosition] = keyToOverride[1];
                            }
                            statusReporter_.logRecord();
                            try
                            {
                                if (templateDataList_.size() != columns.length)
                                {
                                    throw new Exception("Template column size does not match with template data size.");
                                }
                                if (!ipColumnIndices.isEmpty()) {
                                    for (Integer columnIndex : ipColumnIndices) {
                                        columns[columnIndex] = convertIpAddressToString(columns[columnIndex]);
                                    }
                                }
                                Runnable execturorThread = new ImportExecutor(columns, importData.getCommandName(), this, this.userThreadObject);
                                importExecutor.execute(execturorThread);
                            }
                            catch (Exception e)
                            {
                                logger_.error(e);
                                statusReporter_.logFailure(997, e.getMessage(), columns);
                            }
                        }
                    }
                    else
                    {
                        break;
                    }
                }
                br.close();
                logger_.info("Import File successfully read!!!");
                importExecutor.shutdown();
                importExecutor.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
                statusReporter_.run();
                statusExecutor.shutdownNow();
                if (!isCancelled())
                {
                    logger_.info("Import Process Completed. Shutting down the Service Executors");
                    triggerPostImportOperation(importData);
                    statusReporter_.logStatus();
                    logImportStatus(2, "Import Process Completed.");
                }
                else
                {
                    logger_.info("Import Process Cancelled. Shutting down the Service Executors");
                    statusReporter_.logStatus();
                    logImportStatus(3, "Import Process Cancelled.");
                }
                FileImporter.getInstance().removeImportJob(importData.getBatchImportLogObj().getBatchImportLogIndex());
            }
            else
            {
                logger_.error("File [" + importData.getImportFile().getAbsolutePath() + "].. Does not exists");
                throw new Exception("File [" + importData.getImportFile().getAbsolutePath() + "].. Does not exists");
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
            // log failure here...
            logImportStatus(5, e.getMessage());
        }
        finally
        {
            removeImportFile();
        }
    }


    /**
     * Removes the imported file.
     */
    private void removeImportFile()
    {
        try
        {
            boolean flag = this.importData.getImportFile().delete();
            if (flag)
            {
                logger_.info("Import file deleted : " + this.importData.getImportFile().getAbsolutePath());
            }
            else
            {
                logger_.info("Import file Not deleted : " + this.importData.getImportFile().getAbsolutePath());
            }
        }
        catch (Exception ex)
        {
            logger_.info("Failed to delete import file : " + this.importData.getImportFile().getAbsolutePath());
            logger_.error(ex);
        }
    }


    /**
     * Logs the import status.
     *
     * @param status the status
     * @param importInfo the import info
     */
    private void logImportStatus(int status, String importInfo)
    {
        try
        {
            BatchImportLogs batchImportLogObj = importData.getBatchImportLogObj();
            batchImportLogObj.setStatus(status);
            /*
             * String importInfoCurrent =
             * GetterUtil.getString(batchImportLogObj.getImportInfo()); if
             * (!StringUtils.isEmpty(importInfo)) {
             * if(importInfoCurrent.equalsIgnoreCase(arg0)) importInfoCurrent = importInfo
             * + importInfoCurrent; batchImportLogObj.setImportInfo(importInfoCurrent); }
             */
            BatchImportLogsLocalServiceUtil.updateBatchImportLogs(batchImportLogObj);
        }
        catch (Exception ex)
        {
            logger_.error(ex);
        }
    }


    /**
     * Returns the import header.
     *
     * @return the import header
     */
    public List<String> getImportHeader()
    {
        return templateDataList_;
    }


    /**
     * Logs the success.
     *
     * @param dataset the dataset
     */
    public void logSuccess(String[] dataset)
    {
        statusReporter_.logSuccess(dataset);
    }


    /**
     * Logs the failure.
     *
     * @param errorCode the error code
     * @param errorMsg the error msg
     * @param dataset the dataset
     */
    public void logFailure(long errorCode, String errorMsg, String[] dataset)
    {
        logger_.error("Import Failed: " + errorCode + "," + errorMsg + "," + Arrays.toString(dataset));
        statusReporter_.logFailure(errorCode, errorMsg, dataset);
    }


    /**
     * Sets the cancel process.
     *
     * @param isCancelled the new cancelled
     */
    public void setCancelled(boolean isCancelled)
    {
        this.isCancelled = isCancelled;
    }


    /**
     * Checks whether the process is cancelled.
     *
     * @return true, if is cancelled
     */
    public boolean isCancelled()
    {
        return isCancelled;
    }


    /**
     * Logs the current import status.
     */
    public void logCurrentImportStatus()
    {
        statusReporter_.logStatus();
    }

    /**
     * Triggers post-import operations specified in the BatchImportData object.
     *
     * This method initializes a DelegateContext, sets the command name, and processes each post-import operation
     * listed in the import data. The operations are executed by the DelegateHandler, and any exceptions
     * encountered during the process are logged.
     *
     * @param importData The data object containing details about the import, including the command name and post-import operations.
     * @AIGeneratedComment.
     */
	private void triggerPostImportOperation(BatchImportData importData) {
		try {
			DelegateContext ctx = new DelegateContext();
			ctx.setValue("commandName", importData.getCommandName());
			String postImportOperationsRaw = importData.getPostImportOperation();

			if (postImportOperationsRaw != null && !postImportOperationsRaw.isEmpty()) {
				String[] postImportOperations = postImportOperationsRaw.split(",");

				for (String operation : postImportOperations) {
					ctx.setOperationCode(operation);
					DelegateResponse response = DelegateHandler.getInstance().process(ctx);
				}
			}
		} catch (Exception e) {
			logger_.error("An error occurred during post-import operation: " + e.getMessage());
            e.printStackTrace();
		}
	}

    /**
     * Converts the provided IP address string to its numerical representation.
     *
     * This method utilizes a utility method to convert the given IP address string into a numerical format. 
     * It catches any exceptions during the conversion process, logs an error message, and returns null if the conversion fails.
     *
     * @param ipAddress The IP address string to be converted.
     * @return The numerical representation of the IP address as a string, or null if the conversion fails.
     * @AIGeneratedComment.
     */
	private String convertIpAddressToString(String ipAddress) {
		try {
			String convertedIpAddress = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(ipAddress));
			return convertedIpAddress;
		} catch (Exception e) {
			logger_.error("Failed to convert IP address to long: " + e.getMessage());
			return null;
		}
	}
}
