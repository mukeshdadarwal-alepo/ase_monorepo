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
 * This class is a wrapper for {@link RatePlanPeriod}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriod
 * @generated
 */
public class RatePlanPeriodWrapper extends BaseModelWrapper<RatePlanPeriod> implements ModelWrapper<RatePlanPeriod>, RatePlanPeriod
{

    public RatePlanPeriodWrapper(RatePlanPeriod ratePlanPeriod)
    {
        super(ratePlanPeriod);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ratePlanIndex", getRatePlanIndex());
        attributes.put("daysInWeek", getDaysInWeek());
        attributes.put("startTime", getStartTime());
        attributes.put("holidayPolicyIndex", getHolidayPolicyIndex());
        attributes.put("minuteRatio", getMinuteRatio());
        attributes.put("timeDeduct", getTimeDeduct());
        attributes.put("transferRatio", getTransferRatio());
        attributes.put("transferDeduct", getTransferDeduct());
        attributes.put("maxSessLength", getMaxSessLength());
        attributes.put("zoneRateID", getZoneRateID());
        attributes.put("usageSectionCode", getUsageSectionCode());
        attributes.put("checkForCredit", isCheckForCredit());
        attributes.put("minuteRatioQuery", getMinuteRatioQuery());
        attributes.put("transferRatioQuery", getTransferRatioQuery());
        attributes.put("policyIndex", getPolicyIndex());
        attributes.put("bankDeduction", getBankDeduction());
        attributes.put("endTime", getEndTime());
        attributes.put("banksToDeduct", getBanksToDeduct());
        attributes.put("rateDisplayUnit", getRateDisplayUnit());
        attributes.put("rate", getRate());
        attributes.put("rateQuery", getRateQuery());
        attributes.put("ratespecifiedas", getRatespecifiedas());
        attributes.put("pulseUnit", getPulseUnit());
        attributes.put("enablePulseRating", getEnablePulseRating());
        attributes.put("ratePlanPeriodIndex", getRatePlanPeriodIndex());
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
        Integer ratePlanIndex = (Integer) attributes.get("ratePlanIndex");
        if (ratePlanIndex != null)
        {
            setRatePlanIndex(ratePlanIndex);
        }
        Integer daysInWeek = (Integer) attributes.get("daysInWeek");
        if (daysInWeek != null)
        {
            setDaysInWeek(daysInWeek);
        }
        Integer startTime = (Integer) attributes.get("startTime");
        if (startTime != null)
        {
            setStartTime(startTime);
        }
        Integer holidayPolicyIndex = (Integer) attributes.get("holidayPolicyIndex");
        if (holidayPolicyIndex != null)
        {
            setHolidayPolicyIndex(holidayPolicyIndex);
        }
        Float minuteRatio = (Float) attributes.get("minuteRatio");
        if (minuteRatio != null)
        {
            setMinuteRatio(minuteRatio);
        }
        Integer timeDeduct = (Integer) attributes.get("timeDeduct");
        if (timeDeduct != null)
        {
            setTimeDeduct(timeDeduct);
        }
        Float transferRatio = (Float) attributes.get("transferRatio");
        if (transferRatio != null)
        {
            setTransferRatio(transferRatio);
        }
        Integer transferDeduct = (Integer) attributes.get("transferDeduct");
        if (transferDeduct != null)
        {
            setTransferDeduct(transferDeduct);
        }
        Integer maxSessLength = (Integer) attributes.get("maxSessLength");
        if (maxSessLength != null)
        {
            setMaxSessLength(maxSessLength);
        }
        Integer zoneRateID = (Integer) attributes.get("zoneRateID");
        if (zoneRateID != null)
        {
            setZoneRateID(zoneRateID);
        }
        Integer usageSectionCode = (Integer) attributes.get("usageSectionCode");
        if (usageSectionCode != null)
        {
            setUsageSectionCode(usageSectionCode);
        }
        Boolean checkForCredit = (Boolean) attributes.get("checkForCredit");
        if (checkForCredit != null)
        {
            setCheckForCredit(checkForCredit);
        }
        String minuteRatioQuery = (String) attributes.get("minuteRatioQuery");
        if (minuteRatioQuery != null)
        {
            setMinuteRatioQuery(minuteRatioQuery);
        }
        String transferRatioQuery = (String) attributes.get("transferRatioQuery");
        if (transferRatioQuery != null)
        {
            setTransferRatioQuery(transferRatioQuery);
        }
        Long policyIndex = (Long) attributes.get("policyIndex");
        if (policyIndex != null)
        {
            setPolicyIndex(policyIndex);
        }
        String bankDeduction = (String) attributes.get("bankDeduction");
        if (bankDeduction != null)
        {
            setBankDeduction(bankDeduction);
        }
        Integer endTime = (Integer) attributes.get("endTime");
        if (endTime != null)
        {
            setEndTime(endTime);
        }
        String banksToDeduct = (String) attributes.get("banksToDeduct");
        if (banksToDeduct != null)
        {
            setBanksToDeduct(banksToDeduct);
        }
        Integer rateDisplayUnit = (Integer) attributes.get("rateDisplayUnit");
        if (rateDisplayUnit != null)
        {
            setRateDisplayUnit(rateDisplayUnit);
        }
        Double rate = (Double) attributes.get("rate");
        if (rate != null)
        {
            setRate(rate);
        }
        String rateQuery = (String) attributes.get("rateQuery");
        if (rateQuery != null)
        {
            setRateQuery(rateQuery);
        }
        Integer ratespecifiedas = (Integer) attributes.get("ratespecifiedas");
        if (ratespecifiedas != null)
        {
            setRatespecifiedas(ratespecifiedas);
        }
        Integer pulseUnit = (Integer) attributes.get("pulseUnit");
        if (pulseUnit != null)
        {
            setPulseUnit(pulseUnit);
        }
        Integer enablePulseRating = (Integer) attributes.get("enablePulseRating");
        if (enablePulseRating != null)
        {
            setEnablePulseRating(enablePulseRating);
        }
        Integer ratePlanPeriodIndex = (Integer) attributes.get("ratePlanPeriodIndex");
        if (ratePlanPeriodIndex != null)
        {
            setRatePlanPeriodIndex(ratePlanPeriodIndex);
        }
    }


    /**
     * Returns the bank deduction of this rate plan period.
     *
     * @return the bank deduction of this rate plan period
     */
    @Override
    public String getBankDeduction()
    {
        return model.getBankDeduction();
    }


    /**
     * Returns the banks to deduct of this rate plan period.
     *
     * @return the banks to deduct of this rate plan period
     */
    @Override
    public String getBanksToDeduct()
    {
        return model.getBanksToDeduct();
    }


    /**
     * Returns the check for credit of this rate plan period.
     *
     * @return the check for credit of this rate plan period
     */
    @Override
    public boolean getCheckForCredit()
    {
        return model.getCheckForCredit();
    }


    /**
     * Returns the company ID of this rate plan period.
     *
     * @return the company ID of this rate plan period
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the days in week of this rate plan period.
     *
     * @return the days in week of this rate plan period
     */
    @Override
    public int getDaysInWeek()
    {
        return model.getDaysInWeek();
    }


    /**
     * Returns the enable pulse rating of this rate plan period.
     *
     * @return the enable pulse rating of this rate plan period
     */
    @Override
    public int getEnablePulseRating()
    {
        return model.getEnablePulseRating();
    }


    /**
     * Returns the end time of this rate plan period.
     *
     * @return the end time of this rate plan period
     */
    @Override
    public int getEndTime()
    {
        return model.getEndTime();
    }


    /**
     * Returns the holiday policy index of this rate plan period.
     *
     * @return the holiday policy index of this rate plan period
     */
    @Override
    public int getHolidayPolicyIndex()
    {
        return model.getHolidayPolicyIndex();
    }


    /**
     * Returns the max sess length of this rate plan period.
     *
     * @return the max sess length of this rate plan period
     */
    @Override
    public int getMaxSessLength()
    {
        return model.getMaxSessLength();
    }


    /**
     * Returns the minute ratio of this rate plan period.
     *
     * @return the minute ratio of this rate plan period
     */
    @Override
    public float getMinuteRatio()
    {
        return model.getMinuteRatio();
    }


    /**
     * Returns the minute ratio query of this rate plan period.
     *
     * @return the minute ratio query of this rate plan period
     */
    @Override
    public String getMinuteRatioQuery()
    {
        return model.getMinuteRatioQuery();
    }


    /**
     * Returns the policy index of this rate plan period.
     *
     * @return the policy index of this rate plan period
     */
    @Override
    public long getPolicyIndex()
    {
        return model.getPolicyIndex();
    }


    /**
     * Returns the primary key of this rate plan period.
     *
     * @return the primary key of this rate plan period
     */
    @Override
    public com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the pulse unit of this rate plan period.
     *
     * @return the pulse unit of this rate plan period
     */
    @Override
    public int getPulseUnit()
    {
        return model.getPulseUnit();
    }


    /**
     * Returns the rate of this rate plan period.
     *
     * @return the rate of this rate plan period
     */
    @Override
    public double getRate()
    {
        return model.getRate();
    }


    /**
     * Returns the rate display unit of this rate plan period.
     *
     * @return the rate display unit of this rate plan period
     */
    @Override
    public int getRateDisplayUnit()
    {
        return model.getRateDisplayUnit();
    }


    /**
     * Returns the rate plan index of this rate plan period.
     *
     * @return the rate plan index of this rate plan period
     */
    @Override
    public int getRatePlanIndex()
    {
        return model.getRatePlanIndex();
    }


    /**
     * Returns the rate plan period index of this rate plan period.
     *
     * @return the rate plan period index of this rate plan period
     */
    @Override
    public int getRatePlanPeriodIndex()
    {
        return model.getRatePlanPeriodIndex();
    }


    /**
     * Returns the rate query of this rate plan period.
     *
     * @return the rate query of this rate plan period
     */
    @Override
    public String getRateQuery()
    {
        return model.getRateQuery();
    }


    /**
     * Returns the ratespecifiedas of this rate plan period.
     *
     * @return the ratespecifiedas of this rate plan period
     */
    @Override
    public int getRatespecifiedas()
    {
        return model.getRatespecifiedas();
    }


    /**
     * Returns the start time of this rate plan period.
     *
     * @return the start time of this rate plan period
     */
    @Override
    public int getStartTime()
    {
        return model.getStartTime();
    }


    /**
     * Returns the time deduct of this rate plan period.
     *
     * @return the time deduct of this rate plan period
     */
    @Override
    public int getTimeDeduct()
    {
        return model.getTimeDeduct();
    }


    /**
     * Returns the transfer deduct of this rate plan period.
     *
     * @return the transfer deduct of this rate plan period
     */
    @Override
    public int getTransferDeduct()
    {
        return model.getTransferDeduct();
    }


    /**
     * Returns the transfer ratio of this rate plan period.
     *
     * @return the transfer ratio of this rate plan period
     */
    @Override
    public float getTransferRatio()
    {
        return model.getTransferRatio();
    }


    /**
     * Returns the transfer ratio query of this rate plan period.
     *
     * @return the transfer ratio query of this rate plan period
     */
    @Override
    public String getTransferRatioQuery()
    {
        return model.getTransferRatioQuery();
    }


    /**
     * Returns the usage section code of this rate plan period.
     *
     * @return the usage section code of this rate plan period
     */
    @Override
    public int getUsageSectionCode()
    {
        return model.getUsageSectionCode();
    }


    /**
     * Returns the zone rate ID of this rate plan period.
     *
     * @return the zone rate ID of this rate plan period
     */
    @Override
    public Integer getZoneRateID()
    {
        return model.getZoneRateID();
    }


    /**
     * Returns <code>true</code> if this rate plan period is check for credit.
     *
     * @return <code>true</code> if this rate plan period is check for credit;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isCheckForCredit()
    {
        return model.isCheckForCredit();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank deduction of this rate plan period.
     *
     * @param bankDeduction the bank deduction of this rate plan period
     */
    @Override
    public void setBankDeduction(String bankDeduction)
    {
        model.setBankDeduction(bankDeduction);
    }


    /**
     * Sets the banks to deduct of this rate plan period.
     *
     * @param banksToDeduct the banks to deduct of this rate plan period
     */
    @Override
    public void setBanksToDeduct(String banksToDeduct)
    {
        model.setBanksToDeduct(banksToDeduct);
    }


    /**
     * Sets whether this rate plan period is check for credit.
     *
     * @param checkForCredit the check for credit of this rate plan period
     */
    @Override
    public void setCheckForCredit(boolean checkForCredit)
    {
        model.setCheckForCredit(checkForCredit);
    }


    /**
     * Sets the company ID of this rate plan period.
     *
     * @param companyId the company ID of this rate plan period
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the days in week of this rate plan period.
     *
     * @param daysInWeek the days in week of this rate plan period
     */
    @Override
    public void setDaysInWeek(int daysInWeek)
    {
        model.setDaysInWeek(daysInWeek);
    }


    /**
     * Sets the enable pulse rating of this rate plan period.
     *
     * @param enablePulseRating the enable pulse rating of this rate plan period
     */
    @Override
    public void setEnablePulseRating(int enablePulseRating)
    {
        model.setEnablePulseRating(enablePulseRating);
    }


    /**
     * Sets the end time of this rate plan period.
     *
     * @param endTime the end time of this rate plan period
     */
    @Override
    public void setEndTime(int endTime)
    {
        model.setEndTime(endTime);
    }


    /**
     * Sets the holiday policy index of this rate plan period.
     *
     * @param holidayPolicyIndex the holiday policy index of this rate plan period
     */
    @Override
    public void setHolidayPolicyIndex(int holidayPolicyIndex)
    {
        model.setHolidayPolicyIndex(holidayPolicyIndex);
    }


    /**
     * Sets the max sess length of this rate plan period.
     *
     * @param maxSessLength the max sess length of this rate plan period
     */
    @Override
    public void setMaxSessLength(int maxSessLength)
    {
        model.setMaxSessLength(maxSessLength);
    }


    /**
     * Sets the minute ratio of this rate plan period.
     *
     * @param minuteRatio the minute ratio of this rate plan period
     */
    @Override
    public void setMinuteRatio(float minuteRatio)
    {
        model.setMinuteRatio(minuteRatio);
    }


    /**
     * Sets the minute ratio query of this rate plan period.
     *
     * @param minuteRatioQuery the minute ratio query of this rate plan period
     */
    @Override
    public void setMinuteRatioQuery(String minuteRatioQuery)
    {
        model.setMinuteRatioQuery(minuteRatioQuery);
    }


    /**
     * Sets the policy index of this rate plan period.
     *
     * @param policyIndex the policy index of this rate plan period
     */
    @Override
    public void setPolicyIndex(long policyIndex)
    {
        model.setPolicyIndex(policyIndex);
    }


    /**
     * Sets the primary key of this rate plan period.
     *
     * @param primaryKey the primary key of this rate plan period
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the pulse unit of this rate plan period.
     *
     * @param pulseUnit the pulse unit of this rate plan period
     */
    @Override
    public void setPulseUnit(int pulseUnit)
    {
        model.setPulseUnit(pulseUnit);
    }


    /**
     * Sets the rate of this rate plan period.
     *
     * @param rate the rate of this rate plan period
     */
    @Override
    public void setRate(double rate)
    {
        model.setRate(rate);
    }


    /**
     * Sets the rate display unit of this rate plan period.
     *
     * @param rateDisplayUnit the rate display unit of this rate plan period
     */
    @Override
    public void setRateDisplayUnit(int rateDisplayUnit)
    {
        model.setRateDisplayUnit(rateDisplayUnit);
    }


    /**
     * Sets the rate plan index of this rate plan period.
     *
     * @param ratePlanIndex the rate plan index of this rate plan period
     */
    @Override
    public void setRatePlanIndex(int ratePlanIndex)
    {
        model.setRatePlanIndex(ratePlanIndex);
    }


    /**
     * Sets the rate plan period index of this rate plan period.
     *
     * @param ratePlanPeriodIndex the rate plan period index of this rate plan period
     */
    @Override
    public void setRatePlanPeriodIndex(int ratePlanPeriodIndex)
    {
        model.setRatePlanPeriodIndex(ratePlanPeriodIndex);
    }


    /**
     * Sets the rate query of this rate plan period.
     *
     * @param rateQuery the rate query of this rate plan period
     */
    @Override
    public void setRateQuery(String rateQuery)
    {
        model.setRateQuery(rateQuery);
    }


    /**
     * Sets the ratespecifiedas of this rate plan period.
     *
     * @param ratespecifiedas the ratespecifiedas of this rate plan period
     */
    @Override
    public void setRatespecifiedas(int ratespecifiedas)
    {
        model.setRatespecifiedas(ratespecifiedas);
    }


    /**
     * Sets the start time of this rate plan period.
     *
     * @param startTime the start time of this rate plan period
     */
    @Override
    public void setStartTime(int startTime)
    {
        model.setStartTime(startTime);
    }


    /**
     * Sets the time deduct of this rate plan period.
     *
     * @param timeDeduct the time deduct of this rate plan period
     */
    @Override
    public void setTimeDeduct(int timeDeduct)
    {
        model.setTimeDeduct(timeDeduct);
    }


    /**
     * Sets the transfer deduct of this rate plan period.
     *
     * @param transferDeduct the transfer deduct of this rate plan period
     */
    @Override
    public void setTransferDeduct(int transferDeduct)
    {
        model.setTransferDeduct(transferDeduct);
    }


    /**
     * Sets the transfer ratio of this rate plan period.
     *
     * @param transferRatio the transfer ratio of this rate plan period
     */
    @Override
    public void setTransferRatio(float transferRatio)
    {
        model.setTransferRatio(transferRatio);
    }


    /**
     * Sets the transfer ratio query of this rate plan period.
     *
     * @param transferRatioQuery the transfer ratio query of this rate plan period
     */
    @Override
    public void setTransferRatioQuery(String transferRatioQuery)
    {
        model.setTransferRatioQuery(transferRatioQuery);
    }


    /**
     * Sets the usage section code of this rate plan period.
     *
     * @param usageSectionCode the usage section code of this rate plan period
     */
    @Override
    public void setUsageSectionCode(int usageSectionCode)
    {
        model.setUsageSectionCode(usageSectionCode);
    }


    /**
     * Sets the zone rate ID of this rate plan period.
     *
     * @param zoneRateID the zone rate ID of this rate plan period
     */
    @Override
    public void setZoneRateID(Integer zoneRateID)
    {
        model.setZoneRateID(zoneRateID);
    }


    @Override
    protected RatePlanPeriodWrapper wrap(RatePlanPeriod ratePlanPeriod)
    {
        return new RatePlanPeriodWrapper(ratePlanPeriod);
    }
}