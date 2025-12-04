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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.ManualPromotionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ManualPromotionSoap implements Serializable
{

    public static ManualPromotionSoap toSoapModel(ManualPromotion model)
    {
        ManualPromotionSoap soapModel = new ManualPromotionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setManualPromotionIndex(model.getManualPromotionIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPromotionalOfferIndex(model.getPromotionalOfferIndex());
        soapModel.setOfferGivenBy(model.getOfferGivenBy());
        soapModel.setOfferGivenDate(model.getOfferGivenDate());
        return soapModel;
    }


    public static ManualPromotionSoap[] toSoapModels(ManualPromotion[] models)
    {
        ManualPromotionSoap[] soapModels = new ManualPromotionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ManualPromotionSoap[][] toSoapModels(ManualPromotion[][] models)
    {
        ManualPromotionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ManualPromotionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ManualPromotionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ManualPromotionSoap[] toSoapModels(List<ManualPromotion> models)
    {
        List<ManualPromotionSoap> soapModels = new ArrayList<ManualPromotionSoap>(models.size());
        for (ManualPromotion model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ManualPromotionSoap[soapModels.size()]);
    }


    public ManualPromotionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _manualPromotionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setManualPromotionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getManualPromotionIndex()
    {
        return _manualPromotionIndex;
    }


    public void setManualPromotionIndex(long manualPromotionIndex)
    {
        _manualPromotionIndex = manualPromotionIndex;
    }


    public int getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(int userIndex)
    {
        _userIndex = userIndex;
    }


    public int getPromotionalOfferIndex()
    {
        return _promotionalOfferIndex;
    }


    public void setPromotionalOfferIndex(int promotionalOfferIndex)
    {
        _promotionalOfferIndex = promotionalOfferIndex;
    }


    public int getOfferGivenBy()
    {
        return _offerGivenBy;
    }


    public void setOfferGivenBy(int offerGivenBy)
    {
        _offerGivenBy = offerGivenBy;
    }


    public Date getOfferGivenDate()
    {
        return _offerGivenDate;
    }


    public void setOfferGivenDate(Date offerGivenDate)
    {
        _offerGivenDate = offerGivenDate;
    }

    private long _companyId;
    private long _manualPromotionIndex;
    private int _userIndex;
    private int _promotionalOfferIndex;
    private int _offerGivenBy;
    private Date _offerGivenDate;
}