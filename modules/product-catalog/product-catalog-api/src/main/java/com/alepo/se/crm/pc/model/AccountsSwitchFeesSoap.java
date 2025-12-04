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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.AccountsSwitchFeesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AccountsSwitchFeesSoap implements Serializable
{

    public static AccountsSwitchFeesSoap toSoapModel(AccountsSwitchFees model)
    {
        AccountsSwitchFeesSoap soapModel = new AccountsSwitchFeesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAccountsSwitchFeesIndex(model.getAccountsSwitchFeesIndex());
        soapModel.setOrigAccountIndex(model.getOrigAccountIndex());
        soapModel.setDestAccountIndex(model.getDestAccountIndex());
        soapModel.setCharge(model.getCharge());
        soapModel.setAdminImmediate(model.isAdminImmediate());
        soapModel.setAdminPeriodEnd(model.isAdminPeriodEnd());
        soapModel.setUserImmediate(model.isUserImmediate());
        soapModel.setUserPeriodEnd(model.isUserPeriodEnd());
        soapModel.setServicesSetupFee(model.isServicesSetupFee());
        soapModel.setSwitchGlCode(model.getSwitchGlCode());
        soapModel.setResetCycleCountonSwitch(model.isResetCycleCountonSwitch());
        soapModel.setNoRefundOnSwitch(model.isNoRefundOnSwitch());
        soapModel.setCarryOverBank(model.isCarryOverBank());
        soapModel.setAccountResetRemainBank(model.getAccountResetRemainBank());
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
        return soapModel;
    }


    public static AccountsSwitchFeesSoap[] toSoapModels(AccountsSwitchFees[] models)
    {
        AccountsSwitchFeesSoap[] soapModels = new AccountsSwitchFeesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AccountsSwitchFeesSoap[][] toSoapModels(AccountsSwitchFees[][] models)
    {
        AccountsSwitchFeesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AccountsSwitchFeesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AccountsSwitchFeesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AccountsSwitchFeesSoap[] toSoapModels(List<AccountsSwitchFees> models)
    {
        List<AccountsSwitchFeesSoap> soapModels = new ArrayList<AccountsSwitchFeesSoap>(models.size());
        for (AccountsSwitchFees model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AccountsSwitchFeesSoap[soapModels.size()]);
    }


    public AccountsSwitchFeesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _accountsSwitchFeesIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAccountsSwitchFeesIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAccountsSwitchFeesIndex()
    {
        return _accountsSwitchFeesIndex;
    }


    public void setAccountsSwitchFeesIndex(long accountsSwitchFeesIndex)
    {
        _accountsSwitchFeesIndex = accountsSwitchFeesIndex;
    }


    public int getOrigAccountIndex()
    {
        return _origAccountIndex;
    }


    public void setOrigAccountIndex(int origAccountIndex)
    {
        _origAccountIndex = origAccountIndex;
    }


    public int getDestAccountIndex()
    {
        return _destAccountIndex;
    }


    public void setDestAccountIndex(int destAccountIndex)
    {
        _destAccountIndex = destAccountIndex;
    }


    public float getCharge()
    {
        return _charge;
    }


    public void setCharge(float charge)
    {
        _charge = charge;
    }


    public boolean getAdminImmediate()
    {
        return _adminImmediate;
    }


    public boolean isAdminImmediate()
    {
        return _adminImmediate;
    }


    public void setAdminImmediate(boolean adminImmediate)
    {
        _adminImmediate = adminImmediate;
    }


    public boolean getAdminPeriodEnd()
    {
        return _adminPeriodEnd;
    }


    public boolean isAdminPeriodEnd()
    {
        return _adminPeriodEnd;
    }


    public void setAdminPeriodEnd(boolean adminPeriodEnd)
    {
        _adminPeriodEnd = adminPeriodEnd;
    }


    public boolean getUserImmediate()
    {
        return _userImmediate;
    }


    public boolean isUserImmediate()
    {
        return _userImmediate;
    }


    public void setUserImmediate(boolean userImmediate)
    {
        _userImmediate = userImmediate;
    }


    public boolean getUserPeriodEnd()
    {
        return _userPeriodEnd;
    }


    public boolean isUserPeriodEnd()
    {
        return _userPeriodEnd;
    }


    public void setUserPeriodEnd(boolean userPeriodEnd)
    {
        _userPeriodEnd = userPeriodEnd;
    }


    public boolean getServicesSetupFee()
    {
        return _servicesSetupFee;
    }


    public boolean isServicesSetupFee()
    {
        return _servicesSetupFee;
    }


    public void setServicesSetupFee(boolean servicesSetupFee)
    {
        _servicesSetupFee = servicesSetupFee;
    }


    public int getSwitchGlCode()
    {
        return _switchGlCode;
    }


    public void setSwitchGlCode(int switchGlCode)
    {
        _switchGlCode = switchGlCode;
    }


    public boolean getResetCycleCountonSwitch()
    {
        return _resetCycleCountonSwitch;
    }


    public boolean isResetCycleCountonSwitch()
    {
        return _resetCycleCountonSwitch;
    }


    public void setResetCycleCountonSwitch(boolean resetCycleCountonSwitch)
    {
        _resetCycleCountonSwitch = resetCycleCountonSwitch;
    }


    public boolean getNoRefundOnSwitch()
    {
        return _noRefundOnSwitch;
    }


    public boolean isNoRefundOnSwitch()
    {
        return _noRefundOnSwitch;
    }


    public void setNoRefundOnSwitch(boolean noRefundOnSwitch)
    {
        _noRefundOnSwitch = noRefundOnSwitch;
    }


    public boolean getCarryOverBank()
    {
        return _carryOverBank;
    }


    public boolean isCarryOverBank()
    {
        return _carryOverBank;
    }


    public void setCarryOverBank(boolean carryOverBank)
    {
        _carryOverBank = carryOverBank;
    }


    public int getAccountResetRemainBank()
    {
        return _accountResetRemainBank;
    }


    public void setAccountResetRemainBank(int accountResetRemainBank)
    {
        _accountResetRemainBank = accountResetRemainBank;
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


    public int getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(int customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public int getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(int customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public int getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(int customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public int getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(int customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public int getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(int customNumField5)
    {
        _customNumField5 = customNumField5;
    }

    private long _companyId;
    private long _accountsSwitchFeesIndex;
    private int _origAccountIndex;
    private int _destAccountIndex;
    private float _charge;
    private boolean _adminImmediate;
    private boolean _adminPeriodEnd;
    private boolean _userImmediate;
    private boolean _userPeriodEnd;
    private boolean _servicesSetupFee;
    private int _switchGlCode;
    private boolean _resetCycleCountonSwitch;
    private boolean _noRefundOnSwitch;
    private boolean _carryOverBank;
    private int _accountResetRemainBank;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private int _customNumField1;
    private int _customNumField2;
    private int _customNumField3;
    private int _customNumField4;
    private int _customNumField5;
}