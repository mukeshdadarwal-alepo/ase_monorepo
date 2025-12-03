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
 * This class is a wrapper for {@link StockTransferHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferHistory
 * @generated
 */
public class StockTransferHistoryWrapper extends BaseModelWrapper<StockTransferHistory>
        implements
            ModelWrapper<StockTransferHistory>,
            StockTransferHistory
{

    public StockTransferHistoryWrapper(StockTransferHistory stockTransferHistory)
    {
        super(stockTransferHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("id", getId());
        attributes.put("stockTransferId", getStockTransferId());
        attributes.put("status", getStatus());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("performedBy", getPerformedBy());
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
        Long id = (Long) attributes.get("id");
        if (id != null)
        {
            setId(id);
        }
        Long stockTransferId = (Long) attributes.get("stockTransferId");
        if (stockTransferId != null)
        {
            setStockTransferId(stockTransferId);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
    }


    /**
     * Returns the company ID of this stock transfer history.
     *
     * @return the company ID of this stock transfer history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the ID of this stock transfer history.
     *
     * @return the ID of this stock transfer history
     */
    @Override
    public long getId()
    {
        return model.getId();
    }


    /**
     * Returns the performed by of this stock transfer history.
     *
     * @return the performed by of this stock transfer history
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this stock transfer history.
     *
     * @return the primary key of this stock transfer history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this stock transfer history.
     *
     * @return the status of this stock transfer history
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the stock transfer ID of this stock transfer history.
     *
     * @return the stock transfer ID of this stock transfer history
     */
    @Override
    public long getStockTransferId()
    {
        return model.getStockTransferId();
    }


    /**
     * Returns the transaction date of this stock transfer history.
     *
     * @return the transaction date of this stock transfer history
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this stock transfer history.
     *
     * @param companyId the company ID of this stock transfer history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the ID of this stock transfer history.
     *
     * @param id the ID of this stock transfer history
     */
    @Override
    public void setId(long id)
    {
        model.setId(id);
    }


    /**
     * Sets the performed by of this stock transfer history.
     *
     * @param performedBy the performed by of this stock transfer history
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this stock transfer history.
     *
     * @param primaryKey the primary key of this stock transfer history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this stock transfer history.
     *
     * @param status the status of this stock transfer history
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the stock transfer ID of this stock transfer history.
     *
     * @param stockTransferId the stock transfer ID of this stock transfer history
     */
    @Override
    public void setStockTransferId(long stockTransferId)
    {
        model.setStockTransferId(stockTransferId);
    }


    /**
     * Sets the transaction date of this stock transfer history.
     *
     * @param transactionDate the transaction date of this stock transfer history
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    @Override
    protected StockTransferHistoryWrapper wrap(StockTransferHistory stockTransferHistory)
    {
        return new StockTransferHistoryWrapper(stockTransferHistory);
    }
}