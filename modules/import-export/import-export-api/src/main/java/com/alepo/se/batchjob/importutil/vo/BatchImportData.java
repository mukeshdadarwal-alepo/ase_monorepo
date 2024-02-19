/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil.vo;

import com.alepo.se.batchjob.model.BatchImportLogs;

import java.io.File;
import java.io.Serializable;

import org.apache.commons.lang.builder.ToStringBuilder;


/**
 * The class BatchImportData is used to perform and manage the batch import data
 * operation.
 */
public class BatchImportData implements Serializable
{

    /** The import file. */
    private File importFile;
    /** The number of threads. */
    private int numberOfThreads;
    /** The command name. */
    private String commandName;
    /** The batch import log obj. */
    private BatchImportLogs batchImportLogObj;
    /** The imported by user id. */
    private String importedByUserId;
    /** The file name. */
    private String fileName;
    private String overrideValue;
    private String postImportOperation;


    /**
     * Returns the number of threads.
     *
     * @return the number of threads
     */
    public int getNumberOfThreads()
    {
        return numberOfThreads;
    }


    /**
     * Sets the number of threads.
     *
     * @param numberOfThreads the new number of threads
     */
    public void setNumberOfThreads(int numberOfThreads)
    {
        this.numberOfThreads = numberOfThreads;
    }


    /**
     * Returns the import file.
     *
     * @return the import file
     */
    public File getImportFile()
    {
        return importFile;
    }


    /**
     * Returns the command name.
     *
     * @return the command name
     */
    public String getCommandName()
    {
        return commandName;
    }


    /**
     * Sets the command name.
     *
     * @param commandName the new command name
     */
    public void setCommandName(String commandName)
    {
        this.commandName = commandName;
    }


    /**
     * Sets the import file.
     *
     * @param importFile the new import file
     */
    public void setImportFile(File importFile)
    {
        this.importFile = importFile;
    }


    /**
     * Returns the imported data using user id.
     *
     * @return the imported by user id
     */
    public String getImportedByUserId()
    {
        return importedByUserId;
    }


    /**
     * Sets the imported data using user id.
     *
     * @param importedByUserId the new imported by user id
     */
    public void setImportedByUserId(String importedByUserId)
    {
        this.importedByUserId = importedByUserId;
    }


    /**
     * Returns the file name.
     *
     * @return the file name
     */
    public String getFileName()
    {
        return fileName;
    }


    /**
     * Sets the file name.
     *
     * @param fileName the new file name
     */
    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        return ToStringBuilder.reflectionToString(this);
    }


    /**
     * Sets the batch import log object.
     *
     * @param batchImportLogObj the new batch import log obj
     */
    public void setBatchImportLogObj(BatchImportLogs batchImportLogObj)
    {
        this.batchImportLogObj = batchImportLogObj;
    }


    /**
     * Returns the value to override with given key.
     *
     * @return the value to override with given key.
     */
    public String getOverrideValue()
    {
        return overrideValue;
    }


    /**
     * Sets the imported data using user id.
     *
     * @param overrideValue value to override with given key.
     */
    public void setOverrideValue(String overrideValue)
    {
        this.overrideValue = overrideValue;
    }


    /**
     * Returns the batch import log object.
     *
     * @return the batch import log obj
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
	public String getPostImportOperation() {

		return postImportOperation;
	}

    /**
     * Sets the postImportOperation 
     *
     * @param overrideValue value to override with given key.
     */
	public void setPostImportOperation(String postImportOperation) {

		this.postImportOperation = postImportOperation;
	}
}
