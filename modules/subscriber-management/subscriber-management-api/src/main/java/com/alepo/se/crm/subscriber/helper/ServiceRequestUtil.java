/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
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
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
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


// TODO: Auto-generated Javadoc
/**
 * The class ServiceRequestUtil provides methods for parsing service response from the
 * server.
 */
public final class ServiceRequestUtil
{

    /** The Constant SERVICE_PREFIX. */
    private static final String SERVICE_PREFIX = "service_";
    /** The Constant PRARMETER_SUFIX. */
    private static final String PRARMETER_SUFIX = "_parameters";
    /** The Constant ADD_SUBSCRIBER. */
    private static final String ADD_SUBSCRIBER = "addSubscriber";
    /** The Constant SERVICE_IDENTIFIER. */
    private static final String SERVICE_IDENTIFIER = "_identifier";
    /** The Constant PURCHASE_SERVICE. */
    private static final String PURCHASE_SERVICE = "purchaseService";
    /** The Constant PURCHASE_SERVICE. */
    private static final String PURCHASE_SERVICE_EOP = "purchaseServiceEOP";
    /** The Constant ADD_SUBSCRIBER. */
    private static final String ADD_SUBSCRIBER_MIGRATION = "addSubscriberMigration";
    /** The Constant SWITCH_PRODUCT. */
    private static final String SWITCH_PRODUCT = "SwitchProduct";
    private static final String ADD_SUBSCRIPTION_SERVICE = "addSubscriptionService";
    private static final String ADD_AFFILIATE_SERVICE = "addAffiliate";
    private static final String ADD_AFFILIATE_WITH_PLAN_SERVICE = "addAffiliateWithPlan";
    private final static String SERVICE_OPTIONS_ASSOCIATED_WITH_PLAN = "getPlansServiceOptions.list";
    protected static final Log logger_ = LogFactoryUtil.getLog(ServiceRequestUtil.class.getName());


    /**
     * Instantiates a new service request util.
     */
    private ServiceRequestUtil()
    {
        super();
    }


    /**
     * Processes the request and validates the services within that request.
     * 
     * @param ctx the ctx
     * @return the list
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws AlepoCustomException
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
                            processServiceRequest(ctx, ctxRequestMap, returnServiceRequestObject, serviceName, serviceOptionName, service);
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
                            processServiceRequest(ctx, ctxRequestMap, returnServiceRequestObject, serviceName, serviceOptionName, service);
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
                /*
                 * SER-7001 As a catalog manager I want flexibility to configure which
                 * service validity should be considered for setting account validity
                 * ctx.setValue("serviceOptsToDriveAccValidity",
                 * serviceOptsToDriveAccValidity);
                 */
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


    private static void processServiceRequest(DelegateContext ctx, Map<String, Object> ctxRequestMap, List<ServiceRequest> returnServiceRequestObject,
            String serviceName, String serviceOptionName, Services service)
            throws NoSuchServiceOptionsException, SystemException, AlepoRollBackException
    {
        {
            ServiceOptions serviceOption = (ServiceOptions) ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
            Map<String, String> inputDataParameters = getInputParameterMap(ctxRequestMap, serviceName);
            String affiliateName = ctx.getStringValue("affiliateName");
            ServiceRequest serviceRequest = ServiceRequest.createServiceRequest();
            serviceRequest.setServiceName(serviceName);
            serviceRequest.setServiceOptionName(serviceOptionName);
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
            /*
             * if (serviceOption.isDriveAccountValidity()) {
             * serviceOptsToDriveAccValidity.add(serviceOption); }
             */
            returnServiceRequestObject.add(serviceRequest);
        }
    }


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
     * This method was added to support bulk service update where serviceTransactionIndex
     * is not present in the request and has to be parsed based on input serviceName &
     * option name
     * 
     * @param ctx the ctx
     * @param Services
     * @param ServiceOptions
     * @return the String
     * @throws AlepoRollBackException the alepo roll back exception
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
                    List<Object> transactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(DynamicQueryFactoryUtil
                            .forClass(ServicesTransactions.class).add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex()))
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
     * Validates the service request.
     * 
     * @param serviceRequest the service request
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Checks whether the object contains service.
     * 
     * @param entry the entry
     * @return true, if successful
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
     * Returns the input parameter data.
     * 
     * @param contextMap the context map
     * @param serviceName the service name
     * @return the input parameter map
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
     * Returns the event type.
     * 
     * @param opearationName the opearation name
     * @return the event type
     */
    private static int getEventType(String opearationName)
    {
        if (opearationName.equalsIgnoreCase(ADD_SUBSCRIBER) || opearationName.equalsIgnoreCase(ADD_SUBSCRIBER_MIGRATION))
        {
            return 1;
        }
        else if (opearationName.equalsIgnoreCase(PURCHASE_SERVICE) || opearationName.equalsIgnoreCase(PURCHASE_SERVICE_EOP)
                || opearationName.equalsIgnoreCase(SWITCH_PRODUCT) || opearationName.equalsIgnoreCase(ADD_SUBSCRIPTION_SERVICE)
                || opearationName.equalsIgnoreCase(ADD_AFFILIATE_SERVICE) || opearationName.equalsIgnoreCase(ADD_AFFILIATE_WITH_PLAN_SERVICE))
        {
            return 3;
        }
        else
        {
            return 2;
        }
    }


    /**
     * Processes the request to delete a subscriber.
     * 
     * @param ctx the ctx
     * @return the list
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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


    public static void setCancelExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            serviceRequest.setPurchaseOption(serviceRequest.getPurchaseOption());
        }
        Collections.sort(serviceRequests, new ServiceCancelRequestExecutionOrder());
    }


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


    private static void setExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        Collections.sort(serviceRequests, new ServiceRequestExecutionOrder());
    }


    /**
     * Method to verify inventory is owned by affiliate.
     *
     * @param affiliateName the affiliate name.
     * @param inputDataParameters the input data parameters map.
     * @throws AlepoRollBackException the alepo rollback exception.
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