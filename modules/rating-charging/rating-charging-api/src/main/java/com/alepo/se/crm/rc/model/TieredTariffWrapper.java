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
 * This class is a wrapper for {@link TieredTariff}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariff
 * @generated
 */
public class TieredTariffWrapper extends BaseModelWrapper<TieredTariff> implements ModelWrapper<TieredTariff>, TieredTariff
{

    public TieredTariffWrapper(TieredTariff tieredTariff)
    {
        super(tieredTariff);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("tieredTariffIndex", getTieredTariffIndex());
        attributes.put("tieredTariffPolicyIndex", getTieredTariffPolicyIndex());
        attributes.put("timeOnline", getTimeOnline());
        attributes.put("tier", getTier());
        attributes.put("tierUnit", getTierUnit());
        attributes.put("ratePlanIndex", getRatePlanIndex());
        attributes.put("fixedCharge", getFixedCharge());
        attributes.put("bankForFixedCharge", getBankForFixedCharge());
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
        Long tieredTariffIndex = (Long) attributes.get("tieredTariffIndex");
        if (tieredTariffIndex != null)
        {
            setTieredTariffIndex(tieredTariffIndex);
        }
        Integer tieredTariffPolicyIndex = (Integer) attributes.get("tieredTariffPolicyIndex");
        if (tieredTariffPolicyIndex != null)
        {
            setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
        }
        Integer timeOnline = (Integer) attributes.get("timeOnline");
        if (timeOnline != null)
        {
            setTimeOnline(timeOnline);
        }
        Double tier = (Double) attributes.get("tier");
        if (tier != null)
        {
            setTier(tier);
        }
        Integer tierUnit = (Integer) attributes.get("tierUnit");
        if (tierUnit != null)
        {
            setTierUnit(tierUnit);
        }
        Integer ratePlanIndex = (Integer) attributes.get("ratePlanIndex");
        if (ratePlanIndex != null)
        {
            setRatePlanIndex(ratePlanIndex);
        }
        Double fixedCharge = (Double) attributes.get("fixedCharge");
        if (fixedCharge != null)
        {
            setFixedCharge(fixedCharge);
        }
        Integer bankForFixedCharge = (Integer) attributes.get("bankForFixedCharge");
        if (bankForFixedCharge != null)
        {
            setBankForFixedCharge(bankForFixedCharge);
        }
    }


    /**
     * Returns the bank for fixed charge of this tiered tariff.
     *
     * @return the bank for fixed charge of this tiered tariff
     */
    @Override
    public int getBankForFixedCharge()
    {
        return model.getBankForFixedCharge();
    }


    /**
     * Returns the company ID of this tiered tariff.
     *
     * @return the company ID of this tiered tariff
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the fixed charge of this tiered tariff.
     *
     * @return the fixed charge of this tiered tariff
     */
    @Override
    public double getFixedCharge()
    {
        return model.getFixedCharge();
    }


    /**
     * Returns the primary key of this tiered tariff.
     *
     * @return the primary key of this tiered tariff
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rate plan index of this tiered tariff.
     *
     * @return the rate plan index of this tiered tariff
     */
    @Override
    public int getRatePlanIndex()
    {
        return model.getRatePlanIndex();
    }


    /**
     * Returns the tier of this tiered tariff.
     *
     * @return the tier of this tiered tariff
     */
    @Override
    public double getTier()
    {
        return model.getTier();
    }


    /**
     * Returns the tiered tariff index of this tiered tariff.
     *
     * @return the tiered tariff index of this tiered tariff
     */
    @Override
    public long getTieredTariffIndex()
    {
        return model.getTieredTariffIndex();
    }


    /**
     * Returns the tiered tariff policy index of this tiered tariff.
     *
     * @return the tiered tariff policy index of this tiered tariff
     */
    @Override
    public int getTieredTariffPolicyIndex()
    {
        return model.getTieredTariffPolicyIndex();
    }


    /**
     * Returns the tier unit of this tiered tariff.
     *
     * @return the tier unit of this tiered tariff
     */
    @Override
    public int getTierUnit()
    {
        return model.getTierUnit();
    }


    /**
     * Returns the time online of this tiered tariff.
     *
     * @return the time online of this tiered tariff
     */
    @Override
    public int getTimeOnline()
    {
        return model.getTimeOnline();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank for fixed charge of this tiered tariff.
     *
     * @param bankForFixedCharge the bank for fixed charge of this tiered tariff
     */
    @Override
    public void setBankForFixedCharge(int bankForFixedCharge)
    {
        model.setBankForFixedCharge(bankForFixedCharge);
    }


    /**
     * Sets the company ID of this tiered tariff.
     *
     * @param companyId the company ID of this tiered tariff
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the fixed charge of this tiered tariff.
     *
     * @param fixedCharge the fixed charge of this tiered tariff
     */
    @Override
    public void setFixedCharge(double fixedCharge)
    {
        model.setFixedCharge(fixedCharge);
    }


    /**
     * Sets the primary key of this tiered tariff.
     *
     * @param primaryKey the primary key of this tiered tariff
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rate plan index of this tiered tariff.
     *
     * @param ratePlanIndex the rate plan index of this tiered tariff
     */
    @Override
    public void setRatePlanIndex(int ratePlanIndex)
    {
        model.setRatePlanIndex(ratePlanIndex);
    }


    /**
     * Sets the tier of this tiered tariff.
     *
     * @param tier the tier of this tiered tariff
     */
    @Override
    public void setTier(double tier)
    {
        model.setTier(tier);
    }


    /**
     * Sets the tiered tariff index of this tiered tariff.
     *
     * @param tieredTariffIndex the tiered tariff index of this tiered tariff
     */
    @Override
    public void setTieredTariffIndex(long tieredTariffIndex)
    {
        model.setTieredTariffIndex(tieredTariffIndex);
    }


    /**
     * Sets the tiered tariff policy index of this tiered tariff.
     *
     * @param tieredTariffPolicyIndex the tiered tariff policy index of this tiered tariff
     */
    @Override
    public void setTieredTariffPolicyIndex(int tieredTariffPolicyIndex)
    {
        model.setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
    }


    /**
     * Sets the tier unit of this tiered tariff.
     *
     * @param tierUnit the tier unit of this tiered tariff
     */
    @Override
    public void setTierUnit(int tierUnit)
    {
        model.setTierUnit(tierUnit);
    }


    /**
     * Sets the time online of this tiered tariff.
     *
     * @param timeOnline the time online of this tiered tariff
     */
    @Override
    public void setTimeOnline(int timeOnline)
    {
        model.setTimeOnline(timeOnline);
    }


    @Override
    protected TieredTariffWrapper wrap(TieredTariff tieredTariff)
    {
        return new TieredTariffWrapper(tieredTariff);
    }
}