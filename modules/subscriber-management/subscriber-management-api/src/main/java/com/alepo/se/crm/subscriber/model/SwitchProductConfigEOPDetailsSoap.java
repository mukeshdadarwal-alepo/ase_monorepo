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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SwitchProductConfigEOPDetailsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SwitchProductConfigEOPDetailsSoap implements Serializable
{

    public static SwitchProductConfigEOPDetailsSoap toSoapModel(SwitchProductConfigEOPDetails model)
    {
        SwitchProductConfigEOPDetailsSoap soapModel = new SwitchProductConfigEOPDetailsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanChangeDetailsIndex(model.getPlanChangeDetailsIndex());
        soapModel.setPlanChangeRequestIndex(model.getPlanChangeRequestIndex());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setEndDate(model.getEndDate());
        soapModel.setLastModify(model.getLastModify());
        soapModel.setInputData1(model.getInputData1());
        soapModel.setInputData2(model.getInputData2());
        soapModel.setInputData3(model.getInputData3());
        soapModel.setInputData4(model.getInputData4());
        soapModel.setInputData5(model.getInputData5());
        soapModel.setInputData6(model.getInputData6());
        soapModel.setInputData7(model.getInputData7());
        soapModel.setInputData8(model.getInputData8());
        soapModel.setInputData9(model.getInputData9());
        soapModel.setInputData10(model.getInputData10());
        soapModel.setProvisioningStatus(model.getProvisioningStatus());
        soapModel.setState(model.getState());
        soapModel.setServiceBillState(model.getServiceBillState());
        soapModel.setServiceCycleCount(model.getServiceCycleCount());
        soapModel.setAlertsCount(model.getAlertsCount());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setInputData11(model.getInputData11());
        soapModel.setInputData12(model.getInputData12());
        soapModel.setInputData13(model.getInputData13());
        soapModel.setInputData14(model.getInputData14());
        soapModel.setInputData15(model.getInputData15());
        soapModel.setInputData16(model.getInputData16());
        soapModel.setInputData17(model.getInputData17());
        soapModel.setInputData18(model.getInputData18());
        soapModel.setInputData19(model.getInputData19());
        soapModel.setInputData20(model.getInputData20());
        soapModel.setInputData21(model.getInputData21());
        soapModel.setInputData22(model.getInputData22());
        soapModel.setInputData23(model.getInputData23());
        soapModel.setInputData24(model.getInputData24());
        soapModel.setInputData25(model.getInputData25());
        soapModel.setInputData26(model.getInputData26());
        soapModel.setInputData27(model.getInputData27());
        soapModel.setInputData28(model.getInputData28());
        soapModel.setInputData29(model.getInputData29());
        soapModel.setInputData30(model.getInputData30());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setServiceTokens(model.getServiceTokens());
        soapModel.setRatingTokens(model.getRatingTokens());
        soapModel.setPriorityTokens(model.getPriorityTokens());
        soapModel.setSuspendDate(model.getSuspendDate());
        soapModel.setBarringStatus(model.getBarringStatus());
        soapModel.setLastHistoryIndex(model.getLastHistoryIndex());
        soapModel.setDeposit(model.getDeposit());
        soapModel.setDepositWaiverAmount(model.getDepositWaiverAmount());
        soapModel.setProrateCoefficient(model.getProrateCoefficient());
        soapModel.setSubscriptionIdentifierIndex(model.getSubscriptionIdentifierIndex());
        soapModel.setSetupFeeWaiverAmount(model.getSetupFeeWaiverAmount());
        soapModel.setItem(model.getItem());
        soapModel.setRenewalOptions(model.getRenewalOptions());
        soapModel.setBillingActionCode(model.getBillingActionCode());
        soapModel.setCommandState(model.getCommandState());
        return soapModel;
    }


    public static SwitchProductConfigEOPDetailsSoap[] toSoapModels(SwitchProductConfigEOPDetails[] models)
    {
        SwitchProductConfigEOPDetailsSoap[] soapModels = new SwitchProductConfigEOPDetailsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SwitchProductConfigEOPDetailsSoap[][] toSoapModels(SwitchProductConfigEOPDetails[][] models)
    {
        SwitchProductConfigEOPDetailsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SwitchProductConfigEOPDetailsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SwitchProductConfigEOPDetailsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SwitchProductConfigEOPDetailsSoap[] toSoapModels(List<SwitchProductConfigEOPDetails> models)
    {
        List<SwitchProductConfigEOPDetailsSoap> soapModels = new ArrayList<SwitchProductConfigEOPDetailsSoap>(models.size());
        for (SwitchProductConfigEOPDetails model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SwitchProductConfigEOPDetailsSoap[soapModels.size()]);
    }


    public SwitchProductConfigEOPDetailsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planChangeDetailsIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanChangeDetailsIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanChangeDetailsIndex()
    {
        return _planChangeDetailsIndex;
    }


    public void setPlanChangeDetailsIndex(long planChangeDetailsIndex)
    {
        _planChangeDetailsIndex = planChangeDetailsIndex;
    }


    public long getPlanChangeRequestIndex()
    {
        return _planChangeRequestIndex;
    }


    public void setPlanChangeRequestIndex(long planChangeRequestIndex)
    {
        _planChangeRequestIndex = planChangeRequestIndex;
    }


    public long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public int getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(int subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public int getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(int serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getEndDate()
    {
        return _endDate;
    }


    public void setEndDate(Date endDate)
    {
        _endDate = endDate;
    }


    public Date getLastModify()
    {
        return _lastModify;
    }


    public void setLastModify(Date lastModify)
    {
        _lastModify = lastModify;
    }


    public String getInputData1()
    {
        return _inputData1;
    }


    public void setInputData1(String inputData1)
    {
        _inputData1 = inputData1;
    }


    public String getInputData2()
    {
        return _inputData2;
    }


    public void setInputData2(String inputData2)
    {
        _inputData2 = inputData2;
    }


    public String getInputData3()
    {
        return _inputData3;
    }


    public void setInputData3(String inputData3)
    {
        _inputData3 = inputData3;
    }


    public String getInputData4()
    {
        return _inputData4;
    }


    public void setInputData4(String inputData4)
    {
        _inputData4 = inputData4;
    }


    public String getInputData5()
    {
        return _inputData5;
    }


    public void setInputData5(String inputData5)
    {
        _inputData5 = inputData5;
    }


    public String getInputData6()
    {
        return _inputData6;
    }


    public void setInputData6(String inputData6)
    {
        _inputData6 = inputData6;
    }


    public String getInputData7()
    {
        return _inputData7;
    }


    public void setInputData7(String inputData7)
    {
        _inputData7 = inputData7;
    }


    public String getInputData8()
    {
        return _inputData8;
    }


    public void setInputData8(String inputData8)
    {
        _inputData8 = inputData8;
    }


    public String getInputData9()
    {
        return _inputData9;
    }


    public void setInputData9(String inputData9)
    {
        _inputData9 = inputData9;
    }


    public String getInputData10()
    {
        return _inputData10;
    }


    public void setInputData10(String inputData10)
    {
        _inputData10 = inputData10;
    }


    public int getProvisioningStatus()
    {
        return _provisioningStatus;
    }


    public void setProvisioningStatus(int provisioningStatus)
    {
        _provisioningStatus = provisioningStatus;
    }


    public int getState()
    {
        return _state;
    }


    public void setState(int state)
    {
        _state = state;
    }


    public int getServiceBillState()
    {
        return _serviceBillState;
    }


    public void setServiceBillState(int serviceBillState)
    {
        _serviceBillState = serviceBillState;
    }


    public int getServiceCycleCount()
    {
        return _serviceCycleCount;
    }


    public void setServiceCycleCount(int serviceCycleCount)
    {
        _serviceCycleCount = serviceCycleCount;
    }


    public int getAlertsCount()
    {
        return _alertsCount;
    }


    public void setAlertsCount(int alertsCount)
    {
        _alertsCount = alertsCount;
    }


    public int getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public String getInputData11()
    {
        return _inputData11;
    }


    public void setInputData11(String inputData11)
    {
        _inputData11 = inputData11;
    }


    public String getInputData12()
    {
        return _inputData12;
    }


    public void setInputData12(String inputData12)
    {
        _inputData12 = inputData12;
    }


    public String getInputData13()
    {
        return _inputData13;
    }


    public void setInputData13(String inputData13)
    {
        _inputData13 = inputData13;
    }


    public String getInputData14()
    {
        return _inputData14;
    }


    public void setInputData14(String inputData14)
    {
        _inputData14 = inputData14;
    }


    public String getInputData15()
    {
        return _inputData15;
    }


    public void setInputData15(String inputData15)
    {
        _inputData15 = inputData15;
    }


    public String getInputData16()
    {
        return _inputData16;
    }


    public void setInputData16(String inputData16)
    {
        _inputData16 = inputData16;
    }


    public String getInputData17()
    {
        return _inputData17;
    }


    public void setInputData17(String inputData17)
    {
        _inputData17 = inputData17;
    }


    public String getInputData18()
    {
        return _inputData18;
    }


    public void setInputData18(String inputData18)
    {
        _inputData18 = inputData18;
    }


    public String getInputData19()
    {
        return _inputData19;
    }


    public void setInputData19(String inputData19)
    {
        _inputData19 = inputData19;
    }


    public String getInputData20()
    {
        return _inputData20;
    }


    public void setInputData20(String inputData20)
    {
        _inputData20 = inputData20;
    }


    public String getInputData21()
    {
        return _inputData21;
    }


    public void setInputData21(String inputData21)
    {
        _inputData21 = inputData21;
    }


    public String getInputData22()
    {
        return _inputData22;
    }


    public void setInputData22(String inputData22)
    {
        _inputData22 = inputData22;
    }


    public String getInputData23()
    {
        return _inputData23;
    }


    public void setInputData23(String inputData23)
    {
        _inputData23 = inputData23;
    }


    public String getInputData24()
    {
        return _inputData24;
    }


    public void setInputData24(String inputData24)
    {
        _inputData24 = inputData24;
    }


    public String getInputData25()
    {
        return _inputData25;
    }


    public void setInputData25(String inputData25)
    {
        _inputData25 = inputData25;
    }


    public String getInputData26()
    {
        return _inputData26;
    }


    public void setInputData26(String inputData26)
    {
        _inputData26 = inputData26;
    }


    public String getInputData27()
    {
        return _inputData27;
    }


    public void setInputData27(String inputData27)
    {
        _inputData27 = inputData27;
    }


    public String getInputData28()
    {
        return _inputData28;
    }


    public void setInputData28(String inputData28)
    {
        _inputData28 = inputData28;
    }


    public String getInputData29()
    {
        return _inputData29;
    }


    public void setInputData29(String inputData29)
    {
        _inputData29 = inputData29;
    }


    public String getInputData30()
    {
        return _inputData30;
    }


    public void setInputData30(String inputData30)
    {
        _inputData30 = inputData30;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public String getServiceTokens()
    {
        return _serviceTokens;
    }


    public void setServiceTokens(String serviceTokens)
    {
        _serviceTokens = serviceTokens;
    }


    public String getRatingTokens()
    {
        return _ratingTokens;
    }


    public void setRatingTokens(String ratingTokens)
    {
        _ratingTokens = ratingTokens;
    }


    public String getPriorityTokens()
    {
        return _priorityTokens;
    }


    public void setPriorityTokens(String priorityTokens)
    {
        _priorityTokens = priorityTokens;
    }


    public Date getSuspendDate()
    {
        return _suspendDate;
    }


    public void setSuspendDate(Date suspendDate)
    {
        _suspendDate = suspendDate;
    }


    public int getBarringStatus()
    {
        return _barringStatus;
    }


    public void setBarringStatus(int barringStatus)
    {
        _barringStatus = barringStatus;
    }


    public long getLastHistoryIndex()
    {
        return _lastHistoryIndex;
    }


    public void setLastHistoryIndex(long lastHistoryIndex)
    {
        _lastHistoryIndex = lastHistoryIndex;
    }


    public String getDeposit()
    {
        return _deposit;
    }


    public void setDeposit(String deposit)
    {
        _deposit = deposit;
    }


    public String getDepositWaiverAmount()
    {
        return _depositWaiverAmount;
    }


    public void setDepositWaiverAmount(String depositWaiverAmount)
    {
        _depositWaiverAmount = depositWaiverAmount;
    }


    public Double getProrateCoefficient()
    {
        return _prorateCoefficient;
    }


    public void setProrateCoefficient(Double prorateCoefficient)
    {
        _prorateCoefficient = prorateCoefficient;
    }


    public long getSubscriptionIdentifierIndex()
    {
        return _subscriptionIdentifierIndex;
    }


    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        _subscriptionIdentifierIndex = subscriptionIdentifierIndex;
    }


    public String getSetupFeeWaiverAmount()
    {
        return _setupFeeWaiverAmount;
    }


    public void setSetupFeeWaiverAmount(String setupFeeWaiverAmount)
    {
        _setupFeeWaiverAmount = setupFeeWaiverAmount;
    }


    public String getItem()
    {
        return _item;
    }


    public void setItem(String item)
    {
        _item = item;
    }


    public int getRenewalOptions()
    {
        return _renewalOptions;
    }


    public void setRenewalOptions(int renewalOptions)
    {
        _renewalOptions = renewalOptions;
    }


    public int getBillingActionCode()
    {
        return _billingActionCode;
    }


    public void setBillingActionCode(int billingActionCode)
    {
        _billingActionCode = billingActionCode;
    }


    public int getCommandState()
    {
        return _commandState;
    }


    public void setCommandState(int commandState)
    {
        _commandState = commandState;
    }

    private long _companyId;
    private long _planChangeDetailsIndex;
    private long _planChangeRequestIndex;
    private long _serviceTransactionIndex;
    private int _subscriptionIndex;
    private int _serviceIndex;
    private long _userIndex;
    private Date _startDate;
    private Date _endDate;
    private Date _lastModify;
    private String _inputData1;
    private String _inputData2;
    private String _inputData3;
    private String _inputData4;
    private String _inputData5;
    private String _inputData6;
    private String _inputData7;
    private String _inputData8;
    private String _inputData9;
    private String _inputData10;
    private int _provisioningStatus;
    private int _state;
    private int _serviceBillState;
    private int _serviceCycleCount;
    private int _alertsCount;
    private int _serviceOptionIndex;
    private String _inputData11;
    private String _inputData12;
    private String _inputData13;
    private String _inputData14;
    private String _inputData15;
    private String _inputData16;
    private String _inputData17;
    private String _inputData18;
    private String _inputData19;
    private String _inputData20;
    private String _inputData21;
    private String _inputData22;
    private String _inputData23;
    private String _inputData24;
    private String _inputData25;
    private String _inputData26;
    private String _inputData27;
    private String _inputData28;
    private String _inputData29;
    private String _inputData30;
    private long _planIndex;
    private String _serviceTokens;
    private String _ratingTokens;
    private String _priorityTokens;
    private Date _suspendDate;
    private int _barringStatus;
    private long _lastHistoryIndex;
    private String _deposit;
    private String _depositWaiverAmount;
    private Double _prorateCoefficient;
    private long _subscriptionIdentifierIndex;
    private String _setupFeeWaiverAmount;
    private String _item;
    private int _renewalOptions;
    private int _billingActionCode;
    private int _commandState;
}