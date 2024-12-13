package com.alepo.se.batchjob.importutil.helper;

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

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.rmi.dgc.VMID;
import java.util.Date;
import java.util.Set;

import javax.xml.bind.DatatypeConverter;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;


/**
 * Provides utility methods and business logic for batch import operations.
 *
 * This final class cannot be extended and is designed to handle tasks related to the
 * batch import of data, such as parsing, validation, and insertion into the database. It
 * encapsulates the necessary logic to ensure data consistency and adherence to import
 * protocols.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class BatchImportHelper
{

    private static Log logger = LogFactoryUtil.getLog(BatchImportHelper.class);
    /**
     * Singleton instance of BatchImportHelper class.
     *
     * This field holds the single instance of the BatchImportHelper that is created upon
     * the first usage of the class. This pattern ensures that there is only one instance
     * of the helper class throughout the application, providing a centralized point of
     * access to its functionality.
     *
     * @AIGeneratedComment.
     */
    private static BatchImportHelper instance = new BatchImportHelper();
    private String networkIdentifier;


    /**
     * Private constructor for the BatchImportHelper class. This constructor is private to
     * prevent instantiation from outside the class, supporting the Singleton pattern.
     *
     * @AIGeneratedComment.
     */
    private BatchImportHelper()
    {
        setNetWorkUUID(getNetworkUUID());
    }


    /**
     * Sets the network UUID for the current instance. This method is used to assign a
     * unique identifier to the network associated with this instance of the import
     * helper.
     *
     * @param netWorkUUID The unique identifier for the network.
     *
     * @AIGeneratedComment.
     */
    public void setNetWorkUUID(String netWorkUUID)
    {
        this.networkIdentifier = netWorkUUID;
    }


    /**
     * Provides a singleton instance of the BatchImportHelper class. This method ensures
     * that only one instance of the BatchImportHelper is used throughout the application,
     * implementing the Singleton pattern.
     *
     * @return The singleton instance of BatchImportHelper.
     *
     * @AIGeneratedComment.
     */
    public static BatchImportHelper getInstance()
    {
        return instance;
    }


    /**
     * Processes a batch import using the provided import data and returns the import
     * logs. This method is responsible for handling the import of a batch of data into
     * the system, and it captures the outcome in the import logs.
     *
     * @param data The BatchImportData object containing the data to be imported.
     * @return The BatchImportLogs object containing the logs of the import operation.
     * @throws AlepoCustomException if there is an error during the import process.
     *
     * @AIGeneratedComment.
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
     * Retrieves the unique identifier (UUID) of the network. This method is used to
     * obtain the UUID that uniquely identifies the network within the system.
     *
     * @return The UUID of the network as a String.
     *
     * @AIGeneratedComment.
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
     * Converts a byte array into a hexadecimal String representation. This method is
     * useful for displaying binary data in a human-readable format, such as in logs or
     * debugging output.
     *
     * @param array The byte array to convert to a hexadecimal string.
     * @return A String containing the hexadecimal representation of the byte array.
     *
     * @AIGeneratedComment.
     */
    public static String toHexString(byte[] array)
    {
        return DatatypeConverter.printHexBinary(array);
    }


    /**
     * Converts a String into a byte array using the platform's default charset. This
     * method is commonly used when the string needs to be stored or transmitted as raw
     * bytes.
     *
     * @param string The string to convert to a byte array.
     * @return The byte array representation of the string.
     *
     * @AIGeneratedComment.
     */
    public static byte[] toByteArray(String string)
    {
        return DatatypeConverter.parseHexBinary(string);
    }


    /**
     * Creates a viewable file for the import operation identified by the given import
     * index. This method is typically used to generate a preview or report of the import
     * data for review purposes.
     *
     * @param importIndex The index of the import operation for which to create the file.
     * @return A File object representing the created view file.
     * @throws Exception if there is an error in creating the view file.
     *
     * @AIGeneratedComment.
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
     * Cancels an ongoing import operation identified by the given import index. This
     * method is used to abort an import process in case of an error or a user-initiated
     * cancellation.
     *
     * @param importIndex The index of the import operation to cancel.
     * @throws Exception if the cancellation process encounters an issue.
     *
     * @AIGeneratedComment.
     */
    public void cancelImport(long importIndex) throws Exception
    {
        FileImporter.getInstance().cancelImport(importIndex);
    }


    /**
     * Cancels any import operations that are pending due to a system shutdown. This
     * method ensures that no partial or incomplete imports are left when the system is
     * shutting down.
     *
     * @AIGeneratedComment.
     */
    public void cancelImportsPendingInShutdown()
    {
        try
        {
            StringBuffer query = new StringBuffer(100);
            query.append("update  BatchImportLogs set status = 3 where companyId=${CompanyId} and Identifier ='" + getNetworkUUID() + "' and (status = 1 or status = 0) ");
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
