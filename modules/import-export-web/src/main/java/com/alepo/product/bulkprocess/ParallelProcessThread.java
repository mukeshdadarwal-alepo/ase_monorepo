package com.alepo.product.bulkprocess;

import javax.portlet.ActionRequest;

import org.apache.ecs.wml.P;

import com.alepo.action.GenericAction;
import com.alepo.ase.action.ActionResponseClass;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.product.bulkprocess.util.ConcurrentProcessorUtil;
import com.alepo.product.bulkprocess.vo.ParallelProcessData;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;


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


    public void setGenericAction(GenericAction genericAction)
    {
        this.genericAction = genericAction;
    }


    public void setConcurrentProcessorUtil(ConcurrentProcessorUtil concurrentProcessorUtil)
    {
        this.concurrentProcessorUtil = concurrentProcessorUtil;
    }

    private ActionRequest actionRequest;
    private String[] pKeys;
    private GenericAction genericAction;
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
        this.genericAction = parallelProcessData.getGenericAction();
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
                DelegateContext ctx = genericAction.createContext(this.actionRequest);
                ctx.getKeyparamMap().remove(multipleParamName);
                genericAction.overrideDeleteContext(ctx, pKeys[index]);
                actionResponseClass = genericAction.processOperation(ctx);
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