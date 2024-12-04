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

import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.RatePlanPeriodServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RatePlanPeriodSoap implements Serializable
{

    public static RatePlanPeriodSoap toSoapModel(RatePlanPeriod model)
    {
        RatePlanPeriodSoap soapModel = new RatePlanPeriodSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRatePlanIndex(model.getRatePlanIndex());
        soapModel.setDaysInWeek(model.getDaysInWeek());
        soapModel.setStartTime(model.getStartTime());
        soapModel.setHolidayPolicyIndex(model.getHolidayPolicyIndex());
        soapModel.setMinuteRatio(model.getMinuteRatio());
        soapModel.setTimeDeduct(model.getTimeDeduct());
        soapModel.setTransferRatio(model.getTransferRatio());
        soapModel.setTransferDeduct(model.getTransferDeduct());
        soapModel.setMaxSessLength(model.getMaxSessLength());
        soapModel.setZoneRateID(model.getZoneRateID());
        soapModel.setUsageSectionCode(model.getUsageSectionCode());
        soapModel.setCheckForCredit(model.isCheckForCredit());
        soapModel.setMinuteRatioQuery(model.getMinuteRatioQuery());
        soapModel.setTransferRatioQuery(model.getTransferRatioQuery());
        soapModel.setPolicyIndex(model.getPolicyIndex());
        soapModel.setBankDeduction(model.getBankDeduction());
        soapModel.setEndTime(model.getEndTime());
        soapModel.setBanksToDeduct(model.getBanksToDeduct());
        soapModel.setRateDisplayUnit(model.getRateDisplayUnit());
        soapModel.setRate(model.getRate());
        soapModel.setRateQuery(model.getRateQuery());
        soapModel.setRatespecifiedas(model.getRatespecifiedas());
        soapModel.setPulseUnit(model.getPulseUnit());
        soapModel.setEnablePulseRating(model.getEnablePulseRating());
        soapModel.setRatePlanPeriodIndex(model.getRatePlanPeriodIndex());
        return soapModel;
    }


    public static RatePlanPeriodSoap[] toSoapModels(RatePlanPeriod[] models)
    {
        RatePlanPeriodSoap[] soapModels = new RatePlanPeriodSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RatePlanPeriodSoap[][] toSoapModels(RatePlanPeriod[][] models)
    {
        RatePlanPeriodSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RatePlanPeriodSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RatePlanPeriodSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RatePlanPeriodSoap[] toSoapModels(List<RatePlanPeriod> models)
    {
        List<RatePlanPeriodSoap> soapModels = new ArrayList<RatePlanPeriodSoap>(models.size());
        for (RatePlanPeriod model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RatePlanPeriodSoap[soapModels.size()]);
    }


    public RatePlanPeriodSoap()
    {
    }


    public RatePlanPeriodPK getPrimaryKey()
    {
        return new RatePlanPeriodPK(_ratePlanIndex, _daysInWeek, _startTime, _holidayPolicyIndex);
    }


    public void setPrimaryKey(RatePlanPeriodPK pk)
    {
        setRatePlanIndex(pk.ratePlanIndex);
        setDaysInWeek(pk.daysInWeek);
        setStartTime(pk.startTime);
        setHolidayPolicyIndex(pk.holidayPolicyIndex);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public int getRatePlanIndex()
    {
        return _ratePlanIndex;
    }


    public void setRatePlanIndex(int ratePlanIndex)
    {
        _ratePlanIndex = ratePlanIndex;
    }


    public int getDaysInWeek()
    {
        return _daysInWeek;
    }


    public void setDaysInWeek(int daysInWeek)
    {
        _daysInWeek = daysInWeek;
    }


    public int getStartTime()
    {
        return _startTime;
    }


    public void setStartTime(int startTime)
    {
        _startTime = startTime;
    }


    public int getHolidayPolicyIndex()
    {
        return _holidayPolicyIndex;
    }


    public void setHolidayPolicyIndex(int holidayPolicyIndex)
    {
        _holidayPolicyIndex = holidayPolicyIndex;
    }


    public float getMinuteRatio()
    {
        return _minuteRatio;
    }


    public void setMinuteRatio(float minuteRatio)
    {
        _minuteRatio = minuteRatio;
    }


    public int getTimeDeduct()
    {
        return _timeDeduct;
    }


    public void setTimeDeduct(int timeDeduct)
    {
        _timeDeduct = timeDeduct;
    }


    public float getTransferRatio()
    {
        return _transferRatio;
    }


    public void setTransferRatio(float transferRatio)
    {
        _transferRatio = transferRatio;
    }


    public int getTransferDeduct()
    {
        return _transferDeduct;
    }


    public void setTransferDeduct(int transferDeduct)
    {
        _transferDeduct = transferDeduct;
    }


    public int getMaxSessLength()
    {
        return _maxSessLength;
    }


    public void setMaxSessLength(int maxSessLength)
    {
        _maxSessLength = maxSessLength;
    }


    public Integer getZoneRateID()
    {
        return _zoneRateID;
    }


    public void setZoneRateID(Integer zoneRateID)
    {
        _zoneRateID = zoneRateID;
    }


    public int getUsageSectionCode()
    {
        return _usageSectionCode;
    }


    public void setUsageSectionCode(int usageSectionCode)
    {
        _usageSectionCode = usageSectionCode;
    }


    public boolean getCheckForCredit()
    {
        return _checkForCredit;
    }


    public boolean isCheckForCredit()
    {
        return _checkForCredit;
    }


    public void setCheckForCredit(boolean checkForCredit)
    {
        _checkForCredit = checkForCredit;
    }


    public String getMinuteRatioQuery()
    {
        return _minuteRatioQuery;
    }


    public void setMinuteRatioQuery(String minuteRatioQuery)
    {
        _minuteRatioQuery = minuteRatioQuery;
    }


    public String getTransferRatioQuery()
    {
        return _transferRatioQuery;
    }


    public void setTransferRatioQuery(String transferRatioQuery)
    {
        _transferRatioQuery = transferRatioQuery;
    }


    public long getPolicyIndex()
    {
        return _policyIndex;
    }


    public void setPolicyIndex(long policyIndex)
    {
        _policyIndex = policyIndex;
    }


    public String getBankDeduction()
    {
        return _bankDeduction;
    }


    public void setBankDeduction(String bankDeduction)
    {
        _bankDeduction = bankDeduction;
    }


    public int getEndTime()
    {
        return _endTime;
    }


    public void setEndTime(int endTime)
    {
        _endTime = endTime;
    }


    public String getBanksToDeduct()
    {
        return _banksToDeduct;
    }


    public void setBanksToDeduct(String banksToDeduct)
    {
        _banksToDeduct = banksToDeduct;
    }


    public int getRateDisplayUnit()
    {
        return _rateDisplayUnit;
    }


    public void setRateDisplayUnit(int rateDisplayUnit)
    {
        _rateDisplayUnit = rateDisplayUnit;
    }


    public double getRate()
    {
        return _rate;
    }


    public void setRate(double rate)
    {
        _rate = rate;
    }


    public String getRateQuery()
    {
        return _rateQuery;
    }


    public void setRateQuery(String rateQuery)
    {
        _rateQuery = rateQuery;
    }


    public int getRatespecifiedas()
    {
        return _ratespecifiedas;
    }


    public void setRatespecifiedas(int ratespecifiedas)
    {
        _ratespecifiedas = ratespecifiedas;
    }


    public int getPulseUnit()
    {
        return _pulseUnit;
    }


    public void setPulseUnit(int pulseUnit)
    {
        _pulseUnit = pulseUnit;
    }


    public int getEnablePulseRating()
    {
        return _enablePulseRating;
    }


    public void setEnablePulseRating(int enablePulseRating)
    {
        _enablePulseRating = enablePulseRating;
    }


    public int getRatePlanPeriodIndex()
    {
        return _ratePlanPeriodIndex;
    }


    public void setRatePlanPeriodIndex(int ratePlanPeriodIndex)
    {
        _ratePlanPeriodIndex = ratePlanPeriodIndex;
    }

    private long _companyId;
    private int _ratePlanIndex;
    private int _daysInWeek;
    private int _startTime;
    private int _holidayPolicyIndex;
    private float _minuteRatio;
    private int _timeDeduct;
    private float _transferRatio;
    private int _transferDeduct;
    private int _maxSessLength;
    private Integer _zoneRateID;
    private int _usageSectionCode;
    private boolean _checkForCredit;
    private String _minuteRatioQuery;
    private String _transferRatioQuery;
    private long _policyIndex;
    private String _bankDeduction;
    private int _endTime;
    private String _banksToDeduct;
    private int _rateDisplayUnit;
    private double _rate;
    private String _rateQuery;
    private int _ratespecifiedas;
    private int _pulseUnit;
    private int _enablePulseRating;
    private int _ratePlanPeriodIndex;
}