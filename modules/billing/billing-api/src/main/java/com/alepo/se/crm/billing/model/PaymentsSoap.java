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
package com.alepo.se.crm.billing.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.PaymentsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentsSoap implements Serializable
{

    public static PaymentsSoap toSoapModel(Payments model)
    {
        PaymentsSoap soapModel = new PaymentsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPaymentNumber(model.getPaymentNumber());
        soapModel.setPaymentMethod(model.getPaymentMethod());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setAmount(model.getAmount());
        soapModel.setRemark(model.getRemark());
        soapModel.setExported1(model.getExported1());
        soapModel.setPrepayCardId(model.getPrepayCardId());
        soapModel.setPaymentId(model.getPaymentId());
        soapModel.setPaymentReceiver(model.getPaymentReceiver());
        soapModel.setPaymentCurrency(model.getPaymentCurrency());
        soapModel.setPaymentAmount(model.getPaymentAmount());
        soapModel.setPaymentCurrencyRate(model.getPaymentCurrencyRate());
        soapModel.setPaymentInfo1(model.getPaymentInfo1());
        soapModel.setPaymentInfo2(model.getPaymentInfo2());
        soapModel.setPaymentInfo3(model.getPaymentInfo3());
        soapModel.setPaymentInfo4(model.getPaymentInfo4());
        soapModel.setPaymentInfo5(model.getPaymentInfo5());
        soapModel.setPaymentInfo6(model.getPaymentInfo6());
        soapModel.setPaymentInfo7(model.getPaymentInfo7());
        soapModel.setPaymentInfo8(model.getPaymentInfo8());
        soapModel.setPaymentInfo9(model.getPaymentInfo9());
        soapModel.setPaymentInfo10(model.getPaymentInfo10());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setTransactionFee(model.getTransactionFee());
        soapModel.setUnAllocatedAmount(model.getUnAllocatedAmount());
        soapModel.setReversalPaymentNumber(model.getReversalPaymentNumber());
        return soapModel;
    }


    public static PaymentsSoap[] toSoapModels(Payments[] models)
    {
        PaymentsSoap[] soapModels = new PaymentsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentsSoap[][] toSoapModels(Payments[][] models)
    {
        PaymentsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentsSoap[] toSoapModels(List<Payments> models)
    {
        List<PaymentsSoap> soapModels = new ArrayList<PaymentsSoap>(models.size());
        for (Payments model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentsSoap[soapModels.size()]);
    }


    public PaymentsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _paymentNumber;
    }


    public void setPrimaryKey(long pk)
    {
        setPaymentNumber(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPaymentNumber()
    {
        return _paymentNumber;
    }


    public void setPaymentNumber(long paymentNumber)
    {
        _paymentNumber = paymentNumber;
    }


    public int getPaymentMethod()
    {
        return _paymentMethod;
    }


    public void setPaymentMethod(int paymentMethod)
    {
        _paymentMethod = paymentMethod;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public double getAmount()
    {
        return _amount;
    }


    public void setAmount(double amount)
    {
        _amount = amount;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public int getExported1()
    {
        return _exported1;
    }


    public void setExported1(int exported1)
    {
        _exported1 = exported1;
    }


    public String getPrepayCardId()
    {
        return _prepayCardId;
    }


    public void setPrepayCardId(String prepayCardId)
    {
        _prepayCardId = prepayCardId;
    }


    public String getPaymentId()
    {
        return _paymentId;
    }


    public void setPaymentId(String paymentId)
    {
        _paymentId = paymentId;
    }


    public String getPaymentReceiver()
    {
        return _paymentReceiver;
    }


    public void setPaymentReceiver(String paymentReceiver)
    {
        _paymentReceiver = paymentReceiver;
    }


    public String getPaymentCurrency()
    {
        return _paymentCurrency;
    }


    public void setPaymentCurrency(String paymentCurrency)
    {
        _paymentCurrency = paymentCurrency;
    }


    public float getPaymentAmount()
    {
        return _paymentAmount;
    }


    public void setPaymentAmount(float paymentAmount)
    {
        _paymentAmount = paymentAmount;
    }


    public float getPaymentCurrencyRate()
    {
        return _paymentCurrencyRate;
    }


    public void setPaymentCurrencyRate(float paymentCurrencyRate)
    {
        _paymentCurrencyRate = paymentCurrencyRate;
    }


    public String getPaymentInfo1()
    {
        return _paymentInfo1;
    }


    public void setPaymentInfo1(String paymentInfo1)
    {
        _paymentInfo1 = paymentInfo1;
    }


    public String getPaymentInfo2()
    {
        return _paymentInfo2;
    }


    public void setPaymentInfo2(String paymentInfo2)
    {
        _paymentInfo2 = paymentInfo2;
    }


    public String getPaymentInfo3()
    {
        return _paymentInfo3;
    }


    public void setPaymentInfo3(String paymentInfo3)
    {
        _paymentInfo3 = paymentInfo3;
    }


    public String getPaymentInfo4()
    {
        return _paymentInfo4;
    }


    public void setPaymentInfo4(String paymentInfo4)
    {
        _paymentInfo4 = paymentInfo4;
    }


    public String getPaymentInfo5()
    {
        return _paymentInfo5;
    }


    public void setPaymentInfo5(String paymentInfo5)
    {
        _paymentInfo5 = paymentInfo5;
    }


    public String getPaymentInfo6()
    {
        return _paymentInfo6;
    }


    public void setPaymentInfo6(String paymentInfo6)
    {
        _paymentInfo6 = paymentInfo6;
    }


    public String getPaymentInfo7()
    {
        return _paymentInfo7;
    }


    public void setPaymentInfo7(String paymentInfo7)
    {
        _paymentInfo7 = paymentInfo7;
    }


    public String getPaymentInfo8()
    {
        return _paymentInfo8;
    }


    public void setPaymentInfo8(String paymentInfo8)
    {
        _paymentInfo8 = paymentInfo8;
    }


    public String getPaymentInfo9()
    {
        return _paymentInfo9;
    }


    public void setPaymentInfo9(String paymentInfo9)
    {
        _paymentInfo9 = paymentInfo9;
    }


    public String getPaymentInfo10()
    {
        return _paymentInfo10;
    }


    public void setPaymentInfo10(String paymentInfo10)
    {
        _paymentInfo10 = paymentInfo10;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public double getTransactionFee()
    {
        return _transactionFee;
    }


    public void setTransactionFee(double transactionFee)
    {
        _transactionFee = transactionFee;
    }


    public double getUnAllocatedAmount()
    {
        return _unAllocatedAmount;
    }


    public void setUnAllocatedAmount(double unAllocatedAmount)
    {
        _unAllocatedAmount = unAllocatedAmount;
    }


    public long getReversalPaymentNumber()
    {
        return _reversalPaymentNumber;
    }


    public void setReversalPaymentNumber(long reversalPaymentNumber)
    {
        _reversalPaymentNumber = reversalPaymentNumber;
    }

    private long _companyId;
    private long _paymentNumber;
    private int _paymentMethod;
    private Date _createDate;
    private long _userIndex;
    private double _amount;
    private String _remark;
    private int _exported1;
    private String _prepayCardId;
    private String _paymentId;
    private String _paymentReceiver;
    private String _paymentCurrency;
    private float _paymentAmount;
    private float _paymentCurrencyRate;
    private String _paymentInfo1;
    private String _paymentInfo2;
    private String _paymentInfo3;
    private String _paymentInfo4;
    private String _paymentInfo5;
    private String _paymentInfo6;
    private String _paymentInfo7;
    private String _paymentInfo8;
    private String _paymentInfo9;
    private String _paymentInfo10;
    private Date _customDate1;
    private Date _customDate2;
    private double _transactionFee;
    private double _unAllocatedAmount;
    private long _reversalPaymentNumber;
}