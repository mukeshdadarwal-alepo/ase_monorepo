/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineErrorCodeExecutor is used to instantiate and execute the pipeline error code processor.
 */
public class PipelineErrorCodeExecutor extends PipelineAbstractExecutor
{

    /** The errorcode. */
    private String errorcode;
    /** The processors. */
    private final List<PipelineExecutorIntf> processors;
    /** The return execution. */
    private boolean returnExecution;


    /**
     * Instantiates a new pipeline error code executor.
     * 
     * @param processorObj the processor obj
     * @param operationName the operation name
     * @throws Exception the exception
     */
    public PipelineErrorCodeExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        errorcode = processorObj.getProcessorData();
        setReturnExecution(processorObj.isReturnExecution());
        processors = initializeProcessors(processorObj.getProcessors(), operationName);
    }


    /**
     * Returns the error code.
     * 
     * @return the errorcode
     */
    public String getErrorcode()
    {
        return errorcode;
    }


    /**
     * Sets the error code.
     * 
     * @param errorcode the new errorcode
     */
    public void setErrorcode(String errorcode)
    {
        this.errorcode = errorcode;
    }


    /**
     * Returns the processor.
     * 
     * @return the processors
     */
    public List<PipelineExecutorIntf> getProcessors()
    {
        return processors;
    }


    /**
     * Sets the return execution.
     * 
     * @param returnExecution the new return execution
     */
    private void setReturnExecution(boolean returnExecution)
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
}
