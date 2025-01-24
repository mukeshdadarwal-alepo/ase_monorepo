package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import java.util.List;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;

import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.crm.subscriber.enums.SwitchProductConfigEOPConstants;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The RevokeRequestEOPProcessor class is responsible for processing end-of-period revoke
 * requests.
 *
 * This class extends RequestProcessorAbstract and provides a concrete implementation for
 * handling revoke operations at the end of a billing period. It is tasked with executing
 * the business logic associated with revoking services or products from users.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RevokeRequestEOPProcessor extends RequestProcessorAbstract
{

    public static final String operationProductEOPName = "revokeSwitchProductEOP";
    public static final String operationFinalizeEOPName = "revokeFinalizeEOP";
    private static final String operationRevokeConfigEOP = PipelineOperationsConstants.REVOKESWITCHPRODUCTCONFIGEOP;


    /**
     * Constructor for RevokeRequestEOPProcessor. This constructor initializes the
     * processor for handling revoke requests. It may perform setup operations required
     * for the processor to function correctly.
     *
     * @throws AlepoCustomException if an error occurs during the initialization.
     *
     * @AIGeneratedComment.
     */
    public RevokeRequestEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request and produces a response. This method is an override
     * from the abstract RequestProcessorAbstract class and is tailored to handle revoke
     * requests specifically. It utilizes the performAction method to execute the revoke
     * logic and returns the corresponding delegate response.
     *
     * @param ctx The delegate context containing the request to be processed.
     * @return The DelegateResponse indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            performAction(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException | AlepoRollBackException e)
        {
            logger_.error("Error occurred while processing revoke eop request :" + e.getErrorMessage());
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Executes the action defined within a delegate context. This method is specific to
     * the internal workflow of the RevokeRequestEOPProcessor. It performs the necessary
     * steps to process a revoke request and may modify the state of the context.
     *
     * @param ctx The delegate context containing data and state for the current
     *            processing action.
     * @throws AlepoCustomException if an error occurs during the action execution.
     *
     * @AIGeneratedComment.
     */
    private void performAction(DelegateContext ctx) throws AlepoCustomException
    {
        Long UserIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String operation = ctx.getOperationCode();
        int onExpiredAction = GetterUtil.getInteger(String.valueOf(ctx.getValue("onExpireAction")), 0);
        if (operation.equalsIgnoreCase(operationProductEOPName) || operation.equalsIgnoreCase(operationRevokeConfigEOP))
        {
            logger_.debug("User Requested to revoke Switch Product EOP with subscriber index " + UserIndex);
            subscriberDetail.setOnExpireAction(onExpiredAction);
            subscriberDetail.setNewPlanIndex(0);
            if (operation.equalsIgnoreCase(operationRevokeConfigEOP))
            {
                cancelScheduledProductSwitch(ctx);
            }
        }
        else if (operation.equals(operationFinalizeEOPName))
        {
            logger_.error("User Requested to revoke Finalize EOP with userIndex: " + UserIndex);
            subscriberDetail.setOnExpireAction(onExpiredAction);
        }
        else
        {
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION);
        }
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }


    private void cancelScheduledProductSwitch(DelegateContext context) throws AlepoCustomException
    {
        if (context == null || context.getValue("subscriberIndex") == null)
        {
            logger_.error("Invalid context or missing subscriberIndex");
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION,
                    "Invalid input for cancelling scheduled product switch.");
        }
        long subscriberIndex = GetterUtil.getLong(String.valueOf(context.getValue("subscriberIndex")));
        try
        {
            List<SwitchProductConfigEOP> scheduledSwitches = SwitchProductConfigEOPLocalServiceUtil
                    .getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriberIndex,
                            SwitchProductConfigEOPConstants.switchProductOperationType);
            validateScheduledSwitches(scheduledSwitches, subscriberIndex);
            SwitchProductConfigEOP scheduledSwitch = scheduledSwitches.get(0);
            long planChangeRequestIndex = scheduledSwitch.getPlanChangeRequestIndex();
            int deletedDetailsCount = deleteScheduledSwitchDetails(planChangeRequestIndex);
            deleteScheduledSwitch(scheduledSwitch);
            context.setValue("planChangeRequestIndex", scheduledSwitch.getPlanChangeRequestIndex());
            context.setValue("operationType", scheduledSwitch.getOperationType());
            context.overRideOldObjectValue("oldObject", scheduledSwitch);
            context.overRideOldObjectValue("newObject", null);
            logger_.info("Successfully cancelled scheduled product switch for subscriber index" + subscriberIndex + ". Deleted  "
                    + deletedDetailsCount + "detail records.");
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Error while cancelling scheduled product switch for subscriber: " + subscriberIndex, e);
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION, "Failed to revoke scheduled product switch.");
        }
    }


    private void validateScheduledSwitches(List<SwitchProductConfigEOP> scheduledSwitches, long subscriberIndex) throws AlepoCustomException
    {
        if (scheduledSwitches == null || scheduledSwitches.isEmpty())
        {
            logger_.warn("No scheduled product switch found for subscriber " + subscriberIndex);
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION,
                    "No scheduled product switch found for the subscriber.");
        }
        if (scheduledSwitches.size() > 1)
        {
            logger_.warn("Multiple (" + scheduledSwitches.size() + ") scheduled product switches found for subscriber " + subscriberIndex);
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION,
                    "Multiple scheduled product switches found for the subscriber.");
        }
    }


    private int deleteScheduledSwitchDetails(long planChangeRequestIndex) throws SystemException
    {
        List<SwitchProductConfigEOPDetails> switchDetails = SwitchProductConfigEOPDetailsLocalServiceUtil
                .getByPlanChangeRequest(planChangeRequestIndex);
        int deletedCount = 0;
        for (SwitchProductConfigEOPDetails detail : switchDetails)
        {
            SwitchProductConfigEOPDetailsLocalServiceUtil.deleteSwitchProductConfigEOPDetails(detail);
            logger_.debug("Deleted SwitchProductConfigEOPDetails with plan change details index " + detail.getPlanChangeDetailsIndex());
            deletedCount++;
        }
        logger_.debug("Deleted " + deletedCount + " SwitchProductConfigEOPDetails records for plan change request index " + planChangeRequestIndex);
        return deletedCount;
    }


    private void deleteScheduledSwitch(SwitchProductConfigEOP scheduledSwitch) throws SystemException, PortalException
    {
        if (scheduledSwitch == null)
        {
            logger_.warn("Attempted to delete null scheduledSwitch");
            return;
        }
        SwitchProductConfigEOPLocalServiceUtil.deleteSwitchProductConfigEOP(scheduledSwitch);
        logger_.debug("Deleted SwitchProductConfigEOP with plan change request index " + scheduledSwitch.getPlanChangeRequestIndex());
    }
}
