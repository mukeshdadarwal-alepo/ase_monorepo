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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing AirtimeTransferHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AirtimeTransferHistoryCacheModel implements CacheModel<AirtimeTransferHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AirtimeTransferHistoryCacheModel))
        {
            return false;
        }
        AirtimeTransferHistoryCacheModel airtimeTransferHistoryCacheModel = (AirtimeTransferHistoryCacheModel) object;
        if (historyIndex == airtimeTransferHistoryCacheModel.historyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, historyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(63);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyIndex=");
        sb.append(historyIndex);
        sb.append(", transferFrom=");
        sb.append(transferFrom);
        sb.append(", transferTo=");
        sb.append(transferTo);
        sb.append(", banktypeIndex=");
        sb.append(banktypeIndex);
        sb.append(", balanceTransferred=");
        sb.append(balanceTransferred);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", transferfee=");
        sb.append(transferfee);
        sb.append(", transfertype=");
        sb.append(transfertype);
        sb.append(", senderOldBalance=");
        sb.append(senderOldBalance);
        sb.append(", senderNewBalance=");
        sb.append(senderNewBalance);
        sb.append(", receiverOldBalance=");
        sb.append(receiverOldBalance);
        sb.append(", receiverNewBalance=");
        sb.append(receiverNewBalance);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customDateField1=");
        sb.append(customDateField1);
        sb.append(", customDateField2=");
        sb.append(customDateField2);
        sb.append(", customDateField3=");
        sb.append(customDateField3);
        sb.append(", customDateField4=");
        sb.append(customDateField4);
        sb.append(", customDateField5=");
        sb.append(customDateField5);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AirtimeTransferHistory toEntityModel()
    {
        AirtimeTransferHistoryImpl airtimeTransferHistoryImpl = new AirtimeTransferHistoryImpl();
        airtimeTransferHistoryImpl.setCompanyId(companyId);
        airtimeTransferHistoryImpl.setHistoryIndex(historyIndex);
        if (transferFrom == null)
        {
            airtimeTransferHistoryImpl.setTransferFrom("");
        }
        else
        {
            airtimeTransferHistoryImpl.setTransferFrom(transferFrom);
        }
        if (transferTo == null)
        {
            airtimeTransferHistoryImpl.setTransferTo("");
        }
        else
        {
            airtimeTransferHistoryImpl.setTransferTo(transferTo);
        }
        airtimeTransferHistoryImpl.setBanktypeIndex(banktypeIndex);
        airtimeTransferHistoryImpl.setBalanceTransferred(balanceTransferred);
        if (transactionDate == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setTransactionDate(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setTransactionDate(new Date(transactionDate));
        }
        if (remark == null)
        {
            airtimeTransferHistoryImpl.setRemark("");
        }
        else
        {
            airtimeTransferHistoryImpl.setRemark(remark);
        }
        if (comments == null)
        {
            airtimeTransferHistoryImpl.setComments("");
        }
        else
        {
            airtimeTransferHistoryImpl.setComments(comments);
        }
        if (performedBy == null)
        {
            airtimeTransferHistoryImpl.setPerformedBy("");
        }
        else
        {
            airtimeTransferHistoryImpl.setPerformedBy(performedBy);
        }
        airtimeTransferHistoryImpl.setTransferfee(transferfee);
        airtimeTransferHistoryImpl.setTransfertype(transfertype);
        if (senderOldBalance == null)
        {
            airtimeTransferHistoryImpl.setSenderOldBalance("");
        }
        else
        {
            airtimeTransferHistoryImpl.setSenderOldBalance(senderOldBalance);
        }
        if (senderNewBalance == null)
        {
            airtimeTransferHistoryImpl.setSenderNewBalance("");
        }
        else
        {
            airtimeTransferHistoryImpl.setSenderNewBalance(senderNewBalance);
        }
        if (receiverOldBalance == null)
        {
            airtimeTransferHistoryImpl.setReceiverOldBalance("");
        }
        else
        {
            airtimeTransferHistoryImpl.setReceiverOldBalance(receiverOldBalance);
        }
        if (receiverNewBalance == null)
        {
            airtimeTransferHistoryImpl.setReceiverNewBalance("");
        }
        else
        {
            airtimeTransferHistoryImpl.setReceiverNewBalance(receiverNewBalance);
        }
        if (customField1 == null)
        {
            airtimeTransferHistoryImpl.setCustomField1("");
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            airtimeTransferHistoryImpl.setCustomField2("");
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            airtimeTransferHistoryImpl.setCustomField3("");
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            airtimeTransferHistoryImpl.setCustomField4("");
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            airtimeTransferHistoryImpl.setCustomField5("");
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomField5(customField5);
        }
        if (customDateField1 == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setCustomDateField1(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomDateField1(new Date(customDateField1));
        }
        if (customDateField2 == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setCustomDateField2(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomDateField2(new Date(customDateField2));
        }
        if (customDateField3 == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setCustomDateField3(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomDateField3(new Date(customDateField3));
        }
        if (customDateField4 == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setCustomDateField4(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomDateField4(new Date(customDateField4));
        }
        if (customDateField5 == Long.MIN_VALUE)
        {
            airtimeTransferHistoryImpl.setCustomDateField5(null);
        }
        else
        {
            airtimeTransferHistoryImpl.setCustomDateField5(new Date(customDateField5));
        }
        airtimeTransferHistoryImpl.setCustomNumField1(customNumField1);
        airtimeTransferHistoryImpl.setCustomNumField2(customNumField2);
        airtimeTransferHistoryImpl.setCustomNumField3(customNumField3);
        airtimeTransferHistoryImpl.setCustomNumField4(customNumField4);
        airtimeTransferHistoryImpl.setCustomNumField5(customNumField5);
        airtimeTransferHistoryImpl.resetOriginalValues();
        return airtimeTransferHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyIndex = objectInput.readLong();
        transferFrom = objectInput.readUTF();
        transferTo = objectInput.readUTF();
        banktypeIndex = objectInput.readLong();
        balanceTransferred = objectInput.readDouble();
        transactionDate = objectInput.readLong();
        remark = objectInput.readUTF();
        comments = objectInput.readUTF();
        performedBy = objectInput.readUTF();
        transferfee = objectInput.readDouble();
        transfertype = objectInput.readInt();
        senderOldBalance = objectInput.readUTF();
        senderNewBalance = objectInput.readUTF();
        receiverOldBalance = objectInput.readUTF();
        receiverNewBalance = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customDateField1 = objectInput.readLong();
        customDateField2 = objectInput.readLong();
        customDateField3 = objectInput.readLong();
        customDateField4 = objectInput.readLong();
        customDateField5 = objectInput.readLong();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
        customNumField3 = objectInput.readLong();
        customNumField4 = objectInput.readLong();
        customNumField5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyIndex);
        if (transferFrom == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferFrom);
        }
        if (transferTo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferTo);
        }
        objectOutput.writeLong(banktypeIndex);
        objectOutput.writeDouble(balanceTransferred);
        objectOutput.writeLong(transactionDate);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
        objectOutput.writeDouble(transferfee);
        objectOutput.writeInt(transfertype);
        if (senderOldBalance == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(senderOldBalance);
        }
        if (senderNewBalance == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(senderNewBalance);
        }
        if (receiverOldBalance == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(receiverOldBalance);
        }
        if (receiverNewBalance == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(receiverNewBalance);
        }
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        objectOutput.writeLong(customDateField1);
        objectOutput.writeLong(customDateField2);
        objectOutput.writeLong(customDateField3);
        objectOutput.writeLong(customDateField4);
        objectOutput.writeLong(customDateField5);
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
        objectOutput.writeLong(customNumField3);
        objectOutput.writeLong(customNumField4);
        objectOutput.writeLong(customNumField5);
    }

    public long companyId;
    public long historyIndex;
    public String transferFrom;
    public String transferTo;
    public long banktypeIndex;
    public double balanceTransferred;
    public long transactionDate;
    public String remark;
    public String comments;
    public String performedBy;
    public double transferfee;
    public int transfertype;
    public String senderOldBalance;
    public String senderNewBalance;
    public String receiverOldBalance;
    public String receiverNewBalance;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public long customDateField1;
    public long customDateField2;
    public long customDateField3;
    public long customDateField4;
    public long customDateField5;
    public long customNumField1;
    public long customNumField2;
    public long customNumField3;
    public long customNumField4;
    public long customNumField5;
}