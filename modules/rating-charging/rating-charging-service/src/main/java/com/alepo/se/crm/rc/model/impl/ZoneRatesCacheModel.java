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

import com.alepo.se.crm.rc.model.ZoneRates;
import com.alepo.se.crm.rc.service.persistence.ZoneRatesPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ZoneRates in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ZoneRatesCacheModel implements CacheModel<ZoneRates>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ZoneRatesCacheModel))
        {
            return false;
        }
        ZoneRatesCacheModel zoneRatesCacheModel = (ZoneRatesCacheModel) object;
        if (zoneRatesPK.equals(zoneRatesCacheModel.zoneRatesPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, zoneRatesPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", zoneRateID=");
        sb.append(zoneRateID);
        sb.append(", numberPrefix=");
        sb.append(numberPrefix);
        sb.append(", connectFee=");
        sb.append(connectFee);
        sb.append(", firstUnitSec=");
        sb.append(firstUnitSec);
        sb.append(", nextUnitSec=");
        sb.append(nextUnitSec);
        sb.append(", perMinFeeFirstUnit=");
        sb.append(perMinFeeFirstUnit);
        sb.append(", perMinFeeNextUnit=");
        sb.append(perMinFeeNextUnit);
        sb.append(", countryCode=");
        sb.append(countryCode);
        sb.append(", area=");
        sb.append(area);
        sb.append(", routeHints=");
        sb.append(routeHints);
        sb.append(", blockNumberPrefix=");
        sb.append(blockNumberPrefix);
        sb.append(", timeBillingMetaGroupIndex=");
        sb.append(timeBillingMetaGroupIndex);
        sb.append(", destinationBanks=");
        sb.append(destinationBanks);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ZoneRates toEntityModel()
    {
        ZoneRatesImpl zoneRatesImpl = new ZoneRatesImpl();
        zoneRatesImpl.setCompanyId(companyId);
        zoneRatesImpl.setZoneRateID(zoneRateID);
        if (numberPrefix == null)
        {
            zoneRatesImpl.setNumberPrefix("");
        }
        else
        {
            zoneRatesImpl.setNumberPrefix(numberPrefix);
        }
        zoneRatesImpl.setConnectFee(connectFee);
        zoneRatesImpl.setFirstUnitSec(firstUnitSec);
        zoneRatesImpl.setNextUnitSec(nextUnitSec);
        zoneRatesImpl.setPerMinFeeFirstUnit(perMinFeeFirstUnit);
        zoneRatesImpl.setPerMinFeeNextUnit(perMinFeeNextUnit);
        if (countryCode == null)
        {
            zoneRatesImpl.setCountryCode("");
        }
        else
        {
            zoneRatesImpl.setCountryCode(countryCode);
        }
        if (area == null)
        {
            zoneRatesImpl.setArea("");
        }
        else
        {
            zoneRatesImpl.setArea(area);
        }
        if (routeHints == null)
        {
            zoneRatesImpl.setRouteHints("");
        }
        else
        {
            zoneRatesImpl.setRouteHints(routeHints);
        }
        zoneRatesImpl.setBlockNumberPrefix(blockNumberPrefix);
        zoneRatesImpl.setTimeBillingMetaGroupIndex(timeBillingMetaGroupIndex);
        if (destinationBanks == null)
        {
            zoneRatesImpl.setDestinationBanks("");
        }
        else
        {
            zoneRatesImpl.setDestinationBanks(destinationBanks);
        }
        zoneRatesImpl.resetOriginalValues();
        return zoneRatesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        zoneRateID = objectInput.readLong();
        numberPrefix = objectInput.readUTF();
        connectFee = objectInput.readFloat();
        firstUnitSec = objectInput.readInt();
        nextUnitSec = objectInput.readInt();
        perMinFeeFirstUnit = objectInput.readFloat();
        perMinFeeNextUnit = objectInput.readFloat();
        countryCode = objectInput.readUTF();
        area = objectInput.readUTF();
        routeHints = objectInput.readUTF();
        blockNumberPrefix = objectInput.readBoolean();
        timeBillingMetaGroupIndex = objectInput.readInt();
        destinationBanks = objectInput.readUTF();
        zoneRatesPK = new ZoneRatesPK(zoneRateID, numberPrefix);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(zoneRateID);
        if (numberPrefix == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(numberPrefix);
        }
        objectOutput.writeFloat(connectFee);
        objectOutput.writeInt(firstUnitSec);
        objectOutput.writeInt(nextUnitSec);
        objectOutput.writeFloat(perMinFeeFirstUnit);
        objectOutput.writeFloat(perMinFeeNextUnit);
        if (countryCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(countryCode);
        }
        if (area == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(area);
        }
        if (routeHints == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(routeHints);
        }
        objectOutput.writeBoolean(blockNumberPrefix);
        objectOutput.writeInt(timeBillingMetaGroupIndex);
        if (destinationBanks == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(destinationBanks);
        }
    }

    public long companyId;
    public long zoneRateID;
    public String numberPrefix;
    public float connectFee;
    public int firstUnitSec;
    public int nextUnitSec;
    public float perMinFeeFirstUnit;
    public float perMinFeeNextUnit;
    public String countryCode;
    public String area;
    public String routeHints;
    public boolean blockNumberPrefix;
    public int timeBillingMetaGroupIndex;
    public String destinationBanks;
    public transient ZoneRatesPK zoneRatesPK;
}