/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.processor.base.RatingErrorKeys;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.SubscriptionsLocalServiceBaseImpl;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the subscriptions local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.rc.service.SubscriptionsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.rc.model.Subscriptions",
	service = AopService.class
)
public class SubscriptionsLocalServiceImpl
	extends SubscriptionsLocalServiceBaseImpl {

    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(SubscriptionsLocalServiceImpl.class);
    /** The Constant SQL_QUERIES. */
    private static final List<String> SQL_QUERIES = Collections.unmodifiableList(Arrays
            .asList("INSERT INTO SUBSCRIPTIONSHISTORY SELECT SUBSCRIPTIONS.*,[SYSTEM_DATE] AS HISTORYDATE FROM SUBSCRIPTIONS"
                    + " WHERE SUBSCRIPTIONINDEX = '[SUBSCRIPTIONINDEX]'"));


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.SubscriptionsLocalService#
     * getSubscriptionsBySubscriberIndex(java.lang.String)
     */
    @SuppressWarnings("unchecked")
    public Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex)
    {
        try
        {
            DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery().add(
                    PropertyFactoryUtil.forName("subscriberId").eq(subscriberIndex + ""));
            List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && list.size() > 0)
            {
                return list.get(0);
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return null;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.SubscriptionsLocalServiceBaseImpl#addSubscriptions
     * (com.alepo.product.ase.model.Subscriptions)
     */
    @Override
    public Subscriptions addSubscriptions(Subscriptions subscriptions) throws SystemException, AlepoRollBackException
    {
        if (StringUtils.isEmpty(subscriptions.getMsisdn()) && StringUtils.isEmpty(subscriptions.getImsi())
                && StringUtils.isEmpty(subscriptions.getUser_nai()) && StringUtils.isEmpty(subscriptions.getSip_uri()))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "MSISDN/IMSI/User_nai/Sip_uri");
        }
        Subscriptions addSubscriptions = super.addSubscriptions(subscriptions);
        return fetchFromDatabase(addSubscriptions);
    }


    @Override
    public Subscriptions updateSubscriptions(Subscriptions subscriptions, boolean merge) throws SystemException, AlepoRollBackException
    {
        if (StringUtils.isEmpty(subscriptions.getMsisdn()) && StringUtils.isEmpty(subscriptions.getImsi())
                && StringUtils.isEmpty(subscriptions.getUser_nai()) && StringUtils.isEmpty(subscriptions.getSip_uri()))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "MSISDN/IMSI/User_nai/Sip_uri");
        }
        Subscriptions updateSubscriptions = super.updateSubscriptions(subscriptions, merge);
        return fetchFromDatabase(updateSubscriptions);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.SubscriptionsLocalServiceBaseImpl#
     * deleteSubscriptions(com.alepo.product.ase.model.Subscriptions)
     */
    @Override
    public Subscriptions deleteSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        writeHistory(subscriptions);
        return super.deleteSubscriptions(subscriptions);
    }


    /**
     * Writes the subscription history.
     * 
     * @param subscriptions the subscriptions
     */
    private void writeHistory(Subscriptions subscriptions)
    {
        for (String query : SQL_QUERIES)
        {
            query = query.replace("[SUBSCRIPTIONINDEX]", subscriptions.getSubscriptionIndex() + "");
            execute(query);
        }
    }


    /**
     * Executes the query.
     * 
     * @param query the query
     */
    private void execute(String query)
    {
        String updatedQuery = query;
        String dateSQL = "sysdate";
        if (DBUtil.getInstance().getType().equalsIgnoreCase(DBUtil.TYPE_MYSQL))
        {
            dateSQL = "now()";
        }
        updatedQuery = updatedQuery.replace("[SYSTEM_DATE]", dateSQL);
        try
        {
            CustomQueryLocalServiceUtil.queryExecute(updatedQuery, null);
        }
        catch (SystemException e)
        {
            _logger.error("Failed To Execute Query [" + updatedQuery + "] - " + e.getMessage());
            _logger.trace(e);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriptionsLocalService#fetchFromDatabase(com.alepo
     * .product.ase.model.Subscriptions)
     */
    public Subscriptions fetchFromDatabase(Subscriptions subscriptions) throws SystemException
    {
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : "+subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : "+subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : "+subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : "+subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
        }
        dynamicQuery.add(PropertyFactoryUtil.forName("subscriberId").eq(subscriptions.getSubscriberId()));
        List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        _logger.debug("Subscriptions .....: " + list.size() + " list:" + list);
        if (list != null && list.size() > 0)
        {
            return list.get(0);
        }
        throw new SystemException("Subscription record not found with given identifier.");
    }


    public Subscriptions fetchSubscriptionByIdentifier(Subscriptions subscriptions) throws SystemException, AlepoRollBackException
    {
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        boolean hasIdentifier = false;
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : "+subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : "+subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : "+subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : "+subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
            hasIdentifier = true;
        }
        if (hasIdentifier)
        {
            List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && list.size() > 0)
            {
                return list.get(0);
            }
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_MISSING_SUBSCRIPTION_IDENTIFIER);
        }
        return null;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue) throws SystemException,
            AlepoRollBackException
    {
        String tableIdentifier = serviceIdentifierName;
        if(tableIdentifier.equalsIgnoreCase("usernai")){
            tableIdentifier = "user_nai";
            
        }else if(tableIdentifier.equalsIgnoreCase("sipuri")){
            tableIdentifier = "sip_uri";
        }
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName(tableIdentifier.toLowerCase()).eq(serviceIdentifierValue));
        List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        if (list.size() == 1)
        {
            return list.get(0);
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_NO_SUBSCRIPTION_FOUND);
        }
    }
}