package com.alepo.se.workflow.handler.listener.impl.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.LinkedList;

import org.apache.log4j.MDC;


public class AuditTrailAsyncDBWriterThread implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(AuditTrailAsyncDBWriterThread.class);
    LinkedList<ActionLog> actionLogList = new LinkedList<>();
    DelegateContext context = new DelegateContext();

    public AuditTrailAsyncDBWriterThread(LinkedList<ActionLog> list, DelegateContext context, String requestId)
    {
        this.actionLogList = list;
        this.context = context;
        String subscriberIndex = context.getStringValue("subscriberIndex");
        String subscriberId = context.getStringValue("subscriberId");
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", requestId);
        MDC.put("instanceId", Subsystem.INSTANCE_ID);
    }


    @Override
    public void run()
    {
        while (!actionLogList.isEmpty())
        {
            ActionLog actionLog = actionLogList.poll();
            try
            {
                logger.info("Writing AuditTrail for operation " + context.getOperationCode() + " ActionLog : " + actionLog);
                ActionLogLocalServiceUtil.addActionLog(actionLog);
            }
            catch (SystemException e)
            {
                logger.warn("Failed to write AuditTrail for operation " + context.getOperationCode() + " ActionLog : " + actionLog);
            }
        }
    }
}
