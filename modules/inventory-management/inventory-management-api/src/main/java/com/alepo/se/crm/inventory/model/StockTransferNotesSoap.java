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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferNotesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferNotesSoap implements Serializable
{

    public static StockTransferNotesSoap toSoapModel(StockTransferNotes model)
    {
        StockTransferNotesSoap soapModel = new StockTransferNotesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setNoteIndex(model.getNoteIndex());
        soapModel.setTransferType(model.getTransferType());
        soapModel.setCreationTime(model.getCreationTime());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setIssuedWhen(model.getIssuedWhen());
        soapModel.setIssuedBy(model.getIssuedBy());
        soapModel.setStatus(model.getStatus());
        soapModel.setSalesTerm(model.getSalesTerm());
        soapModel.setTransferFrom(model.getTransferFrom());
        soapModel.setTransferTo(model.getTransferTo());
        soapModel.setComment(model.getComment());
        return soapModel;
    }


    public static StockTransferNotesSoap[] toSoapModels(StockTransferNotes[] models)
    {
        StockTransferNotesSoap[] soapModels = new StockTransferNotesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferNotesSoap[][] toSoapModels(StockTransferNotes[][] models)
    {
        StockTransferNotesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferNotesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferNotesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferNotesSoap[] toSoapModels(List<StockTransferNotes> models)
    {
        List<StockTransferNotesSoap> soapModels = new ArrayList<StockTransferNotesSoap>(models.size());
        for (StockTransferNotes model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferNotesSoap[soapModels.size()]);
    }


    public StockTransferNotesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _noteIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setNoteIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getNoteIndex()
    {
        return _noteIndex;
    }


    public void setNoteIndex(long noteIndex)
    {
        _noteIndex = noteIndex;
    }


    public String getTransferType()
    {
        return _transferType;
    }


    public void setTransferType(String transferType)
    {
        _transferType = transferType;
    }


    public Date getCreationTime()
    {
        return _creationTime;
    }


    public void setCreationTime(Date creationTime)
    {
        _creationTime = creationTime;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }


    public Date getIssuedWhen()
    {
        return _issuedWhen;
    }


    public void setIssuedWhen(Date issuedWhen)
    {
        _issuedWhen = issuedWhen;
    }


    public String getIssuedBy()
    {
        return _issuedBy;
    }


    public void setIssuedBy(String issuedBy)
    {
        _issuedBy = issuedBy;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public int getSalesTerm()
    {
        return _salesTerm;
    }


    public void setSalesTerm(int salesTerm)
    {
        _salesTerm = salesTerm;
    }


    public String getTransferFrom()
    {
        return _transferFrom;
    }


    public void setTransferFrom(String transferFrom)
    {
        _transferFrom = transferFrom;
    }


    public String getTransferTo()
    {
        return _transferTo;
    }


    public void setTransferTo(String transferTo)
    {
        _transferTo = transferTo;
    }


    public String getComment()
    {
        return _comment;
    }


    public void setComment(String comment)
    {
        _comment = comment;
    }

    private long _companyId;
    private long _noteIndex;
    private String _transferType;
    private Date _creationTime;
    private String _createdBy;
    private Date _issuedWhen;
    private String _issuedBy;
    private int _status;
    private int _salesTerm;
    private String _transferFrom;
    private String _transferTo;
    private String _comment;
}