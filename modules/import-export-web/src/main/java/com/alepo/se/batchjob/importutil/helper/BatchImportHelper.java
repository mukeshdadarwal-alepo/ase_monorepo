/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil.helper;

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.rmi.dgc.VMID;
import java.util.Date;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;

import jakarta.xml.bind.DatatypeConverter;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.batchjob.importutil.FileImporter;
import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportFiles;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportFilesLocalServiceUtil;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.utils.CompressionUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class BatchImportHelper is used to generate and compile the batch import data while
 * performing the batch import operation.
 */
public final class BatchImportHelper
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(BatchImportHelper.class);
    /** The instance. */
    private static BatchImportHelper instance = new BatchImportHelper();
    /** The network identifier. */
    private String networkIdentifier;


    /**
     * Instantiates a new batch import helper.
     */
    private BatchImportHelper()
    {
        setNetWorkUUID(getNetworkUUID());
    }


    /**
     * Sets the network uuid.
     *
     * @param netWorkUUID the new net work uuid
     */
    public void setNetWorkUUID(String netWorkUUID)
    {
        this.networkIdentifier = netWorkUUID;
    }


    /**
     * Returns the single instance of batch import helper.
     *
     * @return single instance of BatchImportHelper
     */
    public static BatchImportHelper getInstance()
    {
        // TODO Auto-generated method stub
        return instance;
    }


    /**
     * Imports the batch data.
     *
     * @param data the data
     * @return the batch import logs
     * @throws AlepoCustomException the alepo custom exception
     */
    public BatchImportLogs importBatchImport(BatchImportData data) throws AlepoCustomException
    {
        try
        {
            logger.info("Starting import with data " + data.toString());
            // validate import file...
            long batchIndex = CounterLocalServiceUtil.increment(BatchImportLogs.class.getName());
            BatchImportLogs importObj = BatchImportLogsLocalServiceUtil.createBatchImportLogs(batchIndex);
            importObj.setIdentifier(networkIdentifier);
            importObj.setImportDate(new Date());
            importObj.setImportedBy(data.getImportedByUserId());
            importObj.setStatus(0);
            importObj.setNumOfThreads(data.getNumberOfThreads());
            importObj.setImportFileName(data.getFileName());
            importObj.setImportInfo("<table class='statusTable'><tr><td></td>Queued for import</td></table>");
            importObj = BatchImportLogsLocalServiceUtil.addBatchImportLogs(importObj);
            byte[] contents = CompressionUtils.compress(FileUtils.readFileToByteArray(data.getImportFile()));
            BatchImportFiles file = BatchImportFilesLocalServiceUtil.createBatchImportFiles(importObj.getBatchImportLogIndex());
            file.setImportFileContents(toHexString(contents));
            BatchImportFilesLocalServiceUtil.addBatchImportFiles(file);
            // start import here...
            data.setBatchImportLogObj(importObj);
            FileImporter.getInstance().startImport(data);
            return importObj;
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException("BatchImport", BasicErrorCodes.KEY_FAILED_TO_IMPORT, ex);
        }
    }


    /**
     * Returns the network uuid.
     *
     * @return the network uuid
     */
    public String getNetworkUUID()
    {
        VMID vmid = new VMID();
        logger.info("Java virtual machine id " + vmid.toString());
        if (vmid != null && !StringUtils.isEmpty(vmid.toString()))
        {
            return vmid.toString().split(":")[0];
        }
        try
        {
            return InetAddress.getLocalHost().toString();
        }
        catch (UnknownHostException e)
        {
            logger.trace(e.getMessage());
        }
        return "";
    }


    /**
     * Returns the hex string.
     *
     * @param array the array
     * @return the string
     */
    public static String toHexString(byte[] array)
    {
        return DatatypeConverter.printHexBinary(array);
    }


    /**
     * Returns the byte array.
     *
     * @param string the string
     * @return the byte[]
     */
    public static byte[] toByteArray(String string)
    {
        return DatatypeConverter.parseHexBinary(string);
    }


    /**
     * Creates the view file.
     *
     * @param importIndex the import index
     * @return the file
     * @throws Exception the exception
     */
    public File createViewFile(long importIndex) throws Exception
    {
        BatchImportLogs batchImportStatusObj = BatchImportLogsLocalServiceUtil.getBatchImportLogs(importIndex);
        BatchImportFiles file = BatchImportFilesLocalServiceUtil.getBatchImportFiles(importIndex);
        String fileLocation = System.getProperty("catalina.base") + File.separator + "temp" + File.separator;
        File tempFile = new File(fileLocation, batchImportStatusObj.getImportFileName());
        FileUtils.writeByteArrayToFile(tempFile, CompressionUtils.decompress(toByteArray(file.getImportFileContents())));
        return tempFile;
    }


    /**
     * Cancels the import.
     *
     * @param importIndex the import index
     * @throws Exception the exception
     */
    public void cancelImport(long importIndex) throws Exception
    {
        FileImporter.getInstance().cancelImport(importIndex);
    }


    /**
     * Cancels the pending import during shut down.
     */
    public void cancelImportsPendingInShutdown()
    {
        try
        {
            StringBuffer query = new StringBuffer(100);
            query.append("update  BatchImportLogs set status = 3 where Identifier ='" + getNetworkUUID() + "' and (status = 1 or status = 0) ");
            if (!FileImporter.getRunningJobs().isEmpty())
            {
                Set<Long> keySet = FileImporter.getRunningJobs().keySet();
                String[] runningArray = keySet.stream().map(String::valueOf).toArray(size -> new String[size]);
                String inString = StringUtils.join(runningArray, ",");
                String inStringJoin = " and BatchImportLogIndex not in (" + inString + ") ";
                query.append(inStringJoin);
            }
            CustomQueryLocalServiceUtil.queryExecute(query.toString(), null);
        }
        catch (Exception ex)
        {
            logger.error(ex);
        }
    }
}
