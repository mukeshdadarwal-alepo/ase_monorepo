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

import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ServicesTransactionsUpdateHistory in entity
 * cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServicesTransactionsUpdateHistoryCacheModel implements CacheModel<ServicesTransactionsUpdateHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServicesTransactionsUpdateHistoryCacheModel))
        {
            return false;
        }
        ServicesTransactionsUpdateHistoryCacheModel servicesTransactionsUpdateHistoryCacheModel = (ServicesTransactionsUpdateHistoryCacheModel) object;
        if (historyIndex == servicesTransactionsUpdateHistoryCacheModel.historyIndex)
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
        StringBundler sb = new StringBundler(123);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyIndex=");
        sb.append(historyIndex);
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
        sb.append(", deposit=");
        sb.append(deposit);
        sb.append(", depositWaiverAmount=");
        sb.append(depositWaiverAmount);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", setupFeeWaiverAmount=");
        sb.append(setupFeeWaiverAmount);
        sb.append(", billingActionCode=");
        sb.append(billingActionCode);
        sb.append(", LastModify=");
        sb.append(LastModify);
        sb.append(", SubscriptionIndex=");
        sb.append(SubscriptionIndex);
        sb.append(", LasthistoryIndex=");
        sb.append(LasthistoryIndex);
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
    public ServicesTransactionsUpdateHistory toEntityModel()
    {
        ServicesTransactionsUpdateHistoryImpl servicesTransactionsUpdateHistoryImpl = new ServicesTransactionsUpdateHistoryImpl();
        servicesTransactionsUpdateHistoryImpl.setCompanyId(companyId);
        servicesTransactionsUpdateHistoryImpl.setHistoryIndex(historyIndex);
        servicesTransactionsUpdateHistoryImpl.setServiceTransactionIndex(serviceTransactionIndex);
        servicesTransactionsUpdateHistoryImpl.setServiceIndex(serviceIndex);
        servicesTransactionsUpdateHistoryImpl.setUserIndex(userIndex);
        if (servicePurchaseDate == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setServicePurchaseDate(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setServicePurchaseDate(new Date(servicePurchaseDate));
        }
        if (serviceActivationDate == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setServiceActivationDate(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setServiceActivationDate(new Date(serviceActivationDate));
        }
        if (startDate == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setStartDate(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setEndDate(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setEndDate(new Date(endDate));
        }
        if (inputData1 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData1("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData1(inputData1);
        }
        if (inputData2 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData2("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData2(inputData2);
        }
        if (inputData3 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData3("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData3(inputData3);
        }
        if (inputData4 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData4("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData4(inputData4);
        }
        if (inputData5 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData5("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData5(inputData5);
        }
        if (inputData6 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData6("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData6(inputData6);
        }
        if (inputData7 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData7("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData7(inputData7);
        }
        if (inputData8 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData8("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData8(inputData8);
        }
        if (inputData9 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData9("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData9(inputData9);
        }
        if (inputData10 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData10("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData10(inputData10);
        }
        servicesTransactionsUpdateHistoryImpl.setProvisioningStatus(provisioningStatus);
        servicesTransactionsUpdateHistoryImpl.setState(state);
        servicesTransactionsUpdateHistoryImpl.setServiceCycleCount(serviceCycleCount);
        servicesTransactionsUpdateHistoryImpl.setAlertsCount(alertsCount);
        servicesTransactionsUpdateHistoryImpl.setServiceOptionIndex(serviceOptionIndex);
        if (inputData11 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData11("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData11(inputData11);
        }
        if (inputData12 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData12("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData12(inputData12);
        }
        if (inputData13 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData13("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData13(inputData13);
        }
        if (inputData14 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData14("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData14(inputData14);
        }
        if (inputData15 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData15("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData15(inputData15);
        }
        if (inputData16 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData16("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData16(inputData16);
        }
        if (inputData17 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData17("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData17(inputData17);
        }
        if (inputData18 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData18("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData18(inputData18);
        }
        if (inputData19 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData19("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData19(inputData19);
        }
        if (inputData20 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData20("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData20(inputData20);
        }
        if (inputData21 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData21("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData21(inputData21);
        }
        if (inputData22 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData22("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData22(inputData22);
        }
        if (inputData23 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData23("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData23(inputData23);
        }
        if (inputData24 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData24("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData24(inputData24);
        }
        if (inputData25 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData25("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData25(inputData25);
        }
        if (inputData26 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData26("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData26(inputData26);
        }
        if (inputData27 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData27("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData27(inputData27);
        }
        if (inputData28 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData28("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData28(inputData28);
        }
        if (inputData29 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData29("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData29(inputData29);
        }
        if (inputData30 == null)
        {
            servicesTransactionsUpdateHistoryImpl.setInputData30("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setInputData30(inputData30);
        }
        servicesTransactionsUpdateHistoryImpl.setPlanIndex(planIndex);
        if (serviceTokens == null)
        {
            servicesTransactionsUpdateHistoryImpl.setServiceTokens("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setServiceTokens(serviceTokens);
        }
        if (ratingTokens == null)
        {
            servicesTransactionsUpdateHistoryImpl.setRatingTokens("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setRatingTokens(ratingTokens);
        }
        if (priorityTokens == null)
        {
            servicesTransactionsUpdateHistoryImpl.setPriorityTokens("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setPriorityTokens(priorityTokens);
        }
        if (suspendDate == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setSuspendDate(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setSuspendDate(new Date(suspendDate));
        }
        servicesTransactionsUpdateHistoryImpl.setBarringStatus(barringStatus);
        if (deposit == null)
        {
            servicesTransactionsUpdateHistoryImpl.setDeposit("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setDeposit(deposit);
        }
        if (depositWaiverAmount == null)
        {
            servicesTransactionsUpdateHistoryImpl.setDepositWaiverAmount("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setDepositWaiverAmount(depositWaiverAmount);
        }
        servicesTransactionsUpdateHistoryImpl.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        if (setupFeeWaiverAmount == null)
        {
            servicesTransactionsUpdateHistoryImpl.setSetupFeeWaiverAmount("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setSetupFeeWaiverAmount(setupFeeWaiverAmount);
        }
        servicesTransactionsUpdateHistoryImpl.setBillingActionCode(billingActionCode);
        if (LastModify == Long.MIN_VALUE)
        {
            servicesTransactionsUpdateHistoryImpl.setLastModify(null);
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setLastModify(new Date(LastModify));
        }
        servicesTransactionsUpdateHistoryImpl.setSubscriptionIndex(SubscriptionIndex);
        servicesTransactionsUpdateHistoryImpl.setLasthistoryIndex(LasthistoryIndex);
        if (taxExemptionCode == null)
        {
            servicesTransactionsUpdateHistoryImpl.setTaxExemptionCode("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setTaxExemptionCode(taxExemptionCode);
        }
        if (taxSitusRule == null)
        {
            servicesTransactionsUpdateHistoryImpl.setTaxSitusRule("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setTaxSitusRule(taxSitusRule);
        }
        if (regulatoryCode == null)
        {
            servicesTransactionsUpdateHistoryImpl.setRegulatoryCode("");
        }
        else
        {
            servicesTransactionsUpdateHistoryImpl.setRegulatoryCode(regulatoryCode);
        }
        servicesTransactionsUpdateHistoryImpl.resetOriginalValues();
        return servicesTransactionsUpdateHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyIndex = objectInput.readLong();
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
        deposit = objectInput.readUTF();
        depositWaiverAmount = objectInput.readUTF();
        subscriptionIdentifierIndex = objectInput.readLong();
        setupFeeWaiverAmount = objectInput.readUTF();
        billingActionCode = objectInput.readInt();
        LastModify = objectInput.readLong();
        SubscriptionIndex = objectInput.readInt();
        LasthistoryIndex = objectInput.readInt();
        taxExemptionCode = objectInput.readUTF();
        taxSitusRule = objectInput.readUTF();
        regulatoryCode = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyIndex);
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
        objectOutput.writeInt(billingActionCode);
        objectOutput.writeLong(LastModify);
        objectOutput.writeInt(SubscriptionIndex);
        objectOutput.writeInt(LasthistoryIndex);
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
    public long historyIndex;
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
    public String deposit;
    public String depositWaiverAmount;
    public long subscriptionIdentifierIndex;
    public String setupFeeWaiverAmount;
    public int billingActionCode;
    public long LastModify;
    public int SubscriptionIndex;
    public int LasthistoryIndex;
    public String taxExemptionCode;
    public String taxSitusRule;
    public String regulatoryCode;
}