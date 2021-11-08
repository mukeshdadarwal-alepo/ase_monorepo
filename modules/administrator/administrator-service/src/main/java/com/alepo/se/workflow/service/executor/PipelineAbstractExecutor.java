/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.LinkedList;
import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineAbstractExecutor is used to initialize and execute the pipeline processor.
 */
public abstract class PipelineAbstractExecutor implements PipelineExecutorIntf
{

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Initializes the processor.
     *
     * @param processors the processors
     * @param operationName the operation name
     * @return the list
     * @throws Exception the exception
     */
    protected List<PipelineExecutorIntf> initializeProcessors(List<PipelineProcessorVO> processors, String operationName)
            throws Exception
    {
        return initializeProcessors(processors, operationName, false);
    }


    /**
     * Initializes the processor.
     *
     * @param processors the processors
     * @param operationName the operation name
     * @param internal the internal
     * @return the list
     * @throws Exception the exception
     */
    private List<PipelineExecutorIntf> initializeProcessors(List<PipelineProcessorVO> processors, String operationName,
            boolean internal) throws Exception
    {
        List<PipelineExecutorIntf> processorInstances = new LinkedList<PipelineExecutorIntf>();
        for (PipelineProcessorVO processorObj : processors)
        {
            PipelineExecutorIntf executorObject = null;
            if (processorObj.getProcessorType().equalsIgnoreCase("ErrorCondition"))
            {
                executorObject = new PipelineErrorCodeExecutor(processorObj, operationName);
                processorInstances.add(executorObject);
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("BeanShell"))
            {
                executorObject = new PipelineBeanshellExecutor(processorObj, operationName);
                processorInstances.add(executorObject);
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("JavaProcessor"))
            {
                if (internal
                        && processorObj.getProcessorData().equalsIgnoreCase(
                                "com.alepo.subscriber.history.HistoryLogProcessor"))
                {
                    _logger.info("Skipping initialization of HistoryLogProcessor in internal operations");
                }
                else
                {
                    executorObject = new PipelineJavaProcessorExecutor(processorObj, operationName);
                    processorInstances.add(executorObject);
                }
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("Operation"))
            {
                processorInstances.addAll(initializeProcessors(
                        PipelineWorkflowUtil.getInstance().getOperation(processorObj.getProcessorData())
                                .getProcessors(), operationName, true));
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("LoopProcessor"))
            {
                executorObject = new PipelineLoopExecutor(processorObj, operationName);
                processorInstances.add(executorObject);
            }
        }
        return processorInstances;
    }
}
