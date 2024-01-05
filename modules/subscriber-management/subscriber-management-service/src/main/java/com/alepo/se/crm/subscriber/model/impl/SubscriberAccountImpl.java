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
package com.alepo.se.crm.subscriber.model.impl;

/**
 * The extended model implementation for the SubscriberAccount service. Represents a row
 * in the &quot;blogs&quot; database table, with each column mapped to a property of this
 * class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.SubscriberAccount</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class SubscriberAccountImpl extends SubscriberAccountBaseImpl
{

    public SubscriberAccountImpl()
    {
    }


    public void setAccountHoldersName(String accountHoldersName_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedAccountHoldersName = algo.encrypt(accountHoldersName_);
            if (encryptedAccountHoldersName != null && !encryptedAccountHoldersName.equals(algo.getAlgoConstantString()))
            {
                setEncryptedAccountHoldersName(encryptedAccountHoldersName);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getAccountHoldersName()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedAccountHoldersName());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setAccountNumber(String accountNumber_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedAccountNumber = algo.encrypt(accountNumber_);
            if (encryptedAccountNumber != null && !encryptedAccountNumber.equals(algo.getAlgoConstantString()))
            {
                setEncryptedAccountNumber(encryptedAccountNumber);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getAccountNumber()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedAccountNumber());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setBankName(String bankName_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedBankName = algo.encrypt(bankName_);
            if (encryptedBankName != null && !encryptedBankName.equals(algo.getAlgoConstantString()))
            {
                setEncryptedBankName(encryptedBankName);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getBankName()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedBankName());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setBranchCode(String branchCode_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedBranchCode = algo.encrypt(branchCode_);
            if (encryptedBranchCode != null && !encryptedBranchCode.equals(algo.getAlgoConstantString()))
            {
                setEncryptedBranchCode(encryptedBranchCode);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getBranchCode()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedBranchCode());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setBranchAddress(String branchAddress_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedBranchAddress = algo.encrypt(branchAddress_);
            if (encryptedBranchAddress != null && !encryptedBranchAddress.equals(algo.getAlgoConstantString()))
            {
                setEncryptedBranchAddress(encryptedBranchAddress);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getBranchAddress()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedBranchAddress());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setAccountType(String accountType_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedAccountType = algo.encrypt(accountType_);
            if (encryptedAccountType != null && !encryptedAccountType.equals(algo.getAlgoConstantString()))
            {
                setEncryptedAccountType(encryptedAccountType);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getAccountType()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedAccountType());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setCustomField7(String customField7_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedCustomField7 = algo.encrypt(customField7_);
            if (encryptedCustomField7 != null && !encryptedCustomField7.equals(algo.getAlgoConstantString()))
            {
                setEncryptedCustomField7(encryptedCustomField7);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getCustomField7()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedCustomField7());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setCustomField8(String customField8_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedCustomField8 = algo.encrypt(customField8_);
            if (encryptedCustomField8 != null && !encryptedCustomField8.equals(algo.getAlgoConstantString()))
            {
                setEncryptedCustomField8(encryptedCustomField8);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getCustomField8()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedCustomField8());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setCustomField9(String customField9_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedCustomField9 = algo.encrypt(customField9_);
            if (encryptedCustomField9 != null && !encryptedCustomField9.equals(algo.getAlgoConstantString()))
            {
                setEncryptedCustomField9(encryptedCustomField9);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getCustomField9()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedCustomField9());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void setCustomField10(String customField10_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedCustomField10 = algo.encrypt(customField10_);
            if (encryptedCustomField10 != null && !encryptedCustomField10.equals(algo.getAlgoConstantString()))
            {
                setEncryptedCustomField10(encryptedCustomField10);
                setEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    public String getCustomField10()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedCustomField10());
        }
        catch (Exception e)
        {
            return null;
        }
    }
}