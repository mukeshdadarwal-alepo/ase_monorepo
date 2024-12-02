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
 * This class is a wrapper for {@link BankTypes}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankTypes
 * @generated
 */
public class BankTypesWrapper extends BaseModelWrapper<BankTypes> implements BankTypes, ModelWrapper<BankTypes>
{

    public BankTypesWrapper(BankTypes bankTypes)
    {
        super(bankTypes);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("bankName", getBankName());
        attributes.put("bankDescription", getBankDescription());
        attributes.put("bankCategory", getBankCategory());
        attributes.put("serviceUnitType", getServiceUnitType());
        attributes.put("isActive", getIsActive());
        attributes.put("isSharedBank", isIsSharedBank());
        attributes.put("creditLimitTokenLabel", getCreditLimitTokenLabel());
        attributes.put("usageMonitorKey", getUsageMonitorKey());
        attributes.put("glCodeForOverageUsage", getGlCodeForOverageUsage());
        attributes.put("isExternalBank", getIsExternalBank());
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
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        String bankName = (String) attributes.get("bankName");
        if (bankName != null)
        {
            setBankName(bankName);
        }
        String bankDescription = (String) attributes.get("bankDescription");
        if (bankDescription != null)
        {
            setBankDescription(bankDescription);
        }
        Integer bankCategory = (Integer) attributes.get("bankCategory");
        if (bankCategory != null)
        {
            setBankCategory(bankCategory);
        }
        String serviceUnitType = (String) attributes.get("serviceUnitType");
        if (serviceUnitType != null)
        {
            setServiceUnitType(serviceUnitType);
        }
        Integer isActive = (Integer) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
        Boolean isSharedBank = (Boolean) attributes.get("isSharedBank");
        if (isSharedBank != null)
        {
            setIsSharedBank(isSharedBank);
        }
        String creditLimitTokenLabel = (String) attributes.get("creditLimitTokenLabel");
        if (creditLimitTokenLabel != null)
        {
            setCreditLimitTokenLabel(creditLimitTokenLabel);
        }
        String usageMonitorKey = (String) attributes.get("usageMonitorKey");
        if (usageMonitorKey != null)
        {
            setUsageMonitorKey(usageMonitorKey);
        }
        Integer glCodeForOverageUsage = (Integer) attributes.get("glCodeForOverageUsage");
        if (glCodeForOverageUsage != null)
        {
            setGlCodeForOverageUsage(glCodeForOverageUsage);
        }
        Integer isExternalBank = (Integer) attributes.get("isExternalBank");
        if (isExternalBank != null)
        {
            setIsExternalBank(isExternalBank);
        }
    }


    /**
     * Returns the bank category of this bank types.
     *
     * @return the bank category of this bank types
     */
    @Override
    public int getBankCategory()
    {
        return model.getBankCategory();
    }


    /**
     * Returns the bank description of this bank types.
     *
     * @return the bank description of this bank types
     */
    @Override
    public String getBankDescription()
    {
        return model.getBankDescription();
    }


    /**
     * Returns the bank name of this bank types.
     *
     * @return the bank name of this bank types
     */
    @Override
    public String getBankName()
    {
        return model.getBankName();
    }


    /**
     * Returns the bank type index of this bank types.
     *
     * @return the bank type index of this bank types
     */
    @Override
    public long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this bank types.
     *
     * @return the company ID of this bank types
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit limit token label of this bank types.
     *
     * @return the credit limit token label of this bank types
     */
    @Override
    public String getCreditLimitTokenLabel()
    {
        return model.getCreditLimitTokenLabel();
    }


    /**
     * Returns the gl code for overage usage of this bank types.
     *
     * @return the gl code for overage usage of this bank types
     */
    @Override
    public int getGlCodeForOverageUsage()
    {
        return model.getGlCodeForOverageUsage();
    }


    /**
     * Returns the is active of this bank types.
     *
     * @return the is active of this bank types
     */
    @Override
    public int getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the is external bank of this bank types.
     *
     * @return the is external bank of this bank types
     */
    @Override
    public int getIsExternalBank()
    {
        return model.getIsExternalBank();
    }


    /**
     * Returns the is shared bank of this bank types.
     *
     * @return the is shared bank of this bank types
     */
    @Override
    public boolean getIsSharedBank()
    {
        return model.getIsSharedBank();
    }


    /**
     * Returns the primary key of this bank types.
     *
     * @return the primary key of this bank types
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service unit type of this bank types.
     *
     * @return the service unit type of this bank types
     */
    @Override
    public String getServiceUnitType()
    {
        return model.getServiceUnitType();
    }


    /**
     * Returns the usage monitor key of this bank types.
     *
     * @return the usage monitor key of this bank types
     */
    @Override
    public String getUsageMonitorKey()
    {
        return model.getUsageMonitorKey();
    }


    /**
     * Identifies if the current bank type is a bonus bank. Bonus banks are often used for
     * promotional credits or rewards.
     *
     * @return True if it is a bonus bank, false otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isBonusBank()
    {
        return model.isBonusBank();
    }


    /**
     * Returns <code>true</code> if this bank types is is shared bank.
     *
     * @return <code>true</code> if this bank types is is shared bank; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsSharedBank()
    {
        return model.isIsSharedBank();
    }


    /**
     * Determines if the current bank type is the main wallet. This method might throw
     * exceptions if issues occur while accessing portal or system resources.
     *
     * @return True if it is the main wallet, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isMainWallet();
    }


    /**
     * Checks if the current bank type represents a wallet bank. A wallet bank is
     * typically used for managing virtual currency or points within a system.
     *
     * @return True if it is a wallet bank, false otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isWalletBank()
    {
        return model.isWalletBank();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank category of this bank types.
     *
     * @param bankCategory the bank category of this bank types
     */
    @Override
    public void setBankCategory(int bankCategory)
    {
        model.setBankCategory(bankCategory);
    }


    /**
     * Sets the bank description of this bank types.
     *
     * @param bankDescription the bank description of this bank types
     */
    @Override
    public void setBankDescription(String bankDescription)
    {
        model.setBankDescription(bankDescription);
    }


    /**
     * Sets the bank name of this bank types.
     *
     * @param bankName the bank name of this bank types
     */
    @Override
    public void setBankName(String bankName)
    {
        model.setBankName(bankName);
    }


    /**
     * Sets the bank type index of this bank types.
     *
     * @param bankTypeIndex the bank type index of this bank types
     */
    @Override
    public void setBankTypeIndex(long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this bank types.
     *
     * @param companyId the company ID of this bank types
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit limit token label of this bank types.
     *
     * @param creditLimitTokenLabel the credit limit token label of this bank types
     */
    @Override
    public void setCreditLimitTokenLabel(String creditLimitTokenLabel)
    {
        model.setCreditLimitTokenLabel(creditLimitTokenLabel);
    }


    /**
     * Sets the gl code for overage usage of this bank types.
     *
     * @param glCodeForOverageUsage the gl code for overage usage of this bank types
     */
    @Override
    public void setGlCodeForOverageUsage(int glCodeForOverageUsage)
    {
        model.setGlCodeForOverageUsage(glCodeForOverageUsage);
    }


    /**
     * Sets the is active of this bank types.
     *
     * @param isActive the is active of this bank types
     */
    @Override
    public void setIsActive(int isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets the is external bank of this bank types.
     *
     * @param isExternalBank the is external bank of this bank types
     */
    @Override
    public void setIsExternalBank(int isExternalBank)
    {
        model.setIsExternalBank(isExternalBank);
    }


    /**
     * Sets whether this bank types is is shared bank.
     *
     * @param isSharedBank the is shared bank of this bank types
     */
    @Override
    public void setIsSharedBank(boolean isSharedBank)
    {
        model.setIsSharedBank(isSharedBank);
    }


    /**
     * Sets the primary key of this bank types.
     *
     * @param primaryKey the primary key of this bank types
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service unit type of this bank types.
     *
     * @param serviceUnitType the service unit type of this bank types
     */
    @Override
    public void setServiceUnitType(String serviceUnitType)
    {
        model.setServiceUnitType(serviceUnitType);
    }


    /**
     * Sets the usage monitor key of this bank types.
     *
     * @param usageMonitorKey the usage monitor key of this bank types
     */
    @Override
    public void setUsageMonitorKey(String usageMonitorKey)
    {
        model.setUsageMonitorKey(usageMonitorKey);
    }


    @Override
    protected BankTypesWrapper wrap(BankTypes bankTypes)
    {
        return new BankTypesWrapper(bankTypes);
    }
}