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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AffiliateAllowances}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowances
 * @generated
 */
public class AffiliateAllowancesWrapper extends BaseModelWrapper<AffiliateAllowances>
        implements
            AffiliateAllowances,
            ModelWrapper<AffiliateAllowances>
{

    public AffiliateAllowancesWrapper(AffiliateAllowances affiliateAllowances)
    {
        super(affiliateAllowances);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("bankInstanceIndex", getBankInstanceIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("balance", getBalance());
        attributes.put("startDate", getStartDate());
        attributes.put("validityDate", getValidityDate());
        attributes.put("creditLimit", getCreditLimit());
        attributes.put("isUnlimitedBank", isIsUnlimitedBank());
        attributes.put("customInfo1", getCustomInfo1());
        attributes.put("customInfo2", getCustomInfo2());
        attributes.put("customInfo3", getCustomInfo3());
        attributes.put("customInfo4", getCustomInfo4());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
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
        Long bankInstanceIndex = (Long) attributes.get("bankInstanceIndex");
        if (bankInstanceIndex != null)
        {
            setBankInstanceIndex(bankInstanceIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        Double balance = (Double) attributes.get("balance");
        if (balance != null)
        {
            setBalance(balance);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date validityDate = (Date) attributes.get("validityDate");
        if (validityDate != null)
        {
            setValidityDate(validityDate);
        }
        Double creditLimit = (Double) attributes.get("creditLimit");
        if (creditLimit != null)
        {
            setCreditLimit(creditLimit);
        }
        Boolean isUnlimitedBank = (Boolean) attributes.get("isUnlimitedBank");
        if (isUnlimitedBank != null)
        {
            setIsUnlimitedBank(isUnlimitedBank);
        }
        String customInfo1 = (String) attributes.get("customInfo1");
        if (customInfo1 != null)
        {
            setCustomInfo1(customInfo1);
        }
        String customInfo2 = (String) attributes.get("customInfo2");
        if (customInfo2 != null)
        {
            setCustomInfo2(customInfo2);
        }
        String customInfo3 = (String) attributes.get("customInfo3");
        if (customInfo3 != null)
        {
            setCustomInfo3(customInfo3);
        }
        String customInfo4 = (String) attributes.get("customInfo4");
        if (customInfo4 != null)
        {
            setCustomInfo4(customInfo4);
        }
        Long customNumField1 = (Long) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Long customNumField2 = (Long) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
    }


    /**
     * Returns the affiliate index of this affiliate allowances.
     *
     * @return the affiliate index of this affiliate allowances
     */
    @Override
    public Long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the balance of this affiliate allowances.
     *
     * @return the balance of this affiliate allowances
     */
    @Override
    public double getBalance()
    {
        return model.getBalance();
    }


    /**
     * Returns the bank instance index of this affiliate allowances.
     *
     * @return the bank instance index of this affiliate allowances
     */
    @Override
    public long getBankInstanceIndex()
    {
        return model.getBankInstanceIndex();
    }


    /**
     * Retrieves the name of the bank associated with the current affiliate.
     *
     * @return The name of the bank.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getBankName();
    }


    /**
     * Returns the bank type index of this affiliate allowances.
     *
     * @return the bank type index of this affiliate allowances
     */
    @Override
    public Long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this affiliate allowances.
     *
     * @return the company ID of this affiliate allowances
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit limit of this affiliate allowances.
     *
     * @return the credit limit of this affiliate allowances
     */
    @Override
    public double getCreditLimit()
    {
        return model.getCreditLimit();
    }


    /**
     * Returns the custom info1 of this affiliate allowances.
     *
     * @return the custom info1 of this affiliate allowances
     */
    @Override
    public String getCustomInfo1()
    {
        return model.getCustomInfo1();
    }


    /**
     * Returns the custom info2 of this affiliate allowances.
     *
     * @return the custom info2 of this affiliate allowances
     */
    @Override
    public String getCustomInfo2()
    {
        return model.getCustomInfo2();
    }


    /**
     * Returns the custom info3 of this affiliate allowances.
     *
     * @return the custom info3 of this affiliate allowances
     */
    @Override
    public String getCustomInfo3()
    {
        return model.getCustomInfo3();
    }


    /**
     * Returns the custom info4 of this affiliate allowances.
     *
     * @return the custom info4 of this affiliate allowances
     */
    @Override
    public String getCustomInfo4()
    {
        return model.getCustomInfo4();
    }


    /**
     * Returns the custom num field1 of this affiliate allowances.
     *
     * @return the custom num field1 of this affiliate allowances
     */
    @Override
    public Long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this affiliate allowances.
     *
     * @return the custom num field2 of this affiliate allowances
     */
    @Override
    public Long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the is unlimited bank of this affiliate allowances.
     *
     * @return the is unlimited bank of this affiliate allowances
     */
    @Override
    public boolean getIsUnlimitedBank()
    {
        return model.getIsUnlimitedBank();
    }


    /**
     * Returns the primary key of this affiliate allowances.
     *
     * @return the primary key of this affiliate allowances
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the start date of this affiliate allowances.
     *
     * @return the start date of this affiliate allowances
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the validity date of this affiliate allowances.
     *
     * @return the validity date of this affiliate allowances
     */
    @Override
    public Date getValidityDate()
    {
        return model.getValidityDate();
    }


    /**
     * Returns <code>true</code> if this affiliate allowances is is unlimited bank.
     *
     * @return <code>true</code> if this affiliate allowances is is unlimited bank;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsUnlimitedBank()
    {
        return model.isIsUnlimitedBank();
    }


    /**
     * Checks if the current affiliate is associated with a wallet bank.
     *
     * @return True if the affiliate is a wallet bank, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean isWalletBank() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isWalletBank();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this affiliate allowances.
     *
     * @param affiliateIndex the affiliate index of this affiliate allowances
     */
    @Override
    public void setAffiliateIndex(Long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the balance of this affiliate allowances.
     *
     * @param balance the balance of this affiliate allowances
     */
    @Override
    public void setBalance(double balance)
    {
        model.setBalance(balance);
    }


    /**
     * Sets the bank instance index of this affiliate allowances.
     *
     * @param bankInstanceIndex the bank instance index of this affiliate allowances
     */
    @Override
    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        model.setBankInstanceIndex(bankInstanceIndex);
    }


    /**
     * Sets the bank type index of this affiliate allowances.
     *
     * @param bankTypeIndex the bank type index of this affiliate allowances
     */
    @Override
    public void setBankTypeIndex(Long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this affiliate allowances.
     *
     * @param companyId the company ID of this affiliate allowances
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit limit of this affiliate allowances.
     *
     * @param creditLimit the credit limit of this affiliate allowances
     */
    @Override
    public void setCreditLimit(double creditLimit)
    {
        model.setCreditLimit(creditLimit);
    }


    /**
     * Sets the custom info1 of this affiliate allowances.
     *
     * @param customInfo1 the custom info1 of this affiliate allowances
     */
    @Override
    public void setCustomInfo1(String customInfo1)
    {
        model.setCustomInfo1(customInfo1);
    }


    /**
     * Sets the custom info2 of this affiliate allowances.
     *
     * @param customInfo2 the custom info2 of this affiliate allowances
     */
    @Override
    public void setCustomInfo2(String customInfo2)
    {
        model.setCustomInfo2(customInfo2);
    }


    /**
     * Sets the custom info3 of this affiliate allowances.
     *
     * @param customInfo3 the custom info3 of this affiliate allowances
     */
    @Override
    public void setCustomInfo3(String customInfo3)
    {
        model.setCustomInfo3(customInfo3);
    }


    /**
     * Sets the custom info4 of this affiliate allowances.
     *
     * @param customInfo4 the custom info4 of this affiliate allowances
     */
    @Override
    public void setCustomInfo4(String customInfo4)
    {
        model.setCustomInfo4(customInfo4);
    }


    /**
     * Sets the custom num field1 of this affiliate allowances.
     *
     * @param customNumField1 the custom num field1 of this affiliate allowances
     */
    @Override
    public void setCustomNumField1(Long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this affiliate allowances.
     *
     * @param customNumField2 the custom num field2 of this affiliate allowances
     */
    @Override
    public void setCustomNumField2(Long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets whether this affiliate allowances is is unlimited bank.
     *
     * @param isUnlimitedBank the is unlimited bank of this affiliate allowances
     */
    @Override
    public void setIsUnlimitedBank(boolean isUnlimitedBank)
    {
        model.setIsUnlimitedBank(isUnlimitedBank);
    }


    /**
     * Sets the primary key of this affiliate allowances.
     *
     * @param primaryKey the primary key of this affiliate allowances
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the start date of this affiliate allowances.
     *
     * @param startDate the start date of this affiliate allowances
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the validity date of this affiliate allowances.
     *
     * @param validityDate the validity date of this affiliate allowances
     */
    @Override
    public void setValidityDate(Date validityDate)
    {
        model.setValidityDate(validityDate);
    }


    @Override
    protected AffiliateAllowancesWrapper wrap(AffiliateAllowances affiliateAllowances)
    {
        return new AffiliateAllowancesWrapper(affiliateAllowances);
    }
}