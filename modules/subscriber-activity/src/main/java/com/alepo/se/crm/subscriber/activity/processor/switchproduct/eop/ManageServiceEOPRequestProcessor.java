package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SwitchProductConfigEOPConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.utils.ServiceConfigEOPConversionUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

@Component(service = RequestProcessorAbstract.class)
public class ManageServiceEOPRequestProcessor extends RequestProcessor
{
    private static final Log LOGGER = LogFactoryUtil.getLog(ManageServiceEOPRequestProcessor.class);
    private static final String COMMAND_CANCEL = "cancel";
    private static final String COMMAND_REVOKE = "revoke";
    private static final String PARAM_SUBSCRIBER_INDEX = "subscriberIndex";
    private static final String PARAM_SERVICE_TRANSACTION_INDEX = "serviceTransactionIndex";
    private String operationCode = "";
    public ManageServiceEOPRequestProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        String command = getConfigurationParamName();
        operationCode = ctx.getOperationCode();
        LOGGER.debug("Processing " + command + " request");
        switch (command.toLowerCase())
        {
            case COMMAND_CANCEL :
                return processCancelServiceEopRequest(ctx);
            case COMMAND_REVOKE :
                return processRevokeServiceEopRequest(ctx);
            default :
                LOGGER.error("Invalid command: " + command);
                return createErrorResponse(ctx, "Error processing [cancel/revoke] request: ", "Invalid command: " + command);
        }
    }
    private DelegateResponse processCancelServiceEopRequest(DelegateContext ctx)
    {
        try
        {
            long subscriberIndex = getRequiredLongParameter(ctx, PARAM_SUBSCRIBER_INDEX);
            long serviceTransactionIndex = getRequiredLongParameter(ctx, PARAM_SERVICE_TRANSACTION_INDEX);
            Subscriber subscriber = validateSubscriber(subscriberIndex);
            if (subscriber == null)
            {
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP, "Invalid subscriber index");
            }
            ServicesTransactions serviceTransaction = validateServiceTransaction(serviceTransactionIndex);
            if (serviceTransaction == null)
            {
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP,
                        "Invalid service transaction index");
            }
            // Check for existing cancellation requests to prevent duplicates
            if (isServiceTransactionAlreadyScheduled(subscriberIndex, serviceTransactionIndex))
            {
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP,
                        "A cancellation request is already scheduled for this service transaction.");
            }
            // Create and persist SwitchProductConfigEOP
            SwitchProductConfigEOP configEOP = createAndValidateSwitchProductConfigEOP(subscriberIndex, serviceTransaction);
            if (configEOP == null)
            {
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP,
                        "Failed to create SwitchProductConfigEOP");
            }
            updateContext(ctx, configEOP, true);
            // Create and persist SwitchProductConfigEOPDetails
            SwitchProductConfigEOPDetails configEOPDetails = createSwitchProductConfigEOPDetails(ctx, serviceTransaction,
                    configEOP.getPlanChangeRequestIndex());
            if (configEOPDetails == null)
            {
                // Rollback: delete the previously created SwitchProductConfigEOP
                deleteSwitchProductConfigEOP(configEOP.getPlanChangeRequestIndex());
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP,
                        "Failed to create SwitchProductConfigEOPDetails");
            }
            LOGGER.info("Cancel Service EOP request processed for subscriberIndex: " + subscriberIndex + ", serviceTransactionIndex: "
                    + serviceTransactionIndex);
            return createSuccessResponse(ctx);
        }
        catch (Exception e)
        {
            LOGGER.error("Error processing Cancel Service EOP request: " + e.getMessage(), e);
            return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_SCHEDULE_CANCEL_SERVICE_EOP, e.getMessage());
        }
    }
    private boolean isServiceTransactionAlreadyScheduled(long subscriberIndex, long serviceTransactionIndex)
    {
        try
        {
            // Query for existing EOP details
            List<SwitchProductConfigEOPDetails> existingDetails = SwitchProductConfigEOPDetailsLocalServiceUtil
                    .getByUserIndexAndServiceTransactionIndex(subscriberIndex, serviceTransactionIndex);
            return !existingDetails.isEmpty();
        }
        catch (SystemException e)
        {
            LOGGER.error("Error checking if service transaction is already scheduled", e);
            return false; // Assume not scheduled in case of error
        }
    }
    private DelegateResponse processRevokeServiceEopRequest(DelegateContext ctx)
    {
        try
        {
            long subscriberIndex = getRequiredLongParameter(ctx, PARAM_SUBSCRIBER_INDEX);
            Subscriber subscriber = validateSubscriber(subscriberIndex);
            if (subscriber == null)
            {
                return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_REVOKE_CANCEL_SERVICE_EOP, "Invalid subscriber index");
            }
            // Determine if revoking a specific service EOP or all for the subscriber
            Optional<Long> serviceTransactionIndex = getOptionalLongParameter(ctx, PARAM_SERVICE_TRANSACTION_INDEX);
            if (serviceTransactionIndex.isPresent())
            {
                revokeSpecificServiceEop(ctx, subscriberIndex, serviceTransactionIndex.get());
            }
            else
            {
                revokeAllServiceEopsForSubscriber(subscriberIndex);
            }
            LOGGER.info("Revoke Service EOP request processed for subscriberIndex: " + subscriberIndex);
            return createSuccessResponse(ctx);
        }
        catch (Exception e)
        {
            LOGGER.error("Error processing Revoke Service EOP request: " + e.getMessage(), e);
            return createErrorResponse(ctx, SubscriberActivityErrorKeys.KEY_FAILED_REVOKE_CANCEL_SERVICE_EOP, e.getMessage());
        }
    }
    private long getRequiredLongParameter(DelegateContext ctx, String paramName)
    {
        return Optional.ofNullable(ctx.getStringValue(paramName)).filter(StringUtils::isNotEmpty).map(Long::parseLong)
                .orElseThrow(() -> new IllegalArgumentException("Missing required parameter: " + paramName));
    }
    private Optional<Long> getOptionalLongParameter(DelegateContext ctx, String paramName)
    {
        return Optional.ofNullable(ctx.getStringValue(paramName)).filter(StringUtils::isNotEmpty).map(Long::parseLong);
    }
    private Subscriber validateSubscriber(long subscriberIndex)
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            LOGGER.debug("Validated subscriber with index: " + subscriberIndex);
            return subscriber;
        }
        catch (PortalException | SystemException e)
        {
            LOGGER.error("Error fetching subscriber with index: " + subscriberIndex, e);
            return null;
        }
    }
    private ServicesTransactions validateServiceTransaction(long serviceTransactionIndex)
    {
        try
        {
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            LOGGER.debug("Validated service transaction with index: " + serviceTransactionIndex);
            return serviceTransaction;
        }
        catch (PortalException | SystemException e)
        {
            LOGGER.error("Error fetching service transaction with index: " + serviceTransactionIndex, e);
            return null;
        }
    }
    private SwitchProductConfigEOP createAndValidateSwitchProductConfigEOP(long subscriberIndex, ServicesTransactions serviceTransaction)
            throws SystemException
    {
        // Create a new SwitchProductConfigEOP instance
        SwitchProductConfigEOP configEOP = SwitchProductConfigEOPLocalServiceUtil
                .createSwitchProductConfigEOP(CounterLocalServiceUtil.increment(SwitchProductConfigEOP.class.getName()));
        // Set the necessary fields
        configEOP.setUserIndex(subscriberIndex);
        configEOP.setPlanIndex(serviceTransaction.getPlanIndex());
        configEOP.setCreateDate(new Date());
        configEOP.setEffectiveDate(serviceTransaction.getEndDate());
        configEOP.setOperationType(SwitchProductConfigEOPConstants.cancelOperationType);
        // Persist and return the new instance
        SwitchProductConfigEOP savedConfigEOP = SwitchProductConfigEOPLocalServiceUtil.addSwitchProductConfigEOP(configEOP);
        LOGGER.debug("Created SwitchProductConfigEOP with index: " + savedConfigEOP.getPlanChangeRequestIndex());
        return savedConfigEOP;
    }
    private void updateContext(DelegateContext ctx, SwitchProductConfigEOP configEOP, boolean isNew)
    {
        ctx.setValue("planChangeRequestIndex", configEOP.getPlanChangeRequestIndex());
        ctx.setValue(SwitchProductConfigEOP.class.getName(), configEOP);
        ctx.overRideOldObjectValue("oldObject", isNew ? null : configEOP);
        ctx.overRideOldObjectValue("newObject", isNew ? configEOP : null);
        LOGGER.debug("Updated context with the SwitchProductConfigEOP Information");
    }
    private void updateContext(DelegateContext ctx, long planChangeRequestIndex, boolean isNew) throws PortalException, SystemException
    {
        SwitchProductConfigEOP configEOP = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOP(planChangeRequestIndex);
        updateContext(ctx, configEOP, isNew);
    }
    private SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(DelegateContext context, ServicesTransactions serviceTransaction,
            long planChangeRequestIndex) throws SystemException, AlepoCustomException
    {
        SwitchProductConfigEOPDetails configEopDetails = ServiceConfigEOPConversionUtil.getInstance(operationCode).toEOPDetails(serviceTransaction,
                planChangeRequestIndex, SwitchProductConfigEOPConstants.CommandType.CANCEL.getState());
        configEopDetails.setState(ServiceState.CANCELLED.getIntValue());
        SwitchProductConfigEOPDetails savedDetails = SwitchProductConfigEOPDetailsLocalServiceUtil.addSwitchProductConfigEOPDetails(configEopDetails);
        LOGGER.debug("Created SwitchProductConfigEOPDetails with index: " + savedDetails.getPlanChangeDetailsIndex());
        return savedDetails;
    }
    private void revokeSpecificServiceEop(DelegateContext ctx, long subscriberIndex, long serviceTransactionIndex)
    {
        try
        {
            // Find the details for the specific service transaction
            List<SwitchProductConfigEOPDetails> detailsList = SwitchProductConfigEOPDetailsLocalServiceUtil
                    .getByUserIndexAndServiceTransactionIndex(subscriberIndex, serviceTransactionIndex);
            if (!detailsList.isEmpty())
            {
                long planChangeRequestIndex = detailsList.get(0).getPlanChangeRequestIndex();
                // Delete the details and associated config
                deleteDetailsAndConfig(detailsList, planChangeRequestIndex);
                LOGGER.info("Revoked specific service EOP for subscriberIndex: " + subscriberIndex + ", serviceTransactionIndex: "
                        + serviceTransactionIndex);
                updateContext(ctx, planChangeRequestIndex, false);
            }
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error("Error revoking specific service EOP", e);
        }
    }
    private void revokeAllServiceEopsForSubscriber(long subscriberIndex)
    {
        try
        {
            // Find all cancel operations for the subscriber
            List<SwitchProductConfigEOP> configEOPList = SwitchProductConfigEOPLocalServiceUtil
                    .getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
            // Revoke each cancel operation
            configEOPList.forEach(configEOP -> {
                try
                {
                    List<SwitchProductConfigEOPDetails> detailsList = SwitchProductConfigEOPDetailsLocalServiceUtil
                            .getByPlanChangeRequest(configEOP.getPlanChangeRequestIndex());
                    deleteDetailsAndConfig(detailsList, configEOP.getPlanChangeRequestIndex());
                }
                catch (SystemException | PortalException e)
                {
                    LOGGER.error("Error revoking service EOPs for PlanChangeRequestIndex: " + configEOP.getPlanChangeRequestIndex(), e);
                }
            });
            LOGGER.info("Revoked all service EOPs for subscriberIndex: " + subscriberIndex);
        }
        catch (SystemException e)
        {
            LOGGER.error("Error fetching SwitchProductConfigEOPs for subscriber", e);
        }
    }
    private void deleteDetailsAndConfig(List<SwitchProductConfigEOPDetails> detailsList, long planChangeRequestIndex)
            throws SystemException, PortalException
    {
        detailsList.forEach(detail -> {
            try
            {
                SwitchProductConfigEOPDetailsLocalServiceUtil.deleteSwitchProductConfigEOPDetails(detail.getPlanChangeDetailsIndex());
            }
            catch (PortalException | SystemException e)
            {
                LOGGER.error("Error deleting SwitchProductConfigEOPDetails", e);
            }
        });
        deleteSwitchProductConfigEOP(planChangeRequestIndex);
        LOGGER.debug("Deleted details and config for planChangeRequestIndex: " + planChangeRequestIndex);
    }
    private void deleteSwitchProductConfigEOP(long planChangeRequestIndex) throws SystemException, PortalException
    {
        SwitchProductConfigEOPLocalServiceUtil.deleteSwitchProductConfigEOP(planChangeRequestIndex);
        LOGGER.debug("Deleted SwitchProductConfigEOP with index: " + planChangeRequestIndex);
    }
    private DelegateResponse createErrorResponse(DelegateContext context, String errorKey, String errorMessage)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operationCode, errorKey, errorMessage);
        return response;
    }
    private DelegateResponse createSuccessResponse(DelegateContext context)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }
}