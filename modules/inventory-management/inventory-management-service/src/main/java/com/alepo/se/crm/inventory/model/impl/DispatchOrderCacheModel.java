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

import com.alepo.se.crm.inventory.model.DispatchOrder;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing DispatchOrder in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DispatchOrderCacheModel implements CacheModel<DispatchOrder>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DispatchOrderCacheModel))
        {
            return false;
        }
        DispatchOrderCacheModel dispatchOrderCacheModel = (DispatchOrderCacheModel) object;
        if (dispatchOrderIndex == dispatchOrderCacheModel.dispatchOrderIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, dispatchOrderIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(41);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", dispatchOrderIndex=");
        sb.append(dispatchOrderIndex);
        sb.append(", DispatchDate=");
        sb.append(DispatchDate);
        sb.append(", salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", customerName=");
        sb.append(customerName);
        sb.append(", customerMobile=");
        sb.append(customerMobile);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", SystemUserIndex=");
        sb.append(SystemUserIndex);
        sb.append(", taxTotal=");
        sb.append(taxTotal);
        sb.append(", discountTotal=");
        sb.append(discountTotal);
        sb.append(", costTotal=");
        sb.append(costTotal);
        sb.append(", totalPayable=");
        sb.append(totalPayable);
        sb.append(", paymentMethod=");
        sb.append(paymentMethod);
        sb.append(", downloadFilePath=");
        sb.append(downloadFilePath);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", glCode=");
        sb.append(glCode);
        sb.append(", debitedFrom=");
        sb.append(debitedFrom);
        sb.append(", creditedTo=");
        sb.append(creditedTo);
        sb.append(", rewardPoints=");
        sb.append(rewardPoints);
        sb.append(", paymentMethodsDetails=");
        sb.append(paymentMethodsDetails);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public DispatchOrder toEntityModel()
    {
        DispatchOrderImpl dispatchOrderImpl = new DispatchOrderImpl();
        dispatchOrderImpl.setCompanyId(companyId);
        dispatchOrderImpl.setDispatchOrderIndex(dispatchOrderIndex);
        if (DispatchDate == Long.MIN_VALUE)
        {
            dispatchOrderImpl.setDispatchDate(null);
        }
        else
        {
            dispatchOrderImpl.setDispatchDate(new Date(DispatchDate));
        }
        dispatchOrderImpl.setSalesOrderIndex(salesOrderIndex);
        if (customerName == null)
        {
            dispatchOrderImpl.setCustomerName("");
        }
        else
        {
            dispatchOrderImpl.setCustomerName(customerName);
        }
        if (customerMobile == null)
        {
            dispatchOrderImpl.setCustomerMobile("");
        }
        else
        {
            dispatchOrderImpl.setCustomerMobile(customerMobile);
        }
        dispatchOrderImpl.setAffiliateIndex(affiliateIndex);
        dispatchOrderImpl.setSystemUserIndex(SystemUserIndex);
        dispatchOrderImpl.setTaxTotal(taxTotal);
        dispatchOrderImpl.setDiscountTotal(discountTotal);
        dispatchOrderImpl.setCostTotal(costTotal);
        dispatchOrderImpl.setTotalPayable(totalPayable);
        dispatchOrderImpl.setPaymentMethod(paymentMethod);
        if (downloadFilePath == null)
        {
            dispatchOrderImpl.setDownloadFilePath("");
        }
        else
        {
            dispatchOrderImpl.setDownloadFilePath(downloadFilePath);
        }
        if (remark == null)
        {
            dispatchOrderImpl.setRemark("");
        }
        else
        {
            dispatchOrderImpl.setRemark(remark);
        }
        dispatchOrderImpl.setGlCode(glCode);
        dispatchOrderImpl.setDebitedFrom(debitedFrom);
        dispatchOrderImpl.setCreditedTo(creditedTo);
        if (rewardPoints == null)
        {
            dispatchOrderImpl.setRewardPoints("");
        }
        else
        {
            dispatchOrderImpl.setRewardPoints(rewardPoints);
        }
        if (paymentMethodsDetails == null)
        {
            dispatchOrderImpl.setPaymentMethodsDetails("");
        }
        else
        {
            dispatchOrderImpl.setPaymentMethodsDetails(paymentMethodsDetails);
        }
        dispatchOrderImpl.resetOriginalValues();
        return dispatchOrderImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        dispatchOrderIndex = objectInput.readLong();
        DispatchDate = objectInput.readLong();
        salesOrderIndex = objectInput.readLong();
        customerName = objectInput.readUTF();
        customerMobile = objectInput.readUTF();
        affiliateIndex = objectInput.readLong();
        SystemUserIndex = objectInput.readLong();
        taxTotal = objectInput.readDouble();
        discountTotal = objectInput.readDouble();
        costTotal = objectInput.readDouble();
        totalPayable = objectInput.readDouble();
        paymentMethod = objectInput.readInt();
        downloadFilePath = objectInput.readUTF();
        remark = objectInput.readUTF();
        glCode = objectInput.readInt();
        debitedFrom = objectInput.readLong();
        creditedTo = objectInput.readLong();
        rewardPoints = objectInput.readUTF();
        paymentMethodsDetails = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(dispatchOrderIndex);
        objectOutput.writeLong(DispatchDate);
        objectOutput.writeLong(salesOrderIndex);
        if (customerName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerName);
        }
        if (customerMobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerMobile);
        }
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(SystemUserIndex);
        objectOutput.writeDouble(taxTotal);
        objectOutput.writeDouble(discountTotal);
        objectOutput.writeDouble(costTotal);
        objectOutput.writeDouble(totalPayable);
        objectOutput.writeInt(paymentMethod);
        if (downloadFilePath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(downloadFilePath);
        }
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        objectOutput.writeInt(glCode);
        objectOutput.writeLong(debitedFrom);
        objectOutput.writeLong(creditedTo);
        if (rewardPoints == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rewardPoints);
        }
        if (paymentMethodsDetails == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentMethodsDetails);
        }
    }

    public long companyId;
    public long dispatchOrderIndex;
    public long DispatchDate;
    public long salesOrderIndex;
    public String customerName;
    public String customerMobile;
    public long affiliateIndex;
    public long SystemUserIndex;
    public double taxTotal;
    public double discountTotal;
    public double costTotal;
    public double totalPayable;
    public int paymentMethod;
    public String downloadFilePath;
    public String remark;
    public int glCode;
    public long debitedFrom;
    public long creditedTo;
    public String rewardPoints;
    public String paymentMethodsDetails;
}