package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;

import java.util.List;


/**
 * The PipelineLoopExecutor class is responsible for executing a series of pipeline
 * processors in a loop. It extends the abstract base class PipelineAbstractExecutor,
 * providing the functionality to iterate over a collection of processors as per the loop
 * iterator condition. This class is crucial for handling repetitive tasks within a
 * pipeline, allowing for complex workflows to be managed efficiently.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineLoopExecutor extends PipelineAbstractExecutor
{

    private String iterator;
    private List<PipelineExecutorIntf> processors;
    private boolean breakLoopOnError;


    /**
     * Constructs a new PipelineLoopExecutor with the specified processor object and
     * operation name. This constructor initializes the loop executor which will manage
     * the execution of a series of processors based on a defined operation within a
     * pipeline.
     *
     * @param processorObj The PipelineProcessorVO object containing the configuration for
     *            the processors.
     * @param operationName The name of the operation that the loop executor will perform.
     * @throws Exception If there is an error during the creation of the loop executor.
     *
     * @AIGeneratedComment.
     */
    public PipelineLoopExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        this.iterator = processorObj.getProcessorData();
        this.breakLoopOnError = processorObj.isReturnExecution();
        this.processors = initializeProcessors(processorObj.getProcessors(), operationName);
    }


    /**
     * Retrieves the current iterator value that controls the loop execution within the
     * pipeline. This value is used to determine the progression of the loop during
     * execution.
     *
     * @return The string representing the current iterator condition or counter.
     *
     * @AIGeneratedComment.
     */
    public String getIterator()
    {
        return iterator;
    }


    /**
     * Sets the iterator value which is used to control the loop execution within the
     * pipeline. The iterator typically represents a counter or a condition that dictates
     * the number of loop iterations.
     *
     * @param iterator The string representing the loop iterator condition or counter.
     *
     * @AIGeneratedComment.
     */
    public void setIterator(String iterator)
    {
        this.iterator = iterator;
    }


    /**
     * Retrieves the list of processors associated with the current pipeline loop
     * executor. The processors are responsible for performing the operations within the
     * loop.
     *
     * @return The list of PipelineExecutorIntf instances set for loop execution.
     *
     * @AIGeneratedComment.
     */
    public List<PipelineExecutorIntf> getProcessors()
    {
        return processors;
    }


    /**
     * Assigns a list of processor instances to the current pipeline loop executor. These
     * processors are intended to be executed in sequence during the loop operation.
     *
     * @param processors The list of PipelineExecutorIntf instances to be used in the
     *            loop.
     *
     * @AIGeneratedComment.
     */
    public void setProcessors(List<PipelineExecutorIntf> processors)
    {
        this.processors = processors;
    }


    /**
     * Checks if the loop execution is set to break when an error occurs. This method
     * returns true if the loop will terminate upon an error; otherwise, it returns false.
     *
     * @return A boolean value indicating whether the loop will break on error.
     *
     * @AIGeneratedComment.
     */
    public boolean isBreakLoopOnError()
    {
        return breakLoopOnError;
    }


    /**
     * Sets the flag to determine if the loop execution should be terminated when an error
     * occurs. When set to true, the loop will break upon encountering an error,
     * otherwise, it will continue.
     *
     * @param breakLoopOnError The flag indicating whether to break the loop on error or
     *            not.
     *
     * @AIGeneratedComment.
     */
    public void setBreakLoopOnError(boolean breakLoopOnError)
    {
        this.breakLoopOnError = breakLoopOnError;
    }
}
