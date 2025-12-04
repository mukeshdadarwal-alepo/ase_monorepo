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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AccountsSwitchFees}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFees
 * @generated
 */
public class AccountsSwitchFeesWrapper extends BaseModelWrapper<AccountsSwitchFees> implements AccountsSwitchFees, ModelWrapper<AccountsSwitchFees>
{

    public AccountsSwitchFeesWrapper(AccountsSwitchFees accountsSwitchFees)
    {
        super(accountsSwitchFees);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("accountsSwitchFeesIndex", getAccountsSwitchFeesIndex());
        attributes.put("origAccountIndex", getOrigAccountIndex());
        attributes.put("destAccountIndex", getDestAccountIndex());
        attributes.put("charge", getCharge());
        attributes.put("adminImmediate", isAdminImmediate());
        attributes.put("adminPeriodEnd", isAdminPeriodEnd());
        attributes.put("userImmediate", isUserImmediate());
        attributes.put("userPeriodEnd", isUserPeriodEnd());
        attributes.put("servicesSetupFee", isServicesSetupFee());
        attributes.put("switchGlCode", getSwitchGlCode());
        attributes.put("resetCycleCountonSwitch", isResetCycleCountonSwitch());
        attributes.put("noRefundOnSwitch", isNoRefundOnSwitch());
        attributes.put("carryOverBank", isCarryOverBank());
        attributes.put("accountResetRemainBank", getAccountResetRemainBank());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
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
        Long accountsSwitchFeesIndex = (Long) attributes.get("accountsSwitchFeesIndex");
        if (accountsSwitchFeesIndex != null)
        {
            setAccountsSwitchFeesIndex(accountsSwitchFeesIndex);
        }
        Integer origAccountIndex = (Integer) attributes.get("origAccountIndex");
        if (origAccountIndex != null)
        {
            setOrigAccountIndex(origAccountIndex);
        }
        Integer destAccountIndex = (Integer) attributes.get("destAccountIndex");
        if (destAccountIndex != null)
        {
            setDestAccountIndex(destAccountIndex);
        }
        Float charge = (Float) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        Boolean adminImmediate = (Boolean) attributes.get("adminImmediate");
        if (adminImmediate != null)
        {
            setAdminImmediate(adminImmediate);
        }
        Boolean adminPeriodEnd = (Boolean) attributes.get("adminPeriodEnd");
        if (adminPeriodEnd != null)
        {
            setAdminPeriodEnd(adminPeriodEnd);
        }
        Boolean userImmediate = (Boolean) attributes.get("userImmediate");
        if (userImmediate != null)
        {
            setUserImmediate(userImmediate);
        }
        Boolean userPeriodEnd = (Boolean) attributes.get("userPeriodEnd");
        if (userPeriodEnd != null)
        {
            setUserPeriodEnd(userPeriodEnd);
        }
        Boolean servicesSetupFee = (Boolean) attributes.get("servicesSetupFee");
        if (servicesSetupFee != null)
        {
            setServicesSetupFee(servicesSetupFee);
        }
        Integer switchGlCode = (Integer) attributes.get("switchGlCode");
        if (switchGlCode != null)
        {
            setSwitchGlCode(switchGlCode);
        }
        Boolean resetCycleCountonSwitch = (Boolean) attributes.get("resetCycleCountonSwitch");
        if (resetCycleCountonSwitch != null)
        {
            setResetCycleCountonSwitch(resetCycleCountonSwitch);
        }
        Boolean noRefundOnSwitch = (Boolean) attributes.get("noRefundOnSwitch");
        if (noRefundOnSwitch != null)
        {
            setNoRefundOnSwitch(noRefundOnSwitch);
        }
        Boolean carryOverBank = (Boolean) attributes.get("carryOverBank");
        if (carryOverBank != null)
        {
            setCarryOverBank(carryOverBank);
        }
        Integer accountResetRemainBank = (Integer) attributes.get("accountResetRemainBank");
        if (accountResetRemainBank != null)
        {
            setAccountResetRemainBank(accountResetRemainBank);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        Integer customNumField1 = (Integer) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Integer customNumField2 = (Integer) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Integer customNumField3 = (Integer) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Integer customNumField4 = (Integer) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Integer customNumField5 = (Integer) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
    }


    /**
     * Returns the account reset remain bank of this accounts switch fees.
     *
     * @return the account reset remain bank of this accounts switch fees
     */
    @Override
    public int getAccountResetRemainBank()
    {
        return model.getAccountResetRemainBank();
    }


    /**
     * Returns the accounts switch fees index of this accounts switch fees.
     *
     * @return the accounts switch fees index of this accounts switch fees
     */
    @Override
    public long getAccountsSwitchFeesIndex()
    {
        return model.getAccountsSwitchFeesIndex();
    }


    /**
     * Returns the admin immediate of this accounts switch fees.
     *
     * @return the admin immediate of this accounts switch fees
     */
    @Override
    public boolean getAdminImmediate()
    {
        return model.getAdminImmediate();
    }


    /**
     * Returns the admin period end of this accounts switch fees.
     *
     * @return the admin period end of this accounts switch fees
     */
    @Override
    public boolean getAdminPeriodEnd()
    {
        return model.getAdminPeriodEnd();
    }


    /**
     * Returns the carry over bank of this accounts switch fees.
     *
     * @return the carry over bank of this accounts switch fees
     */
    @Override
    public boolean getCarryOverBank()
    {
        return model.getCarryOverBank();
    }


    /**
     * Returns the charge of this accounts switch fees.
     *
     * @return the charge of this accounts switch fees
     */
    @Override
    public float getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the company ID of this accounts switch fees.
     *
     * @return the company ID of this accounts switch fees
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom field1 of this accounts switch fees.
     *
     * @return the custom field1 of this accounts switch fees
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this accounts switch fees.
     *
     * @return the custom field2 of this accounts switch fees
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this accounts switch fees.
     *
     * @return the custom field3 of this accounts switch fees
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this accounts switch fees.
     *
     * @return the custom field4 of this accounts switch fees
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this accounts switch fees.
     *
     * @return the custom field5 of this accounts switch fees
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this accounts switch fees.
     *
     * @return the custom num field1 of this accounts switch fees
     */
    @Override
    public int getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this accounts switch fees.
     *
     * @return the custom num field2 of this accounts switch fees
     */
    @Override
    public int getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this accounts switch fees.
     *
     * @return the custom num field3 of this accounts switch fees
     */
    @Override
    public int getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this accounts switch fees.
     *
     * @return the custom num field4 of this accounts switch fees
     */
    @Override
    public int getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this accounts switch fees.
     *
     * @return the custom num field5 of this accounts switch fees
     */
    @Override
    public int getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the dest account index of this accounts switch fees.
     *
     * @return the dest account index of this accounts switch fees
     */
    @Override
    public int getDestAccountIndex()
    {
        return model.getDestAccountIndex();
    }


    /**
     * Returns the no refund on switch of this accounts switch fees.
     *
     * @return the no refund on switch of this accounts switch fees
     */
    @Override
    public boolean getNoRefundOnSwitch()
    {
        return model.getNoRefundOnSwitch();
    }


    /**
     * Returns the orig account index of this accounts switch fees.
     *
     * @return the orig account index of this accounts switch fees
     */
    @Override
    public int getOrigAccountIndex()
    {
        return model.getOrigAccountIndex();
    }


    /**
     * Returns the primary key of this accounts switch fees.
     *
     * @return the primary key of this accounts switch fees
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reset cycle counton switch of this accounts switch fees.
     *
     * @return the reset cycle counton switch of this accounts switch fees
     */
    @Override
    public boolean getResetCycleCountonSwitch()
    {
        return model.getResetCycleCountonSwitch();
    }


    /**
     * Returns the services setup fee of this accounts switch fees.
     *
     * @return the services setup fee of this accounts switch fees
     */
    @Override
    public boolean getServicesSetupFee()
    {
        return model.getServicesSetupFee();
    }


    /**
     * Returns the switch gl code of this accounts switch fees.
     *
     * @return the switch gl code of this accounts switch fees
     */
    @Override
    public int getSwitchGlCode()
    {
        return model.getSwitchGlCode();
    }


    /**
     * Returns the user immediate of this accounts switch fees.
     *
     * @return the user immediate of this accounts switch fees
     */
    @Override
    public boolean getUserImmediate()
    {
        return model.getUserImmediate();
    }


    /**
     * Returns the user period end of this accounts switch fees.
     *
     * @return the user period end of this accounts switch fees
     */
    @Override
    public boolean getUserPeriodEnd()
    {
        return model.getUserPeriodEnd();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is admin immediate.
     *
     * @return <code>true</code> if this accounts switch fees is admin immediate;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isAdminImmediate()
    {
        return model.isAdminImmediate();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is admin period end.
     *
     * @return <code>true</code> if this accounts switch fees is admin period end;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isAdminPeriodEnd()
    {
        return model.isAdminPeriodEnd();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is carry over bank.
     *
     * @return <code>true</code> if this accounts switch fees is carry over bank;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isCarryOverBank()
    {
        return model.isCarryOverBank();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is no refund on switch.
     *
     * @return <code>true</code> if this accounts switch fees is no refund on switch;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isNoRefundOnSwitch()
    {
        return model.isNoRefundOnSwitch();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is reset cycle counton
     * switch.
     *
     * @return <code>true</code> if this accounts switch fees is reset cycle counton
     *         switch; <code>false</code> otherwise
     */
    @Override
    public boolean isResetCycleCountonSwitch()
    {
        return model.isResetCycleCountonSwitch();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is services setup fee.
     *
     * @return <code>true</code> if this accounts switch fees is services setup fee;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isServicesSetupFee()
    {
        return model.isServicesSetupFee();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is user immediate.
     *
     * @return <code>true</code> if this accounts switch fees is user immediate;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isUserImmediate()
    {
        return model.isUserImmediate();
    }


    /**
     * Returns <code>true</code> if this accounts switch fees is user period end.
     *
     * @return <code>true</code> if this accounts switch fees is user period end;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isUserPeriodEnd()
    {
        return model.isUserPeriodEnd();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the account reset remain bank of this accounts switch fees.
     *
     * @param accountResetRemainBank the account reset remain bank of this accounts switch
     *            fees
     */
    @Override
    public void setAccountResetRemainBank(int accountResetRemainBank)
    {
        model.setAccountResetRemainBank(accountResetRemainBank);
    }


    /**
     * Sets the accounts switch fees index of this accounts switch fees.
     *
     * @param accountsSwitchFeesIndex the accounts switch fees index of this accounts
     *            switch fees
     */
    @Override
    public void setAccountsSwitchFeesIndex(long accountsSwitchFeesIndex)
    {
        model.setAccountsSwitchFeesIndex(accountsSwitchFeesIndex);
    }


    /**
     * Sets whether this accounts switch fees is admin immediate.
     *
     * @param adminImmediate the admin immediate of this accounts switch fees
     */
    @Override
    public void setAdminImmediate(boolean adminImmediate)
    {
        model.setAdminImmediate(adminImmediate);
    }


    /**
     * Sets whether this accounts switch fees is admin period end.
     *
     * @param adminPeriodEnd the admin period end of this accounts switch fees
     */
    @Override
    public void setAdminPeriodEnd(boolean adminPeriodEnd)
    {
        model.setAdminPeriodEnd(adminPeriodEnd);
    }


    /**
     * Sets whether this accounts switch fees is carry over bank.
     *
     * @param carryOverBank the carry over bank of this accounts switch fees
     */
    @Override
    public void setCarryOverBank(boolean carryOverBank)
    {
        model.setCarryOverBank(carryOverBank);
    }


    /**
     * Sets the charge of this accounts switch fees.
     *
     * @param charge the charge of this accounts switch fees
     */
    @Override
    public void setCharge(float charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the company ID of this accounts switch fees.
     *
     * @param companyId the company ID of this accounts switch fees
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom field1 of this accounts switch fees.
     *
     * @param customField1 the custom field1 of this accounts switch fees
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this accounts switch fees.
     *
     * @param customField2 the custom field2 of this accounts switch fees
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this accounts switch fees.
     *
     * @param customField3 the custom field3 of this accounts switch fees
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this accounts switch fees.
     *
     * @param customField4 the custom field4 of this accounts switch fees
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this accounts switch fees.
     *
     * @param customField5 the custom field5 of this accounts switch fees
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this accounts switch fees.
     *
     * @param customNumField1 the custom num field1 of this accounts switch fees
     */
    @Override
    public void setCustomNumField1(int customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this accounts switch fees.
     *
     * @param customNumField2 the custom num field2 of this accounts switch fees
     */
    @Override
    public void setCustomNumField2(int customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this accounts switch fees.
     *
     * @param customNumField3 the custom num field3 of this accounts switch fees
     */
    @Override
    public void setCustomNumField3(int customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this accounts switch fees.
     *
     * @param customNumField4 the custom num field4 of this accounts switch fees
     */
    @Override
    public void setCustomNumField4(int customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this accounts switch fees.
     *
     * @param customNumField5 the custom num field5 of this accounts switch fees
     */
    @Override
    public void setCustomNumField5(int customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the dest account index of this accounts switch fees.
     *
     * @param destAccountIndex the dest account index of this accounts switch fees
     */
    @Override
    public void setDestAccountIndex(int destAccountIndex)
    {
        model.setDestAccountIndex(destAccountIndex);
    }


    /**
     * Sets whether this accounts switch fees is no refund on switch.
     *
     * @param noRefundOnSwitch the no refund on switch of this accounts switch fees
     */
    @Override
    public void setNoRefundOnSwitch(boolean noRefundOnSwitch)
    {
        model.setNoRefundOnSwitch(noRefundOnSwitch);
    }


    /**
     * Sets the orig account index of this accounts switch fees.
     *
     * @param origAccountIndex the orig account index of this accounts switch fees
     */
    @Override
    public void setOrigAccountIndex(int origAccountIndex)
    {
        model.setOrigAccountIndex(origAccountIndex);
    }


    /**
     * Sets the primary key of this accounts switch fees.
     *
     * @param primaryKey the primary key of this accounts switch fees
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this accounts switch fees is reset cycle counton switch.
     *
     * @param resetCycleCountonSwitch the reset cycle counton switch of this accounts
     *            switch fees
     */
    @Override
    public void setResetCycleCountonSwitch(boolean resetCycleCountonSwitch)
    {
        model.setResetCycleCountonSwitch(resetCycleCountonSwitch);
    }


    /**
     * Sets whether this accounts switch fees is services setup fee.
     *
     * @param servicesSetupFee the services setup fee of this accounts switch fees
     */
    @Override
    public void setServicesSetupFee(boolean servicesSetupFee)
    {
        model.setServicesSetupFee(servicesSetupFee);
    }


    /**
     * Sets the switch gl code of this accounts switch fees.
     *
     * @param switchGlCode the switch gl code of this accounts switch fees
     */
    @Override
    public void setSwitchGlCode(int switchGlCode)
    {
        model.setSwitchGlCode(switchGlCode);
    }


    /**
     * Sets whether this accounts switch fees is user immediate.
     *
     * @param userImmediate the user immediate of this accounts switch fees
     */
    @Override
    public void setUserImmediate(boolean userImmediate)
    {
        model.setUserImmediate(userImmediate);
    }


    /**
     * Sets whether this accounts switch fees is user period end.
     *
     * @param userPeriodEnd the user period end of this accounts switch fees
     */
    @Override
    public void setUserPeriodEnd(boolean userPeriodEnd)
    {
        model.setUserPeriodEnd(userPeriodEnd);
    }


    @Override
    protected AccountsSwitchFeesWrapper wrap(AccountsSwitchFees accountsSwitchFees)
    {
        return new AccountsSwitchFeesWrapper(accountsSwitchFees);
    }
}