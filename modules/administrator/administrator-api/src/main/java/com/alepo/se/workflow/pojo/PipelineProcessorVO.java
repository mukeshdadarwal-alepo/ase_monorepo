package com.alepo.se.workflow.pojo;

import java.util.LinkedList;

import org.apache.commons.lang.StringEscapeUtils;


/**
 * Represents a Value Object for a pipeline processor.
 *
 * The PipelineProcessorVO class encapsulates the data and functionality pertaining to a
 * processor within a processing pipeline. It typically holds attributes such as processor
 * type, configuration, and state, and may provide methods for initialization and
 * execution of the processor's tasks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineProcessorVO
{

    private LinkedList<PipelineProcessorVO> processors;
    private String processorType;
    private String processorData;
    private String processorArguments;
    private boolean returnExecution;


    /**
     * Fetches a list of PipelineProcessorVO objects. This method is used to retrieve all
     * the processors that are part of the pipeline, allowing for operations such as
     * iteration, inspection, or modification of individual processors.
     *
     * @return A LinkedList containing PipelineProcessorVO objects that represent the
     *         processors in the pipeline. 
 *
 * @AIGeneratedComment.
     */
    public LinkedList<PipelineProcessorVO> getProcessors()
    {
        return processors;
    }


    /**
     * Provides a string representation of the PipelineProcessorVO object. This override
     * of the default toString method provides a human-readable format which typically
     * includes key attributes of the PipelineProcessorVO for logging or debugging
     * purposes.
     *
     * @return A string that textually represents the PipelineProcessorVO
     *         object. 
 *
 * @AIGeneratedComment.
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
     * Retrieves the type of processor as a String. This method is used to identify the
     * processor type for further processing or logging.
     *
     * @return A String representing the type of the processor. 
 *
 * @AIGeneratedComment.
     */
    public String getProcessorType()
    {
        return processorType;
    }


    /**
     * Obtains the data that the processor will operate on. This method returns the data
     * that has been set for processing.
     *
     * @return A string representing the processor's data. 
 *
 * @AIGeneratedComment.
     */
    public String getProcessorData()
    {
        return processorData;
    }


    /**
     * Gets the arguments configured for the processor. This method returns the parameters
     * that have been set for the processor's execution.
     *
     * @return A string containing the processor's arguments. 
 *
 * @AIGeneratedComment.
     */
    public String getProcessorArguments()
    {
        return processorArguments;
    }


    /**
     * Retrieves the BeanShell script associated with this processor. This method returns
     * the script that can be evaluated or executed as part of the processing.
     *
     * @return The BeanShell script as a string. 
 *
 * @AIGeneratedComment.
     */
    public String getBeanShell()
    {
        return beanShell;
    }


    /**
     * Sets the list of processors to be used in the pipeline. This method updates the
     * sequence of processors that will be executed as part of the processing pipeline.
     *
     * @param processors A LinkedList of PipelineProcessorVO objects representing the
     *            sequence of processors. 
 *
 * @AIGeneratedComment.
     */
    public void setProcessors(LinkedList<PipelineProcessorVO> processors)
    {
        this.processors = processors;
    }


    /**
     * Specifies the type of the processor. This method assigns a particular type to the
     * processor, which can be used to determine the processing logic to apply.
     *
     * @param processorType A string indicating the type of the
     *            processor. 
 *
 * @AIGeneratedComment.
     */
    public void setProcessorType(String processorType)
    {
        this.processorType = processorType;
    }


    /**
     * Sets the data for the processor. This method is responsible for providing the
     * necessary data that the processor will work with during its operation.
     *
     * @param processorData A string representing the data to be
     *            processed. 
 *
 * @AIGeneratedComment.
     */
    public void setProcessorData(String processorData)
    {
        this.processorData = processorData;
    }


    /**
     * Sets the arguments for the processor. This method allows the configuration of
     * parameters that the processor will use during execution.
     *
     * @param processorArguments A string containing the arguments for the
     *            processor. 
 *
 * @AIGeneratedComment.
     */
    public void setProcessorArguments(String processorArguments)
    {
        this.processorArguments = processorArguments;
    }


    /**
     * Assigns the BeanShell script to be used in the execution process. This method sets
     * the script that can be evaluated or executed during the processing of the pipeline.
     *
     * @param beanShell The BeanShell script as a string. 
 *
 * @AIGeneratedComment.
     */
    public void setBeanShell(String beanShell)
    {
        this.beanShell = beanShell;
    }


    /**
     * Sets the flag indicating whether the execution should return a result. This method
     * is used to update the state that controls if the execution process should return a
     * value upon completion.
     *
     * @param returnExecution The new return execution state to set (true or
     *            false). 
 *
 * @AIGeneratedComment.
     */
    public void setReturnExecution(boolean returnExecution)
    {
        this.returnExecution = returnExecution;
    }


    /**
     * Determines if the current execution is set to return. This method checks the
     * internal flag that indicates whether the execution should return a result upon
     * completion.
     *
     * @return true if the execution is set to return, false
     *         otherwise. 
 *
 * @AIGeneratedComment.
     */
    public boolean isReturnExecution()
    {
        return returnExecution;
    }

    private String beanShell;
}
