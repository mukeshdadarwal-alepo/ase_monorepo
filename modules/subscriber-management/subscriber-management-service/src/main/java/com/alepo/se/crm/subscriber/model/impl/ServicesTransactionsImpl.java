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
package com.alepo.se.crm.subscriber.model.impl;

/**
 * The extended model implementation for the ServicesTransactions service. Represents a
 * row in the &quot;servicestransactions&quot; database table, with each column mapped to
 * a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.ServicesTransactions</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class ServicesTransactionsImpl extends ServicesTransactionsBaseImpl
{

    /**
     * Fetches the subscriber object for whom this service belongs.
     * 
     * @return the subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public Subscriber fetchSubscriber() throws PortalException, SystemException
    {
        return SubscriberLocalServiceUtil.getSubscriber(getUserIndex());
    }


    public ServiceOptionType fetchServiceTransactionType() throws NoSuchServiceOptionsException, SystemException, PortalException
    {
        return fetchServiceOption().getServiceOptionType();
    }


    public boolean isActive() throws SystemException, PortalException
    {
        if ((fetchServiceOption().isPerpetual() || getEndDate().after(new Date())) && getState() == 0)
        {
            return true;
        }
        return false;
    }


    public boolean hasInventoryParameter() throws PortalException, SystemException
    {
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(getServiceOptionIndex()));
        Map<String, ServiceParameters> allServiceParameter = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        for (Map.Entry<String, ServiceParameters> param : allServiceParameter.entrySet())
        {
            if (param.getValue().getInventoryTypeIndex() != 0)
            {
                return true;
            }
        }
        return false;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#deepClone()
     */
    public ServicesTransactions deepClone()
    {
        ServicesTransactions transaction;
        try
        {
            transaction = (ServicesTransactions) org.apache.commons.beanutils.BeanUtils.cloneBean(this);
            return transaction;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Fetches the service option object.
     * 
     * @return the service options
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public ServiceOptions fetchServiceOption() throws PortalException, SystemException
    {
        return ServiceOptionsLocalServiceUtil.getServiceOptions((long) getServiceOptionIndex());
    }


    public Services fetchService() throws PortalException, SystemException
    {
        return ServicesLocalServiceUtil.getServices((long) getServiceIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.ServicesTransactions#updateTokens()
     */
    public void updateTokens(ServiceOptions serviceOption) throws PortalException, SystemException, AlepoRollBackException
    {
        StringBuilder serviceTokens = new StringBuilder();
        serviceTokens.append(serviceOption.getProvidesTokens());
        if (StringUtils.isNotBlank(serviceOption.getProvidesTokens()) && StringUtils.isNotBlank(serviceOption.fetchCreditLimitToken()))
        {
            serviceTokens.append(StringPool.COMMA);
        }
        serviceTokens.append(serviceOption.fetchCreditLimitToken());
        setServiceTokens(serviceTokens.toString());
        evaluateRatingTokens(serviceOption);
    }


    private void evaluateRatingTokens(ServiceOptions serviceOption) throws SystemException, PortalException, AlepoRollBackException
    {
        Services service = serviceOption.fetchService();
        String ratingTokens = serviceOption.calculateRatingTokens();
        if (service.getServiceType() == 3)
        {
            String priorityTokens = ServiceOptionsLocalServiceUtil.getPriorityTokensJSON(getEndDate(), serviceOption);
            setPriorityTokens(priorityTokens);
        }
        else
        {
            setRatingTokens(ratingTokens);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.ServicesTransactions#reSetTokens()
     */
    // TODO: accept service option or check from where this method is getting called
    public void reSetTokens() throws PortalException, SystemException, AlepoRollBackException
    {
        setServiceTokens("");
        setRatingTokens(" ");
        setPriorityTokens("");
        updateTokens(fetchServiceOption());
    }


    /**
     * Fetches the current service transaction state.
     * 
     * @return the service transaction state
     */
    public ServiceState fetchServiceTransactionState()
    {
        return ServiceState.valueOf(getState());
    }


    public SubscriptionIdentifier fetchSubscriptionIdentifier()
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        try
        {
            subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifier(this.getSubscriptionIdentifierIndex());
        }
        catch (PortalException | SystemException e)
        {
            subscriptionIdentifier = null;
        }
        return subscriptionIdentifier;
    }


    public String fetchSubscriptionType()
    {
        try
        {
            return this.fetchService().getSubscriptionType();
        }
        catch (PortalException | SystemException e)
        {
            return "";
        }
    }
}