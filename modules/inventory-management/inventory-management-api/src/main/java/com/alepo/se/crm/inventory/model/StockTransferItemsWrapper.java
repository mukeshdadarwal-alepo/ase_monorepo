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
 * This class is a wrapper for {@link StockTransferItems}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferItems
 * @generated
 */
public class StockTransferItemsWrapper extends BaseModelWrapper<StockTransferItems> implements ModelWrapper<StockTransferItems>, StockTransferItems
{

    public StockTransferItemsWrapper(StockTransferItems stockTransferItems)
    {
        super(stockTransferItems);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("transferItemIndex", getTransferItemIndex());
        attributes.put("itemIndex", getItemIndex());
        attributes.put("noteIndex", getNoteIndex());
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
        Long transferItemIndex = (Long) attributes.get("transferItemIndex");
        if (transferItemIndex != null)
        {
            setTransferItemIndex(transferItemIndex);
        }
        Long itemIndex = (Long) attributes.get("itemIndex");
        if (itemIndex != null)
        {
            setItemIndex(itemIndex);
        }
        Long noteIndex = (Long) attributes.get("noteIndex");
        if (noteIndex != null)
        {
            setNoteIndex(noteIndex);
        }
    }


    /**
     * Returns the company ID of this stock transfer items.
     *
     * @return the company ID of this stock transfer items
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the item index of this stock transfer items.
     *
     * @return the item index of this stock transfer items
     */
    @Override
    public long getItemIndex()
    {
        return model.getItemIndex();
    }


    /**
     * Returns the note index of this stock transfer items.
     *
     * @return the note index of this stock transfer items
     */
    @Override
    public long getNoteIndex()
    {
        return model.getNoteIndex();
    }


    /**
     * Returns the primary key of this stock transfer items.
     *
     * @return the primary key of this stock transfer items
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the transfer item index of this stock transfer items.
     *
     * @return the transfer item index of this stock transfer items
     */
    @Override
    public long getTransferItemIndex()
    {
        return model.getTransferItemIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this stock transfer items.
     *
     * @param companyId the company ID of this stock transfer items
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the item index of this stock transfer items.
     *
     * @param itemIndex the item index of this stock transfer items
     */
    @Override
    public void setItemIndex(long itemIndex)
    {
        model.setItemIndex(itemIndex);
    }


    /**
     * Sets the note index of this stock transfer items.
     *
     * @param noteIndex the note index of this stock transfer items
     */
    @Override
    public void setNoteIndex(long noteIndex)
    {
        model.setNoteIndex(noteIndex);
    }


    /**
     * Sets the primary key of this stock transfer items.
     *
     * @param primaryKey the primary key of this stock transfer items
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the transfer item index of this stock transfer items.
     *
     * @param transferItemIndex the transfer item index of this stock transfer items
     */
    @Override
    public void setTransferItemIndex(long transferItemIndex)
    {
        model.setTransferItemIndex(transferItemIndex);
    }


    @Override
    protected StockTransferItemsWrapper wrap(StockTransferItems stockTransferItems)
    {
        return new StockTransferItemsWrapper(stockTransferItems);
    }
}