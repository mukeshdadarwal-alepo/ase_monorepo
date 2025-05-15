package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceOptionsLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.math.BigInteger;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The ServiceOptionsLocalServiceImpl class provides a concrete implementation of the
 * ServiceOptionsLocalService. It handles the business logic for service option operations
 * within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptions", service = AopService.class)
public class ServiceOptionsLocalServiceImpl extends ServiceOptionsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionsLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ServiceOptionsLocalServiceImpl.class);


    /**
     * Retrieves the ServiceOptions object for a specific service name and service option
     * name. Throws a PortalException if the service cannot be found, or a SystemException
     * on other errors.
     *
     * @param serviceName The name of the service.
     * @param serviceOptionName The name of the service option.
     * @return The ServiceOptions object associated with the given service and option
     *         names.
     * @throws PortalException if the service name is not found.
     * @throws SystemException if there is a system error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptions getServiceOptions(String serviceName, String serviceOptionName) throws PortalException, SystemException
    {
        Services services = ServicesLocalServiceUtil.getServices(serviceName);
        return this.serviceOptionsPersistence.findByServiceIndexAndServiceOptionName((int) services.getServiceIndex(), serviceOptionName,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the ServiceOptions object based on the service option name. Throws a
     * NoSuchServiceOptionsException if the ServiceOptions cannot be found.
     *
     * @param serviceOptionName The name of the service option to retrieve.
     * @return The ServiceOptions object associated with the given name.
     * @throws NoSuchServiceOptionsException if the ServiceOptions does not exist.
     * @throws SystemException if there is a system error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptions getServiceOptions(String serviceOptionName) throws NoSuchServiceOptionsException, SystemException
    {
        return serviceOptionsPersistence.fetchByServiceOptionName(serviceOptionName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Deletes the given ServiceOptions from the system and returns the deleted
     * ServiceOptions object. If the operation fails, a SystemException or
     * AlepoRollBackException is thrown.
     *
     * @param serviceOptions The ServiceOptions to delete.
     * @return The ServiceOptions object that was deleted.
     * @throws SystemException if there is a system error during the delete operation.
     * @throws AlepoRollBackException if a rollback is required after a failure.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptions deleteServiceOptions(ServiceOptions serviceOptions) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("serviceOption", serviceOptions.getServiceOptionName(), serviceOptions);
        ServiceOptions deleteServiceOptions = super.deleteServiceOptions(serviceOptions);
        TagsAndTokensLocalServiceUtil.deleteTags(ServiceOptions.class, serviceOptions.getServiceOptionIndex());
        ServiceParametersLocalServiceUtil.deleteOverriddenServiceParameter(serviceOptions.getServiceIndex(), serviceOptions.getServiceOptionIndex());
        return deleteServiceOptions;
    }


    /**
     * Checks if a service is associated with the given service index.
     *
     * @param serviceIndex The index of the service to check association for.
     * @return True if the service is associated, false otherwise.
     * @throws SystemException if there is a system error while performing the check.
     *
     * @AIGeneratedComment.
     */
    public boolean isServiceAssociated(Long serviceIndex) throws SystemException
    {
        List<ServiceOptions> serviceOptions = this.serviceOptionsPersistence.findByServiceOptionNames(serviceIndex.intValue(),
                CompanyThreadLocal.getCompanyId());
        if (serviceOptions.size() == 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Adds new service options to the system and returns the added ServiceOptions object.
     * If the operation fails, a SystemException is thrown.
     *
     * @param serviceOptions The ServiceOptions object to add.
     * @return The ServiceOptions object that was added.
     * @throws SystemException if there is an issue with the system during the add
     *             operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServiceOptions addServiceOptions(ServiceOptions serviceOptions) throws SystemException
    {
        serviceOptions.setSetupFeeInstalmentPeriod(1);
        if (StringUtils.isEmpty(serviceOptions.getServiceOptionDisplayName()))
        {
            serviceOptions.setServiceOptionDisplayName(serviceOptions.getServiceOptionName());
        }
        return super.addServiceOptions(serviceOptions);
    }


    /**
     * Validates the provided ServiceOptions against business rules using the subscriber's
     * token. Throws an exception if validation fails.
     *
     * @param serviceOptions The ServiceOptions to validate.
     * @param subscriberToken The token associated with the subscriber for additional
     *            validation.
     * @throws AlepoRollBackException if validation fails and a rollback is required.
     *
     * @AIGeneratedComment.
     */
    public void validateServices(ServiceOptions serviceOptions, String subscriberToken) throws AlepoRollBackException
    {
        String userTokens = subscriberToken;
        if (StringUtils.isNotEmpty(userTokens))
        {
            String[] userTokensA = getTokensArray(userTokens);
            String[] requiredTokensA = getTokensArray(serviceOptions.getRequiredTokens());
            String[] disallowedTokensA = getTokensArray(serviceOptions.getDisallowedTokens());
            boolean disallowedTokenFlag = false;
            if (requiredTokensA.length != 0)
            {
                disallowedTokenFlag = validateTokens(requiredTokensA, userTokensA);
                // checking flag true for required tokens (SER-1656)
                if (disallowedTokenFlag)
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INVALID_REQUIRED_TOKENS, serviceOptions.getServiceOptionName());
                }
            }
            if (disallowedTokensA.length != 0)
            {
                disallowedTokenFlag = validateTokensDisallowed(disallowedTokensA, userTokensA);
                // checking flag false for disallowed tokens(SER-1656)
                if (!disallowedTokenFlag)
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_NOT_ALLOWED_TO_PURCHASE, serviceOptions.getServiceOptionName());
                }
            }
            logger.debug("UserTokens  " + userTokens + " validated");
        }
        else if (StringUtils.isEmpty(userTokens) && StringUtils.isNotEmpty(serviceOptions.getRequiredTokens()))
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INVALID_REQUIRED_TOKENS, serviceOptions.getServiceOptionName());
        }
        // Validating if subscription identifier is configured or not
    }


    /**
     * Splits the provided string of tokens into an array using the default delimiter.
     *
     * @param tokens The string containing tokens to be split.
     * @return An array of string tokens.
     *
     * @AIGeneratedComment.
     */
    private String[] getTokensArray(String tokens)
    {
        if (StringUtils.isNotBlank(tokens))
        {
            if (tokens.contains(","))
            {
                return tokens.split(",");
            }
            else
            {
                String[] userTokensA = new String[1];
                userTokensA[0] = tokens;
                return userTokensA;
            }
        }
        else
        { // returning empty array
            String[] userTokensA = new String[0];
            return userTokensA;
        }
    }


    /**
     * Validates that the subscriber has the required tokens to access the service option.
     * This method is critical for ensuring that service options are only available to
     * eligible subscribers.
     *
     * @param serviceOptionToken An array of tokens required for the service option.
     * @param subscriberToken An array of tokens possessed by the subscriber.
     * @return True if the subscriber has all required tokens, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateTokens(String serviceOptionToken[], String subscriberToken[])
    {
        int tokensCount = 0;
        for (int i = 0; i < serviceOptionToken.length; i++)
        {
            for (int j = 0; j < subscriberToken.length; j++)
            {
                if (subscriberToken[j].equals(serviceOptionToken[i]))
                {
                    tokensCount++;
                    break;
                }
            }
        }
        if (tokensCount != serviceOptionToken.length)
        {
            return true;
        }
        return false;
    }


    /**
     * Checks whether any of the service option tokens are disallowed for the subscriber.
     * This method is used to enforce token-based access control for service options.
     *
     * @param serviceOptionToken An array of tokens associated with the service option.
     * @param subscriberToken An array of tokens associated with the subscriber.
     * @return True if none of the service option tokens are disallowed, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateTokensDisallowed(String serviceOptionToken[], String subscriberToken[])
    {
        // int tokensCount = 0;
        for (int i = 0; i < serviceOptionToken.length; i++)
        {
            for (int j = 0; j < subscriberToken.length; j++)
            {
                if (subscriberToken[j].equals(serviceOptionToken[i]))
                {
                    logger.info("CALLED METHOD : validateTokensDisallowed");
                    return false;
                }
            }
        }
        return true;
    }


    /**
     * Validates the number of purchases for a given service option by a subscriber. This
     * method ensures that the subscriber does not exceed the allowed number of purchases
     * within a specified period.
     *
     * @param serviceOptions The service option to validate the purchase count for.
     * @param subscriberIndex The index of the subscriber whose purchases are being
     *            validated.
     * @param currentDate The current date used for validation purposes.
     * @throws AlepoRollBackException If the validation fails and requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("rawtypes")
    public void validatePurchaseCount(ServiceOptions serviceOptions, Long subscriberIndex, Date currentDate) throws AlepoRollBackException
    {
        int existingPurchaseCount = 0;
        try
        {
            /**
             * Initializes a new HashMap to store key-value pairs. This map is typically
             * used for passing data between methods or storing temporary data.
             *
             * @AIGeneratedComment.
             */
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("users.userIndex", subscriberIndex);
            map.put("servicestransactions.serviceOptionIndex", serviceOptions.getServiceOptionIndex());
            String purchaseCountQuery = SqlQueriesUtil.getInstance().getQuery("PURCHASECOUNT.QUERY");
            String dbDate = AjaxHelper.getDbDateFormat(currentDate);
            purchaseCountQuery = purchaseCountQuery.replace("@APPLICATION_DATE@", dbDate);
            List list = (List) CustomQueryLocalServiceUtil.queryResultSet(purchaseCountQuery, new String[0], null, map);
            if (list != null && list.size() > 0)
            {
                Number number = (Number) list.get(0);
                existingPurchaseCount = number.intValue();
                if (existingPurchaseCount < serviceOptions.getPurchaseCount())
                {
                    return;
                }
            }
        }
        catch (SystemException se)
        {
            logger.error("Error while validating purchase count" + se.getMessage());
            logger.trace(se);
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PURCHASE_COUNT_QUERY_FAILED, serviceOptions.getServiceOptionName());
        }
        throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PURCHASE_COUNT_VALIDATION_ERROR, serviceOptions.getServiceOptionName(),
                String.valueOf(existingPurchaseCount));
    }


    /**
     * Checks whether a given service option is available to a specific user. This method
     * is used to enforce service availability rules based on user eligibility.
     *
     * @param serviceName The name of the service to check for availability.
     * @param serviceOptionName The name of the service option to check within the
     *            service.
     * @param subscriberIndex The index of the subscriber to check for service option
     *            availability.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("rawtypes")
    public void isServiceOptionAvailableToUser(String serviceName, String serviceOptionName, Long subscriberIndex) throws AlepoRollBackException
    {
        try
        {
            if ("addSubscriber".equalsIgnoreCase(ContextHelperUtil.getOpereationCode()))
            {
                return;
            }
            logger.info("Checking if given service " + serviceName + " and service Option name " + serviceOptionName
            /**
             * Initializes a new HashMap to store key-value pairs. This map is used to
             * hold various objects where the keys are String identifiers.
             *
             * @AIGeneratedComment.
             */
                    + " is available for subscriber index : " + subscriberIndex);
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("users.userIndex", subscriberIndex);
            map.put("services.serviceName", serviceName);
            map.put("serviceoptions.serviceoptionname", serviceOptionName);
            String availableCheckQuery = SqlQueriesUtil.getInstance().getQuery("OPTIONAVAILABLETOSUBSCRIBER.QUERY");
            List list = (List) CustomQueryLocalServiceUtil.queryResultSet(availableCheckQuery, new String[0], null, map);
            if (list != null && list.size() > 0)
            {
                Number number = (Number) list.get(0);
                if (number.intValue() > 0)
                {
                    return;
                }
                else
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_AVAILABLE, serviceName, serviceOptionName);
                }
            }
        }
        catch (SystemException se)
        {
            logger.error("Error while checking service availablity for subscriber :" + se.getMessage());
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_AVAILABLE_CHECK_QUERY_FAILED, serviceName, serviceOptionName);
        }
    }


    /**
     * Retrieves a list of service options associated with a given plan. This method is
     * typically used to display or manage the service options for a particular plan.
     *
     * @param planIndex The index of the plan whose service options are to be retrieved.
     * @return A list of service options associated with the specified plan.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getServiceOptionsAssociatedWithPlan(Long planIndex) throws AlepoRollBackException
    {
        List<Object> serviceOptionsList = null;
        try
        {
            DynamicQuery planServiceOptionsQuery = PlanServiceOptionsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("planIndex").eq(planIndex)).setProjection(ProjectionFactoryUtil.property("serviceOptionIndex"));
            List<Object> planServiceOptionsList = PlanServiceOptionsLocalServiceUtil.dynamicQuery(planServiceOptionsQuery);
            logger.info("planServiceOptionsList : " + planServiceOptionsList.size());
            if (!planServiceOptionsList.isEmpty())
            {
                DynamicQuery serviceOptionsQuery = ServiceOptionsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("serviceOptionIndex").in(planServiceOptionsList));
                serviceOptionsList = ServiceOptionsLocalServiceUtil.dynamicQuery(serviceOptionsQuery);
                if (serviceOptionsList.isEmpty())
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN);
                }
                logger.info(serviceOptionsList.size() + " serviceOptions associated with the plan!");
            }
            else
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN);
            }
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN);
        }
        return serviceOptionsList;
    }


    /**
     * Clones an existing service option to create a new one with a given name. This
     * method is used to duplicate service options while preserving the original's
     * properties.
     *
     * @param newServiceOptionName The name for the new service option.
     * @param oldServiceOptionIndex The index of the service option to be cloned.
     * @return A new ServiceOptions object with properties copied from the original.
     * @throws PortalException If the cloning process encounters any portal-specific
     *             exceptions.
     * @throws SystemException If a system-level error occurs during the cloning process.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptions cloneServiceOption(String newServiceOptionName, long oldServiceOptionIndex) throws PortalException, SystemException
    {
        ServiceOptions oldServiceOption = getServiceOptions(oldServiceOptionIndex);
        ServiceOptions cloneServiceOption = (ServiceOptions) oldServiceOption.clone();
        cloneServiceOption.setServiceOptionIndex(CounterLocalServiceUtil.increment(ServiceOptions.class.getName()));
        cloneServiceOption.setServiceOptionName(newServiceOptionName);
        return ServiceOptionsLocalServiceUtil.addServiceOptions(cloneServiceOption);
    }


    /**
     * Generates a JSON string representing the priority tokens associated with a service
     * option. The method takes into account the service transaction end date to determine
     * token priorities.
     *
     * @param serviceTxnEndDate The end date of the service transaction.
     * @param serviceOption The service option for which the priority tokens are to be
     *            generated.
     * @return JSON string representation of the priority tokens.
     *
     * @AIGeneratedComment.
     */
    public String getPriorityTokensJSON(Date serviceTxnEndDate, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        /**
         * Converts the given service transaction end date to a Unix timestamp represented
         * as a BigInteger. This is used for operations that require the date to be in a
         * numeric format such as calculations or storage.
         *
         * @AIGeneratedComment.
         */
        BigInteger endDate = new BigInteger(String.valueOf(serviceTxnEndDate.getTime() / 1000));
        Services service = serviceOption.fetchService();
        int ocsIdx = 3;
        String provisioningQuery = SqlQueriesUtil.getInstance().getQuery("fetchTargetIndex");
        logger.info("Executing query:" + provisioningQuery);
        List<Object> ocsIdxList = CustomQueryLocalServiceUtil.queryResultSet(provisioningQuery, 1);
        if (ocsIdxList.size() > 0 && null != ocsIdxList.get(0))
        {
            ocsIdx = (int) ocsIdxList.get(0);
        }
        logger.info("Target Index: " + ocsIdx);
        String rateCutterPriority = ServiceParametersLocalServiceUtil.fetchValueByProvisioningTargetAndTargetParam(
                Integer.parseInt(String.valueOf(service.getServiceIndex())), "RATECUTTERPRIORITY", ocsIdx);
        logger.info("pushing serviceTxn endate: " + endDate + " and rateCutterPriority: " + rateCutterPriority + "in priorityTokens JSON");
        try
        {
            JSONObject prTokenJson = new JSONObject(serviceOption.getRatingTokens());
            Iterator<String> chargeLableKeys = prTokenJson.keys();
            while (chargeLableKeys.hasNext())
            {
                JSONObject serviceJSONobj = prTokenJson.getJSONObject(chargeLableKeys.next()).getJSONObject(service.getServiceName());
                serviceJSONobj.put("Priority", Integer.parseInt(rateCutterPriority));
                serviceJSONobj.put("Validity", endDate);
            }
            return prTokenJson.toString().replaceAll(StringPool.QUOTE, StringPool.BLANK);
        }
        catch (JSONException e)
        {
            logger.debug(e.getMessage());
            throw new AlepoRollBackException(e.getMessage());
        }
    }
}
