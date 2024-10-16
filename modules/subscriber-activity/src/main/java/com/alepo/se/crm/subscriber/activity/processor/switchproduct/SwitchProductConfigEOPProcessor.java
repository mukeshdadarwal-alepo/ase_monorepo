package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_SUCCESS;


import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.enums.SwitchProductConfigEOPConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.crm.subscriber.activity.processor.utils.ServiceConfigEOPConversionUtil;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

@Component(service = RequestProcessorAbstract.class)
public class SwitchProductConfigEOPProcessor extends RequestProcessor
{

    private static final Log logger = LogFactoryUtil.getLog(SwitchProductConfigEOPProcessor.class);
    private static final String PRODUCT_INDEX_KEY = "productIndex";
    private static final String CARRY_FORWARD_SERVICES_KEY = "carryForwardServicesTransactions";
    private static final String SERVICE_REQUEST_TO_PURCHASE_KEY = "serviceRequestToPurchaseList";
    private static final String SERVICE_TRANSACTIONS_TO_CANCEL_KEY = "serviceTransactionsToCancel";
    private Subscriber subscriber;
    private SubscriberDetail subscriberDetail;
    private long eopRequestIndex;
    private long destinationPlanIndex;

    public SwitchProductConfigEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return configureEndOfPeriodSwitch(ctx);
    }


    private DelegateResponse configureEndOfPeriodSwitch(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            DelegateResponse switchProductConfigEopContext = new SwitchProductEOPFacade().prepareSwitchProductConfigContextForEOP(ctx);
            if (ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN.equalsIgnoreCase(switchProductConfigEopContext.getStatusKey()))
            {
                return switchProductConfigEopContext;
            }
            subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            destinationPlanIndex = Long.valueOf(ctx.getStringValue(PRODUCT_INDEX_KEY));
            // Check if any switch product EOP is already scheduled for this subscriber
            if (isSwitchProductEopAlreadyScheduled(subscriber.getSubscriberIndex()))
            {
                response.setStatusKey(ctx.getOperationCode(), "KEY_SWITCH_PRODUCT_EOP_ALREADY_SCHEDULED",
                        "A switch product EOP request is already scheduled for this subscriber.");
                return response;
            }
            // then revoke it
            isSwitchProductEopAlreadyScheduledThenRevoke(subscriber.getSubscriberIndex());
            // Process the EOP switch
            createEndOfPeriodRequest(ctx);
            handleServiceOptionsCancellation(ctx);
            handleServiceOptionsCarryForward(ctx);
            handleServiceOptionsPurchase(ctx);
            updateSubscriberDetail();
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (AlepoCustomException | SystemException | PortalException | AlepoRollBackException e)
        {
            logger.error("Error in configureEndOfPeriodSwitch: " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), "", e.getMessage());
        }
        return response;
    }

    private boolean isSwitchProductEopAlreadyScheduled(long subscriberIndex)
    {
        try
        {
            // Fetch existing EOPs for the subscriber with switch product operation type
            List<SwitchProductConfigEOP> existingEops = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(
                    subscriberIndex, SwitchProductConfigEOPConstants.switchProductOperationType);
            // Check if any switch plan EOP exists for this subscriber
            return !existingEops.isEmpty();
        }
        catch (SystemException e)
        {
            logger.error("Error checking if switch product EOP is already scheduled", e);
            return false; // Assume not scheduled in case of error
        }
    }
    
    private void isSwitchProductEopAlreadyScheduledThenRevoke(long subscriberIndex)
    {
        try
        {
            // Fetch existing EOPs for the subscriber with switch product operation type
            List<SwitchProductConfigEOP> existingEops = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(
                    subscriberIndex, SwitchProductConfigEOPConstants.switchProductOperationType);
            for (SwitchProductConfigEOP switchProductConfigEOP : existingEops)
            {
                List<SwitchProductConfigEOPDetails> switchDetails = SwitchProductConfigEOPDetailsLocalServiceUtil
                        .getByPlanChangeRequest(switchProductConfigEOP.getPlanChangeRequestIndex());
                ServiceConfigEOPConversionUtil.getInstance(SwitchProductConfigEOPConstants.switchProductOperationType)
                        .removeServiceEOPConfig(switchDetails);
            }
            // Check if any switch plan EOP exists for this subscriber
        }
        catch (SystemException e)
        {
            logger.error("Error checking if switch product EOP is already scheduled", e);
        }
    }


    private void createEndOfPeriodRequest(DelegateContext ctx) throws SystemException
    {
        // Create and populate the SwitchProductConfigEOP object
        SwitchProductConfigEOP switchEopRequest = SwitchProductConfigEOPLocalServiceUtil
                .createSwitchProductConfigEOP(CounterLocalServiceUtil.increment(SwitchProductConfigEOP.class.getName()));
        switchEopRequest.setUserIndex(subscriber.getSubscriberIndex());
        switchEopRequest.setPlanIndex(destinationPlanIndex);
        switchEopRequest.setCreateDate(new Date());
        switchEopRequest.setEffectiveDate(((Subscriber) ctx.getValue(Subscriber.class.getName())).getExpiryDate());
        switchEopRequest.setOperationType(SwitchProductConfigEOPConstants.switchProductOperationType);
        // Persist the SwitchProductConfigEOP object
        switchEopRequest = SwitchProductConfigEOPLocalServiceUtil.addSwitchProductConfigEOP(switchEopRequest);
        // Update the context with the new EOP request
        ctx.setValue("planChangeRequestIndex", switchEopRequest.getPlanChangeRequestIndex());
        ctx.setValue(SwitchProductConfigEOP.class.getName(), switchEopRequest);
        ctx.overRideOldObjectValue("oldObject", "");
        ctx.overRideOldObjectValue("newObject", switchEopRequest);
        eopRequestIndex = switchEopRequest.getPlanChangeRequestIndex();
    }


    @SuppressWarnings("unchecked")
    private void handleServiceOptionsCancellation(DelegateContext ctx) throws AlepoCustomException
    {
        if (!ctx.containsKey(SERVICE_TRANSACTIONS_TO_CANCEL_KEY))
        {
            return;
        }
        List<ServiceRequest> servicesToCancel = (List<ServiceRequest>) ctx.getValue(SERVICE_TRANSACTIONS_TO_CANCEL_KEY);
        logger.info("Services transactions to cancel: " + servicesToCancel.size());
        ServiceConfigEOPConversionUtil eopConverter = ServiceConfigEOPConversionUtil.getInstance(ctx.getOperationCode());
        for (ServiceRequest serviceRequest : servicesToCancel)
        {
            try
            {
                // Fetch the service transaction and create EOP details for cancellation
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil
                        .getServicesTransactions(GetterUtil.getLong(serviceRequest.getServiceTransactionIndex()));
                SwitchProductConfigEOPDetails switchPlanEop = eopConverter.toEOPDetails(serviceTransaction, eopRequestIndex,
                        SwitchProductConfigEOPConstants.CommandType.CANCEL.getState());
                SwitchProductConfigEOPDetailsLocalServiceUtil.addSwitchProductConfigEOPDetails(switchPlanEop);
            }
            catch (Exception e)
            {
                logger.error("Error occurred while cancelling service: " + e.getMessage(), e);
                throw new AlepoCustomException(operation, KEY_FAILED_TO_CANCEL_SERVICE, serviceRequest.getServiceName(),
                        serviceRequest.getServiceOptionName());
            }
        }
    }


    @SuppressWarnings("unchecked")
    private void handleServiceOptionsCarryForward(DelegateContext ctx)
            throws SystemException, PortalException, AlepoRollBackException, AlepoCustomException
    {
        if (!ctx.containsKey(CARRY_FORWARD_SERVICES_KEY))
        {
            logger.info("No carry forward services transactions found");
            return;
        }
        List<ServicesTransactions> servicesToCarry = (List<ServicesTransactions>) ctx.getValue(CARRY_FORWARD_SERVICES_KEY);
        logger.info("Destination plan index: " + destinationPlanIndex + ", Services transactions to carry forward: " + servicesToCarry.size());
        ServiceConfigEOPConversionUtil eopConverter = ServiceConfigEOPConversionUtil.getInstance(ctx.getOperationCode());
        for (ServicesTransactions serviceTransaction : servicesToCarry)
        {
            logger.info("Processing service transaction: " + serviceTransaction.getServiceTransactionIndex());
            ServiceOptions serviceOption = serviceTransaction.fetchServiceOption();
            // Only carry forward auto-renew services
            if (serviceOption != null && serviceOption.isAutoRenew() || serviceOption.isPerpetual())
            {
                SwitchProductConfigEOPDetails switchPlanEop = eopConverter.toEOPDetails(serviceTransaction, eopRequestIndex,
                        SwitchProductConfigEOPConstants.CommandType.CARRYFORWARD.getState());
                switchPlanEop.setPlanIndex(destinationPlanIndex);
                SwitchProductConfigEOPDetailsLocalServiceUtil.addSwitchProductConfigEOPDetails(switchPlanEop);
            }
            logger.info("Updated service transaction: " + serviceTransaction);
        }
    }


    @SuppressWarnings("unchecked")
    private void handleServiceOptionsPurchase(DelegateContext ctx)
            throws SystemException, PortalException, AlepoRollBackException, AlepoCustomException
    {
        if (!ctx.containsKey(SERVICE_REQUEST_TO_PURCHASE_KEY))
        {
            logger.info("No services to purchase");
            return;
        }
        List<ServiceRequest> serviceRequests = (List<ServiceRequest>) ctx.getValue(SERVICE_REQUEST_TO_PURCHASE_KEY);
        logger.info("Processing " + serviceRequests.size() + " service requests to purchase");
        serviceRequests.forEach(serviceRequest -> {
            try
            {
                // Fetch and validate the service option
                ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
                serviceOption.validate();
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.addServicesTransactions(subscriber, subscriberDetail,
                        serviceOption, serviceRequest.getInputDataParameters(), null);
                // Create EOP details for the new service purchase
                SwitchProductConfigEOPDetails switchPlanEop = SwitchProductConfigEOPDetailsLocalServiceUtil
                        .createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption, serviceRequest.getInputDataParameters());
                // Process deposit amount
                String waiverDepositAmount = ServiceFacade.getInstance(ctx.getOperationCode())
                        .getWaiverDepositAmount(serviceTransaction, serviceRequest, ctx);
                String depositObjString = serviceTransaction.getDeposit();
                long contractIndex = ctx.containsKey("contractIndex") ? GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex"))) : 0;
                SwitchProductConfigEOPDetailsLocalServiceUtil.processSwitchProductDepositAmount(switchPlanEop, serviceOption, waiverDepositAmount,
                        contractIndex,depositObjString);
                // Set additional details and persist
                switchPlanEop.setPlanChangeRequestIndex(eopRequestIndex);
                switchPlanEop.setCommandState(SwitchProductConfigEOPConstants.CommandType.PURCHASE.getState());
                switchPlanEop.setPlanIndex(destinationPlanIndex);
                SwitchProductConfigEOPDetailsLocalServiceUtil.addSwitchProductConfigEOPDetails(switchPlanEop);
            }
            catch (Exception e)
            {
                logger.error("Error processing service request: " + serviceRequest.getServiceOptionName(), e);
            }
        });
    }


    private void updateSubscriberDetail() throws PortalException, SystemException
    {
        // Update subscriber details with new plan information
        subscriberDetail.setOnExpireAction(1);
        subscriberDetail.setNewPlanIndex((int) destinationPlanIndex);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }
}