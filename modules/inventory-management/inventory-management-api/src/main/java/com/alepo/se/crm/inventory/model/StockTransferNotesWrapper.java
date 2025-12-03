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
 * This class is a wrapper for {@link StockTransferNotes}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotes
 * @generated
 */
public class StockTransferNotesWrapper extends BaseModelWrapper<StockTransferNotes> implements ModelWrapper<StockTransferNotes>, StockTransferNotes
{

    public StockTransferNotesWrapper(StockTransferNotes stockTransferNotes)
    {
        super(stockTransferNotes);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("noteIndex", getNoteIndex());
        attributes.put("transferType", getTransferType());
        attributes.put("creationTime", getCreationTime());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("issuedWhen", getIssuedWhen());
        attributes.put("issuedBy", getIssuedBy());
        attributes.put("status", getStatus());
        attributes.put("salesTerm", getSalesTerm());
        attributes.put("transferFrom", getTransferFrom());
        attributes.put("transferTo", getTransferTo());
        attributes.put("comment", getComment());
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
        Long noteIndex = (Long) attributes.get("noteIndex");
        if (noteIndex != null)
        {
            setNoteIndex(noteIndex);
        }
        String transferType = (String) attributes.get("transferType");
        if (transferType != null)
        {
            setTransferType(transferType);
        }
        Date creationTime = (Date) attributes.get("creationTime");
        if (creationTime != null)
        {
            setCreationTime(creationTime);
        }
        String createdBy = (String) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        Date issuedWhen = (Date) attributes.get("issuedWhen");
        if (issuedWhen != null)
        {
            setIssuedWhen(issuedWhen);
        }
        String issuedBy = (String) attributes.get("issuedBy");
        if (issuedBy != null)
        {
            setIssuedBy(issuedBy);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Integer salesTerm = (Integer) attributes.get("salesTerm");
        if (salesTerm != null)
        {
            setSalesTerm(salesTerm);
        }
        String transferFrom = (String) attributes.get("transferFrom");
        if (transferFrom != null)
        {
            setTransferFrom(transferFrom);
        }
        String transferTo = (String) attributes.get("transferTo");
        if (transferTo != null)
        {
            setTransferTo(transferTo);
        }
        String comment = (String) attributes.get("comment");
        if (comment != null)
        {
            setComment(comment);
        }
    }


    /**
     * Returns the comment of this stock transfer notes.
     *
     * @return the comment of this stock transfer notes
     */
    @Override
    public String getComment()
    {
        return model.getComment();
    }


    /**
     * Returns the company ID of this stock transfer notes.
     *
     * @return the company ID of this stock transfer notes
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the created by of this stock transfer notes.
     *
     * @return the created by of this stock transfer notes
     */
    @Override
    public String getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the creation time of this stock transfer notes.
     *
     * @return the creation time of this stock transfer notes
     */
    @Override
    public Date getCreationTime()
    {
        return model.getCreationTime();
    }


    /**
     * Returns the issued by of this stock transfer notes.
     *
     * @return the issued by of this stock transfer notes
     */
    @Override
    public String getIssuedBy()
    {
        return model.getIssuedBy();
    }


    /**
     * Returns the issued when of this stock transfer notes.
     *
     * @return the issued when of this stock transfer notes
     */
    @Override
    public Date getIssuedWhen()
    {
        return model.getIssuedWhen();
    }


    /**
     * Returns the note index of this stock transfer notes.
     *
     * @return the note index of this stock transfer notes
     */
    @Override
    public long getNoteIndex()
    {
        return model.getNoteIndex();
    }


    /**
     * Returns the primary key of this stock transfer notes.
     *
     * @return the primary key of this stock transfer notes
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sales term of this stock transfer notes.
     *
     * @return the sales term of this stock transfer notes
     */
    @Override
    public int getSalesTerm()
    {
        return model.getSalesTerm();
    }


    /**
     * Returns the status of this stock transfer notes.
     *
     * @return the status of this stock transfer notes
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the transfer from of this stock transfer notes.
     *
     * @return the transfer from of this stock transfer notes
     */
    @Override
    public String getTransferFrom()
    {
        return model.getTransferFrom();
    }


    /**
     * Returns the transfer to of this stock transfer notes.
     *
     * @return the transfer to of this stock transfer notes
     */
    @Override
    public String getTransferTo()
    {
        return model.getTransferTo();
    }


    /**
     * Returns the transfer type of this stock transfer notes.
     *
     * @return the transfer type of this stock transfer notes
     */
    @Override
    public String getTransferType()
    {
        return model.getTransferType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the comment of this stock transfer notes.
     *
     * @param comment the comment of this stock transfer notes
     */
    @Override
    public void setComment(String comment)
    {
        model.setComment(comment);
    }


    /**
     * Sets the company ID of this stock transfer notes.
     *
     * @param companyId the company ID of this stock transfer notes
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the created by of this stock transfer notes.
     *
     * @param createdBy the created by of this stock transfer notes
     */
    @Override
    public void setCreatedBy(String createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the creation time of this stock transfer notes.
     *
     * @param creationTime the creation time of this stock transfer notes
     */
    @Override
    public void setCreationTime(Date creationTime)
    {
        model.setCreationTime(creationTime);
    }


    /**
     * Sets the issued by of this stock transfer notes.
     *
     * @param issuedBy the issued by of this stock transfer notes
     */
    @Override
    public void setIssuedBy(String issuedBy)
    {
        model.setIssuedBy(issuedBy);
    }


    /**
     * Sets the issued when of this stock transfer notes.
     *
     * @param issuedWhen the issued when of this stock transfer notes
     */
    @Override
    public void setIssuedWhen(Date issuedWhen)
    {
        model.setIssuedWhen(issuedWhen);
    }


    /**
     * Sets the note index of this stock transfer notes.
     *
     * @param noteIndex the note index of this stock transfer notes
     */
    @Override
    public void setNoteIndex(long noteIndex)
    {
        model.setNoteIndex(noteIndex);
    }


    /**
     * Sets the primary key of this stock transfer notes.
     *
     * @param primaryKey the primary key of this stock transfer notes
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sales term of this stock transfer notes.
     *
     * @param salesTerm the sales term of this stock transfer notes
     */
    @Override
    public void setSalesTerm(int salesTerm)
    {
        model.setSalesTerm(salesTerm);
    }


    /**
     * Sets the status of this stock transfer notes.
     *
     * @param status the status of this stock transfer notes
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the transfer from of this stock transfer notes.
     *
     * @param transferFrom the transfer from of this stock transfer notes
     */
    @Override
    public void setTransferFrom(String transferFrom)
    {
        model.setTransferFrom(transferFrom);
    }


    /**
     * Sets the transfer to of this stock transfer notes.
     *
     * @param transferTo the transfer to of this stock transfer notes
     */
    @Override
    public void setTransferTo(String transferTo)
    {
        model.setTransferTo(transferTo);
    }


    /**
     * Sets the transfer type of this stock transfer notes.
     *
     * @param transferType the transfer type of this stock transfer notes
     */
    @Override
    public void setTransferType(String transferType)
    {
        model.setTransferType(transferType);
    }


    @Override
    protected StockTransferNotesWrapper wrap(StockTransferNotes stockTransferNotes)
    {
        return new StockTransferNotesWrapper(stockTransferNotes);
    }
}