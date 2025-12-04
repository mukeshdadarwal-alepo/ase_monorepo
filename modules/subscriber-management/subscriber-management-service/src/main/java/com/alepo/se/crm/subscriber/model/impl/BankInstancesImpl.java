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
 * The BankInstancesImpl class provides an implementation for the bank instances. It
 * extends the BankInstancesBaseImpl class, inheriting its basic functionality, and
 * provides additional methods to interact with and represent the properties and behaviors
 * of a bank instance. This class may include methods for retrieving bank details,
 * managing accounts, and processing transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BankInstancesImpl extends BankInstancesBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.BankInstances} instead.
     */

    private static final Log log = LogFactoryUtil.getLog(BankInstancesImpl.class);
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    /**
     * A DecimalFormat instance 'df' for formatting currency values according to the
     * specified format. The format pattern is retrieved from a constants map, which
     * defines the currency format to be used. This formatter is typically used to ensure
     * consistent currency representations throughout the application.
     *
     * @AIGeneratedComment.
     */
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("UICurrencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");


    /**
     * Constructor for creating an instance of BankInstancesImpl. This constructor
     * initializes the bank instance object, setting up any necessary properties or
     * default values required for the bank instance to function correctly.
     *
     * @AIGeneratedComment.
     */
    public BankInstancesImpl()
    {
    }


    /**
     * Checks whether the bank instance is a wallet bank. The method performs necessary
     * logic to determine the type of bank instance and may throw exceptions if it
     * encounters any issues during the process.
     *
     * @return true if the bank instance is a wallet bank; false otherwise.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If there is a system-level issue preventing the
     *             determination.
     *
     * @AIGeneratedComment.
     */
    public boolean isWalletBank() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.isWalletBank();
    }


    /**
     * Determines if the current bank instance represents the main wallet. This method may
     * need to perform checks or queries that can throw exceptions if errors occur.
     *
     * @return true if the bank instance is the main wallet; false otherwise.
     * @throws PortalException If a portal-specific error occurs during the check.
     * @throws SystemException If a system-level error occurs that prevents determining if
     *             it's the main wallet.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the name of the bank instance. This method may interact with external
     * systems or databases, hence it can throw PortalException or SystemException if
     * issues occur during the retrieval process.
     *
     * @return The name of the bank instance.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If there is a system-level issue preventing retrieval of
     *             the bank name.
     *
     * @AIGeneratedComment.
     */
    public String getBankName() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.getBankName();
    }


    /**
     * Calculates and returns the percentage usage of the bank instance's resources. This
     * method computes the ratio of used resources to total resources and formats it as a
     * percentage string for display purposes.
     *
     * @return The usage percentage of the bank instance's resources as a formatted
     *         string.
     *
     * @AIGeneratedComment.
     */
    public String getPercentUsage()
    {
        double total = getAccumulatedUsage() + getBalance();
        double percent = (getBalance() * 100) / total;
        // DecimalFormat df = new DecimalFormat("#.00");
        return ((int) percent) + "";
    }


    /**
     * Retrieves the total balance of the bank instance formatted with the appropriate
     * currency unit. This method uses the DecimalFormat instance 'df' to format the
     * numerical total balance value into a currency string representation.
     *
     * @return The formatted total balance string with the currency unit.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Obtains the account usage with the appropriate unit of measure.
     *
     * This method provides the amount of the account that has been used, including the
     * unit of measure, such as dollars, euros, etc. It is useful for creating clear and
     * understandable account statements or notifications.
     *
     * @return A string representing the account usage with its unit of measure.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates and returns the percentage of the balance that has been used.
     *
     * This method is responsible for determining what fraction of the total account
     * balance has been spent and returns it as a percentage in string format. This is
     * particularly useful for visual representations such as progress bars or pie charts
     * in user interfaces.
     *
     * @return A string representing the used balance percentage.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Gets the type of bank account.
     *
     * This method returns a string indicating the type of bank account, such as checking,
     * savings, corporate, etc. It is used to differentiate between various account types
     * that the bank may offer.
     *
     * @return The type of the bank account as a string.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the user's actual balance including the unit of currency.
     *
     * This method provides the actual balance available to the user, formatted as a
     * string with the appropriate currency unit. It is useful for display purposes and
     * for user-facing interfaces where understanding the balance in terms of the currency
     * is important.
     *
     * @return A string representing the user's actual balance with the currency unit.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if the credit limit has been utilized.
     *
     * This method is a boolean check to determine whether any portion of the credit limit
     * has been used. It is useful for quickly ascertaining the credit usage status
     * without needing to know the exact amount used.
     *
     * @return true if the credit limit has been used, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean getIsCreditLimitUsed()
    {
        if (getBalance() < 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Returns a string representation of the credit limit.
     *
     * This method is used to fetch the credit limit of the bank account in a string
     * format, which may include formatting for currency or other local preferences. It is
     * typically used for display on user interfaces or in communications to the account
     * holder.
     *
     * @return The credit limit as a formatted string.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Gets the stringified version of the account validity date.
     *
     * This method is responsible for converting the validity date of the bank account
     * into a human-readable string format, which can be used for display or reporting
     * purposes.
     *
     * @return A string representation of the account's validity date.
     *
     * @AIGeneratedComment.
     */
    public String getValidityDateStringified()
    {
        // if (getIsUnlimitedBank() != 1 && getIsUnlimitedBank() != 1)
        // {
        return AjaxHelper.formatDate(super.getValidityDate());
        // }
        // return "";
    }


    /**
     * Retrieves the amount of credit limit that has been used.
     *
     * This method calculates and returns the used portion of the credit limit as a
     * string. It is useful for generating statements and for users to keep track of their
     * credit usage against their total credit limit.
     *
     * @return A string representing the used amount of the credit limit.
     *
     * @AIGeneratedComment.
     */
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
     * Gets the validity period of the credit line associated with the bank account.
     *
     * This method returns a string representation of the time period during which the
     * credit line remains valid. It is typically used for displaying to the end user or
     * for record-keeping purposes.
     *
     * @return A string representing the validity period of the credit line.
     *
     * @AIGeneratedComment.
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
     * Retrieves the current state of the BankInstance.
     *
     * This method provides access to the state information of the bank instance, which
     * includes various statuses such as active, inactive, pending, etc.
     *
     * @return The current state of the BankInstance as a BankInstanceState enum value.
     *
     * @AIGeneratedComment.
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
