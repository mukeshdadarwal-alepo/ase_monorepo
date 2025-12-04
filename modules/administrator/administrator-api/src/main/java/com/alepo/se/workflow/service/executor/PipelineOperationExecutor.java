package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineOperationVO;

import java.util.List;


/**
 * The PipelineOperationExecutor class is responsible for executing a specific operation
 * within a pipeline.
 *
 * This class extends the PipelineAbstractExecutor and provides the implementation for
 * executing a single operation defined by a PipelineOperationVO object. It manages the
 * setup and coordination of the processors that will perform the actual operation logic.
 * The class is designed to be extended by more specific operation executors if needed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineOperationExecutor extends PipelineAbstractExecutor
{

    private final String operationName;
    private final List<PipelineExecutorIntf> processsors;


    /**
     * Constructs a new PipelineOperationExecutor with the specified operation details.
     * This constructor takes in an operation value object that contains the configuration
     * and data necessary for the execution of the pipeline operation. It may throw an
     * exception if the provided operationVO is invalid or if any initialization error
     * occurs.
     *
     * @param operationVO The PipelineOperationVO object containing the operation details.
     * @throws Exception if there is an error during the construction or initialization of
     *             the executor.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperationExecutor(PipelineOperationVO operationVO) throws Exception
    {
        operationName = operationVO.getOperationName();
        processsors = initializeProcessors(operationVO.getProcessors(), operationName);
    }


    /**
     * Gets the name of the pipeline operation being executed by this executor. This
     * method is used to identify the operation, which can be useful for logging,
     * monitoring, or conditional logic within the pipeline.
     *
     * @return The name of the pipeline operation.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Retrieves a list of processor interfaces that are part of the pipeline execution
     * flow. This method is typically used to obtain all the processors that will be
     * executed as part of a pipeline operation. The order of processors in the list may
     * define the execution order.
     *
     * @return A list of PipelineExecutorIntf objects representing the processors in the
     *         pipeline.
     *
     * @AIGeneratedComment.
     */
    public List<PipelineExecutorIntf> getProcesssors()
    {
        return processsors;
    }
}
