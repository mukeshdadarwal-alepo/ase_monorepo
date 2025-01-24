package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException;
import com.alepo.se.crm.subscriber.model.SMDPRequestLogs;
import com.alepo.se.crm.subscriber.service.SMDPRequestLogsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import java.util.Date;
import java.util.UUID;


/**
 * Handles the processing of activity logs for eSIM-related operations.
 *
 * This class provides functionality to record and manage activity logs for eSIM
 * operations, aiding in debugging and auditing of eSIM API interactions.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
public class EsimActivityLogProcessor
{

    /**
     * Initializes an activity log entry for an eSIM-related action with the request
     * details and API name. This static method is used to create a log entry at the start
     * of an eSIM operation, capturing the initial request state.
     *
     * @param ctx The delegate context where the activity log is to be recorded.
     * @param request The raw request data associated with the eSIM operation.
     * @param apiName The name of the API being invoked for the eSIM operation.
     *
     * @AIGeneratedComment.
     */
    public static void initiateEsimActivityLog(DelegateContext ctx, String request, String apiName)
    {
        try
        {
            SMDPRequestLogs smdpRequestLogs = SMDPRequestLogsLocalServiceUtil.createSMDPRequestLogs(0);
            smdpRequestLogs.setApiName(apiName);
            smdpRequestLogs.setSubscriberId(ctx.containsKey("subscriberId") ? ctx.getStringValue("subscriberId") : null);
            smdpRequestLogs.setSubscriberIndex(ctx.containsKey("subscriberIndex") ? GetterUtil.getLong(ctx.getStringValue("subscriberIndex")) : 0);
            smdpRequestLogs.setTimestamp(new Date());
            String ramdomId = UUID.randomUUID().toString();
            ctx.setValue("transactionId", ramdomId);
            smdpRequestLogs.setTransactionId(ramdomId);
            smdpRequestLogs.setOperationName(ctx.getOperationCode());
            smdpRequestLogs.setRequest(request);
            smdpRequestLogs.setResponse(null);
            smdpRequestLogs.setStatus(-1);
            smdpRequestLogs.setRetryCount(0);
            SMDPRequestLogsLocalServiceUtil.addSMDPRequestLogs(smdpRequestLogs);
        }
        catch (SystemException e)
        {
            e.printStackTrace();
        }
    }


    /**
     * Updates the eSIM API response in the given delegate context with the provided JSON
     * response object. This static method is typically used to log or manipulate the API
     * response before it is returned to the caller.
     *
     * @param ctx The delegate context where API response needs to be updated.
     * @param response The JSON response object to be updated in the context.
     *
     * @AIGeneratedComment.
     */
    public static void updateEsimApiResponse(DelegateContext ctx, JSONObject response)
    {
        try
        {
            SMDPRequestLogs smdpRequestLogs = SMDPRequestLogsLocalServiceUtil.getSMDPRequestLogsByTransactionId(ctx.getStringValue("transactionId"));
            smdpRequestLogs.setResponse(String.valueOf(response.get("responseMessage")));
            smdpRequestLogs.setStatus(GetterUtil.getInteger(String.valueOf(response.get("responseCode"))));
            SMDPRequestLogsLocalServiceUtil.updateSMDPRequestLogs(smdpRequestLogs);
        }
        catch (SystemException | NoSuchSMDPRequestLogsException e)
        {
            e.printStackTrace();
        }
    }
}
