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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.AirtimeTransaction;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing AirtimeTransaction in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AirtimeTransactionCacheModel implements CacheModel<AirtimeTransaction>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AirtimeTransactionCacheModel))
        {
            return false;
        }
        AirtimeTransactionCacheModel airtimeTransactionCacheModel = (AirtimeTransactionCacheModel) object;
        if (airtimeTransactionIndex == airtimeTransactionCacheModel.airtimeTransactionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, airtimeTransactionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(65);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", airtimeTransactionIndex=");
        sb.append(airtimeTransactionIndex);
        sb.append(", historyIndex=");
        sb.append(historyIndex);
        sb.append(", afiliateIndex=");
        sb.append(afiliateIndex);
        sb.append(", banktypeIndex=");
        sb.append(banktypeIndex);
        sb.append(", senderMobile=");
        sb.append(senderMobile);
        sb.append(", receiverMobile=");
        sb.append(receiverMobile);
        sb.append(", quantity=");
        sb.append(quantity);
        sb.append(", calculatedTax=");
        sb.append(calculatedTax);
        sb.append(", tax=");
        sb.append(tax);
        sb.append(", discount=");
        sb.append(discount);
        sb.append(", discounttype=");
        sb.append(discounttype);
        sb.append(", calculatedDiscount=");
        sb.append(calculatedDiscount);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", total=");
        sb.append(total);
        sb.append(", taxExclusiveAmount=");
        sb.append(taxExclusiveAmount);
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
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AirtimeTransaction toEntityModel()
    {
        AirtimeTransactionImpl airtimeTransactionImpl = new AirtimeTransactionImpl();
        airtimeTransactionImpl.setCompanyId(companyId);
        airtimeTransactionImpl.setAirtimeTransactionIndex(airtimeTransactionIndex);
        airtimeTransactionImpl.setHistoryIndex(historyIndex);
        airtimeTransactionImpl.setAfiliateIndex(afiliateIndex);
        airtimeTransactionImpl.setBanktypeIndex(banktypeIndex);
        if (senderMobile == null)
        {
            airtimeTransactionImpl.setSenderMobile("");
        }
        else
        {
            airtimeTransactionImpl.setSenderMobile(senderMobile);
        }
        if (receiverMobile == null)
        {
            airtimeTransactionImpl.setReceiverMobile("");
        }
        else
        {
            airtimeTransactionImpl.setReceiverMobile(receiverMobile);
        }
        airtimeTransactionImpl.setQuantity(quantity);
        airtimeTransactionImpl.setCalculatedTax(calculatedTax);
        airtimeTransactionImpl.setTax(tax);
        airtimeTransactionImpl.setDiscount(discount);
        airtimeTransactionImpl.setDiscounttype(discounttype);
        airtimeTransactionImpl.setCalculatedDiscount(calculatedDiscount);
        airtimeTransactionImpl.setCost(cost);
        airtimeTransactionImpl.setTotal(total);
        airtimeTransactionImpl.setTaxExclusiveAmount(taxExclusiveAmount);
        if (customField1 == null)
        {
            airtimeTransactionImpl.setCustomField1("");
        }
        else
        {
            airtimeTransactionImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            airtimeTransactionImpl.setCustomField2("");
        }
        else
        {
            airtimeTransactionImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            airtimeTransactionImpl.setCustomField3("");
        }
        else
        {
            airtimeTransactionImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            airtimeTransactionImpl.setCustomField4("");
        }
        else
        {
            airtimeTransactionImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            airtimeTransactionImpl.setCustomField5("");
        }
        else
        {
            airtimeTransactionImpl.setCustomField5(customField5);
        }
        if (customDateField1 == Long.MIN_VALUE)
        {
            airtimeTransactionImpl.setCustomDateField1(null);
        }
        else
        {
            airtimeTransactionImpl.setCustomDateField1(new Date(customDateField1));
        }
        if (customDateField2 == Long.MIN_VALUE)
        {
            airtimeTransactionImpl.setCustomDateField2(null);
        }
        else
        {
            airtimeTransactionImpl.setCustomDateField2(new Date(customDateField2));
        }
        if (customDateField3 == Long.MIN_VALUE)
        {
            airtimeTransactionImpl.setCustomDateField3(null);
        }
        else
        {
            airtimeTransactionImpl.setCustomDateField3(new Date(customDateField3));
        }
        if (customDateField4 == Long.MIN_VALUE)
        {
            airtimeTransactionImpl.setCustomDateField4(null);
        }
        else
        {
            airtimeTransactionImpl.setCustomDateField4(new Date(customDateField4));
        }
        if (customDateField5 == Long.MIN_VALUE)
        {
            airtimeTransactionImpl.setCustomDateField5(null);
        }
        else
        {
            airtimeTransactionImpl.setCustomDateField5(new Date(customDateField5));
        }
        airtimeTransactionImpl.setCustomNumField1(customNumField1);
        airtimeTransactionImpl.setCustomNumField2(customNumField2);
        airtimeTransactionImpl.setCustomNumField3(customNumField3);
        airtimeTransactionImpl.setCustomNumField4(customNumField4);
        airtimeTransactionImpl.setCustomNumField5(customNumField5);
        airtimeTransactionImpl.setTaxTypeIndex(taxTypeIndex);
        airtimeTransactionImpl.resetOriginalValues();
        return airtimeTransactionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        airtimeTransactionIndex = objectInput.readLong();
        historyIndex = objectInput.readLong();
        afiliateIndex = objectInput.readLong();
        banktypeIndex = objectInput.readInt();
        senderMobile = objectInput.readUTF();
        receiverMobile = objectInput.readUTF();
        quantity = objectInput.readDouble();
        calculatedTax = objectInput.readDouble();
        tax = objectInput.readDouble();
        discount = objectInput.readDouble();
        discounttype = objectInput.readInt();
        calculatedDiscount = objectInput.readDouble();
        cost = objectInput.readDouble();
        total = objectInput.readDouble();
        taxExclusiveAmount = objectInput.readDouble();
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
        taxTypeIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(airtimeTransactionIndex);
        objectOutput.writeLong(historyIndex);
        objectOutput.writeLong(afiliateIndex);
        objectOutput.writeInt(banktypeIndex);
        if (senderMobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(senderMobile);
        }
        if (receiverMobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(receiverMobile);
        }
        objectOutput.writeDouble(quantity);
        objectOutput.writeDouble(calculatedTax);
        objectOutput.writeDouble(tax);
        objectOutput.writeDouble(discount);
        objectOutput.writeInt(discounttype);
        objectOutput.writeDouble(calculatedDiscount);
        objectOutput.writeDouble(cost);
        objectOutput.writeDouble(total);
        objectOutput.writeDouble(taxExclusiveAmount);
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
        objectOutput.writeLong(taxTypeIndex);
    }

    public long companyId;
    public long airtimeTransactionIndex;
    public long historyIndex;
    public long afiliateIndex;
    public int banktypeIndex;
    public String senderMobile;
    public String receiverMobile;
    public double quantity;
    public double calculatedTax;
    public double tax;
    public double discount;
    public int discounttype;
    public double calculatedDiscount;
    public double cost;
    public double total;
    public double taxExclusiveAmount;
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
    public long taxTypeIndex;
}