/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
 * The implementation of the service options local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServiceOptionsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptions", service = AopService.class)
public class ServiceOptionsLocalServiceImpl extends ServiceOptionsLocalServiceBaseImpl
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(ServiceOptionsLocalServiceImpl.class);


    /**
     * Returns the service options on the basis of service name and service option name.
     * 
     * @param serviceName the service name
     * @param serviceOptionName the service option name
     * @return the service options
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public ServiceOptions getServiceOptions(String serviceName, String serviceOptionName) throws PortalException, SystemException
    {
        Services services = ServicesLocalServiceUtil.getServices(serviceName);
        return this.serviceOptionsPersistence.findByServiceIndexAndServiceOptionName((int) services.getServiceIndex(), serviceOptionName);
    }


    /**
     * Returns the service option object based on service option name.
     * 
     * @param serviceOptionName the service option name
     * @return the service options
     * @throws NoSuchServiceOptionsException the no such service options exception
     * @throws SystemException the system exception
     */
    public ServiceOptions getServiceOptions(String serviceOptionName) throws NoSuchServiceOptionsException, SystemException
    {
        return serviceOptionsPersistence.fetchByServiceOptionName(serviceOptionName);
    }


    /*
     * Deletes the service options.
     * 
     * @see com.alepo.product.ase.service.base.ServiceOptionsLocalServiceBaseImpl#
     * deleteServiceOptions(com.alepo.product.ase.model.ServiceOptions)
     */
    public ServiceOptions deleteServiceOptions(ServiceOptions serviceOptions) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("serviceOption", serviceOptions.getServiceOptionName(), serviceOptions);
        ServiceOptions deleteServiceOptions = super.deleteServiceOptions(serviceOptions);
        TagsAndTokensLocalServiceUtil.deleteTags(ServiceOptions.class, serviceOptions.getServiceOptionIndex());
        ServiceParametersLocalServiceUtil.deleteOverriddenServiceParameter(serviceOptions.getServiceIndex(), serviceOptions.getServiceOptionIndex());
        return deleteServiceOptions;
    }


    /*
     * Checks whether the service option contains service associated with it.
     * 
     * @see com.alepo.product.ase.service.ServiceOptionsLocalService#isServiceAssociated(
     * java .lang.Long)
     */
    public boolean isServiceAssociated(Long serviceIndex) throws SystemException
    {
        List<ServiceOptions> serviceOptions = this.serviceOptionsPersistence.findByServiceOptionNames(serviceIndex.intValue());
        if (serviceOptions.size() == 0)
        {
            return true;
        }
        return false;
    }


    /*
     * Adds the service options.
     * 
     * @see com.alepo.product.ase.service.base.ServiceOptionsLocalServiceBaseImpl#
     * addServiceOptions (com.alepo.product.ase.model.ServiceOptions)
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
     * Validates the services and checks whether the user tokens matches with service
     * tokens.
     * 
     * @param serviceOptions the service options
     * @param subscriberToken the subscriber token
     * @return boolean
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the token array.
     * 
     * @param tokens the tokens
     * @return the tokens array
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
     * Validates the tokens.
     * 
     * @param serviceOptionToken the service option token
     * @param subscriberToken the subscriber token
     * @return true, if successful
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
     * will return true even if one disallowed token is found.
     * 
     * @param serviceOptionToken
     * @param subscriberToken
     * @return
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


    /*
     * Validates the service option purchase count.
     * 
     * @see com.alepo.product.ase.service.ServiceOptionsLocalService#
     * validatePurchaseCount( com.alepo.product.ase.model.ServiceOptions, java.lang.Long,
     * java.util.Date)
     */
    @SuppressWarnings("rawtypes")
    public void validatePurchaseCount(ServiceOptions serviceOptions, Long subscriberIndex, Date currentDate) throws AlepoRollBackException
    {
        int existingPurchaseCount = 0;
        try
        {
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


    /*
     * Checks whether the service option is available for user.
     * 
     * @see com.alepo.product.ase.service.ServiceOptionsLocalService#
     * isServiceOptionAvailableToUser (java.lang.String, java.lang.String, java.lang.Long)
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
     * This method clone serviceOption
     * 
     * @param newServiceOptionName
     * @param oldServiceOptionIndex
     * @return clone service Options with new Name
     * @throws SystemException
     * @throws PortalException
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
     * @param serviceTxnEndDate
     * @param serviceOption
     * @param rateCutterPriority
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public String getPriorityTokensJSON(Date serviceTxnEndDate, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Services service = serviceOption.fetchService();
        BigInteger endDate = new BigInteger(String.valueOf(serviceTxnEndDate.getTime() / 1000));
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