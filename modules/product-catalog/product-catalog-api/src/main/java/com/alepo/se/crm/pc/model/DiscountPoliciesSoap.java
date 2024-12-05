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
 * {@link com.alepo.se.crm.pc.service.http.DiscountPoliciesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DiscountPoliciesSoap implements Serializable
{

    public static DiscountPoliciesSoap toSoapModel(DiscountPolicies model)
    {
        DiscountPoliciesSoap soapModel = new DiscountPoliciesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setDiscountPolicyIndex(model.getDiscountPolicyIndex());
        soapModel.setDiscountPolicyName(model.getDiscountPolicyName());
        soapModel.setActive(model.isActive());
        soapModel.setDescription(model.getDescription());
        soapModel.setReferralCount(model.getReferralCount());
        soapModel.setPercentDiscount(model.getPercentDiscount());
        soapModel.setFixedDiscount(model.getFixedDiscount());
        soapModel.setMinReferralRevenue(model.getMinReferralRevenue());
        soapModel.setCreditGlCode(model.getCreditGlCode());
        soapModel.setPromotionOfferId(model.getPromotionOfferId());
        soapModel.setRule(model.getRule());
        soapModel.setIgnoreInvoiceTotal(model.isIgnoreInvoiceTotal());
        soapModel.setType(model.getType());
        soapModel.setNoOfRentals(model.getNoOfRentals());
        soapModel.setOfferDetails(model.getOfferDetails());
        soapModel.setProrateFlatDiscount(model.isProrateFlatDiscount());
        soapModel.setPriority(model.getPriority());
        soapModel.setCap(model.getCap());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setEndDate(model.getEndDate());
        return soapModel;
    }


    public static DiscountPoliciesSoap[] toSoapModels(DiscountPolicies[] models)
    {
        DiscountPoliciesSoap[] soapModels = new DiscountPoliciesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DiscountPoliciesSoap[][] toSoapModels(DiscountPolicies[][] models)
    {
        DiscountPoliciesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DiscountPoliciesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DiscountPoliciesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DiscountPoliciesSoap[] toSoapModels(List<DiscountPolicies> models)
    {
        List<DiscountPoliciesSoap> soapModels = new ArrayList<DiscountPoliciesSoap>(models.size());
        for (DiscountPolicies model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DiscountPoliciesSoap[soapModels.size()]);
    }


    public DiscountPoliciesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _discountPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setDiscountPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getDiscountPolicyIndex()
    {
        return _discountPolicyIndex;
    }


    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        _discountPolicyIndex = discountPolicyIndex;
    }


    public String getDiscountPolicyName()
    {
        return _discountPolicyName;
    }


    public void setDiscountPolicyName(String discountPolicyName)
    {
        _discountPolicyName = discountPolicyName;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getReferralCount()
    {
        return _referralCount;
    }


    public void setReferralCount(int referralCount)
    {
        _referralCount = referralCount;
    }


    public double getPercentDiscount()
    {
        return _percentDiscount;
    }


    public void setPercentDiscount(double percentDiscount)
    {
        _percentDiscount = percentDiscount;
    }


    public double getFixedDiscount()
    {
        return _fixedDiscount;
    }


    public void setFixedDiscount(double fixedDiscount)
    {
        _fixedDiscount = fixedDiscount;
    }


    public int getMinReferralRevenue()
    {
        return _minReferralRevenue;
    }


    public void setMinReferralRevenue(int minReferralRevenue)
    {
        _minReferralRevenue = minReferralRevenue;
    }


    public int getCreditGlCode()
    {
        return _creditGlCode;
    }


    public void setCreditGlCode(int creditGlCode)
    {
        _creditGlCode = creditGlCode;
    }


    public String getPromotionOfferId()
    {
        return _promotionOfferId;
    }


    public void setPromotionOfferId(String promotionOfferId)
    {
        _promotionOfferId = promotionOfferId;
    }


    public String getRule()
    {
        return _rule;
    }


    public void setRule(String rule)
    {
        _rule = rule;
    }


    public boolean getIgnoreInvoiceTotal()
    {
        return _ignoreInvoiceTotal;
    }


    public boolean isIgnoreInvoiceTotal()
    {
        return _ignoreInvoiceTotal;
    }


    public void setIgnoreInvoiceTotal(boolean ignoreInvoiceTotal)
    {
        _ignoreInvoiceTotal = ignoreInvoiceTotal;
    }


    public int getType()
    {
        return _type;
    }


    public void setType(int type)
    {
        _type = type;
    }


    public int getNoOfRentals()
    {
        return _noOfRentals;
    }


    public void setNoOfRentals(int noOfRentals)
    {
        _noOfRentals = noOfRentals;
    }


    public String getOfferDetails()
    {
        return _offerDetails;
    }


    public void setOfferDetails(String offerDetails)
    {
        _offerDetails = offerDetails;
    }


    public boolean getProrateFlatDiscount()
    {
        return _prorateFlatDiscount;
    }


    public boolean isProrateFlatDiscount()
    {
        return _prorateFlatDiscount;
    }


    public void setProrateFlatDiscount(boolean prorateFlatDiscount)
    {
        _prorateFlatDiscount = prorateFlatDiscount;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public double getCap()
    {
        return _cap;
    }


    public void setCap(double cap)
    {
        _cap = cap;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getEndDate()
    {
        return _endDate;
    }


    public void setEndDate(Date endDate)
    {
        _endDate = endDate;
    }

    private long _companyId;
    private long _discountPolicyIndex;
    private String _discountPolicyName;
    private boolean _active;
    private String _description;
    private int _referralCount;
    private double _percentDiscount;
    private double _fixedDiscount;
    private int _minReferralRevenue;
    private int _creditGlCode;
    private String _promotionOfferId;
    private String _rule;
    private boolean _ignoreInvoiceTotal;
    private int _type;
    private int _noOfRentals;
    private String _offerDetails;
    private boolean _prorateFlatDiscount;
    private int _priority;
    private double _cap;
    private Date _startDate;
    private Date _endDate;
}