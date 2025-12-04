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

import com.alepo.se.crm.subscriber.model.ServicesTransactions;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ServicesTransactions in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServicesTransactionsCacheModel implements CacheModel<ServicesTransactions>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServicesTransactionsCacheModel))
        {
            return false;
        }
        ServicesTransactionsCacheModel servicesTransactionsCacheModel = (ServicesTransactionsCacheModel) object;
        if (serviceTransactionIndex == servicesTransactionsCacheModel.serviceTransactionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceTransactionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(129);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", servicePurchaseDate=");
        sb.append(servicePurchaseDate);
        sb.append(", serviceActivationDate=");
        sb.append(serviceActivationDate);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", endDate=");
        sb.append(endDate);
        sb.append(", inputData1=");
        sb.append(inputData1);
        sb.append(", inputData2=");
        sb.append(inputData2);
        sb.append(", inputData3=");
        sb.append(inputData3);
        sb.append(", inputData4=");
        sb.append(inputData4);
        sb.append(", inputData5=");
        sb.append(inputData5);
        sb.append(", inputData6=");
        sb.append(inputData6);
        sb.append(", inputData7=");
        sb.append(inputData7);
        sb.append(", inputData8=");
        sb.append(inputData8);
        sb.append(", inputData9=");
        sb.append(inputData9);
        sb.append(", inputData10=");
        sb.append(inputData10);
        sb.append(", provisioningStatus=");
        sb.append(provisioningStatus);
        sb.append(", state=");
        sb.append(state);
        sb.append(", serviceBillState=");
        sb.append(serviceBillState);
        sb.append(", serviceCycleCount=");
        sb.append(serviceCycleCount);
        sb.append(", alertsCount=");
        sb.append(alertsCount);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", inputData11=");
        sb.append(inputData11);
        sb.append(", inputData12=");
        sb.append(inputData12);
        sb.append(", inputData13=");
        sb.append(inputData13);
        sb.append(", inputData14=");
        sb.append(inputData14);
        sb.append(", inputData15=");
        sb.append(inputData15);
        sb.append(", inputData16=");
        sb.append(inputData16);
        sb.append(", inputData17=");
        sb.append(inputData17);
        sb.append(", inputData18=");
        sb.append(inputData18);
        sb.append(", inputData19=");
        sb.append(inputData19);
        sb.append(", inputData20=");
        sb.append(inputData20);
        sb.append(", inputData21=");
        sb.append(inputData21);
        sb.append(", inputData22=");
        sb.append(inputData22);
        sb.append(", inputData23=");
        sb.append(inputData23);
        sb.append(", inputData24=");
        sb.append(inputData24);
        sb.append(", inputData25=");
        sb.append(inputData25);
        sb.append(", inputData26=");
        sb.append(inputData26);
        sb.append(", inputData27=");
        sb.append(inputData27);
        sb.append(", inputData28=");
        sb.append(inputData28);
        sb.append(", inputData29=");
        sb.append(inputData29);
        sb.append(", inputData30=");
        sb.append(inputData30);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", serviceTokens=");
        sb.append(serviceTokens);
        sb.append(", ratingTokens=");
        sb.append(ratingTokens);
        sb.append(", priorityTokens=");
        sb.append(priorityTokens);
        sb.append(", suspendDate=");
        sb.append(suspendDate);
        sb.append(", barringStatus=");
        sb.append(barringStatus);
        sb.append(", lastHistoryIndex=");
        sb.append(lastHistoryIndex);
        sb.append(", deposit=");
        sb.append(deposit);
        sb.append(", depositWaiverAmount=");
        sb.append(depositWaiverAmount);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", setupFeeWaiverAmount=");
        sb.append(setupFeeWaiverAmount);
        sb.append(", item=");
        sb.append(item);
        sb.append(", renewalOptions=");
        sb.append(renewalOptions);
        sb.append(", billingActionCode=");
        sb.append(billingActionCode);
        sb.append(", LastModify=");
        sb.append(LastModify);
        sb.append(", SubscriptionIndex=");
        sb.append(SubscriptionIndex);
        sb.append(", ProrateCoefficient=");
        sb.append(ProrateCoefficient);
        sb.append(", taxExemptionCode=");
        sb.append(taxExemptionCode);
        sb.append(", taxSitusRule=");
        sb.append(taxSitusRule);
        sb.append(", regulatoryCode=");
        sb.append(regulatoryCode);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServicesTransactions toEntityModel()
    {
        ServicesTransactionsImpl servicesTransactionsImpl = new ServicesTransactionsImpl();
        servicesTransactionsImpl.setCompanyId(companyId);
        servicesTransactionsImpl.setServiceTransactionIndex(serviceTransactionIndex);
        servicesTransactionsImpl.setServiceIndex(serviceIndex);
        servicesTransactionsImpl.setUserIndex(userIndex);
        if (servicePurchaseDate == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setServicePurchaseDate(null);
        }
        else
        {
            servicesTransactionsImpl.setServicePurchaseDate(new Date(servicePurchaseDate));
        }
        if (serviceActivationDate == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setServiceActivationDate(null);
        }
        else
        {
            servicesTransactionsImpl.setServiceActivationDate(new Date(serviceActivationDate));
        }
        if (startDate == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setStartDate(null);
        }
        else
        {
            servicesTransactionsImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setEndDate(null);
        }
        else
        {
            servicesTransactionsImpl.setEndDate(new Date(endDate));
        }
        if (inputData1 == null)
        {
            servicesTransactionsImpl.setInputData1("");
        }
        else
        {
            servicesTransactionsImpl.setInputData1(inputData1);
        }
        if (inputData2 == null)
        {
            servicesTransactionsImpl.setInputData2("");
        }
        else
        {
            servicesTransactionsImpl.setInputData2(inputData2);
        }
        if (inputData3 == null)
        {
            servicesTransactionsImpl.setInputData3("");
        }
        else
        {
            servicesTransactionsImpl.setInputData3(inputData3);
        }
        if (inputData4 == null)
        {
            servicesTransactionsImpl.setInputData4("");
        }
        else
        {
            servicesTransactionsImpl.setInputData4(inputData4);
        }
        if (inputData5 == null)
        {
            servicesTransactionsImpl.setInputData5("");
        }
        else
        {
            servicesTransactionsImpl.setInputData5(inputData5);
        }
        if (inputData6 == null)
        {
            servicesTransactionsImpl.setInputData6("");
        }
        else
        {
            servicesTransactionsImpl.setInputData6(inputData6);
        }
        if (inputData7 == null)
        {
            servicesTransactionsImpl.setInputData7("");
        }
        else
        {
            servicesTransactionsImpl.setInputData7(inputData7);
        }
        if (inputData8 == null)
        {
            servicesTransactionsImpl.setInputData8("");
        }
        else
        {
            servicesTransactionsImpl.setInputData8(inputData8);
        }
        if (inputData9 == null)
        {
            servicesTransactionsImpl.setInputData9("");
        }
        else
        {
            servicesTransactionsImpl.setInputData9(inputData9);
        }
        if (inputData10 == null)
        {
            servicesTransactionsImpl.setInputData10("");
        }
        else
        {
            servicesTransactionsImpl.setInputData10(inputData10);
        }
        servicesTransactionsImpl.setProvisioningStatus(provisioningStatus);
        servicesTransactionsImpl.setState(state);
        servicesTransactionsImpl.setServiceBillState(serviceBillState);
        servicesTransactionsImpl.setServiceCycleCount(serviceCycleCount);
        servicesTransactionsImpl.setAlertsCount(alertsCount);
        servicesTransactionsImpl.setServiceOptionIndex(serviceOptionIndex);
        if (inputData11 == null)
        {
            servicesTransactionsImpl.setInputData11("");
        }
        else
        {
            servicesTransactionsImpl.setInputData11(inputData11);
        }
        if (inputData12 == null)
        {
            servicesTransactionsImpl.setInputData12("");
        }
        else
        {
            servicesTransactionsImpl.setInputData12(inputData12);
        }
        if (inputData13 == null)
        {
            servicesTransactionsImpl.setInputData13("");
        }
        else
        {
            servicesTransactionsImpl.setInputData13(inputData13);
        }
        if (inputData14 == null)
        {
            servicesTransactionsImpl.setInputData14("");
        }
        else
        {
            servicesTransactionsImpl.setInputData14(inputData14);
        }
        if (inputData15 == null)
        {
            servicesTransactionsImpl.setInputData15("");
        }
        else
        {
            servicesTransactionsImpl.setInputData15(inputData15);
        }
        if (inputData16 == null)
        {
            servicesTransactionsImpl.setInputData16("");
        }
        else
        {
            servicesTransactionsImpl.setInputData16(inputData16);
        }
        if (inputData17 == null)
        {
            servicesTransactionsImpl.setInputData17("");
        }
        else
        {
            servicesTransactionsImpl.setInputData17(inputData17);
        }
        if (inputData18 == null)
        {
            servicesTransactionsImpl.setInputData18("");
        }
        else
        {
            servicesTransactionsImpl.setInputData18(inputData18);
        }
        if (inputData19 == null)
        {
            servicesTransactionsImpl.setInputData19("");
        }
        else
        {
            servicesTransactionsImpl.setInputData19(inputData19);
        }
        if (inputData20 == null)
        {
            servicesTransactionsImpl.setInputData20("");
        }
        else
        {
            servicesTransactionsImpl.setInputData20(inputData20);
        }
        if (inputData21 == null)
        {
            servicesTransactionsImpl.setInputData21("");
        }
        else
        {
            servicesTransactionsImpl.setInputData21(inputData21);
        }
        if (inputData22 == null)
        {
            servicesTransactionsImpl.setInputData22("");
        }
        else
        {
            servicesTransactionsImpl.setInputData22(inputData22);
        }
        if (inputData23 == null)
        {
            servicesTransactionsImpl.setInputData23("");
        }
        else
        {
            servicesTransactionsImpl.setInputData23(inputData23);
        }
        if (inputData24 == null)
        {
            servicesTransactionsImpl.setInputData24("");
        }
        else
        {
            servicesTransactionsImpl.setInputData24(inputData24);
        }
        if (inputData25 == null)
        {
            servicesTransactionsImpl.setInputData25("");
        }
        else
        {
            servicesTransactionsImpl.setInputData25(inputData25);
        }
        if (inputData26 == null)
        {
            servicesTransactionsImpl.setInputData26("");
        }
        else
        {
            servicesTransactionsImpl.setInputData26(inputData26);
        }
        if (inputData27 == null)
        {
            servicesTransactionsImpl.setInputData27("");
        }
        else
        {
            servicesTransactionsImpl.setInputData27(inputData27);
        }
        if (inputData28 == null)
        {
            servicesTransactionsImpl.setInputData28("");
        }
        else
        {
            servicesTransactionsImpl.setInputData28(inputData28);
        }
        if (inputData29 == null)
        {
            servicesTransactionsImpl.setInputData29("");
        }
        else
        {
            servicesTransactionsImpl.setInputData29(inputData29);
        }
        if (inputData30 == null)
        {
            servicesTransactionsImpl.setInputData30("");
        }
        else
        {
            servicesTransactionsImpl.setInputData30(inputData30);
        }
        servicesTransactionsImpl.setPlanIndex(planIndex);
        if (serviceTokens == null)
        {
            servicesTransactionsImpl.setServiceTokens("");
        }
        else
        {
            servicesTransactionsImpl.setServiceTokens(serviceTokens);
        }
        if (ratingTokens == null)
        {
            servicesTransactionsImpl.setRatingTokens("");
        }
        else
        {
            servicesTransactionsImpl.setRatingTokens(ratingTokens);
        }
        if (priorityTokens == null)
        {
            servicesTransactionsImpl.setPriorityTokens("");
        }
        else
        {
            servicesTransactionsImpl.setPriorityTokens(priorityTokens);
        }
        if (suspendDate == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setSuspendDate(null);
        }
        else
        {
            servicesTransactionsImpl.setSuspendDate(new Date(suspendDate));
        }
        servicesTransactionsImpl.setBarringStatus(barringStatus);
        servicesTransactionsImpl.setLastHistoryIndex(lastHistoryIndex);
        if (deposit == null)
        {
            servicesTransactionsImpl.setDeposit("");
        }
        else
        {
            servicesTransactionsImpl.setDeposit(deposit);
        }
        if (depositWaiverAmount == null)
        {
            servicesTransactionsImpl.setDepositWaiverAmount("");
        }
        else
        {
            servicesTransactionsImpl.setDepositWaiverAmount(depositWaiverAmount);
        }
        servicesTransactionsImpl.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        if (setupFeeWaiverAmount == null)
        {
            servicesTransactionsImpl.setSetupFeeWaiverAmount("");
        }
        else
        {
            servicesTransactionsImpl.setSetupFeeWaiverAmount(setupFeeWaiverAmount);
        }
        if (item == null)
        {
            servicesTransactionsImpl.setItem("");
        }
        else
        {
            servicesTransactionsImpl.setItem(item);
        }
        servicesTransactionsImpl.setRenewalOptions(renewalOptions);
        servicesTransactionsImpl.setBillingActionCode(billingActionCode);
        if (LastModify == Long.MIN_VALUE)
        {
            servicesTransactionsImpl.setLastModify(null);
        }
        else
        {
            servicesTransactionsImpl.setLastModify(new Date(LastModify));
        }
        servicesTransactionsImpl.setSubscriptionIndex(SubscriptionIndex);
        servicesTransactionsImpl.setProrateCoefficient(ProrateCoefficient);
        if (taxExemptionCode == null)
        {
            servicesTransactionsImpl.setTaxExemptionCode("");
        }
        else
        {
            servicesTransactionsImpl.setTaxExemptionCode(taxExemptionCode);
        }
        if (taxSitusRule == null)
        {
            servicesTransactionsImpl.setTaxSitusRule("");
        }
        else
        {
            servicesTransactionsImpl.setTaxSitusRule(taxSitusRule);
        }
        if (regulatoryCode == null)
        {
            servicesTransactionsImpl.setRegulatoryCode("");
        }
        else
        {
            servicesTransactionsImpl.setRegulatoryCode(regulatoryCode);
        }
        servicesTransactionsImpl.resetOriginalValues();
        return servicesTransactionsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        serviceIndex = objectInput.readInt();
        userIndex = objectInput.readLong();
        servicePurchaseDate = objectInput.readLong();
        serviceActivationDate = objectInput.readLong();
        startDate = objectInput.readLong();
        endDate = objectInput.readLong();
        inputData1 = objectInput.readUTF();
        inputData2 = objectInput.readUTF();
        inputData3 = objectInput.readUTF();
        inputData4 = objectInput.readUTF();
        inputData5 = objectInput.readUTF();
        inputData6 = objectInput.readUTF();
        inputData7 = objectInput.readUTF();
        inputData8 = objectInput.readUTF();
        inputData9 = objectInput.readUTF();
        inputData10 = objectInput.readUTF();
        provisioningStatus = objectInput.readInt();
        state = objectInput.readInt();
        serviceBillState = objectInput.readInt();
        serviceCycleCount = objectInput.readInt();
        alertsCount = objectInput.readInt();
        serviceOptionIndex = objectInput.readInt();
        inputData11 = objectInput.readUTF();
        inputData12 = objectInput.readUTF();
        inputData13 = objectInput.readUTF();
        inputData14 = objectInput.readUTF();
        inputData15 = objectInput.readUTF();
        inputData16 = objectInput.readUTF();
        inputData17 = objectInput.readUTF();
        inputData18 = objectInput.readUTF();
        inputData19 = objectInput.readUTF();
        inputData20 = objectInput.readUTF();
        inputData21 = objectInput.readUTF();
        inputData22 = objectInput.readUTF();
        inputData23 = objectInput.readUTF();
        inputData24 = objectInput.readUTF();
        inputData25 = objectInput.readUTF();
        inputData26 = objectInput.readUTF();
        inputData27 = objectInput.readUTF();
        inputData28 = objectInput.readUTF();
        inputData29 = objectInput.readUTF();
        inputData30 = objectInput.readUTF();
        planIndex = objectInput.readLong();
        serviceTokens = objectInput.readUTF();
        ratingTokens = objectInput.readUTF();
        priorityTokens = objectInput.readUTF();
        suspendDate = objectInput.readLong();
        barringStatus = objectInput.readInt();
        lastHistoryIndex = objectInput.readLong();
        deposit = objectInput.readUTF();
        depositWaiverAmount = objectInput.readUTF();
        subscriptionIdentifierIndex = objectInput.readLong();
        setupFeeWaiverAmount = objectInput.readUTF();
        item = objectInput.readUTF();
        renewalOptions = objectInput.readInt();
        billingActionCode = objectInput.readInt();
        LastModify = objectInput.readLong();
        SubscriptionIndex = objectInput.readInt();
        ProrateCoefficient = objectInput.readFloat();
        taxExemptionCode = objectInput.readUTF();
        taxSitusRule = objectInput.readUTF();
        regulatoryCode = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceTransactionIndex);
        objectOutput.writeInt(serviceIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(servicePurchaseDate);
        objectOutput.writeLong(serviceActivationDate);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(endDate);
        if (inputData1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData1);
        }
        if (inputData2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData2);
        }
        if (inputData3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData3);
        }
        if (inputData4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData4);
        }
        if (inputData5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData5);
        }
        if (inputData6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData6);
        }
        if (inputData7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData7);
        }
        if (inputData8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData8);
        }
        if (inputData9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData9);
        }
        if (inputData10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData10);
        }
        objectOutput.writeInt(provisioningStatus);
        objectOutput.writeInt(state);
        objectOutput.writeInt(serviceBillState);
        objectOutput.writeInt(serviceCycleCount);
        objectOutput.writeInt(alertsCount);
        objectOutput.writeInt(serviceOptionIndex);
        if (inputData11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData11);
        }
        if (inputData12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData12);
        }
        if (inputData13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData13);
        }
        if (inputData14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData14);
        }
        if (inputData15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData15);
        }
        if (inputData16 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData16);
        }
        if (inputData17 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData17);
        }
        if (inputData18 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData18);
        }
        if (inputData19 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData19);
        }
        if (inputData20 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData20);
        }
        if (inputData21 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData21);
        }
        if (inputData22 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData22);
        }
        if (inputData23 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData23);
        }
        if (inputData24 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData24);
        }
        if (inputData25 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData25);
        }
        if (inputData26 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData26);
        }
        if (inputData27 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData27);
        }
        if (inputData28 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData28);
        }
        if (inputData29 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData29);
        }
        if (inputData30 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData30);
        }
        objectOutput.writeLong(planIndex);
        if (serviceTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceTokens);
        }
        if (ratingTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ratingTokens);
        }
        if (priorityTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(priorityTokens);
        }
        objectOutput.writeLong(suspendDate);
        objectOutput.writeInt(barringStatus);
        objectOutput.writeLong(lastHistoryIndex);
        if (deposit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deposit);
        }
        if (depositWaiverAmount == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(depositWaiverAmount);
        }
        objectOutput.writeLong(subscriptionIdentifierIndex);
        if (setupFeeWaiverAmount == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(setupFeeWaiverAmount);
        }
        if (item == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(item);
        }
        objectOutput.writeInt(renewalOptions);
        objectOutput.writeInt(billingActionCode);
        objectOutput.writeLong(LastModify);
        objectOutput.writeInt(SubscriptionIndex);
        objectOutput.writeFloat(ProrateCoefficient);
        if (taxExemptionCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxExemptionCode);
        }
        if (taxSitusRule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxSitusRule);
        }
        if (regulatoryCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(regulatoryCode);
        }
    }

    public long companyId;
    public long serviceTransactionIndex;
    public int serviceIndex;
    public long userIndex;
    public long servicePurchaseDate;
    public long serviceActivationDate;
    public long startDate;
    public long endDate;
    public String inputData1;
    public String inputData2;
    public String inputData3;
    public String inputData4;
    public String inputData5;
    public String inputData6;
    public String inputData7;
    public String inputData8;
    public String inputData9;
    public String inputData10;
    public int provisioningStatus;
    public int state;
    public int serviceBillState;
    public int serviceCycleCount;
    public int alertsCount;
    public int serviceOptionIndex;
    public String inputData11;
    public String inputData12;
    public String inputData13;
    public String inputData14;
    public String inputData15;
    public String inputData16;
    public String inputData17;
    public String inputData18;
    public String inputData19;
    public String inputData20;
    public String inputData21;
    public String inputData22;
    public String inputData23;
    public String inputData24;
    public String inputData25;
    public String inputData26;
    public String inputData27;
    public String inputData28;
    public String inputData29;
    public String inputData30;
    public long planIndex;
    public String serviceTokens;
    public String ratingTokens;
    public String priorityTokens;
    public long suspendDate;
    public int barringStatus;
    public long lastHistoryIndex;
    public String deposit;
    public String depositWaiverAmount;
    public long subscriptionIdentifierIndex;
    public String setupFeeWaiverAmount;
    public String item;
    public int renewalOptions;
    public int billingActionCode;
    public long LastModify;
    public int SubscriptionIndex;
    public float ProrateCoefficient;
    public String taxExemptionCode;
    public String taxSitusRule;
    public String regulatoryCode;
}