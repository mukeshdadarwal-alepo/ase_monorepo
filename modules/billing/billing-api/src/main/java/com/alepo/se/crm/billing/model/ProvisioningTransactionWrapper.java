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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ProvisioningTransaction}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransaction
 * @generated
 */
public class ProvisioningTransactionWrapper extends BaseModelWrapper<ProvisioningTransaction>
        implements
            ModelWrapper<ProvisioningTransaction>,
            ProvisioningTransaction
{

    public ProvisioningTransactionWrapper(ProvisioningTransaction provisioningTransaction)
    {
        super(provisioningTransaction);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("provisioningTransactionIndex", getProvisioningTransactionIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("billIndex", getBillIndex());
        attributes.put("operationName", getOperationName());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("serviceOptionName", getServiceOptionName());
        attributes.put("serviceIndex", getServiceIndex());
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
        Long provisioningTransactionIndex = (Long) attributes.get("provisioningTransactionIndex");
        if (provisioningTransactionIndex != null)
        {
            setProvisioningTransactionIndex(provisioningTransactionIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Long billIndex = (Long) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
        String operationName = (String) attributes.get("operationName");
        if (operationName != null)
        {
            setOperationName(operationName);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        String serviceOptionName = (String) attributes.get("serviceOptionName");
        if (serviceOptionName != null)
        {
            setServiceOptionName(serviceOptionName);
        }
        String serviceIndex = (String) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
    }


    /**
     * Returns the bill index of this provisioning transaction.
     *
     * @return the bill index of this provisioning transaction
     */
    @Override
    public long getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the company ID of this provisioning transaction.
     *
     * @return the company ID of this provisioning transaction
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this provisioning transaction.
     *
     * @return the create date of this provisioning transaction
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the operation name of this provisioning transaction.
     *
     * @return the operation name of this provisioning transaction
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the primary key of this provisioning transaction.
     *
     * @return the primary key of this provisioning transaction
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning transaction index of this provisioning transaction.
     *
     * @return the provisioning transaction index of this provisioning transaction
     */
    @Override
    public long getProvisioningTransactionIndex()
    {
        return model.getProvisioningTransactionIndex();
    }


    /**
     * Returns the service index of this provisioning transaction.
     *
     * @return the service index of this provisioning transaction
     */
    @Override
    public String getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this provisioning transaction.
     *
     * @return the service option index of this provisioning transaction
     */
    @Override
    public Long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service option name of this provisioning transaction.
     *
     * @return the service option name of this provisioning transaction
     */
    @Override
    public String getServiceOptionName()
    {
        return model.getServiceOptionName();
    }


    /**
     * Returns the service transaction index of this provisioning transaction.
     *
     * @return the service transaction index of this provisioning transaction
     */
    @Override
    public Long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the subscriber index of this provisioning transaction.
     *
     * @return the subscriber index of this provisioning transaction
     */
    @Override
    public Long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bill index of this provisioning transaction.
     *
     * @param billIndex the bill index of this provisioning transaction
     */
    @Override
    public void setBillIndex(long billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the company ID of this provisioning transaction.
     *
     * @param companyId the company ID of this provisioning transaction
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this provisioning transaction.
     *
     * @param createDate the create date of this provisioning transaction
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the operation name of this provisioning transaction.
     *
     * @param operationName the operation name of this provisioning transaction
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the primary key of this provisioning transaction.
     *
     * @param primaryKey the primary key of this provisioning transaction
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning transaction index of this provisioning transaction.
     *
     * @param provisioningTransactionIndex the provisioning transaction index of this
     *            provisioning transaction
     */
    @Override
    public void setProvisioningTransactionIndex(long provisioningTransactionIndex)
    {
        model.setProvisioningTransactionIndex(provisioningTransactionIndex);
    }


    /**
     * Sets the service index of this provisioning transaction.
     *
     * @param serviceIndex the service index of this provisioning transaction
     */
    @Override
    public void setServiceIndex(String serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this provisioning transaction.
     *
     * @param serviceOptionIndex the service option index of this provisioning transaction
     */
    @Override
    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service option name of this provisioning transaction.
     *
     * @param serviceOptionName the service option name of this provisioning transaction
     */
    @Override
    public void setServiceOptionName(String serviceOptionName)
    {
        model.setServiceOptionName(serviceOptionName);
    }


    /**
     * Sets the service transaction index of this provisioning transaction.
     *
     * @param serviceTransactionIndex the service transaction index of this provisioning
     *            transaction
     */
    @Override
    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the subscriber index of this provisioning transaction.
     *
     * @param subscriberIndex the subscriber index of this provisioning transaction
     */
    @Override
    public void setSubscriberIndex(Long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected ProvisioningTransactionWrapper wrap(ProvisioningTransaction provisioningTransaction)
    {
        return new ProvisioningTransactionWrapper(provisioningTransaction);
    }
}