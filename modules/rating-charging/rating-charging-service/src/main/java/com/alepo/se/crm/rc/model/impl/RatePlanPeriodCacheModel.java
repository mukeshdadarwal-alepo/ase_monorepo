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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RatePlanPeriod in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RatePlanPeriodCacheModel implements CacheModel<RatePlanPeriod>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RatePlanPeriodCacheModel))
        {
            return false;
        }
        RatePlanPeriodCacheModel ratePlanPeriodCacheModel = (RatePlanPeriodCacheModel) object;
        if (ratePlanPeriodPK.equals(ratePlanPeriodCacheModel.ratePlanPeriodPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ratePlanPeriodPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(53);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", daysInWeek=");
        sb.append(daysInWeek);
        sb.append(", startTime=");
        sb.append(startTime);
        sb.append(", holidayPolicyIndex=");
        sb.append(holidayPolicyIndex);
        sb.append(", minuteRatio=");
        sb.append(minuteRatio);
        sb.append(", timeDeduct=");
        sb.append(timeDeduct);
        sb.append(", transferRatio=");
        sb.append(transferRatio);
        sb.append(", transferDeduct=");
        sb.append(transferDeduct);
        sb.append(", maxSessLength=");
        sb.append(maxSessLength);
        sb.append(", zoneRateID=");
        sb.append(zoneRateID);
        sb.append(", usageSectionCode=");
        sb.append(usageSectionCode);
        sb.append(", checkForCredit=");
        sb.append(checkForCredit);
        sb.append(", minuteRatioQuery=");
        sb.append(minuteRatioQuery);
        sb.append(", transferRatioQuery=");
        sb.append(transferRatioQuery);
        sb.append(", policyIndex=");
        sb.append(policyIndex);
        sb.append(", bankDeduction=");
        sb.append(bankDeduction);
        sb.append(", endTime=");
        sb.append(endTime);
        sb.append(", banksToDeduct=");
        sb.append(banksToDeduct);
        sb.append(", rateDisplayUnit=");
        sb.append(rateDisplayUnit);
        sb.append(", rate=");
        sb.append(rate);
        sb.append(", rateQuery=");
        sb.append(rateQuery);
        sb.append(", ratespecifiedas=");
        sb.append(ratespecifiedas);
        sb.append(", pulseUnit=");
        sb.append(pulseUnit);
        sb.append(", enablePulseRating=");
        sb.append(enablePulseRating);
        sb.append(", ratePlanPeriodIndex=");
        sb.append(ratePlanPeriodIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RatePlanPeriod toEntityModel()
    {
        RatePlanPeriodImpl ratePlanPeriodImpl = new RatePlanPeriodImpl();
        ratePlanPeriodImpl.setCompanyId(companyId);
        ratePlanPeriodImpl.setRatePlanIndex(ratePlanIndex);
        ratePlanPeriodImpl.setDaysInWeek(daysInWeek);
        ratePlanPeriodImpl.setStartTime(startTime);
        ratePlanPeriodImpl.setHolidayPolicyIndex(holidayPolicyIndex);
        ratePlanPeriodImpl.setMinuteRatio(minuteRatio);
        ratePlanPeriodImpl.setTimeDeduct(timeDeduct);
        ratePlanPeriodImpl.setTransferRatio(transferRatio);
        ratePlanPeriodImpl.setTransferDeduct(transferDeduct);
        ratePlanPeriodImpl.setMaxSessLength(maxSessLength);
        ratePlanPeriodImpl.setZoneRateID(zoneRateID);
        ratePlanPeriodImpl.setUsageSectionCode(usageSectionCode);
        ratePlanPeriodImpl.setCheckForCredit(checkForCredit);
        if (minuteRatioQuery == null)
        {
            ratePlanPeriodImpl.setMinuteRatioQuery("");
        }
        else
        {
            ratePlanPeriodImpl.setMinuteRatioQuery(minuteRatioQuery);
        }
        if (transferRatioQuery == null)
        {
            ratePlanPeriodImpl.setTransferRatioQuery("");
        }
        else
        {
            ratePlanPeriodImpl.setTransferRatioQuery(transferRatioQuery);
        }
        ratePlanPeriodImpl.setPolicyIndex(policyIndex);
        if (bankDeduction == null)
        {
            ratePlanPeriodImpl.setBankDeduction("");
        }
        else
        {
            ratePlanPeriodImpl.setBankDeduction(bankDeduction);
        }
        ratePlanPeriodImpl.setEndTime(endTime);
        if (banksToDeduct == null)
        {
            ratePlanPeriodImpl.setBanksToDeduct("");
        }
        else
        {
            ratePlanPeriodImpl.setBanksToDeduct(banksToDeduct);
        }
        ratePlanPeriodImpl.setRateDisplayUnit(rateDisplayUnit);
        ratePlanPeriodImpl.setRate(rate);
        if (rateQuery == null)
        {
            ratePlanPeriodImpl.setRateQuery("");
        }
        else
        {
            ratePlanPeriodImpl.setRateQuery(rateQuery);
        }
        ratePlanPeriodImpl.setRatespecifiedas(ratespecifiedas);
        ratePlanPeriodImpl.setPulseUnit(pulseUnit);
        ratePlanPeriodImpl.setEnablePulseRating(enablePulseRating);
        ratePlanPeriodImpl.setRatePlanPeriodIndex(ratePlanPeriodIndex);
        ratePlanPeriodImpl.resetOriginalValues();
        return ratePlanPeriodImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ratePlanIndex = objectInput.readInt();
        daysInWeek = objectInput.readInt();
        startTime = objectInput.readInt();
        holidayPolicyIndex = objectInput.readInt();
        minuteRatio = objectInput.readFloat();
        timeDeduct = objectInput.readInt();
        transferRatio = objectInput.readFloat();
        transferDeduct = objectInput.readInt();
        maxSessLength = objectInput.readInt();
        zoneRateID = objectInput.readInt();
        usageSectionCode = objectInput.readInt();
        checkForCredit = objectInput.readBoolean();
        minuteRatioQuery = objectInput.readUTF();
        transferRatioQuery = objectInput.readUTF();
        policyIndex = objectInput.readLong();
        bankDeduction = objectInput.readUTF();
        endTime = objectInput.readInt();
        banksToDeduct = objectInput.readUTF();
        rateDisplayUnit = objectInput.readInt();
        rate = objectInput.readDouble();
        rateQuery = objectInput.readUTF();
        ratespecifiedas = objectInput.readInt();
        pulseUnit = objectInput.readInt();
        enablePulseRating = objectInput.readInt();
        ratePlanPeriodIndex = objectInput.readInt();
        ratePlanPeriodPK = new RatePlanPeriodPK(ratePlanIndex, daysInWeek, startTime, holidayPolicyIndex);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeInt(ratePlanIndex);
        objectOutput.writeInt(daysInWeek);
        objectOutput.writeInt(startTime);
        objectOutput.writeInt(holidayPolicyIndex);
        objectOutput.writeFloat(minuteRatio);
        objectOutput.writeInt(timeDeduct);
        objectOutput.writeFloat(transferRatio);
        objectOutput.writeInt(transferDeduct);
        objectOutput.writeInt(maxSessLength);
        objectOutput.writeInt(zoneRateID);
        objectOutput.writeInt(usageSectionCode);
        objectOutput.writeBoolean(checkForCredit);
        if (minuteRatioQuery == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(minuteRatioQuery);
        }
        if (transferRatioQuery == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferRatioQuery);
        }
        objectOutput.writeLong(policyIndex);
        if (bankDeduction == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankDeduction);
        }
        objectOutput.writeInt(endTime);
        if (banksToDeduct == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(banksToDeduct);
        }
        objectOutput.writeInt(rateDisplayUnit);
        objectOutput.writeDouble(rate);
        if (rateQuery == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rateQuery);
        }
        objectOutput.writeInt(ratespecifiedas);
        objectOutput.writeInt(pulseUnit);
        objectOutput.writeInt(enablePulseRating);
        objectOutput.writeInt(ratePlanPeriodIndex);
    }

    public long companyId;
    public int ratePlanIndex;
    public int daysInWeek;
    public int startTime;
    public int holidayPolicyIndex;
    public float minuteRatio;
    public int timeDeduct;
    public float transferRatio;
    public int transferDeduct;
    public int maxSessLength;
    public int zoneRateID;
    public int usageSectionCode;
    public boolean checkForCredit;
    public String minuteRatioQuery;
    public String transferRatioQuery;
    public long policyIndex;
    public String bankDeduction;
    public int endTime;
    public String banksToDeduct;
    public int rateDisplayUnit;
    public double rate;
    public String rateQuery;
    public int ratespecifiedas;
    public int pulseUnit;
    public int enablePulseRating;
    public int ratePlanPeriodIndex;
    public transient RatePlanPeriodPK ratePlanPeriodPK;
}