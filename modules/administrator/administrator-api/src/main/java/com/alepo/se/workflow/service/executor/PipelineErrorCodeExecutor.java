package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;

import java.util.List;


/**
 * The PipelineErrorCodeExecutor class, extends the functionality of
 * PipelineAbstractExecutor.
 *
 * This class is designed to handle error codes that may occur during the execution of a
 * pipeline. It provides mechanisms to set and retrieve error codes, as well as to
 * determine if an execution should return based on the occurrence of an error. It is part
 * of a larger framework for managing and executing complex pipelines in a systematic way.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineErrorCodeExecutor extends PipelineAbstractExecutor
{

    private String errorcode;
    private final List<PipelineExecutorIntf> processors;
    private boolean returnExecution;


    /**
     * Constructs a new PipelineErrorCodeExecutor with the specified processor object and
     * operation name. This constructor initializes the executor with the necessary
     * context for executing a pipeline operation, potentially throwing an exception if
     * the initialization fails.
     *
     * @param processorObj The processor object containing the pipeline execution context.
     * @param operationName The name of the operation to execute within the pipeline.
     * @throws Exception If there is an error during the construction of the
     *             executor. @AIGeneratedComment.
     */
    public PipelineErrorCodeExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        errorcode = processorObj.getProcessorData();
        setReturnExecution(processorObj.isReturnExecution());
        processors = initializeProcessors(processorObj.getProcessors(), operationName);
    }


    /**
     * Retrieves the error code associated with the pipeline execution. The error code can
     * provide insight into any issues that occurred during the execution or can be used
     * to trigger specific error handling logic.
     *
     * @return The error code set during the pipeline execution, or null if no error code
     *         was set. @AIGeneratedComment.
     */
    public String getErrorcode()
    {
        return errorcode;
    }


    /**
     * Assigns an error code to the pipeline execution context. This error code can be
     * used for logging, error handling, or conditional logic within the pipeline
     * execution process.
     *
     * @param errorcode The error code to set for the current pipeline
     *            execution. @AIGeneratedComment.
     */
    public void setErrorcode(String errorcode)
    {
        this.errorcode = errorcode;
    }


    /**
     * Retrieves the list of processors associated with the current pipeline execution.
     * These processors are responsible for carrying out various tasks within the
     * pipeline. The order of the processors in the list can determine the sequence of
     * execution.
     *
     * @return A list of processors implementing PipelineExecutorIntf
     *         interface. @AIGeneratedComment.
     */
    public List<PipelineExecutorIntf> getProcessors()
    {
        return processors;
    }


    /**
     * Sets the flag that indicates whether the pipeline should return after execution.
     * This method is used internally to control the flow of the execution based on
     * certain conditions or the occurrence of specific events during processing.
     *
     * @param returnExecution The flag to indicate return execution
     *            status. @AIGeneratedComment.
     */
    private void setReturnExecution(boolean returnExecution)
    {
        this.returnExecution = returnExecution;
    }


    /**
     * Checks if the pipeline should return after execution. This method is typically used
     * to determine if further processing is necessary or if the execution should halt.
     *
     * @return true if the pipeline execution should return, false
     *         otherwise. @AIGeneratedComment.
     */
    public boolean isReturnExecution()
    {
        return returnExecution;
    }
}
