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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.BillingPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillingPolicySoap implements Serializable
{

    public static BillingPolicySoap toSoapModel(BillingPolicy model)
    {
        BillingPolicySoap soapModel = new BillingPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBillingPolicyIndex(model.getBillingPolicyIndex());
        soapModel.setBillingPolicyName(model.getBillingPolicyName());
        soapModel.setDescription(model.getDescription());
        soapModel.setIsWithdrawn(model.isIsWithdrawn());
        soapModel.setBillingThreshold(model.getBillingThreshold());
        soapModel.setCycleDuration(model.getCycleDuration());
        soapModel.setCyclesBeforeInvoicing(model.getCyclesBeforeInvoicing());
        soapModel.setBillingAction(model.getBillingAction());
        soapModel.setMaxPaymentDebt(model.getMaxPaymentDebt());
        soapModel.setIsActive(model.isIsActive());
        soapModel.setCycleDate(model.getCycleDate());
        soapModel.setIsBillInAdvance(model.isIsBillInAdvance());
        soapModel.setProrateFirstPeriod(model.isProrateFirstPeriod());
        soapModel.setBillOnAnniversary(model.isBillOnAnniversary());
        soapModel.setIsPrepaid(model.isIsPrepaid());
        soapModel.setTaxPolicyIndex(model.getTaxPolicyIndex());
        soapModel.setStartOnFirstConnect(model.isStartOnFirstConnect());
        soapModel.setGracePeriodDays(model.getGracePeriodDays());
        soapModel.setDiscountPolicyIndexes(model.getDiscountPolicyIndexes());
        soapModel.setMaxBalanceThenBill(model.getMaxBalanceThenBill());
        soapModel.setAutoDeleteDays(model.getAutoDeleteDays());
        soapModel.setNewAccountIndex(model.getNewAccountIndex());
        soapModel.setInvoiceTemplate(model.getInvoiceTemplate());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomNumField6(model.getCustomNumField6());
        soapModel.setCustomNumField7(model.getCustomNumField7());
        soapModel.setCustomNumField8(model.getCustomNumField8());
        soapModel.setCustomNumField9(model.getCustomNumField9());
        soapModel.setCustomNumField10(model.getCustomNumField10());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        soapModel.setFreezeAccountPolicyIndex(model.getFreezeAccountPolicyIndex());
        soapModel.setRefundRecurringFee(model.getRefundRecurringFee());
        return soapModel;
    }


    public static BillingPolicySoap[] toSoapModels(BillingPolicy[] models)
    {
        BillingPolicySoap[] soapModels = new BillingPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillingPolicySoap[][] toSoapModels(BillingPolicy[][] models)
    {
        BillingPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillingPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillingPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillingPolicySoap[] toSoapModels(List<BillingPolicy> models)
    {
        List<BillingPolicySoap> soapModels = new ArrayList<BillingPolicySoap>(models.size());
        for (BillingPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillingPolicySoap[soapModels.size()]);
    }


    public BillingPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _billingPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBillingPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBillingPolicyIndex()
    {
        return _billingPolicyIndex;
    }


    public void setBillingPolicyIndex(long billingPolicyIndex)
    {
        _billingPolicyIndex = billingPolicyIndex;
    }


    public String getBillingPolicyName()
    {
        return _billingPolicyName;
    }


    public void setBillingPolicyName(String billingPolicyName)
    {
        _billingPolicyName = billingPolicyName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public boolean getIsWithdrawn()
    {
        return _isWithdrawn;
    }


    public boolean isIsWithdrawn()
    {
        return _isWithdrawn;
    }


    public void setIsWithdrawn(boolean isWithdrawn)
    {
        _isWithdrawn = isWithdrawn;
    }


    public int getBillingThreshold()
    {
        return _billingThreshold;
    }


    public void setBillingThreshold(int billingThreshold)
    {
        _billingThreshold = billingThreshold;
    }


    public int getCycleDuration()
    {
        return _cycleDuration;
    }


    public void setCycleDuration(int cycleDuration)
    {
        _cycleDuration = cycleDuration;
    }


    public int getCyclesBeforeInvoicing()
    {
        return _cyclesBeforeInvoicing;
    }


    public void setCyclesBeforeInvoicing(int cyclesBeforeInvoicing)
    {
        _cyclesBeforeInvoicing = cyclesBeforeInvoicing;
    }


    public int getBillingAction()
    {
        return _billingAction;
    }


    public void setBillingAction(int billingAction)
    {
        _billingAction = billingAction;
    }


    public long getMaxPaymentDebt()
    {
        return _maxPaymentDebt;
    }


    public void setMaxPaymentDebt(long maxPaymentDebt)
    {
        _maxPaymentDebt = maxPaymentDebt;
    }


    public boolean getIsActive()
    {
        return _isActive;
    }


    public boolean isIsActive()
    {
        return _isActive;
    }


    public void setIsActive(boolean isActive)
    {
        _isActive = isActive;
    }


    public int getCycleDate()
    {
        return _cycleDate;
    }


    public void setCycleDate(int cycleDate)
    {
        _cycleDate = cycleDate;
    }


    public boolean getIsBillInAdvance()
    {
        return _isBillInAdvance;
    }


    public boolean isIsBillInAdvance()
    {
        return _isBillInAdvance;
    }


    public void setIsBillInAdvance(boolean isBillInAdvance)
    {
        _isBillInAdvance = isBillInAdvance;
    }


    public boolean getProrateFirstPeriod()
    {
        return _prorateFirstPeriod;
    }


    public boolean isProrateFirstPeriod()
    {
        return _prorateFirstPeriod;
    }


    public void setProrateFirstPeriod(boolean prorateFirstPeriod)
    {
        _prorateFirstPeriod = prorateFirstPeriod;
    }


    public boolean getBillOnAnniversary()
    {
        return _billOnAnniversary;
    }


    public boolean isBillOnAnniversary()
    {
        return _billOnAnniversary;
    }


    public void setBillOnAnniversary(boolean billOnAnniversary)
    {
        _billOnAnniversary = billOnAnniversary;
    }


    public boolean getIsPrepaid()
    {
        return _isPrepaid;
    }


    public boolean isIsPrepaid()
    {
        return _isPrepaid;
    }


    public void setIsPrepaid(boolean isPrepaid)
    {
        _isPrepaid = isPrepaid;
    }


    public int getTaxPolicyIndex()
    {
        return _taxPolicyIndex;
    }


    public void setTaxPolicyIndex(int taxPolicyIndex)
    {
        _taxPolicyIndex = taxPolicyIndex;
    }


    public boolean getStartOnFirstConnect()
    {
        return _startOnFirstConnect;
    }


    public boolean isStartOnFirstConnect()
    {
        return _startOnFirstConnect;
    }


    public void setStartOnFirstConnect(boolean startOnFirstConnect)
    {
        _startOnFirstConnect = startOnFirstConnect;
    }


    public int getGracePeriodDays()
    {
        return _gracePeriodDays;
    }


    public void setGracePeriodDays(int gracePeriodDays)
    {
        _gracePeriodDays = gracePeriodDays;
    }


    public String getDiscountPolicyIndexes()
    {
        return _discountPolicyIndexes;
    }


    public void setDiscountPolicyIndexes(String discountPolicyIndexes)
    {
        _discountPolicyIndexes = discountPolicyIndexes;
    }


    public int getMaxBalanceThenBill()
    {
        return _maxBalanceThenBill;
    }


    public void setMaxBalanceThenBill(int maxBalanceThenBill)
    {
        _maxBalanceThenBill = maxBalanceThenBill;
    }


    public Integer getAutoDeleteDays()
    {
        return _autoDeleteDays;
    }


    public void setAutoDeleteDays(Integer autoDeleteDays)
    {
        _autoDeleteDays = autoDeleteDays;
    }


    public Integer getNewAccountIndex()
    {
        return _newAccountIndex;
    }


    public void setNewAccountIndex(Integer newAccountIndex)
    {
        _newAccountIndex = newAccountIndex;
    }


    public String getInvoiceTemplate()
    {
        return _invoiceTemplate;
    }


    public void setInvoiceTemplate(String invoiceTemplate)
    {
        _invoiceTemplate = invoiceTemplate;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public double getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(double customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public double getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(double customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public double getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(double customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public double getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(double customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public double getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(double customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public long getCustomNumField6()
    {
        return _customNumField6;
    }


    public void setCustomNumField6(long customNumField6)
    {
        _customNumField6 = customNumField6;
    }


    public long getCustomNumField7()
    {
        return _customNumField7;
    }


    public void setCustomNumField7(long customNumField7)
    {
        _customNumField7 = customNumField7;
    }


    public long getCustomNumField8()
    {
        return _customNumField8;
    }


    public void setCustomNumField8(long customNumField8)
    {
        _customNumField8 = customNumField8;
    }


    public long getCustomNumField9()
    {
        return _customNumField9;
    }


    public void setCustomNumField9(long customNumField9)
    {
        _customNumField9 = customNumField9;
    }


    public long getCustomNumField10()
    {
        return _customNumField10;
    }


    public void setCustomNumField10(long customNumField10)
    {
        _customNumField10 = customNumField10;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public Date getCustomDate3()
    {
        return _customDate3;
    }


    public void setCustomDate3(Date customDate3)
    {
        _customDate3 = customDate3;
    }


    public Date getCustomDate4()
    {
        return _customDate4;
    }


    public void setCustomDate4(Date customDate4)
    {
        _customDate4 = customDate4;
    }


    public Date getCustomDate5()
    {
        return _customDate5;
    }


    public void setCustomDate5(Date customDate5)
    {
        _customDate5 = customDate5;
    }


    public long getFreezeAccountPolicyIndex()
    {
        return _freezeAccountPolicyIndex;
    }


    public void setFreezeAccountPolicyIndex(long freezeAccountPolicyIndex)
    {
        _freezeAccountPolicyIndex = freezeAccountPolicyIndex;
    }


    public int getRefundRecurringFee()
    {
        return _refundRecurringFee;
    }


    public void setRefundRecurringFee(int refundRecurringFee)
    {
        _refundRecurringFee = refundRecurringFee;
    }

    private long _companyId;
    private long _billingPolicyIndex;
    private String _billingPolicyName;
    private String _description;
    private boolean _isWithdrawn;
    private int _billingThreshold;
    private int _cycleDuration;
    private int _cyclesBeforeInvoicing;
    private int _billingAction;
    private long _maxPaymentDebt;
    private boolean _isActive;
    private int _cycleDate;
    private boolean _isBillInAdvance;
    private boolean _prorateFirstPeriod;
    private boolean _billOnAnniversary;
    private boolean _isPrepaid;
    private int _taxPolicyIndex;
    private boolean _startOnFirstConnect;
    private int _gracePeriodDays;
    private String _discountPolicyIndexes;
    private int _maxBalanceThenBill;
    private Integer _autoDeleteDays;
    private Integer _newAccountIndex;
    private String _invoiceTemplate;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private double _customNumField1;
    private double _customNumField2;
    private double _customNumField3;
    private double _customNumField4;
    private double _customNumField5;
    private long _customNumField6;
    private long _customNumField7;
    private long _customNumField8;
    private long _customNumField9;
    private long _customNumField10;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
    private long _freezeAccountPolicyIndex;
    private int _refundRecurringFee;
}