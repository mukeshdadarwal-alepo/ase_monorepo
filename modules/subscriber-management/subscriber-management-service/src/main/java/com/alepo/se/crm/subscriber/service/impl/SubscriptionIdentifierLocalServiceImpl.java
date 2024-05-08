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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SubscriptionIdentifierLocalServiceBaseImpl;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscription identifier local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriptionIdentifier", service = AopService.class)
public class SubscriptionIdentifierLocalServiceImpl extends SubscriptionIdentifierLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(SubscriptionIdentifierLocalServiceImpl.class);


    public SubscriptionIdentifier addSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        subscriptionIdentifier.setSubscriptionType(Optional.ofNullable(subscriptionIdentifier.getSubscriptionType())
                .filter(identifier -> !identifier.isBlank()).orElse(StringPool.SPACE));
        return subscriptionIdentifierPersistence.update(subscriptionIdentifier);
    }


    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        return manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction, true);
    }


    /**
     * This method configures subscriberIdentifierindex to servicesTransactions.
     * 
     * @param serviceParameter
     * @param identifierValue
     * @param servicesTransaction
     * @param isDependentRequest
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction, boolean isDependentRequest) throws PortalException, SystemException, AlepoRollBackException
    {
        String identifierKey = serviceParameter.getParameterName();
        Services service = ServicesLocalServiceUtil.getServices((long) servicesTransaction.getServiceIndex());
        SubscriptionIdentifier subscriptionIdentifier = getSubscriberIdentifierByIDKeyAndType((long) servicesTransaction.getUserIndex(),
                identifierKey, identifierValue, service.getSubscriptionType());
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (subscriptionIdentifier == null || serviceParameter.getServiceIdentifier())
        {
            if (servicesTransaction.getSubscriptionIdentifierIndex() > 0)
            {
                subscriptionIdentifier = getSubscriptionIdentifier(servicesTransaction.getSubscriptionIdentifierIndex());
                subscriptionIdentifier.setIdentifierKey(identifierKey);
                subscriptionIdentifier.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.updateSubscriptionIdentifier(subscriptionIdentifier);
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                if (isDependentRequest)
                {
                    updateDependantServicesTransaction(identifierKey, identifierValue, servicesTransaction, serviceParameter,
                            subscriptionIdentifier.getSubscriptionIdentifierIndex());
                }
            } // if skipResettingIdentifier set existing subscriptionIdentifier as it is a
              // purchase request of same service and different service option
            else if (servicesTransaction.getSubscriptionIdentifierIndex() == 0 && subscriptionIdentifier != null
                    && ("SwitchProduct".equalsIgnoreCase(ctx.getOperationCode())
                            || PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD.equalsIgnoreCase(ctx.getOperationCode())
                            || ctx.containsKey("skipResettingIdentifier")))
            {
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
            }
            else
            {
                subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .createSubscriptionIdentifier(CounterLocalServiceUtil.increment(SubscriptionIdentifier.class.getName()));
                subscriptionIdentifier.setSubscriberIndex(servicesTransaction.getUserIndex());
                subscriptionIdentifier.setSubscriptionType(service.getSubscriptionType());
                subscriptionIdentifier.setIdentifierKey(identifierKey);
                subscriptionIdentifier.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.addSubscriptionIdentifier(subscriptionIdentifier);
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getPrimaryKey());
            }
        }
        else
        {
            servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return subscriptionIdentifier;
    }


    public SubscriptionIdentifier manageSubscriptionIdentifierForAddon(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        if (serviceParameter.isIdentifierForAddon())
        {
            subscriptionIdentifier = getAnySubscriberIdentifierIfNotPresentAndSubscriptionType((long) servicesTransaction.getUserIndex(),
                    serviceParameter.getParameterName(), identifierValue, servicesTransaction.fetchService().getSubscriptionType());
            if (subscriptionIdentifier != null)
            {
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
            }
        }
        return subscriptionIdentifier;
    }


    private void updateDependantServicesTransaction(String identifierKey, String identifierValue, ServicesTransactions mainTransaction,
            ServiceParameters serviceParameter, long subscriptionIdentifierIndex)
    {
        try
        {
            List<ServicesTransactions> transactionList = ServicesTransactionsLocalServiceUtil
                    .getServiceTransactionsBySubscriptionIdentifierIndex(mainTransaction.getSubscriptionIdentifierIndex());
            for (ServicesTransactions servicesTransaction : transactionList)
            {
                if (mainTransaction.getServiceTransactionIndex() != servicesTransaction.getServiceTransactionIndex())
                {
                    servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
                    updateStoreInValueColumn(identifierValue, serviceParameter.getServiceTransactionColumn(), servicesTransaction);
                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
                    logger.debug("Updated dependant services transactions");
                }
            }
        }
        catch (NoSuchServicesTransactionsException | SystemException | AlepoRollBackException e)
        {
            logger.warn("No ServicesTransactions exist for given SubscriptionIdentifierIndex" + mainTransaction.getSubscriptionIdentifierIndex());
        }
    }


    private void updateStoreInValueColumn(String identifierValue, String serviceTransactionColumn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException, SystemException
    {
        ServicesTransactionsLocalServiceUtil.storeParameterValue(identifierValue, serviceTransactionColumn, "ServicesTransactions",
                servicesTransaction);
    }


    public SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        try
        {
            logger.debug("Searching for subscriptionIdentifier with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                    + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
            subscriptionIdentifier = subscriptionIdentifierPersistence.findBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey,
                    identifierValue, subscriptionType);
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.debug("SubscriptionIdentifier not found with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                    + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
        }
        return subscriptionIdentifier;
    }


    public SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        if (StringUtils.isEmpty(identifierValue))
        {
            try
            {
                subscriptionIdentifier = getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey, identifierValue,
                        subscriptionType);
                logger.debug("Searching for subscriptionIdentifier with values - subscriberIndex :" + subscriberIndex + ", identifierKey:"
                        + identifierKey + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
            }
            catch (NoSuchSubscriptionIdentifierException e)
            {
                logger.debug("SubscriptionIdentifier not found with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                        + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
                logger.debug("It will get the latest added record");
                List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex,
                        identifierKey, subscriptionType);
                if (!subscriptionIdentifierList.isEmpty())
                {
                    subscriptionIdentifier = subscriptionIdentifierList.get(0);
                }
            }
        }
        else
        {
            try
            {
                subscriptionIdentifier = subscriptionIdentifierPersistence.findBySubscriberIdentifierAndSubscriptionType(subscriberIndex,
                        identifierKey, identifierValue, subscriptionType);
            }
            catch (NoSuchSubscriptionIdentifierException | SystemException e)
            {
                logger.debug("NoSuchSubscriptionIdentifierException, It will get the latest added record. It will be without subscriptionIdentifier");
            }
        }
        return subscriptionIdentifier;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(long subscriberIndex, String identifierKey,
            String subscriptionType)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                    .add(PropertyFactoryUtil.forName("identifierKey").eq(identifierKey))
                    .add(PropertyFactoryUtil.forName("subscriptionType").eq(subscriptionType))
                    .addOrder(OrderFactoryUtil.desc("subscriptionIdentifierIndex"));
            list = (List) SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (list.isEmpty())
            {
                list = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
            }
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination! subscriberIndex:" + subscriberIndex + " , identifierKey:" + identifierKey
                    + ", subscriptionType : " + subscriptionType);
        }
        return list;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws NoSuchSubscriptionIdentifierException
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                    .add(PropertyFactoryUtil.forName("identifierKey").eq(identifierKey))
                    .add(PropertyFactoryUtil.forName("identifierValue").eq(identifierValue))
                    .add(PropertyFactoryUtil.forName("subscriptionType").eq(subscriptionType))
                    .addOrder(OrderFactoryUtil.desc("subscriptionIdentifierIndex"));
            list = (List) SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination! subscriberIndex:" + subscriberIndex + " , identifierKey:" + identifierKey
                    + ", subscriptionType : " + subscriptionType);
            throw new NoSuchSubscriptionIdentifierException(" No records found with given combination! subscriberIndex:" + subscriberIndex
                    + " , identifierKey:" + identifierKey + ", subscriptionType : " + subscriptionType);
        }
        if (list.isEmpty())
        {
            throw new NoSuchSubscriptionIdentifierException(" No records found with given combination! subscriberIndex:" + subscriberIndex
                    + " , identifierKey:" + identifierKey + ", subscriptionType : " + subscriptionType);
        }
        return list.get(0);
    }


    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            list = subscriptionIdentifierPersistence.findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return list;
    }


    public SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    public List<SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        try
        {
            return subscriptionIdentifierPersistence.findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return Collections.emptyList();
        }
    }


    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findByIdentifierKeyAndValue(identifierKey, identifierValue);
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    public List<SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            list = subscriptionIdentifierPersistence.findBySubscriberIndex(subscriberIndex);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return list;
    }


    public Map<String, List<SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(long subscriberIndex)
    {
        Map<String, List<SubscriptionIdentifier>> identifierMap = new HashMap<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).addOrder(OrderFactoryUtil.asc("subscriptionType"))
                    .addOrder(OrderFactoryUtil.asc("identifierKey"));
            List<Object> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
            logger.info("subscriptionIdentifierList size " + subscriptionIdentifierList.size());
            String oldSubscriptionType = StringPool.BLANK;
            List<SubscriptionIdentifier> subList = new ArrayList<SubscriptionIdentifier>();
            for (Object object : subscriptionIdentifierList)
            {
                SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) object;
                String newSubscriptionType = subscriptionIdentifier.getSubscriptionType();
                if (!oldSubscriptionType.equalsIgnoreCase(newSubscriptionType))
                {
                    if (!subList.isEmpty())
                    {
                        identifierMap.put(oldSubscriptionType, subList);
                    }
                    subList = new ArrayList<SubscriptionIdentifier>();
                }
                subList.add(subscriptionIdentifier);
                oldSubscriptionType = newSubscriptionType;
            }
            if (!subList.isEmpty())
            {
                identifierMap.put(oldSubscriptionType, subList);
            }
            logger.info("identifierMap size : " + identifierMap.size());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return identifierMap;
    }


    public Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        Map<Long, String> subscriptionIdentifierMap = new LinkedHashMap<>();
        List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberIndex(subscriberIndex);
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList)
        {
            subscriptionIdentifierMap.put(subscriptionIdentifier.getSubscriptionIdentifierIndex(), subscriptionIdentifier.getIdentifierValue());
        }
        return subscriptionIdentifierMap;
    }


    public Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        Map<String, String> subscriptionIdentifierMap = new LinkedHashMap<>();
        List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberIndex(subscriberIndex);
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList)
        {
            subscriptionIdentifierMap.put(subscriptionIdentifier.getIdentifierValue() + "-" + subscriptionIdentifier.getIdentifierKey().toLowerCase(),
                    subscriptionIdentifier.getIdentifierValue());
        }
        return subscriptionIdentifierMap;
    }


    public void resetSubscriptionIdentifier(ServicesTransactions servicesTransaction)
    {
        if (servicesTransaction.getSubscriptionIdentifierIndex() > 0)
        {
            try
            {
                deleteSubscriptionIdentifier(servicesTransaction.getSubscriptionIdentifierIndex());
            }
            catch (PortalException | SystemException e)
            {
                logger.info("Subscription identifier is already deleted, skipping.");
            }
        }
    }


    public long getServiceRequestSubscriptionIdentifier(long userIndex, ServiceRequest serviceRequest, String subscriptionType)
    {
        Map<String, String> parameters = serviceRequest.getInputDataParameters();
        Iterator<Entry<String, String>> iterator = parameters.entrySet().iterator();
        while (iterator.hasNext())
        {
            Entry<String, String> paramenters = iterator.next();
            try
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriberIdentifierByIDKeyAndType(userIndex, paramenters.getKey(), paramenters.getValue(), subscriptionType);
                if (subscriptionIdentifier != null)
                {
                    return subscriptionIdentifier.getSubscriptionIdentifierIndex();
                }
            }
            catch (Exception e)
            {
                logger.info(e.getMessage());
            }
        }
        return 0l;
    }


    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findByIdentifierValue(IdentifierValue);
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(e.getMessage());
            return null;
        }
    }
}