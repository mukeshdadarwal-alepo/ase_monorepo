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
 * {@link com.alepo.se.crm.billing.service.http.PaymentAllocationServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentAllocationSoap implements Serializable
{

    public static PaymentAllocationSoap toSoapModel(PaymentAllocation model)
    {
        PaymentAllocationSoap soapModel = new PaymentAllocationSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPaymentAllocationIndex(model.getPaymentAllocationIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPaymentIndex(model.getPaymentIndex());
        soapModel.setBillIndex(model.getBillIndex());
        soapModel.setDebitPaymentIndex(model.getDebitPaymentIndex());
        soapModel.setAllocatedAmount(model.getAllocatedAmount());
        soapModel.setBillDueDate(model.getBillDueDate());
        soapModel.setPaymentDate(model.getPaymentDate());
        soapModel.setDiscrepancyAdjusted(model.getDiscrepancyAdjusted());
        soapModel.setAdjustedGlCode(model.getAdjustedGlCode());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        return soapModel;
    }


    public static PaymentAllocationSoap[] toSoapModels(PaymentAllocation[] models)
    {
        PaymentAllocationSoap[] soapModels = new PaymentAllocationSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentAllocationSoap[][] toSoapModels(PaymentAllocation[][] models)
    {
        PaymentAllocationSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentAllocationSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentAllocationSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentAllocationSoap[] toSoapModels(List<PaymentAllocation> models)
    {
        List<PaymentAllocationSoap> soapModels = new ArrayList<PaymentAllocationSoap>(models.size());
        for (PaymentAllocation model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentAllocationSoap[soapModels.size()]);
    }


    public PaymentAllocationSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _paymentAllocationIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPaymentAllocationIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPaymentAllocationIndex()
    {
        return _paymentAllocationIndex;
    }


    public void setPaymentAllocationIndex(long paymentAllocationIndex)
    {
        _paymentAllocationIndex = paymentAllocationIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public long getPaymentIndex()
    {
        return _paymentIndex;
    }


    public void setPaymentIndex(long paymentIndex)
    {
        _paymentIndex = paymentIndex;
    }


    public long getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(long billIndex)
    {
        _billIndex = billIndex;
    }


    public long getDebitPaymentIndex()
    {
        return _debitPaymentIndex;
    }


    public void setDebitPaymentIndex(long debitPaymentIndex)
    {
        _debitPaymentIndex = debitPaymentIndex;
    }


    public double getAllocatedAmount()
    {
        return _allocatedAmount;
    }


    public void setAllocatedAmount(double allocatedAmount)
    {
        _allocatedAmount = allocatedAmount;
    }


    public Date getBillDueDate()
    {
        return _billDueDate;
    }


    public void setBillDueDate(Date billDueDate)
    {
        _billDueDate = billDueDate;
    }


    public Date getPaymentDate()
    {
        return _paymentDate;
    }


    public void setPaymentDate(Date paymentDate)
    {
        _paymentDate = paymentDate;
    }


    public int getDiscrepancyAdjusted()
    {
        return _discrepancyAdjusted;
    }


    public void setDiscrepancyAdjusted(int discrepancyAdjusted)
    {
        _discrepancyAdjusted = discrepancyAdjusted;
    }


    public int getAdjustedGlCode()
    {
        return _adjustedGlCode;
    }


    public void setAdjustedGlCode(int adjustedGlCode)
    {
        _adjustedGlCode = adjustedGlCode;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public double getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(double customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public double getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(double customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public double getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(double customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public double getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(double customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public double getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(double customNumField5)
    {
        _customNumField5 = customNumField5;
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


    public Date getCustomDate3()
    {
        return _customDate3;
    }


    public void setCustomDate3(Date customDate3)
    {
        _customDate3 = customDate3;
    }


    public Date getCustomDate4()
    {
        return _customDate4;
    }


    public void setCustomDate4(Date customDate4)
    {
        _customDate4 = customDate4;
    }


    public Date getCustomDate5()
    {
        return _customDate5;
    }


    public void setCustomDate5(Date customDate5)
    {
        _customDate5 = customDate5;
    }

    private long _companyId;
    private long _paymentAllocationIndex;
    private long _userIndex;
    private long _paymentIndex;
    private long _billIndex;
    private long _debitPaymentIndex;
    private double _allocatedAmount;
    private Date _billDueDate;
    private Date _paymentDate;
    private int _discrepancyAdjusted;
    private int _adjustedGlCode;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private double _customNumField1;
    private double _customNumField2;
    private double _customNumField3;
    private double _customNumField4;
    private double _customNumField5;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
}