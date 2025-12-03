package com.alepo.se.batchjob.importutil.vo;

import com.alepo.se.batchjob.model.BatchImportLogs;

import java.io.File;
import java.io.Serializable;

import org.apache.commons.lang.builder.ToStringBuilder;


/**
 * The BatchImportData class holds information necessary to execute a batch import
 * operation. It includes details such as the command name, import file, and number of
 * threads.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BatchImportData implements Serializable
{

    private File importFile;
    private int numberOfThreads;
    private String commandName;
    private BatchImportLogs batchImportLogObj;
    private String importedByUserId;
    private String fileName;
    private String overrideValue;
    private String postImportOperation;


    /**
     * Retrieves the number of threads configured for the batch import operation.
     *
     * @return The number of threads as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getNumberOfThreads()
    {
        return numberOfThreads;
    }


    /**
     * Sets the number of threads to be used for the batch import operation.
     *
     * @param numberOfThreads The number of threads to use for processing.
     *
     * @AIGeneratedComment.
     */
    public void setNumberOfThreads(int numberOfThreads)
    {
        this.numberOfThreads = numberOfThreads;
    }


    /**
     * Gets the file object that represents the import file for batch processing.
     *
     * @return The File object representing the import file.
     *
     * @AIGeneratedComment.
     */
    public File getImportFile()
    {
        return importFile;
    }


    /**
     * Retrieves the name of the command set for batch import.
     *
     * @return The command name as a String.
     *
     * @AIGeneratedComment.
     */
    public String getCommandName()
    {
        return commandName;
    }


    /**
     * Sets the name of the command to be executed for batch import.
     *
     * @param commandName The name of the command.
     *
     * @AIGeneratedComment.
     */
    public void setCommandName(String commandName)
    {
        this.commandName = commandName;
    }


    /**
     * Sets the import file to be used in the batch import process.
     *
     * @param importFile The file object representing the import file.
     *
     * @AIGeneratedComment.
     */
    public void setImportFile(File importFile)
    {
        this.importFile = importFile;
    }


    /**
     * Retrieves the user ID of the person who initiated the import process.
     *
     * @return The unique identifier of the importing user as a string.
     *
     * @AIGeneratedComment.
     */
    public String getImportedByUserId()
    {
        return importedByUserId;
    }


    /**
     * Sets the user ID of the person who initiated the import process.
     *
     * @param importedByUserId The unique identifier of the user who imported the file.
     *
     * @AIGeneratedComment.
     */
    public void setImportedByUserId(String importedByUserId)
    {
        this.importedByUserId = importedByUserId;
    }


    /**
     * Retrieves the file name of the import file.
     *
     * @return The file name as a string.
     *
     * @AIGeneratedComment.
     */
    public String getFileName()
    {
        return fileName;
    }


    /**
     * Sets the file name of the import file.
     *
     * @param fileName The name of the file to be used during the import process.
     *
     * @AIGeneratedComment.
     */
    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }


    /**
     * Provides a string representation of the current instance for debugging purposes.
     *
     * @return A string describing the current instance, including values of its fields.
     *
     * @AIGeneratedComment.
     */
    public String toString()
    {
        return ToStringBuilder.reflectionToString(this);
    }


    /**
     * Sets the BatchImportLogs object for this instance.
     *
     * @param batchImportLogObj The BatchImportLogs object to be associated with this
     *            instance.
     *
     * @AIGeneratedComment.
     */
    public void setBatchImportLogObj(BatchImportLogs batchImportLogObj)
    {
        this.batchImportLogObj = batchImportLogObj;
    }


    /**
     * Retrieves the override value set for the batch import process.
     *
     * @return The override value as a string.
     *
     * @AIGeneratedComment.
     */
    public String getOverrideValue()
    {
        return overrideValue;
    }


    /**
     * Sets the override value for the batch import process.
     *
     * @param overrideValue The value used to override default settings during the import.
     *
     * @AIGeneratedComment.
     */
    public void setOverrideValue(String overrideValue)
    {
        this.overrideValue = overrideValue;
    }


    /**
     * Retrieves the BatchImportLogs object associated with this instance.
     *
     * @return The BatchImportLogs object containing the log details of the batch import.
     *
     * @AIGeneratedComment.
     */
    public BatchImportLogs getBatchImportLogObj()
    {
        return batchImportLogObj;
    }


    /**
     * Returns the value of postImportOperation
     *
     * @return the value to override with given key.
     */
    public String getPostImportOperation()
    {
        return postImportOperation;
    }


    /**
     * Sets the postImportOperation
     *
     * @param overrideValue value to override with given key.
     */
    public void setPostImportOperation(String postImportOperation)
    {
        this.postImportOperation = postImportOperation;
    }
}
