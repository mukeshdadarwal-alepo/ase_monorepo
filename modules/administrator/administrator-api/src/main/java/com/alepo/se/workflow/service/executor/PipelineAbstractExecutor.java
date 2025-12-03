package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.LinkedList;
import java.util.List;


/**
 * The PipelineAbstractExecutor class serves as an abstract base for classes that execute
 * a series of pipeline operations. Implementations of this class are responsible for
 * orchestrating the execution flow of pipeline processors, ensuring that each processor
 * in the pipeline is initialized and executed in a defined sequence.
 *
 * Classes extending PipelineAbstractExecutor must implement the methods defined in the
 * PipelineExecutorIntf interface to facilitate the execution of pipeline operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public abstract class PipelineAbstractExecutor implements PipelineExecutorIntf
{

    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Initializes and returns a list of pipeline processors for a specified operation.
     * This protected method can be accessed by subclasses and is used to prepare
     * processors for execution. It may throw an exception if initialization fails.
     *
     * @param processors A list of PipelineProcessorVO objects that need to be
     *            initialized.
     * @param operationName The name of the operation for which the processors are to be
     *            initialized.
     * @return A list of PipelineExecutorIntf instances that have been initialized and are
     *         ready for use.
     * @throws Exception if any error occurs during the initialization of the processors.
     *
     * @AIGeneratedComment.
     */
    protected List<PipelineExecutorIntf> initializeProcessors(List<PipelineProcessorVO> processors, String operationName) throws Exception
    {
        return initializeProcessors(processors, operationName, false);
    }


    /**
     * Initializes a list of pipeline processors for a given operation. This private
     * method is used internally to set up processors with additional control based on the
     * 'internal' flag, which determines if the operation is internal.
     *
     * @param processors A list of PipelineProcessorVO objects representing the processors
     *            to be initialized.
     * @param operationName The name of the operation for which processors are being
     *            initialized.
     * @param internal A boolean flag indicating if the operation is internal.
     * @return A list of initialized PipelineExecutorIntf instances.
     *
     * @AIGeneratedComment.
     */
    private List<PipelineExecutorIntf> initializeProcessors(List<PipelineProcessorVO> processors, String operationName, boolean internal)
            throws Exception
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
                if (internal && processorObj.getProcessorData().equalsIgnoreCase("com.alepo.subscriber.history.HistoryLogProcessor"))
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
                        PipelineWorkflowUtil.getInstance().getOperation(processorObj.getProcessorData()).getProcessors(), operationName, true));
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
