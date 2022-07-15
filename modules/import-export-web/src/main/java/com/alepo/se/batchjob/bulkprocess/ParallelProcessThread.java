package com.alepo.se.batchjob.bulkprocess;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.batchjob.bulkprocess.util.ConcurrentProcessorUtil;
import com.alepo.se.batchjob.bulkprocess.vo.ParallelProcessData;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import javax.portlet.ActionRequest;


public class ParallelProcessThread extends Thread
{

    private int minIndex;
    private int maxIndex;


    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }


    public void setpKeys(String[] pKeys)
    {
        this.pKeys = pKeys;
    }


    public void setGenericAction(GenericPortlet genericPortlet)
    {
        this.genericPortlet = genericPortlet;
    }


    public void setConcurrentProcessorUtil(ConcurrentProcessorUtil concurrentProcessorUtil)
    {
        this.concurrentProcessorUtil = concurrentProcessorUtil;
    }

    private ActionRequest actionRequest;
    private String[] pKeys;
    private GenericPortlet genericPortlet;
    private ConcurrentProcessorUtil concurrentProcessorUtil;
    protected final static Log logger = LogFactoryUtil.getLog(ParallelProcessThread.class);


    public ParallelProcessThread()
    {
    }


    public ParallelProcessThread(int minIndex, int maxIndex, ParallelProcessData parallelProcessData)
    {
        this.minIndex = minIndex;
        this.maxIndex = maxIndex;
        this.actionRequest = parallelProcessData.getActionRequest();
        this.pKeys = parallelProcessData.getpKeys();
        this.genericPortlet = parallelProcessData.getGenericAction();
        this.concurrentProcessorUtil = parallelProcessData.getConcurrentProcessorUtil();
    }


    public void run()
    {
        try
        {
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
                if (actionResponseClass.getStatusCode() == 0)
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