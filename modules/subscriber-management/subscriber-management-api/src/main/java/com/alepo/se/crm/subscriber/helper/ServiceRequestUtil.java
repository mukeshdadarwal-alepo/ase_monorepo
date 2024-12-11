package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;


/**
 * Provides utility functions for handling service requests within the system. This class
 * contains static methods to process, validate, and manage service requests as part of
 * business workflows. It is designed to be used by various parts of the system where
 * service request processing is required.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ServiceRequestUtil
{

    private static final String SERVICE_PREFIX = "service_";
    private static final String PRARMETER_SUFIX = "_parameters";
    private static final String ADD_SUBSCRIBER = "addSubscriber";
    private static final String SERVICE_IDENTIFIER = "_identifier";
    private static final String PURCHASE_SERVICE = "purchaseService";
    private static final String PURCHASE_SERVICE_EOP = "purchaseServiceEOP";
    private static final String ADD_SUBSCRIBER_MIGRATION = "addSubscriberMigration";
    private static final String SWITCH_PRODUCT = "SwitchProduct";
    private static final String ADD_SUBSCRIPTION_SERVICE = "addSubscriptionService";
    private static final String ADD_AFFILIATE_SERVICE = "addAffiliate";
    private static final String ADD_AFFILIATE_WITH_PLAN_SERVICE = "addAffiliateWithPlan";
    private final static String SERVICE_OPTIONS_ASSOCIATED_WITH_PLAN = "getPlansServiceOptions.list";
    protected static final Log logger_ = LogFactoryUtil.getLog(ServiceRequestUtil.class.getName());


    /**
     * Private constructor to prevent instantiation of the utility class. This class is
     * designed to be used statically and should not be instantiated or subclassed.
     *
     * @AIGeneratedComment.
     */
    private ServiceRequestUtil()
    {
        super();
    }


    /**
     * Processes the delegate context for service requests and performs validation. It
     * ensures that all the necessary parameters and conditions are met for the service
     * request to proceed. If the validation fails, it throws an AlepoRollBackException to
     * indicate the transaction must be rolled back.
     * 
     * @param ctx The delegate context containing the service request information to be
     *            processed and validated.
     * @return A list of validated ServiceRequest objects ready for further processing.
     * @throws AlepoRollBackException if validation fails, indicating that the transaction
     *             should be rolled back.
     *
     * @AIGeneratedComment.
     */
    public static List<ServiceRequest> processContextAndValidate(DelegateContext ctx) throws AlepoRollBackException
    {
        Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
        String productName = ctx.getStringValue("productName");
        boolean isFromPurchaseServices = GetterUtil.getBoolean(ctx.getStringValue("fromPurchaseServices"), false);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        List<ServiceRequest> returnServiceRequestObject = new ArrayList<ServiceRequest>();
        // List<ServiceOptions> serviceOptsToDriveAccValidity = new
        // ArrayList<ServiceOptions>();
        try
        {
            Plan planObj = PlanLocalServiceUtil.getPlan(productName);
            if (isFromPurchaseServices && null == planObj)
            {
                planObj = PlanLocalServiceUtil.getPlan(subscriber.getProductName());
            }
            int compulsoryServiceOptionCount = 0;
            if (MapUtils.isNotEmpty(ctxRequestMap))
            {
                for (Entry<String, Object> entry : ctxRequestMap.entrySet())
                {
                    if (containsServiceName(entry))
                    {
                        String serviceName = entry.getKey().replace(SERVICE_PREFIX, "");
                        String serviceOptionName = ContextHelperUtil.getString(entry.getValue());
                        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceName, serviceOptionName);
                        Services service = (Services) ServicesLocalServiceUtil.getServices(serviceName);
                        if (serviceOptions.getPurchaseOption() == 0)
                        {
                            compulsoryServiceOptionCount += 1;
                        }
                        if (ctx.getOperationCode().equalsIgnoreCase(ADD_SUBSCRIBER) && isServiceAssociatedWithPlan(service.getServiceIndex(),
                                planObj.getPlanIndex(), serviceOptions.getServiceOptionIndex()))
                        {
                            processServiceRequest(ctx, ctxRequestMap, returnServiceRequestObject, serviceName, serviceOptionName, service,
                                    serviceOptions);
                        }
                        else if ((ctx.getOperationCode().equalsIgnoreCase(ADD_SUBSCRIBER) || isFromPurchaseServices)
                                && !isServiceAssociatedWithPlan(service.getServiceIndex(), planObj.getPlanIndex(),
                                        serviceOptions.getServiceOptionIndex()))
                        {
                            if (isFromPurchaseServices)
                            {
                                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_PURCHASE_SERVICE_NOT_ASSOCIATED_WITH_PLAN);
                            }
                            else
                            {
                                throw new AlepoRollBackException(ctx.getOperationCode(),
                                        SubscriberManagementErrorKeys.KEY_SERVICE_NOT_ASSOCIATED_WITH_PLAN);
                            }
                        }
                        else if (ctx.getOperationCode().equalsIgnoreCase(SWITCH_PRODUCT) && !isServiceAssociatedWithPlan(service.getServiceIndex(),
                                Long.valueOf(ctx.getStringValue("productIndex")), serviceOptions.getServiceOptionIndex()))
                        {
                            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN);
                        }
                        else
                        {
                            processServiceRequest(ctx, ctxRequestMap, returnServiceRequestObject, serviceName, serviceOptionName, service,
                                    serviceOptions);
                        }
                    }
                }
                String mandatoryServiceCheckAssociatedWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "mandatoryServiceCheckAssociatedWithPlan");
                if (ctx.getOperationCode().equalsIgnoreCase(ADD_SUBSCRIBER) && "true".equalsIgnoreCase(mandatoryServiceCheckAssociatedWithPlan))
                {
                    String query = SqlQueriesUtil.getInstance().getQuery(SERVICE_OPTIONS_ASSOCIATED_WITH_PLAN);
                    query = query.replace("SELECT_CLAUSE", "count(distinct(so.SERVICEINDEX))");
                    query = query.replace("WHERE_CLAUSE", "PLANINDEX=" + planObj.getPlanIndex() + " and so.PURCHASEOPTION=0");
                    logger_.info("Excuting query : " + query);
                    List<Object> sOptionList = new ArrayList<Object>();
                    sOptionList = CustomQueryLocalServiceUtil.queryResultSet(query, 100);
                    int totalcompulsoryServiceOptionCount = Integer.parseInt(String.valueOf(sOptionList.get(0)));
                    if (compulsoryServiceOptionCount != totalcompulsoryServiceOptionCount)
                    {
                        throw new AlepoRollBackException(ctx.getOperationCode(),
                                SubscriberManagementErrorKeys.KEY_MISSING_COMPULSORY_SERVICE_ASSOCIATED_WITH_PLAN);
                    }
                }
            }
            if (!ctx.containsKey("isMigration"))
            {
                setExceQutionOrder(returnServiceRequestObject);
            }
        }
        catch (SystemException | NoSuchServiceOptionsException | NoSuchServicesException e)
        {
            logger_.error(e);
            throw new AlepoRollBackException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e.getStackTrace());
        }
        return returnServiceRequestObject;
    }


    /**
     * Processes a service request within a given context, mapping the request parameters
     * and updating the list of service requests. This method is typically used to handle
     * service-related actions such as activations or modifications.
     * 
     * @param ctx The delegate context in which the service request is being processed.
     * @param ctxRequestMap A map containing the request parameters.
     * @param returnServiceRequestObject A list to which processed service requests are
     *            added.
     * @param serviceName The name of the service to be processed.
     * @param serviceOptionName The name of the service option to be considered in the
     *            request.
     * @param service The service object that is being processed.
     * @param serviceOptions
     *
     * @AIGeneratedComment.
     */
    private static void processServiceRequest(DelegateContext ctx, Map<String, Object> ctxRequestMap, List<ServiceRequest> returnServiceRequestObject,
            String serviceName, String serviceOptionName, Services service, ServiceOptions serviceOptions)
            throws NoSuchServiceOptionsException, SystemException, AlepoRollBackException
    {
        {
            ServiceOptions serviceOption = (ServiceOptions) ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
            Map<String, String> inputDataParameters = getInputParameterMap(ctxRequestMap, serviceName);
            String affiliateName = ctx.getStringValue("affiliateName");
            ServiceRequest serviceRequest = ServiceRequest.createServiceRequest();
            serviceRequest.setServiceName(serviceName);
            serviceRequest.setServiceOptionName(serviceOptionName);
            serviceRequest.setServiceIndex(service.getServiceIndex());
            serviceRequest.setServiceOptionIndex(serviceOptions.getServiceOptionIndex());
            serviceRequest.setInputDataParameters(inputDataParameters);
            serviceRequest.setEventType(getEventType(ctx.getOperationCode()));
            serviceRequest.setPurchaseOption(serviceOption.getPurchaseOption());
            serviceRequest.setServiceTransactionIndex(getServiceTransactionIndex(ctx, service, serviceOption));
            serviceRequest.setProvideTokens(serviceOption.getProvidesTokens());
            serviceRequest.setRequiredTokens(serviceOption.getRequiredTokens());
            serviceRequest.setDisallowedTokens(serviceOption.getDisallowedTokens());
            if (!ctx.containsKey("isMigration"))
            {
                validate(serviceRequest);
            }
            returnServiceRequestObject.add(serviceRequest);
        }
    }


    /**
     * Checks if a given service, identified by its index, is associated with a specified
     * plan. It also considers the service option index to determine the association
     * within the context of a particular option.
     * 
     * @param serviceIndex The index of the service to check.
     * @param planIndex The index of the plan to check against the service.
     * @param serviceOptionIndex The index of the service option to consider in the
     *            association.
     * @return true if the service is associated with the plan and option; false
     *         otherwise.
     * @throws SystemException if there is a system-level error during the association
     *             check.
     *
     * @AIGeneratedComment.
     */
    public static boolean isServiceAssociatedWithPlan(long serviceIndex, long planIndex, long serviceOptionIndex) throws SystemException
    {
        try
        {
            PlanServiceOptions planServiceOptions = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptions(planIndex, serviceIndex,
                    serviceOptionIndex);
            logger_.info("planServiceOptions:" + planServiceOptions);
            if (null != planServiceOptions)
            {
                return true;
            }
            else
                return false;
        }
        catch (NoSuchPlanServiceOptionsException e)
        {
            logger_.error(e.getMessage());
        }
        return false;
    }


    /**
     * Retrieves the index of the service transaction from the DelegateContext based on
     * the given service and service option. This index is used to order the processing of
     * service requests.
     * 
     * @param ctx The DelegateContext containing service transaction information.
     * @param service The Services object to identify the transaction.
     * @param serviceOption The ServiceOptions object to identify the transaction.
     * @return The index of the service transaction as a String.
     *
     * @AIGeneratedComment.
     */
    private static String getServiceTransactionIndex(DelegateContext ctx, Services service, ServiceOptions serviceOption)
    {
        String serviceTransactionIndex = "0";
        // code added to get serviceTransactionIdnex to support bulk update.
        if ((serviceTransactionIndex.isEmpty() || Integer.parseInt(serviceTransactionIndex) == 0)
                && ctx.containsKey(service.getServiceName() + SERVICE_IDENTIFIER))
        {
            serviceTransactionIndex = (String) ctx.getValue(service.getServiceName() + SERVICE_IDENTIFIER, "0");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            try
            {
                if (GetterUtil.getLong(serviceTransactionIndex, 0) == 0)
                {
                    List<Object> transactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(ServicesTransactionsLocalServiceUtil.dynamicQuery()
                            .add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex()))
                            .add(RestrictionsFactoryUtil.eq("serviceIndex", (int) service.getServiceIndex()))
                            .add(RestrictionsFactoryUtil.eq("serviceOptionIndex", (int) serviceOption.getServiceOptionIndex()))
                            .add(RestrictionsFactoryUtil.eq("state", ServiceState.ACTIVE.getIntValue())).add(RestrictionsFactoryUtil
                                    .or(PropertyFactoryUtil.forName("endDate").ge(new Date()), PropertyFactoryUtil.forName("endDate").isNull()))
                            .addOrder(OrderFactoryUtil.desc("startDate")));
                    if (!transactions.isEmpty())
                    {
                        ServicesTransactions servicesTransactions = (ServicesTransactions) transactions.get(0);
                        serviceTransactionIndex = String.valueOf(servicesTransactions.getServiceTransactionIndex());
                        ctx.getKeyparamMap().put(service.getServiceName() + "_identifier", serviceTransactionIndex);
                    }
                }
            }
            catch (SystemException e)
            {
                logger_.error("SystemException in bulk service update " + e);
            }
        }
        return serviceTransactionIndex;
    }


    /**
     * Validates the given ServiceRequest to ensure it meets the necessary criteria before
     * processing. If the validation fails, an AlepoRollBackException is thrown to
     * indicate that the transaction should be rolled back.
     * 
     * @param serviceRequest The ServiceRequest object to validate.
     * @throws AlepoRollBackException If validation fails, indicating that the process
     *             should be rolled back.
     *
     * @AIGeneratedComment.
     */
    private static void validate(ServiceRequest serviceRequest) throws AlepoRollBackException
    {
        String serviceName = serviceRequest.getServiceName();
        if (StringUtils.isBlank(serviceName))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_NO_SERVICE_NAME);
        }
        String serviceOptionName = serviceRequest.getServiceOptionName();
        if (StringUtils.isBlank(serviceOptionName))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_NO_SERVICE_OPTION_NAME);
        }
        if (serviceRequest.getEventType() != 1 && serviceRequest.getEventType() != 3
                && serviceRequest.getServiceTransactionIndex().equalsIgnoreCase("0"))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_NO_SERVICETRANSACTION_INDEX);
        }
    }


    /**
     * Checks if the given map entry contains a service name as part of its key. This
     * method is used to filter context entries that are relevant to service processing.
     * 
     * @param entry The map entry to check for a service name.
     * @return true if the entry contains a service name, otherwise false.
     *
     * @AIGeneratedComment.
     */
    private static boolean containsServiceName(Entry<String, Object> entry)
    {
        String key = entry.getKey();
        if (StringUtils.isNotEmpty(key) && key.toLowerCase(Locale.getDefault()).startsWith(SERVICE_PREFIX))
        {
            return true;
        }
        return false;
    }


    /**
     * Extracts a map of input parameters for a given service name from the provided
     * context map. This method filters the context map for entries related to the
     * specified service and formats them as a string map.
     * 
     * @param contextMap The map containing various context data.
     * @param serviceName The name of the service for which input parameters are to be
     *            extracted.
     * @return A map of input parameters specific to the service name.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, String> getInputParameterMap(Map<String, Object> contextMap, String serviceName)
    {
        String strInputDataParameters = ContextHelperUtil.getString(contextMap.get(serviceName + PRARMETER_SUFIX));
        Map<String, String> inputDataParameters = new HashMap<String, String>();
        if (StringUtils.isNotEmpty(strInputDataParameters))
        {
            String[] array = strInputDataParameters.split(";");
            for (String temp : array)
            {
                String[] keyVals = temp.split("=");
                if (keyVals.length == 2)
                {
                    inputDataParameters.put(keyVals[0], keyVals[1]);
                }
                else
                {
                    inputDataParameters.put(keyVals[0], "");
                }
            }
        }
        return inputDataParameters;
    }


    /**
     * Retrieves the event type identifier corresponding to the given operation name. This
     * method maps operation names to event type IDs used within the system.
     * 
     * @param opearationName The name of the operation for which the event type ID is
     *            required.
     * @return The event type ID corresponding to the operation name.
     *
     * @AIGeneratedComment.
     */
    private static int getEventType(String opearationName)
    {
        if (opearationName.equalsIgnoreCase(ADD_SUBSCRIBER) || opearationName.equalsIgnoreCase(ADD_SUBSCRIBER_MIGRATION))
        {
            return 1;
        }
        else if (opearationName.equalsIgnoreCase(PURCHASE_SERVICE) || opearationName.equalsIgnoreCase(PURCHASE_SERVICE_EOP)
                || opearationName.equalsIgnoreCase(SWITCH_PRODUCT) || opearationName.equalsIgnoreCase(ADD_SUBSCRIPTION_SERVICE)
                || opearationName.equalsIgnoreCase(ADD_AFFILIATE_SERVICE) || opearationName.equalsIgnoreCase(ADD_AFFILIATE_WITH_PLAN_SERVICE)
                || PipelineOperationsConstants.SWITCHPRODUCTCONFIGEOP.equalsIgnoreCase(opearationName))
        {
            return 3;
        }
        else
        {
            return 2;
        }
    }


    /**
     * Processes the given DelegateContext to generate a list of ServiceRequest objects
     * necessary for deleting a subscriber. This method parses the context, identifies the
     * services associated with the subscriber, and prepares the requests.
     * 
     * @param ctx The DelegateContext containing information about the subscriber to be
     *            deleted.
     * @return A list of ServiceRequest objects required to delete the subscriber.
     *
     * @AIGeneratedComment.
     */
    public static List<ServiceRequest> processContextForDeleteSubscriber(DelegateContext ctx)
            throws AlepoRollBackException, PortalException, SystemException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        List<ServicesTransactions> serviceToCancelList = ServicesTransactionsLocalServiceUtil.getServicesToCancel(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex());
        List<ServiceRequest> serviceRequets = new ArrayList<ServiceRequest>();
        for (ServicesTransactions serviceToCancel : serviceToCancelList)
        {
            ServiceOptions serviceOption = serviceToCancel.fetchServiceOption();
            ServiceRequest serviceRequest = ServiceRequest.createServiceRequest();
            serviceRequest.setServiceTransactionIndex(serviceToCancel.getServiceTransactionIndex() + "");
            serviceRequest.setServiceOptionName(serviceOption.getServiceOptionName());
            serviceRequest.setPurchaseOption(serviceOption.getPurchaseOption());
            serviceRequest.setProvideTokens(serviceOption.getProvidesTokens());
            serviceRequest.setRequiredTokens(serviceOption.getRequiredTokens());
            serviceRequest.setDisallowedTokens(serviceOption.getDisallowedTokens());
            serviceRequets.add(serviceRequest);
        }
        setCancelExceQutionOrder(serviceRequets);
        return serviceRequets;
    }


    /**
     * Sets the cancellation execution order for a list of service requests. This is used
     * when services need to be cancelled in a specific order to maintain data integrity.
     * 
     * @param serviceRequests A list of ServiceRequest objects whose cancellation
     *            execution order needs to be set.
     * @throws NoSuchServiceOptionsException If the service options required for
     *             cancellation are not found.
     * @throws SystemException If a system error occurs while setting the cancellation
     *             order.
     *
     * @AIGeneratedComment.
     */
    public static void setCancelExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            serviceRequest.setPurchaseOption(serviceRequest.getPurchaseOption());
        }
        Collections.sort(serviceRequests, new ServiceCancelRequestExecutionOrder());
    }


    /**
     * Creates an ordered list of ServiceRequest objects from a given list of
     * ServicesTransactions. The ordering is based on the transaction sequence and
     * dependencies between services.
     * 
     * @param serviceTransactionsList A list of ServicesTransactions from which to create
     *            the service requests.
     * @return An ordered list of ServiceRequest objects.
     *
     * @AIGeneratedComment.
     */
    public static List<ServiceRequest> createOrderedServiceRequestFromTransactionList(List<ServicesTransactions> serviceTransactionsList)
            throws PortalException, SystemException
    {
        List<ServiceRequest> serviceRequetList = new ArrayList<ServiceRequest>();
        for (ServicesTransactions serviceTxn : serviceTransactionsList)
        {
            ServiceOptions serviceOption = serviceTxn.fetchServiceOption();
            ServiceRequest serviceRequest = ServiceRequest.createServiceRequest();
            serviceRequest.setServiceTransactionIndex(serviceTxn.getServiceTransactionIndex() + "");
            serviceRequest.setServiceOptionName(serviceOption.getServiceOptionName());
            serviceRequest.setPurchaseOption(serviceOption.getPurchaseOption());
            serviceRequest.setProvideTokens(serviceOption.getProvidesTokens());
            serviceRequest.setRequiredTokens(serviceOption.getRequiredTokens());
            serviceRequest.setDisallowedTokens(serviceOption.getDisallowedTokens());
            serviceRequetList.add(serviceRequest);
        }
        setExceQutionOrder(serviceRequetList);
        return serviceRequetList;
    }


    /**
     * Sets the execution order for a list of service requests based on predefined service
     * options. This method may throw exceptions if service options are not found or if a
     * system error occurs.
     * 
     * @param serviceRequests A list of ServiceRequest objects whose execution order needs
     *            to be set.
     * @throws NoSuchServiceOptionsException If the service options are not found.
     * @throws SystemException If a system error occurs while setting the execution order.
     *
     * @AIGeneratedComment.
     */
    private static void setExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        Collections.sort(serviceRequests, new ServiceRequestExecutionOrder());
    }


    /**
     * Ensures that the inventory items specified in inputDataParameters are owned by the
     * affiliateName provided. This method checks each inventory item against the
     * affiliate's record to confirm ownership.
     * 
     * @param affiliateName The name of the affiliate to verify ownership against.
     * @param inputDataParameters A map containing inventory items and their corresponding
     *            data to be verified.
     *
     * @AIGeneratedComment.
     */
    private static void verifyInventoryOwnedByAffiliate(final String affiliateName, final Map<String, String> inputDataParameters)
            throws AlepoRollBackException
    {
        try
        {
            for (final Map.Entry<String, String> entry : inputDataParameters.entrySet())
            {
                final String inventoryItem = entry.getValue();
                final InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.findByInventoryItem(inventoryItem);
                if (inventoryRepository == null || !affiliateName.equals(inventoryRepository.getLocation()))
                {
                    logger_.error("The entered inventory " + inventoryItem + " does not owned by affiliate " + affiliateName
                            + " Cannot Proceed with adding subscriber");
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVENTORY_NOT_OWNED_BY_AFFILIATE);
                }
            }
        }
        catch (SystemException | NoSuchInventoryRepositoryException | AlepoRollBackException exception)
        {
            final String errorMessage;
            if (exception instanceof AlepoRollBackException)
            {
                errorMessage = ((AlepoRollBackException) exception).getErrorKey();
            }
            else
            {
                errorMessage = exception.getMessage();
            }
            throw new AlepoRollBackException(errorMessage);
        }
    }
}