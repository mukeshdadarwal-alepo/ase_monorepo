/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineJavaProcessorExecutor is used to initialize and execute the pipeline
 * Java processor.
 */
public class PipelineJavaProcessorExecutor extends PipelineAbstractExecutor
{

    /** The processor. */
    private RequestProcessorAbstract processor;


    /**
     * Instantiates a new pipeline Java processor executor.
     *
     * @param processorObj the processor obj
     * @param operationName the operation name
     * @throws Exception the exception
     */
    public PipelineJavaProcessorExecutor(PipelineProcessorVO processorObj, String operationName) throws Exception
    {
        _logger.debug("Initializing processor for operation : " + operationName);
        _logger.trace("Processor object: [" + processorObj + "] for operation " + operationName);
        if (processorObj.getProcessorArguments() == null || processorObj.getProcessorArguments().equals(""))
        {
            processor = DelegateFactory.getInstance().getNoArgumentRequestProcessor(processorObj.getProcessorData(), operationName);
        }
        else
        {
            processor = DelegateFactory.getInstance().getArgumentBasedRequestProcessor(processorObj.getProcessorData(),
                    processorObj.getProcessorArguments(), operationName);
        }
    }


    /**
     * Returns the processor.
     *
     * @return the processor
     */
    public RequestProcessorAbstract getProcessor()
    {
        return processor;
    }
}
