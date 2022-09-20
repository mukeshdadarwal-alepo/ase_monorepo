/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineOperationVO;

import java.util.List;


/**
 * The class PipelineOperationExecutor instantiates and executes the pipeline operation.
 */
public class PipelineOperationExecutor extends PipelineAbstractExecutor
{

    /** The operation name. */
    private final String operationName;
    /** The processsors. */
    private final List<PipelineExecutorIntf> processsors;


    /**
     * Instantiates a new pipeline operation executor.
     * 
     * @param operationVO the operation vo
     * @throws Exception the exception
     */
    public PipelineOperationExecutor(PipelineOperationVO operationVO) throws Exception
    {
        operationName = operationVO.getOperationName();
        processsors = initializeProcessors(operationVO.getProcessors(), operationName);
    }


    /**
     * Returns the operation name.
     * 
     * @return the operation name
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Returns the processors.
     * 
     * @return the processors
     */
    public List<PipelineExecutorIntf> getProcesssors()
    {
        return processsors;
    }
}
