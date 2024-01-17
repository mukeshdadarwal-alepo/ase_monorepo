/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.history;

import com.alepo.se.administrator.model.OperationsErrorHistory;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsErrorHistoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.pojo.Subsystem;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberOperationsErrorHistoryUtil is used to read and write the error
 * history messages while performing an operation on the subscriber.
 */
public class SubscriberOperationsErrorHistoryUtil implements Runnable
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(SubscriberOperationsErrorHistoryUtil.class);
    DelegateContext ctx = new DelegateContext();
    DelegateResponse response = new DelegateResponse();


    public SubscriberOperationsErrorHistoryUtil()
    {
    }


    public SubscriberOperationsErrorHistoryUtil(DelegateContext context, DelegateResponse response, String requestId)
    {
        this.ctx = context;
        this.response = response;
        String subscriberIndex = context.getStringValue("subscriberIndex");
        String subscriberId = context.getStringValue("subscriberId");
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", requestId);
        MDC.put("instanceId", Subsystem.INSTANCE_ID);
    }


    /**
     * Writes the error history.
     *
     * @param ctx the ctx
     * @param response the response
     */
    public void writeErrorHistory(DelegateContext ctx, DelegateResponse response)
    {
        if (ctx.containsKey("subscriberId"))
        {
            try
            {
                OperationsEvent operationsEvent = ctx.getOperationEvent();
                if (operationsEvent == null)
                {
                    logger_.trace("No operation event configured, skiping operation error history");
                    return;
                }
                OperationsErrorHistory operationsErrorHistory = OperationsErrorHistoryLocalServiceUtil
                        .createOperationsErrorHistory(CounterLocalServiceUtil.increment(OperationsErrorHistory.class.getName()));
                operationsErrorHistory.setOperationsEventIndex(operationsEvent.getOperationsEventIndex());
                operationsErrorHistory.setEventDate(new Date());
                operationsErrorHistory.setOperationErrorMessage(getErrorMessage(response));
                operationsErrorHistory.setOperationErrorCode(String.valueOf(response.getStatusCode()));
                StringBuffer operatorComment = new StringBuffer("");
                if (!StringUtils.isEmpty(UserObjectThreadLocal.getObject().getRemoteIp()))
                {
                    operatorComment.append("[IP Address - " + UserObjectThreadLocal.getObject().getRemoteIp() + "]");
                }
                if (!StringUtils.isEmpty((String) ctx.getValue("operationComment")))
                {
                    operatorComment.append("[Operator Comment - " + (String) ctx.getValue("operationComment", "") + "]");
                }
                operationsErrorHistory.setOperationComment(operatorComment.toString());
                operationsErrorHistory.setSource(ctx.getSource());
                if (ctx.getUser().getScreenName().equalsIgnoreCase(StringPoolExt.WSRC_SUBSYSTEM))
                {
                    operationsErrorHistory.setOperatorID(String.valueOf(ctx.getValue("subscriberId")));
                    // operationsErrorHistory.setSource(DelegateContext.SOURCE_WSRC);
                }
                else
                {
                    operationsErrorHistory.setOperatorID(ctx.getUser().getScreenName());
                }
                operationsErrorHistory.setChannelId(ctx.getUser().getScreenName());
                operationsErrorHistory.setUserId(String.valueOf(ctx.getValue("subscriberId")));
                String transactionID = "";
                if (ctx.containsKey("transactionId") && ctx.getValue("transactionId") != null)
                {
                    transactionID = String.valueOf(ctx.getValue("transactionId"));
                }
                else
                {
                    transactionID = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
                    ctx.setValue("transactionId", transactionID);
                }
                operationsErrorHistory.setTransactionID(transactionID);
                logger_.debug("operationsErrorHistory : " + operationsErrorHistory);
                operationsErrorHistory.setInstanceId(UIHelper.getNonNullStringValue(MDC.get("instanceId")));
                OperationsErrorHistoryLocalServiceUtil.addOperationsErrorHistory(operationsErrorHistory);
            }
            catch (Exception e)
            {
                logger_.debug(e);
            }
        }
        else
        {
            logger_.trace("Operation Error History is skipped for subscriber id not present in operation context");
        }
    }


    /**
     * Returns the error message.
     *
     * @param response the response
     * @return the error message
     */
    private String getErrorMessage(DelegateResponse response)
    {
        if (response.getKeyparamMap().containsKey(BasicErrorCodes.FAILURE_REASON_KEY))
        {
            return String.valueOf(response.getKeyparamMap().get(BasicErrorCodes.FAILURE_REASON_KEY));
        }
        return response.getStatusMessage();
    }


    @Override
    public void run()
    {
        try
        {
            // find out if we have to write operation history...
            writeErrorHistory(ctx, response);
        }
        catch (Exception ex)
        {
            logger_.error("Failed to write operation history ::" + ex.getMessage());
        }
    }
}
