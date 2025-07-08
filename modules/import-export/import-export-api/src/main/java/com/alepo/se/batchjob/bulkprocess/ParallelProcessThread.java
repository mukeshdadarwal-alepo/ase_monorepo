package com.alepo.se.batchjob.bulkprocess;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.batchjob.bulkprocess.util.ConcurrentProcessorUtil;
import com.alepo.se.batchjob.bulkprocess.vo.ParallelProcessData;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.ParamUtil;

import javax.portlet.ActionRequest;


/**
 * The ParallelProcessThread class extends the Thread class to provide parallel processing
 * capabilities. It is designed to handle a specific segment of a larger task in a
 * concurrent manner, improving performance.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ParallelProcessThread extends Thread
{

    private int minIndex;
    private int maxIndex;
    private long companyId;


    /**
     * Sets the ActionRequest instance for this thread. The actionRequest contains
     * information about the request that initiated the thread's processing.
     *
     * @param actionRequest The ActionRequest to be used by this thread.
     *
     * @AIGeneratedComment.
     */
    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }


    /**
     * Sets the primary keys for the thread's processing scope. The primary keys are used
     * to identify the data segments that the thread will process.
     *
     * @param pKeys An array of primary keys representing the data to be processed.
     *
     * @AIGeneratedComment.
     */
    public void setpKeys(String[] pKeys)
    {
        this.pKeys = pKeys;
    }


    /**
     * Sets the GenericPortlet instance for this thread. The genericPortlet is used to
     * define the action that the thread will execute.
     *
     * @param genericPortlet The GenericPortlet to be used by this thread.
     *
     * @AIGeneratedComment.
     */
    public void setGenericAction(GenericPortlet genericPortlet)
    {
        this.genericPortlet = genericPortlet;
    }


    /**
     * Sets the ConcurrentProcessorUtil instance for this thread. The utility is used for
     * managing concurrent processing within the thread.
     *
     * @param concurrentProcessorUtil The ConcurrentProcessorUtil to be used by this
     *            thread.
     *
     * @AIGeneratedComment.
     */
    public void setConcurrentProcessorUtil(ConcurrentProcessorUtil concurrentProcessorUtil)
    {
        this.concurrentProcessorUtil = concurrentProcessorUtil;
    }

    private ActionRequest actionRequest;
    private String[] pKeys;
    private GenericPortlet genericPortlet;
    private ConcurrentProcessorUtil concurrentProcessorUtil;
    protected final static Log logger = LogFactoryUtil.getLog(ParallelProcessThread.class);


    /**
     * Default constructor for ParallelProcessThread. Initializes a new instance of the
     * thread without specific parameters.
     *
     * @AIGeneratedComment.
     */
    public ParallelProcessThread()
    {
    }


    /**
     * Constructs a ParallelProcessThread with specified indices and data for processing.
     * This constructor initializes the thread with a segment of data to be processed in
     * parallel.
     *
     * @param minIndex The starting index of the data segment.
     * @param maxIndex The ending index of the data segment.
     * @param parallelProcessData The data object containing information for processing.
     *
     * @AIGeneratedComment.
     */
    public ParallelProcessThread(int minIndex, int maxIndex, ParallelProcessData parallelProcessData)
    {
        this.minIndex = minIndex;
        this.maxIndex = maxIndex;
        this.actionRequest = parallelProcessData.getActionRequest();
        this.pKeys = parallelProcessData.getpKeys();
        this.genericPortlet = parallelProcessData.getGenericAction();
        this.concurrentProcessorUtil = parallelProcessData.getConcurrentProcessorUtil();
        this.companyId = parallelProcessData.getCompanyId();
    }


    /**
     * Executes the thread's task in parallel. This method is called when the thread is
     * started and it will perform the processing defined in the thread's workflow.
     *
     * @AIGeneratedComment.
     */
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            ActionResponseClass actionResponseClass = new ActionResponseClass();
            String multipleParamName = ParamUtil.getString(this.actionRequest, "processParamName");
            long startTime = System.currentTimeMillis();
            logger.info("In run of " + minIndex);
            for (int index = minIndex; index <= maxIndex && index < this.pKeys.length; index++)
            {
                logger.info("logging report");
                concurrentProcessorUtil.logRecord();
                DelegateContext ctx = genericPortlet.createContext(this.actionRequest);
                ctx.getKeyparamMap().remove(multipleParamName);
                genericPortlet.overrideDeleteContext(ctx, pKeys[index]);
                actionResponseClass = genericPortlet.processOperation(ctx);
                if (actionResponseClass.isSucceeded())
                {
                    concurrentProcessorUtil.logSuccess(new String[]{pKeys[index]});
                }
                else
                {
                    concurrentProcessorUtil.logFailure(actionResponseClass.getStatusCode(), actionResponseClass.getStatusText(),
                            new String[]{pKeys[index]});
                }
            }
            ConcurrentProcessorUtil.getRunningJobs().remove(Long.valueOf(minIndex));
            logger.info("In run of " + minIndex);
            long processTime = System.currentTimeMillis() - startTime;
            logger.info("Execution of thread " + minIndex + " Finished in " + processTime + " ms.");
        }
        catch (Exception e)
        {
            logger.error(e);
        }
    }
}