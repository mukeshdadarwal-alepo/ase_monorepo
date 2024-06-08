package com.alepo.se.workflow.service.executor;

import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;


/**
 * The PipelineJavaProcessorExecutor class extends the functionality of
 * PipelineAbstractExecutor to execute Java-based processing tasks within a data
 * processing pipeline.
 *
 * This class is responsible for managing the execution flow of Java processors that
 * perform operations on data as it moves through the pipeline. It ensures that the
 * processors are called in the correct order and that the data is passed between them as
 * expected.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineJavaProcessorExecutor extends PipelineAbstractExecutor
{

    private RequestProcessorAbstract processor;


    /**
     * Constructs a PipelineJavaProcessorExecutor with the specified processor object and
     * operation name. This constructor initializes the executor with the necessary
     * context to execute operations on the given processing pipeline. It may throw an
     * exception if the initialization fails or if the arguments provided are invalid.
     *
     * @param processorObj The processor value object containing configuration for the
     *            pipeline.
     * @param operationName The name of the operation to be executed by this executor.
     * @throws Exception If there is an error during the initialization of the
     *             executor. @AIGeneratedComment.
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
     * Retrieves an instance of RequestProcessorAbstract that encapsulates the business
     * logic for processing requests. This method is typically used to obtain a processor
     * that can handle specific types of requests within a processing pipeline.
     *
     * @return An instance of RequestProcessorAbstract suitable for handling
     *         requests. @AIGeneratedComment.
     */
    public RequestProcessorAbstract getProcessor()
    {
        return processor;
    }
}
