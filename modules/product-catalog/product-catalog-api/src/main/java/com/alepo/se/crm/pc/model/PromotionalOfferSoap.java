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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.PromotionalOfferServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PromotionalOfferSoap implements Serializable
{

    public static PromotionalOfferSoap toSoapModel(PromotionalOffer model)
    {
        PromotionalOfferSoap soapModel = new PromotionalOfferSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPromotionalOfferIndex(model.getPromotionalOfferIndex());
        soapModel.setPromotionalOfferName(model.getPromotionalOfferName());
        soapModel.setOfferDescription(model.getOfferDescription());
        soapModel.setOfferStartDate(model.getOfferStartDate());
        soapModel.setOfferEndDate(model.getOfferEndDate());
        soapModel.setSqlQuery(model.getSqlQuery());
        soapModel.setImageName(model.getImageName());
        soapModel.setPriority(model.getPriority());
        soapModel.setProducts(model.getProducts());
        soapModel.setPromotionType(model.getPromotionType());
        return soapModel;
    }


    public static PromotionalOfferSoap[] toSoapModels(PromotionalOffer[] models)
    {
        PromotionalOfferSoap[] soapModels = new PromotionalOfferSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PromotionalOfferSoap[][] toSoapModels(PromotionalOffer[][] models)
    {
        PromotionalOfferSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PromotionalOfferSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PromotionalOfferSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PromotionalOfferSoap[] toSoapModels(List<PromotionalOffer> models)
    {
        List<PromotionalOfferSoap> soapModels = new ArrayList<PromotionalOfferSoap>(models.size());
        for (PromotionalOffer model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PromotionalOfferSoap[soapModels.size()]);
    }


    public PromotionalOfferSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _promotionalOfferIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPromotionalOfferIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPromotionalOfferIndex()
    {
        return _promotionalOfferIndex;
    }


    public void setPromotionalOfferIndex(long promotionalOfferIndex)
    {
        _promotionalOfferIndex = promotionalOfferIndex;
    }


    public String getPromotionalOfferName()
    {
        return _promotionalOfferName;
    }


    public void setPromotionalOfferName(String promotionalOfferName)
    {
        _promotionalOfferName = promotionalOfferName;
    }


    public String getOfferDescription()
    {
        return _offerDescription;
    }


    public void setOfferDescription(String offerDescription)
    {
        _offerDescription = offerDescription;
    }


    public Date getOfferStartDate()
    {
        return _offerStartDate;
    }


    public void setOfferStartDate(Date offerStartDate)
    {
        _offerStartDate = offerStartDate;
    }


    public Date getOfferEndDate()
    {
        return _offerEndDate;
    }


    public void setOfferEndDate(Date offerEndDate)
    {
        _offerEndDate = offerEndDate;
    }


    public String getSqlQuery()
    {
        return _sqlQuery;
    }


    public void setSqlQuery(String sqlQuery)
    {
        _sqlQuery = sqlQuery;
    }


    public String getImageName()
    {
        return _imageName;
    }


    public void setImageName(String imageName)
    {
        _imageName = imageName;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public String getProducts()
    {
        return _products;
    }


    public void setProducts(String products)
    {
        _products = products;
    }


    public int getPromotionType()
    {
        return _promotionType;
    }


    public void setPromotionType(int promotionType)
    {
        _promotionType = promotionType;
    }

    private long _companyId;
    private long _promotionalOfferIndex;
    private String _promotionalOfferName;
    private String _offerDescription;
    private Date _offerStartDate;
    private Date _offerEndDate;
    private String _sqlQuery;
    private String _imageName;
    private int _priority;
    private String _products;
    private int _promotionType;
}