package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;
import com.alepo.se.crm.subscriber.service.RefillHistoryLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * Manages the processing of refill history logs. This class extends
 * RequestProcessorAbstract to process requests related to refill history in the system.
 * It provides functionality to create, retrieve, and manage refill history logs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetRefillHistoryLogProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(GetRefillHistoryLogProcessor.class);


    /**
     * Constructor for RefillHistoryLogProcessor. Initializes the processor and may throw
     * a custom exception if initialization fails.
     *
     * @throws AlepoCustomException If there is an error during the construction of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public GetRefillHistoryLogProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a delegate response. This method
     * serves as a central point for handling requests and orchestrating the response
     * generation.
     *
     * @param ctx The context of the delegate containing request data and environmental
     *            information.
     * @return The processed DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        try
        {
            long refillHistoryIndex = GetterUtil.getLong(ctx.getValue("refillHistoryIndex"));
            RefillHistoryLog refillHistoryLog = RefillHistoryLogLocalServiceUtil.getRefillHistoryLog(refillHistoryIndex);
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            // Add properties from refillHistoryLog to the JSON object
            jsonObject.put("refillhistoryindex", refillHistoryLog.getRefillhistoryindex());
            jsonObject.put("pcofferid", refillHistoryLog.getPcofferid());
            jsonObject.put("offercost", refillHistoryLog.getOffercost());
            jsonObject.put("eventlogIndex", refillHistoryLog.getEventlogIndex());
            jsonObject.put("refilldate", refillHistoryLog.getRefilldate() != null ? refillHistoryLog.getRefilldate().getTime() : null);
            jsonObject.put("userindex", refillHistoryLog.getUserindex());
            jsonObject.put("userid", refillHistoryLog.getUserid());
            jsonObject.put("subscriptionidentifier", refillHistoryLog.getSubscriptionidentifier());
            jsonObject.put("affiliateindex", refillHistoryLog.getAffiliateindex());
            jsonObject.put("dispatchorderdetailindex", refillHistoryLog.getDispatchorderdetailindex());
            jsonObject.put("performedby", refillHistoryLog.getPerformedby());
            jsonObject.put("sources", refillHistoryLog.getSources());
            jsonObject.put("remark", JSONFactoryUtil.createJSONObject(refillHistoryLog.getRemark()));
            delegateResponse.setValue("refillHistoryLog", jsonObject);
            // Log that the async process has started
            logger.info("returning refill history log record: " + ctx.getOperationCode() + " with refillHistoryIndex : " + refillHistoryIndex);
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error generating counter for RefillHistoryLog", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
        }
        // Return the response immediately
        return delegateResponse;
    }
}
