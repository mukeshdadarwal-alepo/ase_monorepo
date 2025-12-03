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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.Payments;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Payments in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentsCacheModel implements CacheModel<Payments>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentsCacheModel))
        {
            return false;
        }
        PaymentsCacheModel paymentsCacheModel = (PaymentsCacheModel) object;
        if (paymentNumber == paymentsCacheModel.paymentNumber)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, paymentNumber);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(59);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", paymentNumber=");
        sb.append(paymentNumber);
        sb.append(", paymentMethod=");
        sb.append(paymentMethod);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", amount=");
        sb.append(amount);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", exported1=");
        sb.append(exported1);
        sb.append(", prepayCardId=");
        sb.append(prepayCardId);
        sb.append(", paymentId=");
        sb.append(paymentId);
        sb.append(", paymentReceiver=");
        sb.append(paymentReceiver);
        sb.append(", paymentCurrency=");
        sb.append(paymentCurrency);
        sb.append(", paymentAmount=");
        sb.append(paymentAmount);
        sb.append(", paymentCurrencyRate=");
        sb.append(paymentCurrencyRate);
        sb.append(", paymentInfo1=");
        sb.append(paymentInfo1);
        sb.append(", paymentInfo2=");
        sb.append(paymentInfo2);
        sb.append(", paymentInfo3=");
        sb.append(paymentInfo3);
        sb.append(", paymentInfo4=");
        sb.append(paymentInfo4);
        sb.append(", paymentInfo5=");
        sb.append(paymentInfo5);
        sb.append(", paymentInfo6=");
        sb.append(paymentInfo6);
        sb.append(", paymentInfo7=");
        sb.append(paymentInfo7);
        sb.append(", paymentInfo8=");
        sb.append(paymentInfo8);
        sb.append(", paymentInfo9=");
        sb.append(paymentInfo9);
        sb.append(", paymentInfo10=");
        sb.append(paymentInfo10);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", transactionFee=");
        sb.append(transactionFee);
        sb.append(", unAllocatedAmount=");
        sb.append(unAllocatedAmount);
        sb.append(", reversalPaymentNumber=");
        sb.append(reversalPaymentNumber);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Payments toEntityModel()
    {
        PaymentsImpl paymentsImpl = new PaymentsImpl();
        paymentsImpl.setCompanyId(companyId);
        paymentsImpl.setPaymentNumber(paymentNumber);
        paymentsImpl.setPaymentMethod(paymentMethod);
        if (createDate == Long.MIN_VALUE)
        {
            paymentsImpl.setCreateDate(null);
        }
        else
        {
            paymentsImpl.setCreateDate(new Date(createDate));
        }
        paymentsImpl.setUserIndex(userIndex);
        paymentsImpl.setAmount(amount);
        if (remark == null)
        {
            paymentsImpl.setRemark("");
        }
        else
        {
            paymentsImpl.setRemark(remark);
        }
        paymentsImpl.setExported1(exported1);
        if (prepayCardId == null)
        {
            paymentsImpl.setPrepayCardId("");
        }
        else
        {
            paymentsImpl.setPrepayCardId(prepayCardId);
        }
        if (paymentId == null)
        {
            paymentsImpl.setPaymentId("");
        }
        else
        {
            paymentsImpl.setPaymentId(paymentId);
        }
        if (paymentReceiver == null)
        {
            paymentsImpl.setPaymentReceiver("");
        }
        else
        {
            paymentsImpl.setPaymentReceiver(paymentReceiver);
        }
        if (paymentCurrency == null)
        {
            paymentsImpl.setPaymentCurrency("");
        }
        else
        {
            paymentsImpl.setPaymentCurrency(paymentCurrency);
        }
        paymentsImpl.setPaymentAmount(paymentAmount);
        paymentsImpl.setPaymentCurrencyRate(paymentCurrencyRate);
        if (paymentInfo1 == null)
        {
            paymentsImpl.setPaymentInfo1("");
        }
        else
        {
            paymentsImpl.setPaymentInfo1(paymentInfo1);
        }
        if (paymentInfo2 == null)
        {
            paymentsImpl.setPaymentInfo2("");
        }
        else
        {
            paymentsImpl.setPaymentInfo2(paymentInfo2);
        }
        if (paymentInfo3 == null)
        {
            paymentsImpl.setPaymentInfo3("");
        }
        else
        {
            paymentsImpl.setPaymentInfo3(paymentInfo3);
        }
        if (paymentInfo4 == null)
        {
            paymentsImpl.setPaymentInfo4("");
        }
        else
        {
            paymentsImpl.setPaymentInfo4(paymentInfo4);
        }
        if (paymentInfo5 == null)
        {
            paymentsImpl.setPaymentInfo5("");
        }
        else
        {
            paymentsImpl.setPaymentInfo5(paymentInfo5);
        }
        if (paymentInfo6 == null)
        {
            paymentsImpl.setPaymentInfo6("");
        }
        else
        {
            paymentsImpl.setPaymentInfo6(paymentInfo6);
        }
        if (paymentInfo7 == null)
        {
            paymentsImpl.setPaymentInfo7("");
        }
        else
        {
            paymentsImpl.setPaymentInfo7(paymentInfo7);
        }
        if (paymentInfo8 == null)
        {
            paymentsImpl.setPaymentInfo8("");
        }
        else
        {
            paymentsImpl.setPaymentInfo8(paymentInfo8);
        }
        if (paymentInfo9 == null)
        {
            paymentsImpl.setPaymentInfo9("");
        }
        else
        {
            paymentsImpl.setPaymentInfo9(paymentInfo9);
        }
        if (paymentInfo10 == null)
        {
            paymentsImpl.setPaymentInfo10("");
        }
        else
        {
            paymentsImpl.setPaymentInfo10(paymentInfo10);
        }
        if (customDate1 == Long.MIN_VALUE)
        {
            paymentsImpl.setCustomDate1(null);
        }
        else
        {
            paymentsImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            paymentsImpl.setCustomDate2(null);
        }
        else
        {
            paymentsImpl.setCustomDate2(new Date(customDate2));
        }
        paymentsImpl.setTransactionFee(transactionFee);
        paymentsImpl.setUnAllocatedAmount(unAllocatedAmount);
        paymentsImpl.setReversalPaymentNumber(reversalPaymentNumber);
        paymentsImpl.resetOriginalValues();
        return paymentsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        paymentNumber = objectInput.readLong();
        paymentMethod = objectInput.readInt();
        createDate = objectInput.readLong();
        userIndex = objectInput.readLong();
        amount = objectInput.readDouble();
        remark = objectInput.readUTF();
        exported1 = objectInput.readInt();
        prepayCardId = objectInput.readUTF();
        paymentId = objectInput.readUTF();
        paymentReceiver = objectInput.readUTF();
        paymentCurrency = objectInput.readUTF();
        paymentAmount = objectInput.readFloat();
        paymentCurrencyRate = objectInput.readFloat();
        paymentInfo1 = objectInput.readUTF();
        paymentInfo2 = objectInput.readUTF();
        paymentInfo3 = objectInput.readUTF();
        paymentInfo4 = objectInput.readUTF();
        paymentInfo5 = objectInput.readUTF();
        paymentInfo6 = objectInput.readUTF();
        paymentInfo7 = objectInput.readUTF();
        paymentInfo8 = objectInput.readUTF();
        paymentInfo9 = objectInput.readUTF();
        paymentInfo10 = objectInput.readUTF();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        transactionFee = objectInput.readDouble();
        unAllocatedAmount = objectInput.readDouble();
        reversalPaymentNumber = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(paymentNumber);
        objectOutput.writeInt(paymentMethod);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(userIndex);
        objectOutput.writeDouble(amount);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        objectOutput.writeInt(exported1);
        if (prepayCardId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(prepayCardId);
        }
        if (paymentId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentId);
        }
        if (paymentReceiver == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentReceiver);
        }
        if (paymentCurrency == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentCurrency);
        }
        objectOutput.writeFloat(paymentAmount);
        objectOutput.writeFloat(paymentCurrencyRate);
        if (paymentInfo1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo1);
        }
        if (paymentInfo2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo2);
        }
        if (paymentInfo3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo3);
        }
        if (paymentInfo4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo4);
        }
        if (paymentInfo5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo5);
        }
        if (paymentInfo6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo6);
        }
        if (paymentInfo7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo7);
        }
        if (paymentInfo8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo8);
        }
        if (paymentInfo9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo9);
        }
        if (paymentInfo10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentInfo10);
        }
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeDouble(transactionFee);
        objectOutput.writeDouble(unAllocatedAmount);
        objectOutput.writeLong(reversalPaymentNumber);
    }

    public long companyId;
    public long paymentNumber;
    public int paymentMethod;
    public long createDate;
    public long userIndex;
    public double amount;
    public String remark;
    public int exported1;
    public String prepayCardId;
    public String paymentId;
    public String paymentReceiver;
    public String paymentCurrency;
    public float paymentAmount;
    public float paymentCurrencyRate;
    public String paymentInfo1;
    public String paymentInfo2;
    public String paymentInfo3;
    public String paymentInfo4;
    public String paymentInfo5;
    public String paymentInfo6;
    public String paymentInfo7;
    public String paymentInfo8;
    public String paymentInfo9;
    public String paymentInfo10;
    public long customDate1;
    public long customDate2;
    public double transactionFee;
    public double unAllocatedAmount;
    public long reversalPaymentNumber;
}