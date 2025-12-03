package com.alepo.se.crm.subscriber.activity.processor.history;

import com.alepo.se.administrator.model.OperationsErrorHistory;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsErrorHistoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.Optional;

import org.apache.commons.lang.StringUtils;


/**
 * The SubscriberOperationsErrorHistoryUtil class provides functionality to handle error
 * logging for subscriber operations.
 *
 * This class implements the Runnable interface, allowing it to be executed on a separate
 * thread. It is designed to capture and record error details during subscriber
 * operations, such as provisioning and deprovisioning, in an error history log.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberOperationsErrorHistoryUtil implements Runnable
{

    private static Log logger_ = LogFactoryUtil.getLog(SubscriberOperationsErrorHistoryUtil.class);
    /**
     * A DelegateContext object to maintain the context of delegate operations.
     *
     * This field is initialized with a new instance of DelegateContext and is used to
     * maintain the state and context of operations within the utility class.
     *
     * @AIGeneratedComment.
     */
    private DelegateContext ctx = new DelegateContext();
    /**
     * A DelegateResponse object to hold the response details for delegate operations.
     *
     * This field is initialized with a new instance of DelegateResponse and is used to
     * store the results of operations that the utility class handles.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse response = new DelegateResponse();
    private UserThreadObject userThreadObject;
    private String subscriberIndex;
    private String subscriberId;
    private String requestId;
    private long companyId;


    /**
     * Default constructor for SubscriberOperationsErrorHistoryUtil.
     *
     * Initializes a new instance of the error history utility with default values.
     *
     * @AIGeneratedComment.
     */
    public SubscriberOperationsErrorHistoryUtil()
    {
    }


    /**
     * Constructs an instance of SubscriberOperationsErrorHistoryUtil with the specified
     * parameters.
     *
     * This constructor initializes the utility with the context, response, request ID,
     * and user thread object necessary for processing error history.
     *
     * @param context The DelegateContext associated with the error.
     * @param response The DelegateResponse containing the error information.
     * @param requestId A string identifier for the request associated with the error.
     * @param userThreadObject The UserThreadObject containing user-specific thread data.
     *
     * @AIGeneratedComment.
     */
    public SubscriberOperationsErrorHistoryUtil(DelegateContext context, DelegateResponse response, String requestId,
            UserThreadObject userThreadObject, long companyId)
    {
        this.ctx = context;
        this.response = response;
        this.userThreadObject = userThreadObject;
        String subscriberIndex = GetterUtil.getString(ctx.getStringValue("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.getString(ctx.getStringValue("subscriberId"), StringPool.BLANK);
        this.subscriberIndex = subscriberIndex;
        this.subscriberId = subscriberId;
        this.requestId = requestId;
        this.userThreadObject = userThreadObject;
        this.companyId = companyId;
    }


    /**
     * Records the error information from the DelegateResponse into an error history log.
     *
     * This method is responsible for persisting the details of an error event into a
     * history log for future review and analysis.
     *
     * @param ctx The DelegateContext providing the runtime context for the error.
     * @param response The DelegateResponse containing the error details to log.
     *
     * @AIGeneratedComment.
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
                    transactionID = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
                    ctx.setValue("transactionId", transactionID);
                }
                operationsErrorHistory.setTransactionID(transactionID);
                operationsErrorHistory.setInstanceId(UIHelper.getNonNullStringValue(MDCHelper.get("instanceId")));
                operationsErrorHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
                OperationsErrorHistoryLocalServiceUtil.addOperationsErrorHistory(operationsErrorHistory);
                logger_.debug("operationsErrorHistory : " + operationsErrorHistory);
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
     * Extracts and returns an error message from the provided DelegateResponse.
     *
     * @param response The DelegateResponse object containing the error details.
     * @return A string representing the error message, or null if no error message is
     *         found.
     *
     * @AIGeneratedComment.
     */
    private String getErrorMessage(DelegateResponse response)
    {
        if (response.getKeyparamMap().containsKey(BasicErrorCodes.FAILURE_REASON_KEY))
        {
            return String.valueOf(response.getKeyparamMap().get(BasicErrorCodes.FAILURE_REASON_KEY));
        }
        return response.getStatusMessage();
    }


    /**
     * Executes the error handling logic in a separate thread.
     *
     * This method is invoked when the thread starts and is intended to run the main error
     * processing workflow defined in this utility class.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        try
        {
            if (operationsEvent != null && operationsEvent.isOperationHistorySupported())
            {
                MDCHelper.put("subscriberIndex", subscriberIndex);
                MDCHelper.put("subscriberId", subscriberId);
                MDCHelper.put("RequestId", requestId);
                MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
                MDCHelper.put("companyId", Long.toString(companyId));
                logger_.debug("Setting the companyId : " + companyId + " to log the Operation Error History");
                Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                        .ifPresent(webId -> MDCHelper.put("webId", webId));
                CompanyThreadLocal.setCompanyId(companyId);
                UserObjectThreadLocal.setObject(this.userThreadObject);
                // find out if we have to write operation history...
                writeErrorHistory(ctx, response);
            }
        }
        finally
        {
            UserObjectThreadLocal.remove();
            this.ctx = null;
            this.userThreadObject = null;
            this.subscriberIndex = null;
            this.subscriberId = null;
            this.companyId = 0;
            this.requestId = null;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }
}
