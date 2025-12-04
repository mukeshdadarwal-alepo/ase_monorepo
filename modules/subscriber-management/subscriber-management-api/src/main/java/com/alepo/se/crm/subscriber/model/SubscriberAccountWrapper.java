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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberAccount}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccount
 * @generated
 */
public class SubscriberAccountWrapper extends BaseModelWrapper<SubscriberAccount> implements ModelWrapper<SubscriberAccount>, SubscriberAccount
{

    public SubscriberAccountWrapper(SubscriberAccount subscriberAccount)
    {
        super(subscriberAccount);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("accountIndex", getAccountIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("status", getStatus());
        attributes.put("encryptionMethod", getEncryptionMethod());
        attributes.put("directDebitDays", getDirectDebitDays());
        attributes.put("CNF5", getCNF5());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifiedDate", getModifiedDate());
        attributes.put("DF3", getDF3());
        attributes.put("DF4", getDF4());
        attributes.put("DF5", getDF5());
        attributes.put("encryptedAccountHoldersName", getEncryptedAccountHoldersName());
        attributes.put("encryptedAccountNumber", getEncryptedAccountNumber());
        attributes.put("encryptedBankName", getEncryptedBankName());
        attributes.put("encryptedBranchCode", getEncryptedBranchCode());
        attributes.put("encryptedBranchAddress", getEncryptedBranchAddress());
        attributes.put("encryptedAccountType", getEncryptedAccountType());
        attributes.put("encryptedCustomField7", getEncryptedCustomField7());
        attributes.put("encryptedCustomField8", getEncryptedCustomField8());
        attributes.put("encryptedCustomField9", getEncryptedCustomField9());
        attributes.put("encryptedCustomField10", getEncryptedCustomField10());
        attributes.put("encryptedCustomField11", getEncryptedCustomField11());
        attributes.put("encryptedCustomField12", getEncryptedCustomField12());
        attributes.put("encryptedCustomField13", getEncryptedCustomField13());
        attributes.put("encryptedCustomField14", getEncryptedCustomField14());
        attributes.put("encryptedCustomField15", getEncryptedCustomField15());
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
        Long accountIndex = (Long) attributes.get("accountIndex");
        if (accountIndex != null)
        {
            setAccountIndex(accountIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Long encryptionMethod = (Long) attributes.get("encryptionMethod");
        if (encryptionMethod != null)
        {
            setEncryptionMethod(encryptionMethod);
        }
        Integer directDebitDays = (Integer) attributes.get("directDebitDays");
        if (directDebitDays != null)
        {
            setDirectDebitDays(directDebitDays);
        }
        Long CNF5 = (Long) attributes.get("CNF5");
        if (CNF5 != null)
        {
            setCNF5(CNF5);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date modifiedDate = (Date) attributes.get("modifiedDate");
        if (modifiedDate != null)
        {
            setModifiedDate(modifiedDate);
        }
        Date DF3 = (Date) attributes.get("DF3");
        if (DF3 != null)
        {
            setDF3(DF3);
        }
        Date DF4 = (Date) attributes.get("DF4");
        if (DF4 != null)
        {
            setDF4(DF4);
        }
        Date DF5 = (Date) attributes.get("DF5");
        if (DF5 != null)
        {
            setDF5(DF5);
        }
        String encryptedAccountHoldersName = (String) attributes.get("encryptedAccountHoldersName");
        if (encryptedAccountHoldersName != null)
        {
            setEncryptedAccountHoldersName(encryptedAccountHoldersName);
        }
        String encryptedAccountNumber = (String) attributes.get("encryptedAccountNumber");
        if (encryptedAccountNumber != null)
        {
            setEncryptedAccountNumber(encryptedAccountNumber);
        }
        String encryptedBankName = (String) attributes.get("encryptedBankName");
        if (encryptedBankName != null)
        {
            setEncryptedBankName(encryptedBankName);
        }
        String encryptedBranchCode = (String) attributes.get("encryptedBranchCode");
        if (encryptedBranchCode != null)
        {
            setEncryptedBranchCode(encryptedBranchCode);
        }
        String encryptedBranchAddress = (String) attributes.get("encryptedBranchAddress");
        if (encryptedBranchAddress != null)
        {
            setEncryptedBranchAddress(encryptedBranchAddress);
        }
        String encryptedAccountType = (String) attributes.get("encryptedAccountType");
        if (encryptedAccountType != null)
        {
            setEncryptedAccountType(encryptedAccountType);
        }
        String encryptedCustomField7 = (String) attributes.get("encryptedCustomField7");
        if (encryptedCustomField7 != null)
        {
            setEncryptedCustomField7(encryptedCustomField7);
        }
        String encryptedCustomField8 = (String) attributes.get("encryptedCustomField8");
        if (encryptedCustomField8 != null)
        {
            setEncryptedCustomField8(encryptedCustomField8);
        }
        String encryptedCustomField9 = (String) attributes.get("encryptedCustomField9");
        if (encryptedCustomField9 != null)
        {
            setEncryptedCustomField9(encryptedCustomField9);
        }
        String encryptedCustomField10 = (String) attributes.get("encryptedCustomField10");
        if (encryptedCustomField10 != null)
        {
            setEncryptedCustomField10(encryptedCustomField10);
        }
        String encryptedCustomField11 = (String) attributes.get("encryptedCustomField11");
        if (encryptedCustomField11 != null)
        {
            setEncryptedCustomField11(encryptedCustomField11);
        }
        String encryptedCustomField12 = (String) attributes.get("encryptedCustomField12");
        if (encryptedCustomField12 != null)
        {
            setEncryptedCustomField12(encryptedCustomField12);
        }
        String encryptedCustomField13 = (String) attributes.get("encryptedCustomField13");
        if (encryptedCustomField13 != null)
        {
            setEncryptedCustomField13(encryptedCustomField13);
        }
        String encryptedCustomField14 = (String) attributes.get("encryptedCustomField14");
        if (encryptedCustomField14 != null)
        {
            setEncryptedCustomField14(encryptedCustomField14);
        }
        String encryptedCustomField15 = (String) attributes.get("encryptedCustomField15");
        if (encryptedCustomField15 != null)
        {
            setEncryptedCustomField15(encryptedCustomField15);
        }
    }


    /**
     * Retrieves the name of the account holder. This method returns the stored name of
     * the individual or entity that holds the account.
     *
     * @return The account holder's name as a String. @AIGeneratedComment.
     */
    @Override
    public String getAccountHoldersName()
    {
        return model.getAccountHoldersName();
    }


    /**
     * Returns the account index of this subscriber account.
     *
     * @return the account index of this subscriber account
     */
    @Override
    public long getAccountIndex()
    {
        return model.getAccountIndex();
    }


    /**
     * Retrieves the account number associated with the bank account. This method returns
     * the stored account number which is a unique identifier for the account.
     *
     * @return The account number as a String. @AIGeneratedComment.
     */
    @Override
    public String getAccountNumber()
    {
        return model.getAccountNumber();
    }


    /**
     * Retrieves the account type of the current instance. The account type is used to
     * categorize the type of account for business logic differentiation.
     *
     * @return The account type of the instance, or null if not set. @AIGeneratedComment.
     */
    @Override
    public String getAccountType()
    {
        return model.getAccountType();
    }


    /**
     * Retrieves the name of the bank where the account is held. This method returns the
     * stored name of the bank.
     *
     * @return The name of the bank as a String. @AIGeneratedComment.
     */
    @Override
    public String getBankName()
    {
        return model.getBankName();
    }


    /**
     * Retrieves the address of the branch associated with the account. This method
     * returns the stored address value representing the physical location of the branch.
     *
     * @return The address of the branch as a String. @AIGeneratedComment.
     */
    @Override
    public String getBranchAddress()
    {
        return model.getBranchAddress();
    }


    /**
     * Retrieves the branch code associated with the account. This method returns the
     * stored branch code which is a unique identifier for the branch of the bank.
     *
     * @return The code of the branch as a String. @AIGeneratedComment.
     */
    @Override
    public String getBranchCode()
    {
        return model.getBranchCode();
    }


    /**
     * Returns the cnf5 of this subscriber account.
     *
     * @return the cnf5 of this subscriber account
     */
    @Override
    public long getCNF5()
    {
        return model.getCNF5();
    }


    /**
     * Returns the company ID of this subscriber account.
     *
     * @return the company ID of this subscriber account
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this subscriber account.
     *
     * @return the create date of this subscriber account
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Retrieves the value of the custom field 10 from the current instance. This field
     * typically holds additional, context-specific information.
     *
     * @return The value of custom field 10, or null if not set. @AIGeneratedComment.
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Retrieves the value of the custom field 7 from the current instance. Custom field 7
     * is designed to hold additional data that may be necessary for certain operations.
     *
     * @return The value of custom field 7, or null if not set. @AIGeneratedComment.
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Retrieves the value of the custom field 8 from the current instance. The custom
     * field 8 is often used for additional information that needs to be associated with
     * an object.
     *
     * @return The value of custom field 8, or null if not set. @AIGeneratedComment.
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Retrieves the value of the custom field 9 from the current instance. This field is
     * intended for storing additional data that does not fit in predefined fields.
     *
     * @return The value of custom field 9, or null if not set. @AIGeneratedComment.
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Returns the df3 of this subscriber account.
     *
     * @return the df3 of this subscriber account
     */
    @Override
    public Date getDF3()
    {
        return model.getDF3();
    }


    /**
     * Returns the df4 of this subscriber account.
     *
     * @return the df4 of this subscriber account
     */
    @Override
    public Date getDF4()
    {
        return model.getDF4();
    }


    /**
     * Returns the df5 of this subscriber account.
     *
     * @return the df5 of this subscriber account
     */
    @Override
    public Date getDF5()
    {
        return model.getDF5();
    }


    /**
     * Returns the direct debit days of this subscriber account.
     *
     * @return the direct debit days of this subscriber account
     */
    @Override
    public int getDirectDebitDays()
    {
        return model.getDirectDebitDays();
    }


    /**
     * Returns the encrypted account holders name of this subscriber account.
     *
     * @return the encrypted account holders name of this subscriber account
     */
    @Override
    public String getEncryptedAccountHoldersName()
    {
        return model.getEncryptedAccountHoldersName();
    }


    /**
     * Returns the encrypted account number of this subscriber account.
     *
     * @return the encrypted account number of this subscriber account
     */
    @Override
    public String getEncryptedAccountNumber()
    {
        return model.getEncryptedAccountNumber();
    }


    /**
     * Returns the encrypted account type of this subscriber account.
     *
     * @return the encrypted account type of this subscriber account
     */
    @Override
    public String getEncryptedAccountType()
    {
        return model.getEncryptedAccountType();
    }


    /**
     * Returns the encrypted bank name of this subscriber account.
     *
     * @return the encrypted bank name of this subscriber account
     */
    @Override
    public String getEncryptedBankName()
    {
        return model.getEncryptedBankName();
    }


    /**
     * Returns the encrypted branch address of this subscriber account.
     *
     * @return the encrypted branch address of this subscriber account
     */
    @Override
    public String getEncryptedBranchAddress()
    {
        return model.getEncryptedBranchAddress();
    }


    /**
     * Returns the encrypted branch code of this subscriber account.
     *
     * @return the encrypted branch code of this subscriber account
     */
    @Override
    public String getEncryptedBranchCode()
    {
        return model.getEncryptedBranchCode();
    }


    /**
     * Returns the encrypted custom field10 of this subscriber account.
     *
     * @return the encrypted custom field10 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField10()
    {
        return model.getEncryptedCustomField10();
    }


    /**
     * Returns the encrypted custom field11 of this subscriber account.
     *
     * @return the encrypted custom field11 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField11()
    {
        return model.getEncryptedCustomField11();
    }


    /**
     * Returns the encrypted custom field12 of this subscriber account.
     *
     * @return the encrypted custom field12 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField12()
    {
        return model.getEncryptedCustomField12();
    }


    /**
     * Returns the encrypted custom field13 of this subscriber account.
     *
     * @return the encrypted custom field13 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField13()
    {
        return model.getEncryptedCustomField13();
    }


    /**
     * Returns the encrypted custom field14 of this subscriber account.
     *
     * @return the encrypted custom field14 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField14()
    {
        return model.getEncryptedCustomField14();
    }


    /**
     * Returns the encrypted custom field15 of this subscriber account.
     *
     * @return the encrypted custom field15 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField15()
    {
        return model.getEncryptedCustomField15();
    }


    /**
     * Returns the encrypted custom field7 of this subscriber account.
     *
     * @return the encrypted custom field7 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField7()
    {
        return model.getEncryptedCustomField7();
    }


    /**
     * Returns the encrypted custom field8 of this subscriber account.
     *
     * @return the encrypted custom field8 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField8()
    {
        return model.getEncryptedCustomField8();
    }


    /**
     * Returns the encrypted custom field9 of this subscriber account.
     *
     * @return the encrypted custom field9 of this subscriber account
     */
    @Override
    public String getEncryptedCustomField9()
    {
        return model.getEncryptedCustomField9();
    }


    /**
     * Returns the encryption method of this subscriber account.
     *
     * @return the encryption method of this subscriber account
     */
    @Override
    public long getEncryptionMethod()
    {
        return model.getEncryptionMethod();
    }


    /**
     * Returns the modified date of this subscriber account.
     *
     * @return the modified date of this subscriber account
     */
    @Override
    public Date getModifiedDate()
    {
        return model.getModifiedDate();
    }


    /**
     * Returns the primary key of this subscriber account.
     *
     * @return the primary key of this subscriber account
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this subscriber account.
     *
     * @return the status of this subscriber account
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber index of this subscriber account.
     *
     * @return the subscriber index of this subscriber account
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the name of the account holder. This method updates the account holder's name
     * property with the provided name.
     *
     * @param accountHoldersName_ The new name of the account holder to
     *            set. @AIGeneratedComment.
     */
    @Override
    public void setAccountHoldersName(String accountHoldersName_)
    {
        model.setAccountHoldersName(accountHoldersName_);
    }


    /**
     * Sets the account index of this subscriber account.
     *
     * @param accountIndex the account index of this subscriber account
     */
    @Override
    public void setAccountIndex(long accountIndex)
    {
        model.setAccountIndex(accountIndex);
    }


    /**
     * Sets the account number associated with the bank account. This method updates the
     * account number property with the provided account number.
     *
     * @param accountNumber_ The new account number to set. @AIGeneratedComment.
     */
    @Override
    public void setAccountNumber(String accountNumber_)
    {
        model.setAccountNumber(accountNumber_);
    }


    /**
     * Sets the account type for the current instance. This method allows the
     * classification of the account which can be important for various business rules.
     *
     * @param accountType_ The new account type to be set. @AIGeneratedComment.
     */
    @Override
    public void setAccountType(String accountType_)
    {
        model.setAccountType(accountType_);
    }


    /**
     * Sets the name of the bank where the account is held. This method updates the bank
     * name property with the provided name.
     *
     * @param bankName_ The new name of the bank to set. @AIGeneratedComment.
     */
    @Override
    public void setBankName(String bankName_)
    {
        model.setBankName(bankName_);
    }


    /**
     * Sets the address of the branch associated with the account. This method updates the
     * branch address property with the provided address.
     *
     * @param branchAddress_ The new address of the branch to set. @AIGeneratedComment.
     */
    @Override
    public void setBranchAddress(String branchAddress_)
    {
        model.setBranchAddress(branchAddress_);
    }


    /**
     * Sets the branch code associated with the account. This method updates the branch
     * code property with the provided code.
     *
     * @param branchCode_ The new code of the branch to set. @AIGeneratedComment.
     */
    @Override
    public void setBranchCode(String branchCode_)
    {
        model.setBranchCode(branchCode_);
    }


    /**
     * Sets the cnf5 of this subscriber account.
     *
     * @param CNF5 the cnf5 of this subscriber account
     */
    @Override
    public void setCNF5(long CNF5)
    {
        model.setCNF5(CNF5);
    }


    /**
     * Sets the company ID of this subscriber account.
     *
     * @param companyId the company ID of this subscriber account
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this subscriber account.
     *
     * @param createDate the create date of this subscriber account
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the value of the custom field 10 for the current instance. Custom field 10 is
     * used to store additional, context-specific information.
     *
     * @param customField10_ The new value for custom field 10. @AIGeneratedComment.
     */
    @Override
    public void setCustomField10(String customField10_)
    {
        model.setCustomField10(customField10_);
    }


    /**
     * Sets the value of the custom field 7 for the current instance. This custom field is
     * intended to capture extra information that may be needed for processing.
     *
     * @param customField7_ The new value for custom field 7. @AIGeneratedComment.
     */
    @Override
    public void setCustomField7(String customField7_)
    {
        model.setCustomField7(customField7_);
    }


    /**
     * Sets the value of the custom field 8 for the current instance. The custom field 8
     * is a flexible attribute that can be used for extra information pertinent to the
     * object.
     *
     * @param customField8_ The new value for custom field 8. @AIGeneratedComment.
     */
    @Override
    public void setCustomField8(String customField8_)
    {
        model.setCustomField8(customField8_);
    }


    /**
     * Sets the value of the custom field 9 for the current instance. Custom field 9 can
     * be used to store extra data that may be required for specific use cases.
     *
     * @param customField9_ The new value for custom field 9. @AIGeneratedComment.
     */
    @Override
    public void setCustomField9(String customField9_)
    {
        model.setCustomField9(customField9_);
    }


    /**
     * Sets the df3 of this subscriber account.
     *
     * @param DF3 the df3 of this subscriber account
     */
    @Override
    public void setDF3(Date DF3)
    {
        model.setDF3(DF3);
    }


    /**
     * Sets the df4 of this subscriber account.
     *
     * @param DF4 the df4 of this subscriber account
     */
    @Override
    public void setDF4(Date DF4)
    {
        model.setDF4(DF4);
    }


    /**
     * Sets the df5 of this subscriber account.
     *
     * @param DF5 the df5 of this subscriber account
     */
    @Override
    public void setDF5(Date DF5)
    {
        model.setDF5(DF5);
    }


    /**
     * Sets the direct debit days of this subscriber account.
     *
     * @param directDebitDays the direct debit days of this subscriber account
     */
    @Override
    public void setDirectDebitDays(int directDebitDays)
    {
        model.setDirectDebitDays(directDebitDays);
    }


    /**
     * Sets the encrypted account holders name of this subscriber account.
     *
     * @param encryptedAccountHoldersName the encrypted account holders name of this
     *            subscriber account
     */
    @Override
    public void setEncryptedAccountHoldersName(String encryptedAccountHoldersName)
    {
        model.setEncryptedAccountHoldersName(encryptedAccountHoldersName);
    }


    /**
     * Sets the encrypted account number of this subscriber account.
     *
     * @param encryptedAccountNumber the encrypted account number of this subscriber
     *            account
     */
    @Override
    public void setEncryptedAccountNumber(String encryptedAccountNumber)
    {
        model.setEncryptedAccountNumber(encryptedAccountNumber);
    }


    /**
     * Sets the encrypted account type of this subscriber account.
     *
     * @param encryptedAccountType the encrypted account type of this subscriber account
     */
    @Override
    public void setEncryptedAccountType(String encryptedAccountType)
    {
        model.setEncryptedAccountType(encryptedAccountType);
    }


    /**
     * Sets the encrypted bank name of this subscriber account.
     *
     * @param encryptedBankName the encrypted bank name of this subscriber account
     */
    @Override
    public void setEncryptedBankName(String encryptedBankName)
    {
        model.setEncryptedBankName(encryptedBankName);
    }


    /**
     * Sets the encrypted branch address of this subscriber account.
     *
     * @param encryptedBranchAddress the encrypted branch address of this subscriber
     *            account
     */
    @Override
    public void setEncryptedBranchAddress(String encryptedBranchAddress)
    {
        model.setEncryptedBranchAddress(encryptedBranchAddress);
    }


    /**
     * Sets the encrypted branch code of this subscriber account.
     *
     * @param encryptedBranchCode the encrypted branch code of this subscriber account
     */
    @Override
    public void setEncryptedBranchCode(String encryptedBranchCode)
    {
        model.setEncryptedBranchCode(encryptedBranchCode);
    }


    /**
     * Sets the encrypted custom field10 of this subscriber account.
     *
     * @param encryptedCustomField10 the encrypted custom field10 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField10(String encryptedCustomField10)
    {
        model.setEncryptedCustomField10(encryptedCustomField10);
    }


    /**
     * Sets the encrypted custom field11 of this subscriber account.
     *
     * @param encryptedCustomField11 the encrypted custom field11 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField11(String encryptedCustomField11)
    {
        model.setEncryptedCustomField11(encryptedCustomField11);
    }


    /**
     * Sets the encrypted custom field12 of this subscriber account.
     *
     * @param encryptedCustomField12 the encrypted custom field12 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField12(String encryptedCustomField12)
    {
        model.setEncryptedCustomField12(encryptedCustomField12);
    }


    /**
     * Sets the encrypted custom field13 of this subscriber account.
     *
     * @param encryptedCustomField13 the encrypted custom field13 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField13(String encryptedCustomField13)
    {
        model.setEncryptedCustomField13(encryptedCustomField13);
    }


    /**
     * Sets the encrypted custom field14 of this subscriber account.
     *
     * @param encryptedCustomField14 the encrypted custom field14 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField14(String encryptedCustomField14)
    {
        model.setEncryptedCustomField14(encryptedCustomField14);
    }


    /**
     * Sets the encrypted custom field15 of this subscriber account.
     *
     * @param encryptedCustomField15 the encrypted custom field15 of this subscriber
     *            account
     */
    @Override
    public void setEncryptedCustomField15(String encryptedCustomField15)
    {
        model.setEncryptedCustomField15(encryptedCustomField15);
    }


    /**
     * Sets the encrypted custom field7 of this subscriber account.
     *
     * @param encryptedCustomField7 the encrypted custom field7 of this subscriber account
     */
    @Override
    public void setEncryptedCustomField7(String encryptedCustomField7)
    {
        model.setEncryptedCustomField7(encryptedCustomField7);
    }


    /**
     * Sets the encrypted custom field8 of this subscriber account.
     *
     * @param encryptedCustomField8 the encrypted custom field8 of this subscriber account
     */
    @Override
    public void setEncryptedCustomField8(String encryptedCustomField8)
    {
        model.setEncryptedCustomField8(encryptedCustomField8);
    }


    /**
     * Sets the encrypted custom field9 of this subscriber account.
     *
     * @param encryptedCustomField9 the encrypted custom field9 of this subscriber account
     */
    @Override
    public void setEncryptedCustomField9(String encryptedCustomField9)
    {
        model.setEncryptedCustomField9(encryptedCustomField9);
    }


    /**
     * Sets the encryption method of this subscriber account.
     *
     * @param encryptionMethod the encryption method of this subscriber account
     */
    @Override
    public void setEncryptionMethod(long encryptionMethod)
    {
        model.setEncryptionMethod(encryptionMethod);
    }


    /**
     * Sets the modified date of this subscriber account.
     *
     * @param modifiedDate the modified date of this subscriber account
     */
    @Override
    public void setModifiedDate(Date modifiedDate)
    {
        model.setModifiedDate(modifiedDate);
    }


    /**
     * Sets the primary key of this subscriber account.
     *
     * @param primaryKey the primary key of this subscriber account
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this subscriber account.
     *
     * @param status the status of this subscriber account
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber index of this subscriber account.
     *
     * @param subscriberIndex the subscriber index of this subscriber account
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected SubscriberAccountWrapper wrap(SubscriberAccount subscriberAccount)
    {
        return new SubscriberAccountWrapper(subscriberAccount);
    }
}