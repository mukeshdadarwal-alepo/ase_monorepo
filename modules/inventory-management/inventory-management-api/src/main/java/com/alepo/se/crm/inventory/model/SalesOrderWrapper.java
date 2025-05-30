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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SalesOrder}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrder
 * @generated
 */
public class SalesOrderWrapper extends BaseModelWrapper<SalesOrder> implements ModelWrapper<SalesOrder>, SalesOrder
{

    public SalesOrderWrapper(SalesOrder salesOrder)
    {
        super(salesOrder);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("salesOrderIndex", getSalesOrderIndex());
        attributes.put("salesOrderDate", getSalesOrderDate());
        attributes.put("customerName", getCustomerName());
        attributes.put("customerMobile", getCustomerMobile());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("systemUserIndex", getSystemUserIndex());
        attributes.put("dispatched", isDispatched());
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
        Long salesOrderIndex = (Long) attributes.get("salesOrderIndex");
        if (salesOrderIndex != null)
        {
            setSalesOrderIndex(salesOrderIndex);
        }
        Date salesOrderDate = (Date) attributes.get("salesOrderDate");
        if (salesOrderDate != null)
        {
            setSalesOrderDate(salesOrderDate);
        }
        String customerName = (String) attributes.get("customerName");
        if (customerName != null)
        {
            setCustomerName(customerName);
        }
        String customerMobile = (String) attributes.get("customerMobile");
        if (customerMobile != null)
        {
            setCustomerMobile(customerMobile);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long systemUserIndex = (Long) attributes.get("systemUserIndex");
        if (systemUserIndex != null)
        {
            setSystemUserIndex(systemUserIndex);
        }
        Boolean dispatched = (Boolean) attributes.get("dispatched");
        if (dispatched != null)
        {
            setDispatched(dispatched);
        }
    }


    /**
     * Returns the affiliate index of this sales order.
     *
     * @return the affiliate index of this sales order
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this sales order.
     *
     * @return the company ID of this sales order
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the customer mobile of this sales order.
     *
     * @return the customer mobile of this sales order
     */
    @Override
    public String getCustomerMobile()
    {
        return model.getCustomerMobile();
    }


    /**
     * Returns the customer name of this sales order.
     *
     * @return the customer name of this sales order
     */
    @Override
    public String getCustomerName()
    {
        return model.getCustomerName();
    }


    /**
     * Returns the dispatched of this sales order.
     *
     * @return the dispatched of this sales order
     */
    @Override
    public boolean getDispatched()
    {
        return model.getDispatched();
    }


    /**
     * Returns the primary key of this sales order.
     *
     * @return the primary key of this sales order
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sales order date of this sales order.
     *
     * @return the sales order date of this sales order
     */
    @Override
    public Date getSalesOrderDate()
    {
        return model.getSalesOrderDate();
    }


    /**
     * Returns the sales order index of this sales order.
     *
     * @return the sales order index of this sales order
     */
    @Override
    public long getSalesOrderIndex()
    {
        return model.getSalesOrderIndex();
    }


    /**
     * Returns the system user index of this sales order.
     *
     * @return the system user index of this sales order
     */
    @Override
    public long getSystemUserIndex()
    {
        return model.getSystemUserIndex();
    }


    /**
     * Returns <code>true</code> if this sales order is dispatched.
     *
     * @return <code>true</code> if this sales order is dispatched; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isDispatched()
    {
        return model.isDispatched();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this sales order.
     *
     * @param affiliateIndex the affiliate index of this sales order
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this sales order.
     *
     * @param companyId the company ID of this sales order
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the customer mobile of this sales order.
     *
     * @param customerMobile the customer mobile of this sales order
     */
    @Override
    public void setCustomerMobile(String customerMobile)
    {
        model.setCustomerMobile(customerMobile);
    }


    /**
     * Sets the customer name of this sales order.
     *
     * @param customerName the customer name of this sales order
     */
    @Override
    public void setCustomerName(String customerName)
    {
        model.setCustomerName(customerName);
    }


    /**
     * Sets whether this sales order is dispatched.
     *
     * @param dispatched the dispatched of this sales order
     */
    @Override
    public void setDispatched(boolean dispatched)
    {
        model.setDispatched(dispatched);
    }


    /**
     * Sets the primary key of this sales order.
     *
     * @param primaryKey the primary key of this sales order
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sales order date of this sales order.
     *
     * @param salesOrderDate the sales order date of this sales order
     */
    @Override
    public void setSalesOrderDate(Date salesOrderDate)
    {
        model.setSalesOrderDate(salesOrderDate);
    }


    /**
     * Sets the sales order index of this sales order.
     *
     * @param salesOrderIndex the sales order index of this sales order
     */
    @Override
    public void setSalesOrderIndex(long salesOrderIndex)
    {
        model.setSalesOrderIndex(salesOrderIndex);
    }


    /**
     * Sets the system user index of this sales order.
     *
     * @param systemUserIndex the system user index of this sales order
     */
    @Override
    public void setSystemUserIndex(long systemUserIndex)
    {
        model.setSystemUserIndex(systemUserIndex);
    }


    @Override
    protected SalesOrderWrapper wrap(SalesOrder salesOrder)
    {
        return new SalesOrderWrapper(salesOrder);
    }
}