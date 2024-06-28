package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.utils.BankTypesHelper;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The BankInstanceListFacade class provides a unified interface for operations related to
 * retrieving and managing lists of bank instances within the system.
 *
 * This class handles the complexities of interacting with the underlying data sources and
 * applying business rules for fetching and filtering bank instances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BankInstanceListFacade
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private final static String ROWMAP = "rowMap";
    private final static String VALIDITYDATE = "validitydate";
    private Map<String, String> constantsyMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");


    /**
     * Retrieves a list of bank instances based on the provided delegate context. This
     * method is the public entry point for obtaining bank instance information, which may
     * involve fetching and filtering operations.
     *
     * @param ctx The DelegateContext containing the necessary information to retrieve the
     *            bank instance list.
     * @return A DelegateResponse containing the list of bank instances.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse getBankInstanceList(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        List<BankInstances> bankInstanceList = new ArrayList<>();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            bankInstanceList = fetchBankList(ctx);
            if (bankInstanceList != null)
            {
                bankInstanceList = fetchBankListByFilters(bankInstanceList, ctx);
                if (bankInstanceList.size() == 0)
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_ALLOWANCES_FOUND_FOR_SUBSCRIBER);
                    return response;
                }
                Map<String, String>[] maps = createBankInstanceMap(bankInstanceList);
                for (int i = 0; i < maps.length; i++)
                {
                    String bankName = getBankName(maps[i]);
                    String category = getCategory(maps[i]);
                    Map<String, String> parameterMap = createParameterMap();
                    if (StringUtils.isEmpty(bankName) && StringUtils.isEmpty(category))
                    {
                        return validateRequest(response, ctx.getOperationCode(), mapObj, parameterMap);
                    }
                    parameterMap.put("bankName", bankName);
                    parameterMap.put("category", category);
                    parameterMap.put(VALIDITYDATE, getValiditydate(maps[i], subscriber.isPrepaid()));
                    parameterMap.put("convertedBalance", getConvertedBalance(maps[i], category));
                    String categoryVal = BankTypesHelper.getInstance().getCategoryValue(category);
                    parameterMap.put("balance", maps[i].get("balance"));
                    parameterMap.put("creditLimit", getConvertedCreditLimit(maps[i], category));
                    parameterMap.put("categoryName", categoryVal);
                    parameterMap.put("accumulatedusage", getAccumulatedUsageFinal(maps[i], category));
                    parameterMap.put("rawaccumulatedusage", GetterUtil.getString(maps[i].get("accumulatedusage")));
                    parameterMap.put("isUnlimitedBank", GetterUtil.getString(maps[i].get("isunlimitedbank")));
                    parameterMap.put("creditlimittokenlabel", GetterUtil.getString(maps[i].get("creditlimittokenlabel")));
                    mapObj.add(parameterMap);
                }
            }
            response.setValue(ROWMAP, mapObj.toArray(new Map[mapObj.size()]));
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            logger_.debug("END bank Instance process request.");
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_ALLOWANCES, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_ALLOWANCES, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_ALLOWANCES, e.getMessage());
        }
        return response;
    }


    /**
     * Filters the provided list of bank instances based on criteria defined in the
     * context. This method applies context-specific filters to the list of bank instances
     * to refine the results.
     *
     * @param bankInstanceList The initial list of bank instances to be filtered.
     * @param ctx The DelegateContext containing the filter criteria.
     * @return A filtered list of BankInstances that meet the context-defined criteria.
     *
     * @AIGeneratedComment.
     */
    private List<BankInstances> fetchBankListByFilters(List<BankInstances> bankInstanceList, DelegateContext ctx)
            throws PortalException, SystemException
    {
        List<BankInstances> filteredList = new ArrayList<>();
        if (ctx.containsKey("allowanceId") && StringUtils.isNotEmpty(ctx.getStringValue("allowanceId")))
        {
            String allowanceId = ctx.getStringValue("allowanceId");
            logger_.info("allowanceId " + allowanceId);
            for (int i = 0; i < bankInstanceList.size(); i++)
            {
                BankInstances bankInstances = bankInstanceList.get(i);
                if (allowanceId.equalsIgnoreCase(bankInstances.getBankName()))
                {
                    filteredList.add(bankInstances);
                }
            }
            return filteredList;
        }
        else if (ctx.containsKey("categoryName") && StringUtils.isNotEmpty(ctx.getStringValue("categoryName")))
        {
            String categoryName = ctx.getStringValue("categoryName");
            logger_.info("categoryName " + categoryName);
            for (int i = 0; i < bankInstanceList.size(); i++)
            {
                BankInstances bankInstances = bankInstanceList.get(i);
                if (categoryName.equalsIgnoreCase(BankTypesHelper.getInstance().getCategoryValue(getCategory(bankInstances))))
                {
                    filteredList.add(bankInstances);
                }
            }
            return filteredList;
        }
        else
        {
            return bankInstanceList;
        }
    }


    /**
     * Fetches a list of BankInstances from the context provided. This method retrieves
     * bank instances based on the context's current state and any applicable filters or
     * criteria.
     *
     * @param ctx The DelegateContext containing the necessary information to fetch the
     *            bank list.
     * @return A list of BankInstances that meet the criteria defined in the context.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a business logic
     *             failure.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    private List<BankInstances> fetchBankList(DelegateContext ctx) throws SystemException, AlepoRollBackException, PortalException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (ctx.containsKey("identifierName") && StringUtils.isNotEmpty(ctx.getValue("identifierName").toString()))
        {
            String identifierName = ctx.getValue("identifierName").toString();
            String identifierValue = ctx.getValue("identifierValue").toString();
            return BankInstancesLocalServiceUtil.fetchSubscriberAllBankUsingIndetifier(identifierName, identifierValue,
                    subscriber.getSubscriberIndex());
        }
        return BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
    }


    /**
     * Creates an array of maps representing bank instances. Each map in the array
     * corresponds to a bank instance with key-value pairs representing the properties of
     * the bank instance.
     *
     * @param bankInstanceList The list of BankInstances objects to be transformed into
     *            maps.
     * @return An array of maps, where each map represents a bank instance.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String>[] createBankInstanceMap(List<BankInstances> bankInstanceList) throws PortalException, SystemException
    {
        Map<String, String>[] bankInstancesMapArray = new Map[bankInstanceList.size()];
        for (int i = 0; i < bankInstanceList.size(); i++)
        {
            BankInstances bankInstances = bankInstanceList.get(i);
            Map<String, String> bankInstanceMap = new HashMap<String, String>();
            bankInstanceMap.put("bankname", bankInstances.getBankName());
            bankInstanceMap.put("category", getCategory(bankInstances));
            bankInstanceMap.put("validitydate", bankInstances.getValidityDateStringified());
            bankInstanceMap.put("balance", String.valueOf(bankInstances.getBalance()));
            bankInstanceMap.put("isunlimitedbank", String.valueOf(bankInstances.getIsUnlimitedBank()));
            bankInstanceMap.put("accumulatedusage", String.valueOf(bankInstances.getAccumulatedUsage()));
            bankInstanceMap.put("creditlimit", String.valueOf(bankInstances.getCreditLimit()));
            bankInstanceMap.put("creditlimittokenlabel", GetterUtil.getString(getCreditLimitToken(bankInstances), ""));
            bankInstancesMapArray[i] = bankInstanceMap;
        }
        return bankInstancesMapArray;
    }


    /**
     * Retrieves the credit limit token from the BankInstances object. This method
     * extracts the credit limit token and handles any exceptions related to portal or
     * system errors.
     *
     * @param bankInstances The BankInstances object from which to retrieve the credit
     *            limit token.
     * @return The credit limit token as a String.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private String getCreditLimitToken(BankInstances bankInstances) throws PortalException, SystemException
    {
        return BankTypesLocalServiceUtil.getBankTypes(bankInstances.getBankTypeIndex()).getCreditLimitTokenLabel();
    }


    /**
     * Creates and returns a new map for parameters. This method initializes a new HashMap
     * to store key-value pairs of parameters.
     *
     * @return A new instance of a Map with String keys and values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Retrieves the category associated with the given BankInstances object. This method
     * extracts the category information from the BankInstances and handles any exceptions
     * that may arise.
     *
     * @param bankInstances The BankInstances object from which to retrieve the category.
     * @return The category as a String.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public String getCategory(BankInstances bankInstances) throws PortalException, SystemException
    {
        return String.valueOf(BankTypesLocalServiceUtil.getBankTypes(bankInstances.getBankTypeIndex()).getBankCategory());
    }


    /**
     * Retrieves the category from the provided map. The method searches for the key
     * associated with the category and returns its value.
     *
     * @param tempMap A map containing key-value pairs of information, including the
     *            category.
     * @return The category as a String, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public String getCategory(Map<String, String> tempMap)
    {
        return tempMap.get("category");
    }


    /**
     * Retrieves the bank name from the provided map. The method searches for the key
     * associated with the bank name and returns its value.
     *
     * @param tempMap A map containing key-value pairs of information, including the bank
     *            name.
     * @return The bank name as a String, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public String getBankName(Map<String, String> tempMap)
    {
        return tempMap.get("bankname");
    }


    /**
     * Validates the request parameters against the operation and updates the response
     * accordingly. This method checks the provided parameters and sets the response
     * status based on the validation outcome.
     *
     * @param response The initial DelegateResponse to be updated based on validation.
     * @param operation The operation against which the request is validated.
     * @param mapObj A list of maps containing request parameters.
     * @param parameterMap A map with additional parameters for validation.
     * @return An updated DelegateResponse after validation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateRequest(DelegateResponse response, String operation, List<Map<String, String>> mapObj,
            Map<String, String> parameterMap)
    {
        logger_.info("Bank Name and Category values are blank.");
        mapObj.add(parameterMap);
        response.setValue(ROWMAP, mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        logger_.debug("END bank Instance process request.");
        return response;
    }


    /**
     * Converts the balance to the appropriate format based on the category. This method
     * fetches the balance from the map and applies conversion logic as per the given
     * category.
     *
     * @param tempMap A map containing key-value pairs including the balance amount.
     * @param category The category defining the conversion logic.
     * @return The converted balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getConvertedBalance(Map<String, String> tempMap, String category)
    {
        String categoryVal = "", balanceFinal = "", convertedBalance = "", categoryUnit = "", currency = "";
        try
        {
            double balance = GetterUtil.getDouble(tempMap.get("balance"));
            String cat = category;
            // code to be modified
            if (cat == null || cat.equalsIgnoreCase("0"))
            {
                cat = "3";
            }
            if (cat == null || cat.equalsIgnoreCase("0"))
            {
                convertedBalance = String.valueOf(balance);
            }
            else
            {
                int isunlimitedbank = GetterUtil.getInteger(tempMap.get("isunlimitedbank"));
                if (isunlimitedbank == 0)
                {
                    if ("1".equals(cat) && !constantsyMap.isEmpty() && constantsyMap.containsKey("CurrencySymbol"))
                    {
                        currency = constantsyMap.get("CurrencySymbol");
                        convertedBalance = currency + StringPool.SPACE + balance;
                    }
                    else
                    {
                        long balance_long = Math.round(balance);
                        categoryVal = BankTypesHelper.getInstance().getCategoryValue(cat);
                        balanceFinal = BankTypesHelper.getInstance().convertSmallUnitToBigUnit(categoryVal, balance_long);
                        categoryUnit = BankTypesHelper.getInstance().getBankTypeUnitAndValue(categoryVal)[0];
                        convertedBalance = balanceFinal + categoryUnit;
                    }
                }
                else if (isunlimitedbank == 1)
                {
                    convertedBalance = "Unlimited";
                }
                logger_.debug("Processor Converted value.... " + convertedBalance);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error for get data from bankType helper class.......");
            logger_.error(e);
        }
        return convertedBalance;
    }


    /**
     * Converts the credit limit to the appropriate format based on the category. The
     * method fetches the credit limit from the map and applies conversion logic as per
     * the given category.
     *
     * @param tempMap A map containing key-value pairs including the credit limit.
     * @param category The category defining the conversion logic.
     * @return The converted credit limit as a String.
     *
     * @AIGeneratedComment.
     */
    public String getConvertedCreditLimit(Map<String, String> tempMap, String category)
    {
        String categoryVal = "", balanceFinal = "", convertedBalance = "", categoryUnit = "", currency = "";
        try
        {
            double creditlimit = GetterUtil.getDouble(tempMap.get("creditlimit"));
            if (category == null || category.equalsIgnoreCase("0"))
            {
                convertedBalance = String.valueOf(creditlimit);
            }
            else
            {
                int isunlimitedbank = GetterUtil.getInteger(tempMap.get("isunlimitedbank"));
                if (isunlimitedbank == 0)
                {
                    if ("1".equals(category) && !constantsyMap.isEmpty() && constantsyMap.containsKey("CurrencySymbol"))
                    {
                        currency = constantsyMap.get("CurrencySymbol");
                        convertedBalance = currency + StringPool.SPACE + creditlimit;
                    }
                    else
                    {
                        long balance_long = Math.round(creditlimit);
                        categoryVal = BankTypesHelper.getInstance().getCategoryValue(category);
                        balanceFinal = BankTypesHelper.getInstance().convertSmallUnitToBigUnit(categoryVal, balance_long);
                        categoryUnit = BankTypesHelper.getInstance().getBankTypeUnitAndValue(categoryVal)[0];
                        convertedBalance = balanceFinal + categoryUnit;
                    }
                }
                else if (isunlimitedbank == 1)
                {
                    convertedBalance = "Unlimited";
                }
                logger_.debug("Processor Converted value.... " + convertedBalance);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error for get data from bankType helper class.......");
            logger_.error(e);
        }
        return convertedBalance;
    }


    /**
     * Calculates the final accumulated usage based on the category from the provided map.
     * This method interprets the usage data stored in the map and formats it according to
     * the specified category.
     *
     * @param tempMap A map containing key-value pairs of usage data.
     * @param category The category of usage to calculate.
     * @return The accumulated usage as a String.
     *
     * @AIGeneratedComment.
     */
    private String getAccumulatedUsageFinal(Map<String, String> tempMap, String category)
    {
        String categoryVal = "", accumulatedUsageFinal = "", categoryUnit = "", accumulatedUsageVal = "";
        try
        {
            int isunlimitedbank = GetterUtil.getInteger(tempMap.get("isunlimitedbank"));
            double accumulatedUsage = GetterUtil.getDouble(tempMap.get("accumulatedusage"));
            if (isunlimitedbank == 0)
            {
                if ("1".equals(category))
                {
                    accumulatedUsageFinal = String.valueOf(accumulatedUsage);
                }
                else
                {
                    long accumulatedUsage_long = Math.round(accumulatedUsage);
                    categoryVal = BankTypesHelper.getInstance().getCategoryValue(category);
                    accumulatedUsageVal = BankTypesHelper.getInstance().convertSmallUnitToBigUnit(categoryVal, accumulatedUsage_long);
                    categoryUnit = BankTypesHelper.getInstance().getBankTypeUnitAndValue(categoryVal)[0];
                    accumulatedUsageFinal = accumulatedUsageVal + categoryUnit;
                }
            }
            logger_.debug("accumulatedUsageFinal  .... " + accumulatedUsageFinal);
        }
        catch (Exception e)
        {
            logger_.error("Error for get data from bankType helper class.......");
            logger_.error(e);
        }
        return accumulatedUsageFinal;
    }


    /**
     * Retrieves the validity date from the provided map based on the prepaid status. The
     * method looks for different keys in the map depending on whether the account is
     * prepaid or not.
     *
     * @param tempMap A map containing key-value pairs of account information.
     * @param isPrepaid A boolean indicating if the account is prepaid.
     * @return The validity date as a String.
     *
     * @AIGeneratedComment.
     */
    private String getValiditydate(Map<String, String> tempMap, boolean isPrepaid)
    {
        String validitydate = "";
        try
        {
            if (tempMap.get(VALIDITYDATE) == null)
            {
                validitydate = AjaxHelper.formatDate(new Date());
            }
            else
            {
                if (isPrepaid)
                {
                    validitydate = AjaxHelper.formatDate(AjaxHelper.parseDate(tempMap.get(VALIDITYDATE)));
                }
                else
                {
                    validitydate = new SimpleDateFormat(AjaxHelper.getAlepoDateFormat() + " 00:00:00", Locale.getDefault())
                            .format(AjaxHelper.parseDate(tempMap.get(VALIDITYDATE)));
                }
            }
        }
        catch (ParseException e)
        {
            logger_.error("Could not parse the validityDate" + validitydate + e.getMessage());
            logger_.error(e);
            validitydate = "";
        }
        return validitydate;
    }
}
