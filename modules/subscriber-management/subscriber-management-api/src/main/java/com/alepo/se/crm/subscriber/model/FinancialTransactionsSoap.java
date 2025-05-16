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
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class FinancialTransactionsSoap implements Serializable
{

    public static FinancialTransactionsSoap toSoapModel(FinancialTransactions model)
    {
        FinancialTransactionsSoap soapModel = new FinancialTransactionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setFinancialTransactionIndex(model.getFinancialTransactionIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setOperationEventIndex(model.getOperationEventIndex());
        soapModel.setBalance(model.getBalance());
        soapModel.setTotalInPreferredCurrency(model.getTotalInPreferredCurrency());
        soapModel.setTransType(model.getTransType());
        soapModel.setReference(model.getReference());
        soapModel.setTotal(model.getTotal());
        soapModel.setRemark(model.getRemark());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setCustomInfo1(model.getCustomInfo1());
        soapModel.setCustomInfo2(model.getCustomInfo2());
        soapModel.setCustomInfo3(model.getCustomInfo3());
        soapModel.setCustomInfo4(model.getCustomInfo4());
        soapModel.setCustomInfo5(model.getCustomInfo5());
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
        soapModel.setStatus(model.getStatus());
        soapModel.setLastUpdateDate(model.getLastUpdateDate());
        return soapModel;
    }


    public static FinancialTransactionsSoap[] toSoapModels(FinancialTransactions[] models)
    {
        FinancialTransactionsSoap[] soapModels = new FinancialTransactionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static FinancialTransactionsSoap[][] toSoapModels(FinancialTransactions[][] models)
    {
        FinancialTransactionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new FinancialTransactionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new FinancialTransactionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static FinancialTransactionsSoap[] toSoapModels(List<FinancialTransactions> models)
    {
        List<FinancialTransactionsSoap> soapModels = new ArrayList<FinancialTransactionsSoap>(models.size());
        for (FinancialTransactions model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new FinancialTransactionsSoap[soapModels.size()]);
    }


    public FinancialTransactionsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _financialTransactionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setFinancialTransactionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getFinancialTransactionIndex()
    {
        return _financialTransactionIndex;
    }


    public void setFinancialTransactionIndex(long financialTransactionIndex)
    {
        _financialTransactionIndex = financialTransactionIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public long getOperationEventIndex()
    {
        return _operationEventIndex;
    }


    public void setOperationEventIndex(long operationEventIndex)
    {
        _operationEventIndex = operationEventIndex;
    }


    public Double getBalance()
    {
        return _balance;
    }


    public void setBalance(Double balance)
    {
        _balance = balance;
    }


    public Double getTotalInPreferredCurrency()
    {
        return _totalInPreferredCurrency;
    }


    public void setTotalInPreferredCurrency(Double totalInPreferredCurrency)
    {
        _totalInPreferredCurrency = totalInPreferredCurrency;
    }


    public long getTransType()
    {
        return _transType;
    }


    public void setTransType(long transType)
    {
        _transType = transType;
    }


    public long getReference()
    {
        return _reference;
    }


    public void setReference(long reference)
    {
        _reference = reference;
    }


    public Double getTotal()
    {
        return _total;
    }


    public void setTotal(Double total)
    {
        _total = total;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }


    public String getCustomInfo1()
    {
        return _customInfo1;
    }


    public void setCustomInfo1(String customInfo1)
    {
        _customInfo1 = customInfo1;
    }


    public String getCustomInfo2()
    {
        return _customInfo2;
    }


    public void setCustomInfo2(String customInfo2)
    {
        _customInfo2 = customInfo2;
    }


    public String getCustomInfo3()
    {
        return _customInfo3;
    }


    public void setCustomInfo3(String customInfo3)
    {
        _customInfo3 = customInfo3;
    }


    public String getCustomInfo4()
    {
        return _customInfo4;
    }


    public void setCustomInfo4(String customInfo4)
    {
        _customInfo4 = customInfo4;
    }


    public String getCustomInfo5()
    {
        return _customInfo5;
    }


    public void setCustomInfo5(String customInfo5)
    {
        _customInfo5 = customInfo5;
    }


    public long getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(long customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public long getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(long customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public long getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(long customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public long getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(long customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public long getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(long customNumField5)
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


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public Date getLastUpdateDate()
    {
        return _lastUpdateDate;
    }


    public void setLastUpdateDate(Date lastUpdateDate)
    {
        _lastUpdateDate = lastUpdateDate;
    }

    private long _companyId;
    private long _financialTransactionIndex;
    private Date _createDate;
    private long _subscriberIndex;
    private long _operationEventIndex;
    private Double _balance;
    private Double _totalInPreferredCurrency;
    private long _transType;
    private long _reference;
    private Double _total;
    private String _remark;
    private String _performedBy;
    private String _customInfo1;
    private String _customInfo2;
    private String _customInfo3;
    private String _customInfo4;
    private String _customInfo5;
    private long _customNumField1;
    private long _customNumField2;
    private long _customNumField3;
    private long _customNumField4;
    private long _customNumField5;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
    private int _status;
    private Date _lastUpdateDate;
}