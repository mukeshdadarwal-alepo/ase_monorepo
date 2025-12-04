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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriptionIdentifier}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifier
 * @generated
 */
public class SubscriptionIdentifierWrapper extends BaseModelWrapper<SubscriptionIdentifier>
        implements
            ModelWrapper<SubscriptionIdentifier>,
            SubscriptionIdentifier
{

    public SubscriptionIdentifierWrapper(SubscriptionIdentifier subscriptionIdentifier)
    {
        super(subscriptionIdentifier);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subscriptionIdentifierIndex", getSubscriptionIdentifierIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("identifierKey", getIdentifierKey());
        attributes.put("identifierValue", getIdentifierValue());
        attributes.put("subscriptionType", getSubscriptionType());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long subscriptionIdentifierIndex = (Long) attributes.get("subscriptionIdentifierIndex");
        if (subscriptionIdentifierIndex != null)
        {
            setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String identifierKey = (String) attributes.get("identifierKey");
        if (identifierKey != null)
        {
            setIdentifierKey(identifierKey);
        }
        String identifierValue = (String) attributes.get("identifierValue");
        if (identifierValue != null)
        {
            setIdentifierValue(identifierValue);
        }
        String subscriptionType = (String) attributes.get("subscriptionType");
        if (subscriptionType != null)
        {
            setSubscriptionType(subscriptionType);
        }
    }


    /**
     * Returns the company ID of this subscription identifier.
     *
     * @return the company ID of this subscription identifier
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the identifier key of this subscription identifier.
     *
     * @return the identifier key of this subscription identifier
     */
    @Override
    public String getIdentifierKey()
    {
        return model.getIdentifierKey();
    }


    /**
     * Returns the identifier value of this subscription identifier.
     *
     * @return the identifier value of this subscription identifier
     */
    @Override
    public String getIdentifierValue()
    {
        return model.getIdentifierValue();
    }


    /**
     * Returns the primary key of this subscription identifier.
     *
     * @return the primary key of this subscription identifier
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this subscription identifier.
     *
     * @return the subscriber index of this subscription identifier
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the subscription identifier index of this subscription identifier.
     *
     * @return the subscription identifier index of this subscription identifier
     */
    @Override
    public long getSubscriptionIdentifierIndex()
    {
        return model.getSubscriptionIdentifierIndex();
    }


    /**
     * Returns the subscription type of this subscription identifier.
     *
     * @return the subscription type of this subscription identifier
     */
    @Override
    public String getSubscriptionType()
    {
        return model.getSubscriptionType();
    }


    /**
     * Determines if an external activation process is required for the subscription. This
     * method checks the subscription's current state and related business rules to decide
     * whether external systems need to be notified about the activation.
     *
     * @return true if external activation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public boolean isExternalActivationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isExternalActivationRequired();
    }


    /**
     * Determines if an external cancellation process is required for the subscription.
     * This method checks the subscription's current state and related business rules to
     * decide whether external systems need to be notified about the cancellation.
     *
     * @return true if external cancellation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public boolean isExternalCancellationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isExternalCancellationRequired();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscription identifier.
     *
     * @param companyId the company ID of this subscription identifier
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the identifier key of this subscription identifier.
     *
     * @param identifierKey the identifier key of this subscription identifier
     */
    @Override
    public void setIdentifierKey(String identifierKey)
    {
        model.setIdentifierKey(identifierKey);
    }


    /**
     * Sets the identifier value of this subscription identifier.
     *
     * @param identifierValue the identifier value of this subscription identifier
     */
    @Override
    public void setIdentifierValue(String identifierValue)
    {
        model.setIdentifierValue(identifierValue);
    }


    /**
     * Sets the primary key of this subscription identifier.
     *
     * @param primaryKey the primary key of this subscription identifier
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this subscription identifier.
     *
     * @param subscriberIndex the subscriber index of this subscription identifier
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the subscription identifier index of this subscription identifier.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index of this
     *            subscription identifier
     */
    @Override
    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        model.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Sets the subscription type of this subscription identifier.
     *
     * @param subscriptionType the subscription type of this subscription identifier
     */
    @Override
    public void setSubscriptionType(String subscriptionType)
    {
        model.setSubscriptionType(subscriptionType);
    }


    @Override
    protected SubscriptionIdentifierWrapper wrap(SubscriptionIdentifier subscriptionIdentifier)
    {
        return new SubscriptionIdentifierWrapper(subscriptionIdentifier);
    }
}