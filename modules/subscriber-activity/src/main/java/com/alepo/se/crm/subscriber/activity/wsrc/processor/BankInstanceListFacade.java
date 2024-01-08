/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class BankInstanceListFacade is used to validate and list all the bank instances of
 * a subscriber.
 */
public class BankInstanceListFacade
{

    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    /** The Constant ROWMAP. */
    private final static String ROWMAP = "rowMap";
    private final static String VALIDITYDATE = "validitydate";
    private Map<String, String> constantsyMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");

    /**
     * Returns the bank instance list.
     * 
     * @param ctx the ctx
     * @return the bank instance list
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
     * create map array from existing bankInstance List.
     * 
     * @param bankInstanceList
     * @return
     * @throws PortalException
     * @throws SystemException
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
     * Returns Credit Limit Token Label
     * 
     * @param bankInstances
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    private String getCreditLimitToken(BankInstances bankInstances) throws PortalException, SystemException
    {
        return BankTypesLocalServiceUtil.getBankTypes(bankInstances.getBankTypeIndex()).getCreditLimitTokenLabel();
    }


    public Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Returns the category.
     * 
     * @param tempMap the temp map
     * @return the category
     * @throws SystemException
     * @throws PortalException
     */
    public String getCategory(BankInstances bankInstances) throws PortalException, SystemException
    {
        return String.valueOf(BankTypesLocalServiceUtil.getBankTypes(bankInstances.getBankTypeIndex()).getBankCategory());
    }


    /**
     * Returns the category.
     * 
     * @param tempMap the temp map
     * @return the category
     */
    public String getCategory(Map<String, String> tempMap)
    {
        return tempMap.get("category");
    }


    /**
     * Returns the bank name.
     * 
     * @param tempMap the temp map
     * @return the bank name
     */
    public String getBankName(Map<String, String> tempMap)
    {
        return tempMap.get("bankname");
    }


    /**
     * Validates the request.
     * 
     * @param response the response
     * @param operation the operation
     * @param mapObj the map obj
     * @param parameterMap the parameter map
     * @return the delegate response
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
     * Returns the converted balance.
     * 
     * @param tempMap the temp map
     * @param category the category
     * @return the converted balance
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
     * Returns the accumulated final usage.
     * 
     * @param tempMap the temp map
     * @param category the category
     * @return the accumulated usage final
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
     * Returns the validity date.
     * 
     * @param tempMap the temp map
     * @param b
     * @return the validitydate
     * @throws ParseException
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
