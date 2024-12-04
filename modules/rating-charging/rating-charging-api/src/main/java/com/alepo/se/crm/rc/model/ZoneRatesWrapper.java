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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ZoneRates}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRates
 * @generated
 */
public class ZoneRatesWrapper extends BaseModelWrapper<ZoneRates> implements ModelWrapper<ZoneRates>, ZoneRates
{

    public ZoneRatesWrapper(ZoneRates zoneRates)
    {
        super(zoneRates);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("zoneRateID", getZoneRateID());
        attributes.put("numberPrefix", getNumberPrefix());
        attributes.put("connectFee", getConnectFee());
        attributes.put("firstUnitSec", getFirstUnitSec());
        attributes.put("nextUnitSec", getNextUnitSec());
        attributes.put("perMinFeeFirstUnit", getPerMinFeeFirstUnit());
        attributes.put("perMinFeeNextUnit", getPerMinFeeNextUnit());
        attributes.put("countryCode", getCountryCode());
        attributes.put("area", getArea());
        attributes.put("routeHints", getRouteHints());
        attributes.put("blockNumberPrefix", isBlockNumberPrefix());
        attributes.put("timeBillingMetaGroupIndex", getTimeBillingMetaGroupIndex());
        attributes.put("destinationBanks", getDestinationBanks());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long zoneRateID = (Long) attributes.get("zoneRateID");
        if (zoneRateID != null)
        {
            setZoneRateID(zoneRateID);
        }
        String numberPrefix = (String) attributes.get("numberPrefix");
        if (numberPrefix != null)
        {
            setNumberPrefix(numberPrefix);
        }
        Float connectFee = (Float) attributes.get("connectFee");
        if (connectFee != null)
        {
            setConnectFee(connectFee);
        }
        Integer firstUnitSec = (Integer) attributes.get("firstUnitSec");
        if (firstUnitSec != null)
        {
            setFirstUnitSec(firstUnitSec);
        }
        Integer nextUnitSec = (Integer) attributes.get("nextUnitSec");
        if (nextUnitSec != null)
        {
            setNextUnitSec(nextUnitSec);
        }
        Float perMinFeeFirstUnit = (Float) attributes.get("perMinFeeFirstUnit");
        if (perMinFeeFirstUnit != null)
        {
            setPerMinFeeFirstUnit(perMinFeeFirstUnit);
        }
        Float perMinFeeNextUnit = (Float) attributes.get("perMinFeeNextUnit");
        if (perMinFeeNextUnit != null)
        {
            setPerMinFeeNextUnit(perMinFeeNextUnit);
        }
        String countryCode = (String) attributes.get("countryCode");
        if (countryCode != null)
        {
            setCountryCode(countryCode);
        }
        String area = (String) attributes.get("area");
        if (area != null)
        {
            setArea(area);
        }
        String routeHints = (String) attributes.get("routeHints");
        if (routeHints != null)
        {
            setRouteHints(routeHints);
        }
        Boolean blockNumberPrefix = (Boolean) attributes.get("blockNumberPrefix");
        if (blockNumberPrefix != null)
        {
            setBlockNumberPrefix(blockNumberPrefix);
        }
        Integer timeBillingMetaGroupIndex = (Integer) attributes.get("timeBillingMetaGroupIndex");
        if (timeBillingMetaGroupIndex != null)
        {
            setTimeBillingMetaGroupIndex(timeBillingMetaGroupIndex);
        }
        String destinationBanks = (String) attributes.get("destinationBanks");
        if (destinationBanks != null)
        {
            setDestinationBanks(destinationBanks);
        }
    }


    /**
     * Returns the area of this zone rates.
     *
     * @return the area of this zone rates
     */
    @Override
    public String getArea()
    {
        return model.getArea();
    }


    /**
     * Returns the block number prefix of this zone rates.
     *
     * @return the block number prefix of this zone rates
     */
    @Override
    public boolean getBlockNumberPrefix()
    {
        return model.getBlockNumberPrefix();
    }


    /**
     * Returns the company ID of this zone rates.
     *
     * @return the company ID of this zone rates
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the connect fee of this zone rates.
     *
     * @return the connect fee of this zone rates
     */
    @Override
    public float getConnectFee()
    {
        return model.getConnectFee();
    }


    /**
     * Returns the country code of this zone rates.
     *
     * @return the country code of this zone rates
     */
    @Override
    public String getCountryCode()
    {
        return model.getCountryCode();
    }


    /**
     * Returns the destination banks of this zone rates.
     *
     * @return the destination banks of this zone rates
     */
    @Override
    public String getDestinationBanks()
    {
        return model.getDestinationBanks();
    }


    /**
     * Returns the first unit sec of this zone rates.
     *
     * @return the first unit sec of this zone rates
     */
    @Override
    public int getFirstUnitSec()
    {
        return model.getFirstUnitSec();
    }


    /**
     * Returns the next unit sec of this zone rates.
     *
     * @return the next unit sec of this zone rates
     */
    @Override
    public int getNextUnitSec()
    {
        return model.getNextUnitSec();
    }


    /**
     * Returns the number prefix of this zone rates.
     *
     * @return the number prefix of this zone rates
     */
    @Override
    public String getNumberPrefix()
    {
        return model.getNumberPrefix();
    }


    /**
     * Returns the per min fee first unit of this zone rates.
     *
     * @return the per min fee first unit of this zone rates
     */
    @Override
    public float getPerMinFeeFirstUnit()
    {
        return model.getPerMinFeeFirstUnit();
    }


    /**
     * Returns the per min fee next unit of this zone rates.
     *
     * @return the per min fee next unit of this zone rates
     */
    @Override
    public float getPerMinFeeNextUnit()
    {
        return model.getPerMinFeeNextUnit();
    }


    /**
     * Returns the primary key of this zone rates.
     *
     * @return the primary key of this zone rates
     */
    @Override
    public com.alepo.se.crm.rc.service.persistence.ZoneRatesPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the route hints of this zone rates.
     *
     * @return the route hints of this zone rates
     */
    @Override
    public String getRouteHints()
    {
        return model.getRouteHints();
    }


    /**
     * Returns the time billing meta group index of this zone rates.
     *
     * @return the time billing meta group index of this zone rates
     */
    @Override
    public int getTimeBillingMetaGroupIndex()
    {
        return model.getTimeBillingMetaGroupIndex();
    }


    /**
     * Returns the zone rate ID of this zone rates.
     *
     * @return the zone rate ID of this zone rates
     */
    @Override
    public long getZoneRateID()
    {
        return model.getZoneRateID();
    }


    /**
     * Returns <code>true</code> if this zone rates is block number prefix.
     *
     * @return <code>true</code> if this zone rates is block number prefix;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isBlockNumberPrefix()
    {
        return model.isBlockNumberPrefix();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the area of this zone rates.
     *
     * @param area the area of this zone rates
     */
    @Override
    public void setArea(String area)
    {
        model.setArea(area);
    }


    /**
     * Sets whether this zone rates is block number prefix.
     *
     * @param blockNumberPrefix the block number prefix of this zone rates
     */
    @Override
    public void setBlockNumberPrefix(boolean blockNumberPrefix)
    {
        model.setBlockNumberPrefix(blockNumberPrefix);
    }


    /**
     * Sets the company ID of this zone rates.
     *
     * @param companyId the company ID of this zone rates
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the connect fee of this zone rates.
     *
     * @param connectFee the connect fee of this zone rates
     */
    @Override
    public void setConnectFee(float connectFee)
    {
        model.setConnectFee(connectFee);
    }


    /**
     * Sets the country code of this zone rates.
     *
     * @param countryCode the country code of this zone rates
     */
    @Override
    public void setCountryCode(String countryCode)
    {
        model.setCountryCode(countryCode);
    }


    /**
     * Sets the destination banks of this zone rates.
     *
     * @param destinationBanks the destination banks of this zone rates
     */
    @Override
    public void setDestinationBanks(String destinationBanks)
    {
        model.setDestinationBanks(destinationBanks);
    }


    /**
     * Sets the first unit sec of this zone rates.
     *
     * @param firstUnitSec the first unit sec of this zone rates
     */
    @Override
    public void setFirstUnitSec(int firstUnitSec)
    {
        model.setFirstUnitSec(firstUnitSec);
    }


    /**
     * Sets the next unit sec of this zone rates.
     *
     * @param nextUnitSec the next unit sec of this zone rates
     */
    @Override
    public void setNextUnitSec(int nextUnitSec)
    {
        model.setNextUnitSec(nextUnitSec);
    }


    /**
     * Sets the number prefix of this zone rates.
     *
     * @param numberPrefix the number prefix of this zone rates
     */
    @Override
    public void setNumberPrefix(String numberPrefix)
    {
        model.setNumberPrefix(numberPrefix);
    }


    /**
     * Sets the per min fee first unit of this zone rates.
     *
     * @param perMinFeeFirstUnit the per min fee first unit of this zone rates
     */
    @Override
    public void setPerMinFeeFirstUnit(float perMinFeeFirstUnit)
    {
        model.setPerMinFeeFirstUnit(perMinFeeFirstUnit);
    }


    /**
     * Sets the per min fee next unit of this zone rates.
     *
     * @param perMinFeeNextUnit the per min fee next unit of this zone rates
     */
    @Override
    public void setPerMinFeeNextUnit(float perMinFeeNextUnit)
    {
        model.setPerMinFeeNextUnit(perMinFeeNextUnit);
    }


    /**
     * Sets the primary key of this zone rates.
     *
     * @param primaryKey the primary key of this zone rates
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.rc.service.persistence.ZoneRatesPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the route hints of this zone rates.
     *
     * @param routeHints the route hints of this zone rates
     */
    @Override
    public void setRouteHints(String routeHints)
    {
        model.setRouteHints(routeHints);
    }


    /**
     * Sets the time billing meta group index of this zone rates.
     *
     * @param timeBillingMetaGroupIndex the time billing meta group index of this zone
     *            rates
     */
    @Override
    public void setTimeBillingMetaGroupIndex(int timeBillingMetaGroupIndex)
    {
        model.setTimeBillingMetaGroupIndex(timeBillingMetaGroupIndex);
    }


    /**
     * Sets the zone rate ID of this zone rates.
     *
     * @param zoneRateID the zone rate ID of this zone rates
     */
    @Override
    public void setZoneRateID(long zoneRateID)
    {
        model.setZoneRateID(zoneRateID);
    }


    @Override
    protected ZoneRatesWrapper wrap(ZoneRates zoneRates)
    {
        return new ZoneRatesWrapper(zoneRates);
    }
}