package com.alepo.se.workflow.service.executor;

import com.alepo.se.workflow.pojo.PipelineProcessorVO;


/**
 * The PipelineBeanshellExecutor class extends the functionality of
 * PipelineAbstractExecutor to provide capabilities for executing BeanShell scripts within
 * a pipeline.
 *
 * This class is designed to take a script and execute it in the context of a pipeline
 * operation, allowing for dynamic and flexible execution flows within the pipeline. It
 * utilizes the BeanShellExecutionProcessor to interpret and run the provided scripts.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineBeanshellExecutor extends PipelineAbstractExecutor
{

    private final BeanShellExecutionProcessor processor;


    /**
     * Constructs a PipelineBeanshellExecutor with the specified processor object and
     * operation name. This constructor initializes the executor with the necessary
     * context to execute a BeanShell script within a pipeline operation. It takes a
     * processor object that holds the state and configuration and an operation name that
     * represents the specific action to be performed.
     *
     * @param processorObj The processor object containing the state and configuration.
     * @param operationName The name of the operation to be executed by this executor.
     * @throws Exception If there is an issue during the creation of the executor.
     *
     * @AIGeneratedComment.
     */
    public PipelineBeanshellExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        _logger.debug("Initializing Processor: [" + processorObj + "] for operation " + operationName);
        processor = new BeanShellExecutionProcessor(processorObj.getBeanShell());
    }


    /**
     * Retrieves an instance of BeanShellExecutionProcessor. This method is used to obtain
     * the processor that is capable of executing BeanShell scripts as part of the
     * pipeline execution process. The BeanShellExecutionProcessor is expected to
     * interpret and run the script within the context of the pipeline's current state.
     *
     * @return An instance of BeanShellExecutionProcessor.
     *
     * @AIGeneratedComment.
     */
    public BeanShellExecutionProcessor getProcessor()
    {
        return processor;
    }
}
