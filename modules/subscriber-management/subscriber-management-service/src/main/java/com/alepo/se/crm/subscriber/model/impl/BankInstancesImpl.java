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

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.BankInstanceState;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The extended model implementation for the BankInstances service. Represents a row in
 * the &quot;bankinstances&quot; database table, with each column mapped to a property of
 * this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.BankInstances</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class BankInstancesImpl extends BankInstancesBaseImpl
{

    private static final Log log = LogFactoryUtil.getLog(BankInstancesImpl.class);
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");


    /**
     * Instantiates a new bank instance impl.
     */
    public BankInstancesImpl()
    {
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.BankInstances#isWalletBank()
     */
    public boolean isWalletBank() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.isWalletBank();
    }


    public boolean isMainWallet() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        if (bankTypes.isWalletBank())
        {
            if (StringUtils.isNotBlank(bankTypes.getCreditLimitTokenLabel()) && bankTypes.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                return true;
            }
        }
        return false;
    }


    public String getBankName() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.getBankName();
    }


    public String getPercentUsage()
    {
        double total = getAccumulatedUsage() + getBalance();
        double percent = (getBalance() * 100) / total;
        // DecimalFormat df = new DecimalFormat("#.00");
        return ((int) percent) + "";
    }


    public String getTotalWithUnit()
    {
        double total = getCreditLimit() + getBalance() + (getCreditLine() == null ? 0 : getCreditLine());
        try
        {
            BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
            if (bankTypes.getBankCategory() == DATA_BANK)
            {
                return CommonUtils.getInstance().convertBytesToGB_MB_KB(total);
            }
            else if (bankTypes.getBankCategory() == TIME_BANK)
            {
                return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(total);
            }
            else if (bankTypes.getBankCategory() == WALLET_BANK)
            {
                return currencySymbol + df.format(total);
            }
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return ((int) total) + "";
    }


    public String getUsageWithUnit()
    {
        double total = getAccumulatedUsage();
        try
        {
            BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
            if (bankTypes.getBankCategory() == DATA_BANK)
            {
                return CommonUtils.getInstance().convertBytesToGB_MB_KB(total);
            }
            else if (bankTypes.getBankCategory() == TIME_BANK)
            {
                return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(total);
            }
            else if (bankTypes.getBankCategory() == WALLET_BANK)
            {
                return currencySymbol + df.format(total);
            }
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return ((int) total) + "";
    }


    public String getUsedBalancePercentage()
    {
        double totalUage = getAccumulatedUsage();
        if (totalUage == 0)
        {
            return "0";
        }
        double totalBalance = getCreditLimit() + getBalance() + (getCreditLine() == null ? 0 : getCreditLine());
        double totalAllocated = totalBalance + totalUage;
        double percentage = (totalUage * 100) / totalAllocated;
        log.debug("percentage of usage is " + percentage);
        return percentage + "";
    }


    public String getBankType()
    {
        String bankType = null;
        try
        {
            BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
            if (bankTypes.getBankCategory() == DATA_BANK)
            {
                bankType = "Data";
            }
            else if (bankTypes.getBankCategory() == TIME_BANK)
            {
                bankType = "Time";
            }
            else if (bankTypes.getBankCategory() == WALLET_BANK)
            {
                bankType = "Wallet";
            }
            else
            {
                bankType = "Other";
            }
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return bankType;
    }


    public String getActualUserBalanceWithUnit()
    {
        double total = getBalance();
        try
        {
            BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
            if (bankTypes.getBankCategory() == DATA_BANK)
            {
                return CommonUtils.getInstance().convertBytesToGB_MB_KB(total);
            }
            else if (bankTypes.getBankCategory() == TIME_BANK)
            {
                return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(total);
            }
            else if (bankTypes.getBankCategory() == WALLET_BANK)
            {
                return currencySymbol + df.format(total);
            }
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return ((int) total) + "";
    }


    public boolean getIsCreditLimitUsed()
    {
        if (getBalance() < 0)
        {
            return true;
        }
        return false;
    }


    public String getCreditLimitString()
    {
        double total = getCreditLimit() + (getCreditLine() == null ? 0 : getCreditLine());
        try
        {
            BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
            if (bankTypes.getBankCategory() == DATA_BANK)
            {
                return CommonUtils.getInstance().convertBytesToGB_MB_KB(total);
            }
            else if (bankTypes.getBankCategory() == TIME_BANK)
            {
                return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(total);
            }
            else if (bankTypes.getBankCategory() == WALLET_BANK)
            {
                return currencySymbol + df.format(total);
            }
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return ((int) total) + "";
    }


    public String getValidityDateStringified()
    {
        // if (getIsUnlimitedBank() != 1 && getIsUnlimitedBank() != 1)
        // {
        return AjaxHelper.formatDate(getValidityDate());
        // }
        // return "";
    }


    public String getCreditLimitUsed()
    {
        double total = 0;
        if (getIsCreditLimitUsed())
        {
            try
            {
                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
                total = -getBalance();
                if (bankTypes.getBankCategory() == DATA_BANK)
                {
                    return CommonUtils.getInstance().convertBytesToGB_MB_KB(total);
                }
                else if (bankTypes.getBankCategory() == TIME_BANK)
                {
                    return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(total);
                }
                else if (bankTypes.getBankCategory() == WALLET_BANK)
                {
                    return currencySymbol + df.format(total);
                }
            }
            catch (Exception ex)
            {
                log.error(ex);
            }
            return ((int) total) + "";
        }
        else
        {
            return ((int) total) + "";
        }
    }


    /**
     * Returns the credit line validity for a subscriber.
     * 
     */
    public String getCreditLineValidity()
    {
        try
        {
            CreditLineStatement statement = CreditLineStatementLocalServiceUtil.getCreditLine(getBankInstanceIndex());
            if (statement != null)
            {
                return AjaxHelper.formatDate(statement.getExpiryDate());
            }
        }
        catch (SystemException se)
        {
            log.error(se);
        }
        return "";
    }


    /**
     * Returns the bank instance state of a subscriber.
     * 
     * @return subscriber state
     */
    public BankInstanceState getState()
    {
        BankInstanceState state = BankInstanceState.ACTIVE;
        if (getValidityDate().before(new Date()))
        {
            state = BankInstanceState.EXPIRED;
        }
        return state;
    }

    private static int WALLET_BANK = 1;
    private static int DATA_BANK = 3;
    private static int TIME_BANK = 2;
}
