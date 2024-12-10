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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SalesReturnDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnDetail
 * @generated
 */
public class SalesReturnDetailWrapper extends BaseModelWrapper<SalesReturnDetail> implements ModelWrapper<SalesReturnDetail>, SalesReturnDetail
{

    public SalesReturnDetailWrapper(SalesReturnDetail salesReturnDetail)
    {
        super(salesReturnDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("returnDetailIndex", getReturnDetailIndex());
        attributes.put("returnIndex", getReturnIndex());
        attributes.put("dispatchOrderItemIndex", getDispatchOrderItemIndex());
        attributes.put("reason", getReason());
        attributes.put("remark", getRemark());
        attributes.put("refund", getRefund());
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
        Long returnDetailIndex = (Long) attributes.get("returnDetailIndex");
        if (returnDetailIndex != null)
        {
            setReturnDetailIndex(returnDetailIndex);
        }
        Long returnIndex = (Long) attributes.get("returnIndex");
        if (returnIndex != null)
        {
            setReturnIndex(returnIndex);
        }
        Long dispatchOrderItemIndex = (Long) attributes.get("dispatchOrderItemIndex");
        if (dispatchOrderItemIndex != null)
        {
            setDispatchOrderItemIndex(dispatchOrderItemIndex);
        }
        String reason = (String) attributes.get("reason");
        if (reason != null)
        {
            setReason(reason);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Double refund = (Double) attributes.get("refund");
        if (refund != null)
        {
            setRefund(refund);
        }
    }


    /**
     * Returns the company ID of this sales return detail.
     *
     * @return the company ID of this sales return detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the dispatch order item index of this sales return detail.
     *
     * @return the dispatch order item index of this sales return detail
     */
    @Override
    public long getDispatchOrderItemIndex()
    {
        return model.getDispatchOrderItemIndex();
    }


    /**
     * Returns the primary key of this sales return detail.
     *
     * @return the primary key of this sales return detail
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reason of this sales return detail.
     *
     * @return the reason of this sales return detail
     */
    @Override
    public String getReason()
    {
        return model.getReason();
    }


    /**
     * Returns the refund of this sales return detail.
     *
     * @return the refund of this sales return detail
     */
    @Override
    public double getRefund()
    {
        return model.getRefund();
    }


    /**
     * Returns the remark of this sales return detail.
     *
     * @return the remark of this sales return detail
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the return detail index of this sales return detail.
     *
     * @return the return detail index of this sales return detail
     */
    @Override
    public long getReturnDetailIndex()
    {
        return model.getReturnDetailIndex();
    }


    /**
     * Returns the return index of this sales return detail.
     *
     * @return the return index of this sales return detail
     */
    @Override
    public long getReturnIndex()
    {
        return model.getReturnIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this sales return detail.
     *
     * @param companyId the company ID of this sales return detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the dispatch order item index of this sales return detail.
     *
     * @param dispatchOrderItemIndex the dispatch order item index of this sales return
     *            detail
     */
    @Override
    public void setDispatchOrderItemIndex(long dispatchOrderItemIndex)
    {
        model.setDispatchOrderItemIndex(dispatchOrderItemIndex);
    }


    /**
     * Sets the primary key of this sales return detail.
     *
     * @param primaryKey the primary key of this sales return detail
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reason of this sales return detail.
     *
     * @param reason the reason of this sales return detail
     */
    @Override
    public void setReason(String reason)
    {
        model.setReason(reason);
    }


    /**
     * Sets the refund of this sales return detail.
     *
     * @param refund the refund of this sales return detail
     */
    @Override
    public void setRefund(double refund)
    {
        model.setRefund(refund);
    }


    /**
     * Sets the remark of this sales return detail.
     *
     * @param remark the remark of this sales return detail
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the return detail index of this sales return detail.
     *
     * @param returnDetailIndex the return detail index of this sales return detail
     */
    @Override
    public void setReturnDetailIndex(long returnDetailIndex)
    {
        model.setReturnDetailIndex(returnDetailIndex);
    }


    /**
     * Sets the return index of this sales return detail.
     *
     * @param returnIndex the return index of this sales return detail
     */
    @Override
    public void setReturnIndex(long returnIndex)
    {
        model.setReturnIndex(returnIndex);
    }


    @Override
    protected SalesReturnDetailWrapper wrap(SalesReturnDetail salesReturnDetail)
    {
        return new SalesReturnDetailWrapper(salesReturnDetail);
    }
}