/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.workflow.pojo.PipelineProcessorVO;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineBeanshellExecutor is used to initialize and execute the pipeline bean shell processor. 
 */
public class PipelineBeanshellExecutor extends PipelineAbstractExecutor
{

    /** The processor. */
    private final BeanShellExecutionProcessor processor;


    /**
     * Instantiates a new pipeline bean shell executor.
     * 
     * @param processorObj the processor obj
     * @param operationName the operation name
     * @throws Exception the exception
     */
    public PipelineBeanshellExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        _logger.debug("Initializing Processor: [" + processorObj + "] for operation " + operationName);
        processor = new BeanShellExecutionProcessor(processorObj.getBeanShell());
    }


    /**
     * Returns the processor.
     * 
     * @return the processor
     */
    public BeanShellExecutionProcessor getProcessor()
    {
        return processor;
    }
}
