/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.pojo;

import java.util.LinkedList;

import org.apache.commons.lang.StringEscapeUtils;


/**
 * The class PipelineProcessorVO is used to set and execute the pipeline processor and
 * display output on the basis of input parameters.
 */
public class PipelineProcessorVO
{

    /** The processors. */
    private LinkedList<PipelineProcessorVO> processors;
    /** The processor type. */
    private String processorType;
    /** The processor data. */
    private String processorData;
    /** The processor arguments. */
    private String processorArguments;
    /** The return execution. */
    private boolean returnExecution;


    /**
     * Returns the processor.
     *
     * @return the processors
     */
    public LinkedList<PipelineProcessorVO> getProcessors()
    {
        return processors;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        String processorString = "";
        if (processors != null)
        {
            processorString = ", \"processors\" :" + processors + "";
        }
        return "{\"processorType\": \"" + processorType + "\", \"processorData\":\"" + processorData + "\", \"processorArguments\":\""
                + StringEscapeUtils.escapeJavaScript(processorArguments) + "\", \"returnExecution\":\"" + returnExecution + "\", \"beanShell\":\""
                + StringEscapeUtils.escapeJavaScript(beanShell) + "\"" + processorString + " }";
    }


    /**
     * Returns the processor type.
     *
     * @return the processor type
     */
    public String getProcessorType()
    {
        return processorType;
    }


    /**
     * Returns the processor data.
     *
     * @return the processor data
     */
    public String getProcessorData()
    {
        return processorData;
    }


    /**
     * Returns the processor arguments.
     *
     * @return the processor arguments
     */
    public String getProcessorArguments()
    {
        return processorArguments;
    }


    /**
     * Returns the bean shell.
     *
     * @return the bean shell
     */
    public String getBeanShell()
    {
        return beanShell;
    }


    /**
     * Sets the processor.
     *
     * @param processors the new processors
     */
    public void setProcessors(LinkedList<PipelineProcessorVO> processors)
    {
        this.processors = processors;
    }


    /**
     * Sets the processor type.
     *
     * @param processorType the new processor type
     */
    public void setProcessorType(String processorType)
    {
        this.processorType = processorType;
    }


    /**
     * Sets the processor data.
     *
     * @param processorData the new processor data
     */
    public void setProcessorData(String processorData)
    {
        this.processorData = processorData;
    }


    /**
     * Sets the processor arguments.
     *
     * @param processorArguments the new processor arguments
     */
    public void setProcessorArguments(String processorArguments)
    {
        this.processorArguments = processorArguments;
    }


    /**
     * Sets the bean shell.
     *
     * @param beanShell the new bean shell
     */
    public void setBeanShell(String beanShell)
    {
        this.beanShell = beanShell;
    }


    /**
     * Sets the return execution.
     *
     * @param returnExecution the new return execution
     */
    public void setReturnExecution(boolean returnExecution)
    {
        this.returnExecution = returnExecution;
    }


    /**
     * Checks whether its return execution.
     *
     * @return true, if is return execution
     */
    public boolean isReturnExecution()
    {
        return returnExecution;
    }

    /** The bean shell. */
    private String beanShell;
}
