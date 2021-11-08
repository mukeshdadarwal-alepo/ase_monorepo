/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineLoopExecutor is used to initialize and execute the pipeline loop processor.
 * 
 */
public class PipelineLoopExecutor extends PipelineAbstractExecutor
{

    /** The iterator. */
    private String iterator;
    
    /** The processors. */
    private List<PipelineExecutorIntf> processors;
    
    /** The break loop on error. */
    private boolean breakLoopOnError;


    /**
     * Instantiates a new pipeline loop executor.
     *
     * @param processorObj the processor obj
     * @param operationName the operation name
     * @throws Exception the exception
     */
	public PipelineLoopExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        this.iterator = processorObj.getProcessorData();
        this.breakLoopOnError = processorObj.isReturnExecution();
        this.processors = initializeProcessors(processorObj.getProcessors(), operationName);
    }


    /**
     * Returns the iterator.
     *
     * @return the iterator
     */
    public String getIterator()
    {
        return iterator;
    }


    /**
     * Sets the iterator.
     *
     * @param iterator the new iterator
     */
    public void setIterator(String iterator)
    {
        this.iterator = iterator;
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
     * Sets the processor.
     *
     * @param processors the new processors
     */
    public void setProcessors(List<PipelineExecutorIntf> processors)
    {
        this.processors = processors;
    }


    /**
     * Checks whether it contains break loop on error.
     *
     * @return true, if is break loop on error
     */
    public boolean isBreakLoopOnError()
    {
        return breakLoopOnError;
    }


    /**
     * Sets the break loop on error.
     *
     * @param breakLoopOnError the new break loop on error
     */
    public void setBreakLoopOnError(boolean breakLoopOnError)
    {
        this.breakLoopOnError = breakLoopOnError;
    }
}
