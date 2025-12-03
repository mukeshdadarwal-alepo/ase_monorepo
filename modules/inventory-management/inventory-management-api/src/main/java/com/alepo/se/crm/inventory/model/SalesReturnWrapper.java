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
 * This class is a wrapper for {@link SalesReturn}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturn
 * @generated
 */
public class SalesReturnWrapper extends BaseModelWrapper<SalesReturn> implements ModelWrapper<SalesReturn>, SalesReturn
{

    public SalesReturnWrapper(SalesReturn salesReturn)
    {
        super(salesReturn);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("returnIndex", getReturnIndex());
        attributes.put("dispatchOrderIndex", getDispatchOrderIndex());
        attributes.put("refundTotal", getRefundTotal());
        attributes.put("dateOfReturn", getDateOfReturn());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("downloadFilePath", getDownloadFilePath());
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
        Long returnIndex = (Long) attributes.get("returnIndex");
        if (returnIndex != null)
        {
            setReturnIndex(returnIndex);
        }
        Long dispatchOrderIndex = (Long) attributes.get("dispatchOrderIndex");
        if (dispatchOrderIndex != null)
        {
            setDispatchOrderIndex(dispatchOrderIndex);
        }
        Double refundTotal = (Double) attributes.get("refundTotal");
        if (refundTotal != null)
        {
            setRefundTotal(refundTotal);
        }
        Date dateOfReturn = (Date) attributes.get("dateOfReturn");
        if (dateOfReturn != null)
        {
            setDateOfReturn(dateOfReturn);
        }
        Long performedBy = (Long) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
        String downloadFilePath = (String) attributes.get("downloadFilePath");
        if (downloadFilePath != null)
        {
            setDownloadFilePath(downloadFilePath);
        }
    }


    /**
     * Returns the company ID of this sales return.
     *
     * @return the company ID of this sales return
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the date of return of this sales return.
     *
     * @return the date of return of this sales return
     */
    @Override
    public Date getDateOfReturn()
    {
        return model.getDateOfReturn();
    }


    /**
     * Returns the dispatch order index of this sales return.
     *
     * @return the dispatch order index of this sales return
     */
    @Override
    public long getDispatchOrderIndex()
    {
        return model.getDispatchOrderIndex();
    }


    /**
     * Returns the download file path of this sales return.
     *
     * @return the download file path of this sales return
     */
    @Override
    public String getDownloadFilePath()
    {
        return model.getDownloadFilePath();
    }


    /**
     * Returns the performed by of this sales return.
     *
     * @return the performed by of this sales return
     */
    @Override
    public long getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this sales return.
     *
     * @return the primary key of this sales return
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the refund total of this sales return.
     *
     * @return the refund total of this sales return
     */
    @Override
    public double getRefundTotal()
    {
        return model.getRefundTotal();
    }


    /**
     * Returns the return index of this sales return.
     *
     * @return the return index of this sales return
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
     * Sets the company ID of this sales return.
     *
     * @param companyId the company ID of this sales return
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the date of return of this sales return.
     *
     * @param dateOfReturn the date of return of this sales return
     */
    @Override
    public void setDateOfReturn(Date dateOfReturn)
    {
        model.setDateOfReturn(dateOfReturn);
    }


    /**
     * Sets the dispatch order index of this sales return.
     *
     * @param dispatchOrderIndex the dispatch order index of this sales return
     */
    @Override
    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        model.setDispatchOrderIndex(dispatchOrderIndex);
    }


    /**
     * Sets the download file path of this sales return.
     *
     * @param downloadFilePath the download file path of this sales return
     */
    @Override
    public void setDownloadFilePath(String downloadFilePath)
    {
        model.setDownloadFilePath(downloadFilePath);
    }


    /**
     * Sets the performed by of this sales return.
     *
     * @param performedBy the performed by of this sales return
     */
    @Override
    public void setPerformedBy(long performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this sales return.
     *
     * @param primaryKey the primary key of this sales return
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the refund total of this sales return.
     *
     * @param refundTotal the refund total of this sales return
     */
    @Override
    public void setRefundTotal(double refundTotal)
    {
        model.setRefundTotal(refundTotal);
    }


    /**
     * Sets the return index of this sales return.
     *
     * @param returnIndex the return index of this sales return
     */
    @Override
    public void setReturnIndex(long returnIndex)
    {
        model.setReturnIndex(returnIndex);
    }


    @Override
    protected SalesReturnWrapper wrap(SalesReturn salesReturn)
    {
        return new SalesReturnWrapper(salesReturn);
    }
}