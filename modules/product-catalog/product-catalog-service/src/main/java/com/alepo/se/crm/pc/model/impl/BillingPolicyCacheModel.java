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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.BillingPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BillingPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillingPolicyCacheModel implements CacheModel<BillingPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillingPolicyCacheModel))
        {
            return false;
        }
        BillingPolicyCacheModel billingPolicyCacheModel = (BillingPolicyCacheModel) object;
        if (billingPolicyIndex == billingPolicyCacheModel.billingPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, billingPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(93);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", billingPolicyIndex=");
        sb.append(billingPolicyIndex);
        sb.append(", billingPolicyName=");
        sb.append(billingPolicyName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", isWithdrawn=");
        sb.append(isWithdrawn);
        sb.append(", billingThreshold=");
        sb.append(billingThreshold);
        sb.append(", cycleDuration=");
        sb.append(cycleDuration);
        sb.append(", cyclesBeforeInvoicing=");
        sb.append(cyclesBeforeInvoicing);
        sb.append(", billingAction=");
        sb.append(billingAction);
        sb.append(", maxPaymentDebt=");
        sb.append(maxPaymentDebt);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append(", cycleDate=");
        sb.append(cycleDate);
        sb.append(", isBillInAdvance=");
        sb.append(isBillInAdvance);
        sb.append(", prorateFirstPeriod=");
        sb.append(prorateFirstPeriod);
        sb.append(", billOnAnniversary=");
        sb.append(billOnAnniversary);
        sb.append(", isPrepaid=");
        sb.append(isPrepaid);
        sb.append(", taxPolicyIndex=");
        sb.append(taxPolicyIndex);
        sb.append(", startOnFirstConnect=");
        sb.append(startOnFirstConnect);
        sb.append(", gracePeriodDays=");
        sb.append(gracePeriodDays);
        sb.append(", discountPolicyIndexes=");
        sb.append(discountPolicyIndexes);
        sb.append(", maxBalanceThenBill=");
        sb.append(maxBalanceThenBill);
        sb.append(", autoDeleteDays=");
        sb.append(autoDeleteDays);
        sb.append(", newAccountIndex=");
        sb.append(newAccountIndex);
        sb.append(", invoiceTemplate=");
        sb.append(invoiceTemplate);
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
        sb.append(", customNumField6=");
        sb.append(customNumField6);
        sb.append(", customNumField7=");
        sb.append(customNumField7);
        sb.append(", customNumField8=");
        sb.append(customNumField8);
        sb.append(", customNumField9=");
        sb.append(customNumField9);
        sb.append(", customNumField10=");
        sb.append(customNumField10);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append(", freezeAccountPolicyIndex=");
        sb.append(freezeAccountPolicyIndex);
        sb.append(", refundRecurringFee=");
        sb.append(refundRecurringFee);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BillingPolicy toEntityModel()
    {
        BillingPolicyImpl billingPolicyImpl = new BillingPolicyImpl();
        billingPolicyImpl.setCompanyId(companyId);
        billingPolicyImpl.setBillingPolicyIndex(billingPolicyIndex);
        if (billingPolicyName == null)
        {
            billingPolicyImpl.setBillingPolicyName("");
        }
        else
        {
            billingPolicyImpl.setBillingPolicyName(billingPolicyName);
        }
        if (description == null)
        {
            billingPolicyImpl.setDescription("");
        }
        else
        {
            billingPolicyImpl.setDescription(description);
        }
        billingPolicyImpl.setIsWithdrawn(isWithdrawn);
        billingPolicyImpl.setBillingThreshold(billingThreshold);
        billingPolicyImpl.setCycleDuration(cycleDuration);
        billingPolicyImpl.setCyclesBeforeInvoicing(cyclesBeforeInvoicing);
        billingPolicyImpl.setBillingAction(billingAction);
        billingPolicyImpl.setMaxPaymentDebt(maxPaymentDebt);
        billingPolicyImpl.setIsActive(isActive);
        billingPolicyImpl.setCycleDate(cycleDate);
        billingPolicyImpl.setIsBillInAdvance(isBillInAdvance);
        billingPolicyImpl.setProrateFirstPeriod(prorateFirstPeriod);
        billingPolicyImpl.setBillOnAnniversary(billOnAnniversary);
        billingPolicyImpl.setIsPrepaid(isPrepaid);
        billingPolicyImpl.setTaxPolicyIndex(taxPolicyIndex);
        billingPolicyImpl.setStartOnFirstConnect(startOnFirstConnect);
        billingPolicyImpl.setGracePeriodDays(gracePeriodDays);
        billingPolicyImpl.setDiscountPolicyIndexes(discountPolicyIndexes);
        billingPolicyImpl.setMaxBalanceThenBill(maxBalanceThenBill);
        billingPolicyImpl.setAutoDeleteDays(autoDeleteDays);
        billingPolicyImpl.setNewAccountIndex(newAccountIndex);
        if (invoiceTemplate == null)
        {
            billingPolicyImpl.setInvoiceTemplate("");
        }
        else
        {
            billingPolicyImpl.setInvoiceTemplate(invoiceTemplate);
        }
        if (customField1 == null)
        {
            billingPolicyImpl.setCustomField1("");
        }
        else
        {
            billingPolicyImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            billingPolicyImpl.setCustomField2("");
        }
        else
        {
            billingPolicyImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            billingPolicyImpl.setCustomField3("");
        }
        else
        {
            billingPolicyImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            billingPolicyImpl.setCustomField4("");
        }
        else
        {
            billingPolicyImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            billingPolicyImpl.setCustomField5("");
        }
        else
        {
            billingPolicyImpl.setCustomField5(customField5);
        }
        billingPolicyImpl.setCustomNumField1(customNumField1);
        billingPolicyImpl.setCustomNumField2(customNumField2);
        billingPolicyImpl.setCustomNumField3(customNumField3);
        billingPolicyImpl.setCustomNumField4(customNumField4);
        billingPolicyImpl.setCustomNumField5(customNumField5);
        billingPolicyImpl.setCustomNumField6(customNumField6);
        billingPolicyImpl.setCustomNumField7(customNumField7);
        billingPolicyImpl.setCustomNumField8(customNumField8);
        billingPolicyImpl.setCustomNumField9(customNumField9);
        billingPolicyImpl.setCustomNumField10(customNumField10);
        if (customDate1 == Long.MIN_VALUE)
        {
            billingPolicyImpl.setCustomDate1(null);
        }
        else
        {
            billingPolicyImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            billingPolicyImpl.setCustomDate2(null);
        }
        else
        {
            billingPolicyImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            billingPolicyImpl.setCustomDate3(null);
        }
        else
        {
            billingPolicyImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            billingPolicyImpl.setCustomDate4(null);
        }
        else
        {
            billingPolicyImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            billingPolicyImpl.setCustomDate5(null);
        }
        else
        {
            billingPolicyImpl.setCustomDate5(new Date(customDate5));
        }
        billingPolicyImpl.setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
        billingPolicyImpl.setRefundRecurringFee(refundRecurringFee);
        billingPolicyImpl.resetOriginalValues();
        return billingPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        billingPolicyIndex = objectInput.readLong();
        billingPolicyName = objectInput.readUTF();
        description = objectInput.readUTF();
        isWithdrawn = objectInput.readBoolean();
        billingThreshold = objectInput.readInt();
        cycleDuration = objectInput.readInt();
        cyclesBeforeInvoicing = objectInput.readInt();
        billingAction = objectInput.readInt();
        maxPaymentDebt = objectInput.readLong();
        isActive = objectInput.readBoolean();
        cycleDate = objectInput.readInt();
        isBillInAdvance = objectInput.readBoolean();
        prorateFirstPeriod = objectInput.readBoolean();
        billOnAnniversary = objectInput.readBoolean();
        isPrepaid = objectInput.readBoolean();
        taxPolicyIndex = objectInput.readInt();
        startOnFirstConnect = objectInput.readBoolean();
        gracePeriodDays = objectInput.readInt();
        discountPolicyIndexes = objectInput.readUTF();
        maxBalanceThenBill = objectInput.readInt();
        autoDeleteDays = objectInput.readInt();
        newAccountIndex = objectInput.readInt();
        invoiceTemplate = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        customNumField6 = objectInput.readLong();
        customNumField7 = objectInput.readLong();
        customNumField8 = objectInput.readLong();
        customNumField9 = objectInput.readLong();
        customNumField10 = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        freezeAccountPolicyIndex = objectInput.readLong();
        refundRecurringFee = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(billingPolicyIndex);
        if (billingPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(billingPolicyName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeBoolean(isWithdrawn);
        objectOutput.writeInt(billingThreshold);
        objectOutput.writeInt(cycleDuration);
        objectOutput.writeInt(cyclesBeforeInvoicing);
        objectOutput.writeInt(billingAction);
        objectOutput.writeLong(maxPaymentDebt);
        objectOutput.writeBoolean(isActive);
        objectOutput.writeInt(cycleDate);
        objectOutput.writeBoolean(isBillInAdvance);
        objectOutput.writeBoolean(prorateFirstPeriod);
        objectOutput.writeBoolean(billOnAnniversary);
        objectOutput.writeBoolean(isPrepaid);
        objectOutput.writeInt(taxPolicyIndex);
        objectOutput.writeBoolean(startOnFirstConnect);
        objectOutput.writeInt(gracePeriodDays);
        if (discountPolicyIndexes == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(discountPolicyIndexes);
        }
        objectOutput.writeInt(maxBalanceThenBill);
        objectOutput.writeInt(autoDeleteDays);
        objectOutput.writeInt(newAccountIndex);
        if (invoiceTemplate == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(invoiceTemplate);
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
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(customNumField6);
        objectOutput.writeLong(customNumField7);
        objectOutput.writeLong(customNumField8);
        objectOutput.writeLong(customNumField9);
        objectOutput.writeLong(customNumField10);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeLong(freezeAccountPolicyIndex);
        objectOutput.writeInt(refundRecurringFee);
    }

    public long companyId;
    public long billingPolicyIndex;
    public String billingPolicyName;
    public String description;
    public boolean isWithdrawn;
    public int billingThreshold;
    public int cycleDuration;
    public int cyclesBeforeInvoicing;
    public int billingAction;
    public long maxPaymentDebt;
    public boolean isActive;
    public int cycleDate;
    public boolean isBillInAdvance;
    public boolean prorateFirstPeriod;
    public boolean billOnAnniversary;
    public boolean isPrepaid;
    public int taxPolicyIndex;
    public boolean startOnFirstConnect;
    public int gracePeriodDays;
    public String discountPolicyIndexes;
    public int maxBalanceThenBill;
    public int autoDeleteDays;
    public int newAccountIndex;
    public String invoiceTemplate;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long customNumField6;
    public long customNumField7;
    public long customNumField8;
    public long customNumField9;
    public long customNumField10;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public long freezeAccountPolicyIndex;
    public int refundRecurringFee;
}