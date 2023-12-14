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
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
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