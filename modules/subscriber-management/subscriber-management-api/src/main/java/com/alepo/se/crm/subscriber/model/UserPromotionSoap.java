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
 * {@link com.alepo.se.crm.subscriber.service.http.UserPromotionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UserPromotionSoap implements Serializable
{

    public static UserPromotionSoap toSoapModel(UserPromotion model)
    {
        UserPromotionSoap soapModel = new UserPromotionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setUserPromotionIndex(model.getUserPromotionIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPromotionOfferedDate(model.getPromotionOfferedDate());
        soapModel.setPromotionalOfferIndex(model.getPromotionalOfferIndex());
        soapModel.setPriority(model.getPriority());
        soapModel.setPurchased(model.getPurchased());
        return soapModel;
    }


    public static UserPromotionSoap[] toSoapModels(UserPromotion[] models)
    {
        UserPromotionSoap[] soapModels = new UserPromotionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserPromotionSoap[][] toSoapModels(UserPromotion[][] models)
    {
        UserPromotionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserPromotionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserPromotionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserPromotionSoap[] toSoapModels(List<UserPromotion> models)
    {
        List<UserPromotionSoap> soapModels = new ArrayList<UserPromotionSoap>(models.size());
        for (UserPromotion model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserPromotionSoap[soapModels.size()]);
    }


    public UserPromotionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userPromotionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setUserPromotionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getUserPromotionIndex()
    {
        return _userPromotionIndex;
    }


    public void setUserPromotionIndex(long userPromotionIndex)
    {
        _userPromotionIndex = userPromotionIndex;
    }


    public int getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(int userIndex)
    {
        _userIndex = userIndex;
    }


    public Date getPromotionOfferedDate()
    {
        return _promotionOfferedDate;
    }


    public void setPromotionOfferedDate(Date promotionOfferedDate)
    {
        _promotionOfferedDate = promotionOfferedDate;
    }


    public int getPromotionalOfferIndex()
    {
        return _promotionalOfferIndex;
    }


    public void setPromotionalOfferIndex(int promotionalOfferIndex)
    {
        _promotionalOfferIndex = promotionalOfferIndex;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public int getPurchased()
    {
        return _purchased;
    }


    public void setPurchased(int purchased)
    {
        _purchased = purchased;
    }

    private long _companyId;
    private long _userPromotionIndex;
    private int _userIndex;
    private Date _promotionOfferedDate;
    private int _promotionalOfferIndex;
    private int _priority;
    private int _purchased;
}