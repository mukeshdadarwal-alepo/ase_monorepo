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
 * {@link com.alepo.se.crm.inventory.service.http.DispatchOrderServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DispatchOrderSoap implements Serializable
{

    public static DispatchOrderSoap toSoapModel(DispatchOrder model)
    {
        DispatchOrderSoap soapModel = new DispatchOrderSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setDispatchOrderIndex(model.getDispatchOrderIndex());
        soapModel.setDispatchDate(model.getDispatchDate());
        soapModel.setSalesOrderIndex(model.getSalesOrderIndex());
        soapModel.setCustomerName(model.getCustomerName());
        soapModel.setCustomerMobile(model.getCustomerMobile());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setSystemUserIndex(model.getSystemUserIndex());
        soapModel.setTaxTotal(model.getTaxTotal());
        soapModel.setDiscountTotal(model.getDiscountTotal());
        soapModel.setCostTotal(model.getCostTotal());
        soapModel.setTotalPayable(model.getTotalPayable());
        soapModel.setPaymentMethod(model.getPaymentMethod());
        soapModel.setDownloadFilePath(model.getDownloadFilePath());
        soapModel.setRemark(model.getRemark());
        soapModel.setGlCode(model.getGlCode());
        soapModel.setDebitedFrom(model.getDebitedFrom());
        soapModel.setCreditedTo(model.getCreditedTo());
        soapModel.setRewardPoints(model.getRewardPoints());
        soapModel.setPaymentMethodsDetails(model.getPaymentMethodsDetails());
        return soapModel;
    }


    public static DispatchOrderSoap[] toSoapModels(DispatchOrder[] models)
    {
        DispatchOrderSoap[] soapModels = new DispatchOrderSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DispatchOrderSoap[][] toSoapModels(DispatchOrder[][] models)
    {
        DispatchOrderSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DispatchOrderSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DispatchOrderSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DispatchOrderSoap[] toSoapModels(List<DispatchOrder> models)
    {
        List<DispatchOrderSoap> soapModels = new ArrayList<DispatchOrderSoap>(models.size());
        for (DispatchOrder model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DispatchOrderSoap[soapModels.size()]);
    }


    public DispatchOrderSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _dispatchOrderIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setDispatchOrderIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getDispatchOrderIndex()
    {
        return _dispatchOrderIndex;
    }


    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        _dispatchOrderIndex = dispatchOrderIndex;
    }


    public Date getDispatchDate()
    {
        return _DispatchDate;
    }


    public void setDispatchDate(Date DispatchDate)
    {
        _DispatchDate = DispatchDate;
    }


    public long getSalesOrderIndex()
    {
        return _salesOrderIndex;
    }


    public void setSalesOrderIndex(long salesOrderIndex)
    {
        _salesOrderIndex = salesOrderIndex;
    }


    public String getCustomerName()
    {
        return _customerName;
    }


    public void setCustomerName(String customerName)
    {
        _customerName = customerName;
    }


    public String getCustomerMobile()
    {
        return _customerMobile;
    }


    public void setCustomerMobile(String customerMobile)
    {
        _customerMobile = customerMobile;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getSystemUserIndex()
    {
        return _SystemUserIndex;
    }


    public void setSystemUserIndex(long SystemUserIndex)
    {
        _SystemUserIndex = SystemUserIndex;
    }


    public double getTaxTotal()
    {
        return _taxTotal;
    }


    public void setTaxTotal(double taxTotal)
    {
        _taxTotal = taxTotal;
    }


    public double getDiscountTotal()
    {
        return _discountTotal;
    }


    public void setDiscountTotal(double discountTotal)
    {
        _discountTotal = discountTotal;
    }


    public double getCostTotal()
    {
        return _costTotal;
    }


    public void setCostTotal(double costTotal)
    {
        _costTotal = costTotal;
    }


    public double getTotalPayable()
    {
        return _totalPayable;
    }


    public void setTotalPayable(double totalPayable)
    {
        _totalPayable = totalPayable;
    }


    public int getPaymentMethod()
    {
        return _paymentMethod;
    }


    public void setPaymentMethod(int paymentMethod)
    {
        _paymentMethod = paymentMethod;
    }


    public String getDownloadFilePath()
    {
        return _downloadFilePath;
    }


    public void setDownloadFilePath(String downloadFilePath)
    {
        _downloadFilePath = downloadFilePath;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public int getGlCode()
    {
        return _glCode;
    }


    public void setGlCode(int glCode)
    {
        _glCode = glCode;
    }


    public long getDebitedFrom()
    {
        return _debitedFrom;
    }


    public void setDebitedFrom(long debitedFrom)
    {
        _debitedFrom = debitedFrom;
    }


    public long getCreditedTo()
    {
        return _creditedTo;
    }


    public void setCreditedTo(long creditedTo)
    {
        _creditedTo = creditedTo;
    }


    public String getRewardPoints()
    {
        return _rewardPoints;
    }


    public void setRewardPoints(String rewardPoints)
    {
        _rewardPoints = rewardPoints;
    }


    public String getPaymentMethodsDetails()
    {
        return _paymentMethodsDetails;
    }


    public void setPaymentMethodsDetails(String paymentMethodsDetails)
    {
        _paymentMethodsDetails = paymentMethodsDetails;
    }

    private long _companyId;
    private long _dispatchOrderIndex;
    private Date _DispatchDate;
    private long _salesOrderIndex;
    private String _customerName;
    private String _customerMobile;
    private long _affiliateIndex;
    private long _SystemUserIndex;
    private double _taxTotal;
    private double _discountTotal;
    private double _costTotal;
    private double _totalPayable;
    private int _paymentMethod;
    private String _downloadFilePath;
    private String _remark;
    private int _glCode;
    private long _debitedFrom;
    private long _creditedTo;
    private String _rewardPoints;
    private String _paymentMethodsDetails;
}