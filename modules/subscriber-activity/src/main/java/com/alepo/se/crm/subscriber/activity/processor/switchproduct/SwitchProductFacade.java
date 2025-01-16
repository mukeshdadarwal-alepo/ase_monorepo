package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.bonusPoint.RewardPointUtils;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.helper.ServiceCancelRequestExecutionOrder;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;


/**
 * The SwitchProductFacade class is responsible for handling product switch operations. It
 * provides a high-level interface for initiating product switch requests and managing the
 * underlying processes required to complete such operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SwitchProductFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private final String operation;
    private ServiceFacade serviceFacade;


    /**
     * Constructs a new SwitchProductFacade with the specified operation code. The
     * operation code is used to identify the type of product switching operation this
     * facade instance will handle.
     *
     * @param operationCode The code representing the operation this facade will perform.
     *
     * @AIGeneratedComment.
     */
    public SwitchProductFacade(String operationCode)
    {
        operation = operationCode;
        serviceFacade = ServiceFacade.getInstance(operation);
    }


    /**
     * Creates a DelegateResponse context for retrieving services that can be canceled.
     * This method prepares the necessary context for subsequent operations that determine
     * which services are eligible for cancellation.
     *
     * @param ctx The DelegateContext containing the initial context for the operation.
     * @return A DelegateResponse containing the updated context for cancellable services.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse createContextToGetCancellableService(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            List<ServiceRequest> actualServiceRequestList = getActualServiceRequestList(ctx, subscriber);
            ctx.setValue("actualServiceRequestList", actualServiceRequestList);
            List<ServicesTransactions> serviceTransactionsList = ServicesTransactionsLocalServiceUtil
                    .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            List<ServicesTransactions> serviceTransactionsNotCancelledList = ServicesTransactionsLocalServiceUtil
                    .getSubscriberNonCancelServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            ctx.setValue("serviceTransactionsToCancel",
                    getServiceTransactionsToCancel(serviceTransactionsNotCancelledList, actualServiceRequestList));
            ctx.setValue("carryForwardServicesTransactions", getServiceTransactionsToCarryForward(serviceTransactionsList, actualServiceRequestList));
            ctx.setValue("serviceRequestToPurchaseList", getServiceRequestToPurchaseList(serviceTransactionsList, actualServiceRequestList));
            ctx.setValue("sourceProductIndex", subscriber.getProductIndex());
            // Setting operation success
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.debug(e);
            logger_.error(e.getMessage());
            if (e.getErrorKey().equalsIgnoreCase(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN))
            {
                response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN);
                return response;
            }
            response.setStatus(new AlepoCustomException(operation, e));
        }
        catch (SystemException e)
        {
            logger_.debug(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CANCELLABLE_SERVICE_SWITCH_NOW, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.debug(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CANCELLABLE_SERVICE_SWITCH_NOW, e.getMessage());
        }
        return response;
    }


    /**
     * Identifies which service requests from a list of transactions need to be purchased,
     * based on the actual service requests currently in place.
     *
     * @param serviceTransactionsList The list of transactions containing potential
     *            purchases.
     * @param actualServiceRequestList The current list of service requests to compare
     *            against for new purchases.
     * @return A list of ServiceRequest objects that represent new purchases.
     * @throws NoSuchServiceOptionsException If a service option in the transaction cannot
     *             be found.
     * @throws SystemException If a system-level exception occurs during the process.
     * @throws AlepoRollBackException If an exception occurs that requires a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    private List<ServiceRequest> getServiceRequestToPurchaseList(List<ServicesTransactions> serviceTransactionsList,
            List<ServiceRequest> actualServiceRequestList) throws NoSuchServiceOptionsException, SystemException, AlepoRollBackException
    {
        List<ServiceRequest> serviceRequestToPurchaseList = new ArrayList<ServiceRequest>();
        for (ServiceRequest serviceRequest : actualServiceRequestList)
        {
            if (!isRequestedOptionPresentInTransaction(serviceRequest, serviceTransactionsList))
            {
                serviceRequestToPurchaseList.add(serviceRequest);
            }
        }
        logger_.debug("Number of servicestransactions to be purchased : " + serviceRequestToPurchaseList.size());
        return serviceRequestToPurchaseList;
    }


    /**
     * Checks if the requested service option is present in any of the given transactions.
     *
     * @param serviceRequest The service request containing the option to check for.
     * @param serviceTransactionsList The list of transactions to search within.
     * @return True if the requested option is found in the transaction list, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isRequestedOptionPresentInTransaction(ServiceRequest serviceRequest, List<ServicesTransactions> serviceTransactionsList)
            throws NoSuchServiceOptionsException, SystemException, AlepoRollBackException
    {
        boolean flag = false;
        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
        serviceOptions.validate();
        for (ServicesTransactions serviceTransactions : serviceTransactionsList)
        {
            if (serviceTransactions.getServiceOptionIndex() == serviceOptions.getServiceOptionIndex())
            {
                flag = true;
                break;
            }
        }
        return flag;
    }


    /**
     * Filters and retrieves a list of ServiceRequest objects that should be canceled
     * based on a list of ServicesTransactions and the actual service requests currently
     * in effect.
     *
     * @param serviceTransactionsList The list of transactions to evaluate for
     *            cancellation.
     * @param actualServiceRequestList The current list of service requests to compare
     *            against.
     * @return A list of ServiceRequest objects that need to be canceled.
     * @throws PortalException If a portal-level exception occurs during processing.
     * @throws SystemException If a system-level exception occurs during processing.
     * @throws AlepoRollBackException If an exception occurs that requires a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    private List<ServiceRequest> getServiceTransactionsToCancel(List<ServicesTransactions> serviceTransactionsList,
            List<ServiceRequest> actualServiceRequestList) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServiceRequest> serviceRequestTocancel = new ArrayList<ServiceRequest>();
        logger_.debug("Number of active servicetransactions of the subscriber :" + serviceTransactionsList.size());
        for (ServicesTransactions serviceTransactions : serviceTransactionsList)
        {
            // add to cancel list if this option is not present in the requests
            if (!isExistingServiceOptionPresentInRequest(serviceTransactions, actualServiceRequestList))
            {
                serviceRequestTocancel.add(creatServiceRequest(serviceTransactions));
            }
        }
        logger_.debug("Number of serviceRequestTocancel to cancel " + serviceRequestTocancel.size());
        setExceQutionOrder(serviceRequestTocancel);
        return serviceRequestTocancel;
    }


    /**
     * Creates a ServiceRequest object from a given ServicesTransactions instance. This
     * method encapsulates the logic to translate a transaction into a service request
     * that can be processed by the system.
     *
     * @param serviceTransactions The transaction information used to create the service
     *            request.
     * @return A new ServiceRequest object based on the provided transaction details.
     * @throws PortalException If there is a portal-level exception during the creation
     *             process.
     * @throws SystemException If there is a system-level exception during the creation
     *             process.
     *
     * @AIGeneratedComment.
     */
    private ServiceRequest creatServiceRequest(ServicesTransactions serviceTransactions) throws PortalException, SystemException
    {
        ServiceRequest serviceRequest = new ServiceRequest();
        serviceRequest.setServiceTransactionIndex(String.valueOf(serviceTransactions.getServiceTransactionIndex()));
        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions((long) serviceTransactions.getServiceOptionIndex());
        serviceRequest.setServiceOptionName(serviceOptions.getServiceOptionName());
        serviceRequest.setPurchaseOption(serviceOptions.getPurchaseOption());
        return serviceRequest;
    }


    /**
     * Sets the execution order of service requests based on predefined criteria. This
     * method organizes service requests in a sequence that dictates the order in which
     * they should be processed.
     *
     * @param serviceRequests The list of service requests to be ordered.
     * @throws NoSuchServiceOptionsException If a requested service option does not exist.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public void setExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            serviceRequest.setPurchaseOption(serviceRequest.getPurchaseOption());
        }
        Collections.sort(serviceRequests, new ServiceCancelRequestExecutionOrder());
    }


    /**
     * Determines which service transactions should be carried forward to the next billing
     * cycle. This method assesses the service transactions list against actual service
     * requests and identifies eligible transactions for carry-forward.
     *
     * @param serviceTransactionsList The list of service transactions to evaluate.
     * @param actualServiceRequestList The list of actual service requests to compare
     *            against.
     * @return A List of ServicesTransactions that are eligible for carry-forward.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> getServiceTransactionsToCarryForward(List<ServicesTransactions> serviceTransactionsList,
            List<ServiceRequest> actualServiceRequestList) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> servicesTransactionsToCarry = new ArrayList<ServicesTransactions>();
        for (ServicesTransactions serviceTransactions : serviceTransactionsList)
        {
            if (isExistingServiceOptionPresentInRequest(serviceTransactions, actualServiceRequestList))
            {
                servicesTransactionsToCarry.add(serviceTransactions);
            }
        }
        return servicesTransactionsToCarry;
    }


    /**
     * Checks if an existing service option is present in the service request list. This
     * method is used to determine whether a service transaction already exists within the
     * list of actual service requests.
     *
     * @param serviceTransactions The service transactions to check against the request
     *            list.
     * @param actualServiceRequestList The list of actual service requests.
     * @return True if the service option is present, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isExistingServiceOptionPresentInRequest(ServicesTransactions serviceTransactions, List<ServiceRequest> actualServiceRequestList)
            throws NoSuchServiceOptionsException, SystemException, AlepoRollBackException
    {
        boolean flag = false;
        for (ServiceRequest serviceRequest : actualServiceRequestList)
        {
            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
            serviceOptions.validate();
            if (serviceTransactions.getServiceOptionIndex() == serviceOptions.getServiceOptionIndex())
            {
                flag = true;
                break;
            }
        }
        return flag;
    }


    /**
     * Retrieves the actual list of service requests from the delegate context. This
     * method filters and compiles the list of service requests that need to be processed
     * based on the current context.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @param subscriber
     * @return An ArrayList of ServiceRequest objects that are to be processed.
     *
     * @AIGeneratedComment.
     */
    private ArrayList<ServiceRequest> getActualServiceRequestList(DelegateContext ctx, Subscriber subscriber)
            throws AlepoRollBackException, NoSuchServiceOptionsException, SystemException
    {
        ArrayList<ServiceRequest> serviceRequestsList = new ArrayList<ServiceRequest>();
        // ServiceFacade serviceFacade = new ServiceFacade();
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        // serviceFacade.setExceQutionOrder(serviceRequests); //As it is already handled
        // in processContextAndValidate method
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            validateIfServiceAllowedInSwitchPlan(serviceRequest, subscriber);
            serviceRequest.log(logger_);
            serviceRequestsList.add(serviceRequest);
        }
        return serviceRequestsList;
    }


    /**
     * Processes the purchase of requested services for a subscriber within the provided
     * context. This method handles the logic related to service selection, validation,
     * and finalization of service purchase transactions.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public void purchaseRequestedServices(DelegateContext ctx) throws SystemException, PortalException, AlepoRollBackException
    {
        logger_.debug("Purchasing services in switch product");
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        List<Long> serviceOptionsList = new ArrayList<>();
        if (ctx.getValue("serviceRequestToPurchaseList") != null)
        {
            List<ServiceRequest> serviceRequests = (List<ServiceRequest>) ctx.getValue("serviceRequestToPurchaseList");
            // The execution order for purchase service is already set in the context
            // object serviceRequestToPurchaseList
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            Object changedAttributes = ctx.getValue("changedAttributes");
            SortedMap<String, Object> updatedChangedAttributes = new TreeMap<String, Object>();
            if (changedAttributes != null)
            {
                updatedChangedAttributes.putAll((SortedMap<String, Object>) changedAttributes);
            }
            for (ServiceRequest serviceRequest : serviceRequests)
            {
                serviceRequest.log(logger_);
                ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
                serviceOption.validate();
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.addServicesTransactions(subscriber, subscriberDetail,
                        serviceOption, serviceRequest.getInputDataParameters(), null);
                String waiverDepositAmount = serviceFacade.getWaiverDepositAmount(serviceTransaction, serviceRequest, ctx);
                String setupFeeWaiverAmount = serviceFacade.getSetupFeeWaiverAmount(serviceTransaction, serviceRequest, ctx);
                long contractIndex = 0;
                if (ctx.containsKey("contractIndex"))
                {
                    contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
                }
                // HERE WE PROCESS SERVICE FEE WAIVER AMOUNT
                ServicesTransactionsLocalServiceUtil.processServiceDepositAmount(serviceTransaction, serviceOption, waiverDepositAmount,
                        contractIndex);
                ServicesTransactionsLocalServiceUtil.processServiceSetupFeeAmount(serviceTransaction, serviceOption, setupFeeWaiverAmount,
                        contractIndex);
                ctx.setValue("serviceIndex", String.valueOf(serviceTransaction.getServiceIndex()));
                ctx.setValue("servicesTransactionIndex", String.valueOf(serviceTransaction.getServiceTransactionIndex()));
                if (serviceOption.getRewardPoint() > 0)
                {
                    serviceOptionsList.add(serviceOption.getServiceOptionIndex());
                }
                updatedChangedAttributes.putAll(serviceRequest.getInputDataParameters());
                ServiceBankFacade.getInstance().allocatedServiceBank(serviceTransaction, serviceOption);
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            }
            ctx.setValue("changedAttributes", updatedChangedAttributes);
            long bonusPoints = RewardPointUtils.getRewardPoint(ctx);
            if (bonusPoints > 0 && ContextHelperUtil.getOpereationCode().equalsIgnoreCase("SwitchProduct"))
            {
                String comments = RewardPointUtils.getComments(ctx);
                RewardPointUtils.setRewardPointAndMakeStatement(bonusPoints, subscriberDetail.getUserIndex(), comments, serviceOptionsList);
            }
        }
    }


    /**
     * Updates subscriber information based on the data provided in the delegate context.
     * This method is responsible for persisting changes to a subscriber's profile, such
     * as plan updates or personal information modifications.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    public void updateSubscriber(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        long maxDebt = subscriber.getMaxDebt();
        Long destPlanIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("productIndex")));
        Plan destPlan = PlanLocalServiceUtil.getPlan(destPlanIndex);
        subscriber.setAccountStatusDate(ctx.getDateStamp());
        subscriber.setOldPlanIndex(subscriber.getProductIndex());
        subscriber.setBarringStatus(0);
        String operation = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        if (PipelineOperationsConstants.SWITCHPRODUCT.equals(operation))
        {
            activateAccountAndSetDates(destPlan, subscriber);
        }
        else
        {
            subscriber.activateAccountAndSetDates(destPlan);
        }
        // assignSubscriberMaxDebt was not required as the use case is just to maintain
        // the previous maxDebt before switch plan instead of that just assigning old
        // maxDebt
        subscriber.setMaxDebt(maxDebt);
        ctx.setValue("accountIndex", String.valueOf(destPlan.getBillingPolicyIndex()));
        logger_.debug("subscriber updated " + subscriber);
        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        // Setting new plan index for reading in billing
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        subscriberDetail.setNewPlanIndex((int) destPlan.getPlanIndex());
        logger_.debug("subscriberDetail updated " + subscriberDetail);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Activates a subscriber's account and sets the relevant dates according to the
     * provided plan. This method is typically called during the onboarding process or
     * when a plan change necessitates account activation.
     *
     * @param plan The plan to associate with the subscriber's account.
     * @param subscriber The subscriber whose account is to be activated.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    private void activateAccountAndSetDates(Plan plan, Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        logger_.info("activating subscriber:" + subscriber);
        BillingPolicy billingPolicy = plan.billingPolicy();
        Date contextDate = ContextHelperUtil.getContextDate();
        subscriber.setFirstActivationDate(contextDate);
        subscriber.setUserActive(true);
        subscriber.setStartDate(contextDate);
        subscriber.setBarringStatus(0);
        subscriber.setBillingPolicyIndex(plan.getBillingPolicyIndex());
        subscriber.setPIndex(plan.getPlanIndex());
        subscriber.setMaxDebt(billingPolicy.getMaxPaymentDebt());
    }


    /**
     * Updates service transactions that are eligible to be carried forward to the next
     * billing cycle. This method processes the carry-forward logic for services
     * transactions within the given context.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public void updateCarryForwardServiceTransaction(DelegateContext ctx) throws SystemException, PortalException, AlepoRollBackException
    {
        if (ctx.containsKey("carryForwardServicesTransactions"))
        {
            Long destPlanIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("productIndex")));
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))));
            List<ServicesTransactions> servicesTransactionsToCarry = (List<ServicesTransactions>) ctx.getValue("carryForwardServicesTransactions");
            for (ServicesTransactions servicesTransactions : servicesTransactionsToCarry)
            {
                logger_.debug("ServicesTransactions being carried forward : " + servicesTransactions);
                // Setting new plan index in servicesTransactions
                servicesTransactions.setPlanIndex(destPlanIndex);
                if (servicesTransactions.fetchServiceOption().isAutoRenew())
                {
                    // Cancelling banks related to serviceTransaction
                    ServiceBankFacade.getInstance().cancelBank(servicesTransactions);
                    // Setting startDate of servicesTransactions to current date --
                    // SER-1683
                    servicesTransactions.setStartDate(ctx.getDateStamp());
                    servicesTransactions.setServiceCycleCount(servicesTransactions.getServiceCycleCount() + 1);
                    // Setting endDate of servicesTransactions from billing policy
                    ServiceOptions serviceOptions = servicesTransactions.fetchServiceOption();
                    servicesTransactions = ServicesTransactionsLocalServiceUtil.setEndDate(servicesTransactions, serviceOptions, subscriber);
                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransactions);
                    // Re-allocating banks with
                    ServiceBankFacade.getInstance().allocatedServiceBank(servicesTransactions, serviceOptions);
                }
                else if (servicesTransactions.fetchServiceOption().isPerpetual())
                {
                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransactions);
                }
                logger_.debug("ServicesTransactions updated after carried forward : " + servicesTransactions);
            }
            // called to update tokens for perpetual services SER-1708
            // call made as new plan index is not updated for perpetual service and tokens
            // not updated
            SubscriberLocalServiceUtil.setTokens(subscriber);
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriber.getSubscriberIndex());
            ctx.setValue(Subscriber.class.getName(), subscriber);
        }
    }


    /**
     * Cancels eligible services for a subscriber based on the context provided. It
     * identifies services that a subscriber is no longer eligible for and initiates the
     * cancellation process.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @throws AlepoCustomException If a custom exception specific to the Alepo system
     *             occurs.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public void cancelEligibleService(DelegateContext ctx) throws AlepoCustomException
    {
        if (ctx.containsKey("serviceTransactionsToCancel"))
        {
            List<ServiceRequest> servicesTransactionsListToCancel = (List<ServiceRequest>) ctx.getValue("serviceTransactionsToCancel");
            for (ServiceRequest serviceRequest : servicesTransactionsListToCancel)
            {
                String serviceOptionName = "";
                String serviceName = "";
                try
                {
                    ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil
                            .getServicesTransactions(GetterUtil.getLong(serviceRequest.getServiceTransactionIndex()));
                    logger_.debug("ServicesTransaction being cancelled : " + servicesTransactions);
                    Services services = ServicesLocalServiceUtil.getServices((long) servicesTransactions.getServiceIndex());
                    ctx.setValue("serviceIndex", String.valueOf(servicesTransactions.getServiceIndex()));
                    ctx.setValue("servicesTransactionIndex", String.valueOf(servicesTransactions.getServiceTransactionIndex()));
                    ServiceOptions fetchServiceOption = servicesTransactions.fetchServiceOption();
                    serviceName = services.getServiceName();
                    ctx.setValue("serviceOptionName", fetchServiceOption.getServiceOptionName());
                    ctx.setValue("serviceName", serviceName);
                    ctx.setValue(ServicesTransactions.class.getName(), servicesTransactions);
                    ctx.setValue(ServiceOptions.class.getName(), servicesTransactions.fetchServiceOption());
                    //
                    CanceledServiceOptionThreadLocal.addServiceOptionIndex(fetchServiceOption.getServiceOptionIndex(),
                            (long) servicesTransactions.getUserIndex());
                    ServicesTransactionsLocalServiceUtil.cancelServiceTransactionSwitchNow(servicesTransactions,
                            (Subscriber) ctx.getValue(Subscriber.class.getName()), (ServiceOptions) ctx.getValue(ServiceOptions.class.getName()),
                            ctx.getDateStamp());
                    ServiceBankFacade serviceBankFacade = ServiceBankFacade.getInstance();
                    serviceBankFacade.cancelBank(servicesTransactions);
                }
                catch (AlepoRollBackException se)
                {
                    logger_.error("Error Occurred while cancelling service" + se.getMessage());
                    logger_.trace(se);
                    throw new AlepoCustomException(operation, se);
                }
                catch (SystemException se)
                {
                    logger_.error("Error Occurred while cancelling service" + se.getMessage());
                    logger_.error(se);
                    throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, serviceName,
                            serviceOptionName);
                }
                catch (PortalException pe)
                {
                    logger_.error("Error Occurred while cancelling service" + pe.getMessage());
                    logger_.error(pe);
                    throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, serviceName,
                            serviceOptionName);
                }
            }
        }
    }


    /**
     * Sets the subscriber's product index to the source product as part of the product
     * change process. It updates the subscriber's product index in the context to the
     * source product index prior to initiating a product switch.
     *
     * @param ctx The delegate context containing necessary data for processing.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failed operation.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberProductIndexToSrcProduct(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        String enableBilling = "1";
        enableBilling = ConfUtil.getInstance().getKeyValue("Billing", "EnableBilling", "admin.conf");
        if (StringUtils.isBlank(enableBilling))
        {
            enableBilling = "1";
        }
        if (enableBilling.equals("1"))
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            Long sourcePlanIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("sourceProductIndex")));
            subscriber.setPIndex(sourcePlanIndex.intValue());
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            logger_.debug("Subscriber product index set to source plan so that it is read by billing : " + subscriber.getProductIndex());
        }
        else
        {
            logger_.debug("Billing is disable so no neeed to set plan index for Billing");
        }
    }


    private void validateIfServiceAllowedInSwitchPlan(ServiceRequest serviceRequest, Subscriber subscriber)
    {
        boolean isSimType = TagsAndTokensLocalServiceUtil.isTagAndTokenExists(Services.class.getName(), serviceRequest.getServiceIndex(),
                StringPoolExt.SIM_TYPE);
        if (isSimType && !subscriber.hasEsim())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SERVICE_NOT_ALLOWED_FOR_SWITCH, serviceRequest.getServiceName());
        }
    }
}
