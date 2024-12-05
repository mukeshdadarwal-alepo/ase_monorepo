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
 * {@link com.alepo.se.crm.subscriber.service.http.AirtimeTransferHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AirtimeTransferHistorySoap implements Serializable
{

    public static AirtimeTransferHistorySoap toSoapModel(AirtimeTransferHistory model)
    {
        AirtimeTransferHistorySoap soapModel = new AirtimeTransferHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHistoryIndex(model.getHistoryIndex());
        soapModel.setTransferFrom(model.getTransferFrom());
        soapModel.setTransferTo(model.getTransferTo());
        soapModel.setBanktypeIndex(model.getBanktypeIndex());
        soapModel.setBalanceTransferred(model.getBalanceTransferred());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setRemark(model.getRemark());
        soapModel.setComments(model.getComments());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setTransferfee(model.getTransferfee());
        soapModel.setTransfertype(model.getTransfertype());
        soapModel.setSenderOldBalance(model.getSenderOldBalance());
        soapModel.setSenderNewBalance(model.getSenderNewBalance());
        soapModel.setReceiverOldBalance(model.getReceiverOldBalance());
        soapModel.setReceiverNewBalance(model.getReceiverNewBalance());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomDateField1(model.getCustomDateField1());
        soapModel.setCustomDateField2(model.getCustomDateField2());
        soapModel.setCustomDateField3(model.getCustomDateField3());
        soapModel.setCustomDateField4(model.getCustomDateField4());
        soapModel.setCustomDateField5(model.getCustomDateField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        return soapModel;
    }


    public static AirtimeTransferHistorySoap[] toSoapModels(AirtimeTransferHistory[] models)
    {
        AirtimeTransferHistorySoap[] soapModels = new AirtimeTransferHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AirtimeTransferHistorySoap[][] toSoapModels(AirtimeTransferHistory[][] models)
    {
        AirtimeTransferHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AirtimeTransferHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AirtimeTransferHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AirtimeTransferHistorySoap[] toSoapModels(List<AirtimeTransferHistory> models)
    {
        List<AirtimeTransferHistorySoap> soapModels = new ArrayList<AirtimeTransferHistorySoap>(models.size());
        for (AirtimeTransferHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AirtimeTransferHistorySoap[soapModels.size()]);
    }


    public AirtimeTransferHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _historyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getHistoryIndex()
    {
        return _historyIndex;
    }


    public void setHistoryIndex(long historyIndex)
    {
        _historyIndex = historyIndex;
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


    public long getBanktypeIndex()
    {
        return _banktypeIndex;
    }


    public void setBanktypeIndex(long banktypeIndex)
    {
        _banktypeIndex = banktypeIndex;
    }


    public double getBalanceTransferred()
    {
        return _balanceTransferred;
    }


    public void setBalanceTransferred(double balanceTransferred)
    {
        _balanceTransferred = balanceTransferred;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }


    public double getTransferfee()
    {
        return _transferfee;
    }


    public void setTransferfee(double transferfee)
    {
        _transferfee = transferfee;
    }


    public int getTransfertype()
    {
        return _transfertype;
    }


    public void setTransfertype(int transfertype)
    {
        _transfertype = transfertype;
    }


    public String getSenderOldBalance()
    {
        return _senderOldBalance;
    }


    public void setSenderOldBalance(String senderOldBalance)
    {
        _senderOldBalance = senderOldBalance;
    }


    public String getSenderNewBalance()
    {
        return _senderNewBalance;
    }


    public void setSenderNewBalance(String senderNewBalance)
    {
        _senderNewBalance = senderNewBalance;
    }


    public String getReceiverOldBalance()
    {
        return _receiverOldBalance;
    }


    public void setReceiverOldBalance(String receiverOldBalance)
    {
        _receiverOldBalance = receiverOldBalance;
    }


    public String getReceiverNewBalance()
    {
        return _receiverNewBalance;
    }


    public void setReceiverNewBalance(String receiverNewBalance)
    {
        _receiverNewBalance = receiverNewBalance;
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


    public Date getCustomDateField1()
    {
        return _customDateField1;
    }


    public void setCustomDateField1(Date customDateField1)
    {
        _customDateField1 = customDateField1;
    }


    public Date getCustomDateField2()
    {
        return _customDateField2;
    }


    public void setCustomDateField2(Date customDateField2)
    {
        _customDateField2 = customDateField2;
    }


    public Date getCustomDateField3()
    {
        return _customDateField3;
    }


    public void setCustomDateField3(Date customDateField3)
    {
        _customDateField3 = customDateField3;
    }


    public Date getCustomDateField4()
    {
        return _customDateField4;
    }


    public void setCustomDateField4(Date customDateField4)
    {
        _customDateField4 = customDateField4;
    }


    public Date getCustomDateField5()
    {
        return _customDateField5;
    }


    public void setCustomDateField5(Date customDateField5)
    {
        _customDateField5 = customDateField5;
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

    private long _companyId;
    private long _historyIndex;
    private String _transferFrom;
    private String _transferTo;
    private long _banktypeIndex;
    private double _balanceTransferred;
    private Date _transactionDate;
    private String _remark;
    private String _comments;
    private String _performedBy;
    private double _transferfee;
    private int _transfertype;
    private String _senderOldBalance;
    private String _senderNewBalance;
    private String _receiverOldBalance;
    private String _receiverNewBalance;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private Date _customDateField1;
    private Date _customDateField2;
    private Date _customDateField3;
    private Date _customDateField4;
    private Date _customDateField5;
    private long _customNumField1;
    private long _customNumField2;
    private long _customNumField3;
    private long _customNumField4;
    private long _customNumField5;
}