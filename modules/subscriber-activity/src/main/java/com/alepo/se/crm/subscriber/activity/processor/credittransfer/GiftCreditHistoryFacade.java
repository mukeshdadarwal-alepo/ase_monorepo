package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.parser.ParseException;


/**
 * The GiftCreditHistoryFacade class provides a facade for managing the credit history
 * related to gifting operations.
 *
 * This class encapsulates the logic for recording and retrieving credit transaction
 * history, with a focus on operations involving gifts. It serves as an intermediary
 * between the underlying data storage and the application's business logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class GiftCreditHistoryFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    /**
     * A protected DecimalFormat instance initialized with a currency format pattern from
     * a constants map. This formatter is used to ensure consistent currency formatting
     * throughout the class.
     *
     * @AIGeneratedComment.
     */
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");


    /**
     * Logs the history of credit transfers and returns a response object with the
     * details. This method is used to record and retrieve the history of all credit
     * transfer operations within a given context.
     *
     * @param ctx The delegate context which contains information necessary for the
     *            logging operation.
     * @return A DelegateResponse containing the details of the logged credit transfer
     *         history.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse logCreditTransferHistory(DelegateContext ctx)
            throws NoSuchOperationsEventException, SystemException, ParseException, JSONException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        long errorCode = GetterUtil.getLong(String.valueOf(ctx.getValue("errorCode")));
        delegateResponse.setStatusKey("giftCredit", errorCode + StringPool.BLANK);
        OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent("logGiftCredithistory");
        ctx.setOperationEvent(operationsEvent);
        if (errorCode != 0)
        {
            SubscriberOperationsErrorHistoryUtil errorHistory = new SubscriberOperationsErrorHistoryUtil();
            errorHistory.writeErrorHistory(ctx, delegateResponse);
        }
        else
        {
            loggiftCreditHistory(ctx);
        }
        delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        return delegateResponse;
    }


    /**
     * Logs the history of gift credits within the given delegate context. This method
     * captures the details of credit transactions related to gifting and records them for
     * historical purposes.
     *
     * @param ctx The delegate context which provides the environment for the logging
     *            operation.
     * @throws ParseException If there is an error in parsing date or number formats
     *             during the logging process.
     * @throws JSONException If there is an error in handling JSON data associated with
     *             the credit history.
     * @throws SystemException If there is a system-level error preventing the logging
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private void loggiftCreditHistory(DelegateContext ctx) throws ParseException, JSONException, SystemException
    {
        String giftAllowance = null;
        JSONArray arrayObj = null;
        if (ctx.containsKey("giftAllowance"))
        {
            giftAllowance = (String) ctx.getValue("giftAllowance");
            arrayObj = new JSONArray(giftAllowance);
        }
        else if (ctx.containsKey("gifterdataPasses"))
        {
            giftAllowance = (String) ctx.getValue("gifterdataPasses");
            arrayObj = new JSONArray(giftAllowance);
        }
        logger_.info("Allowance : " + giftAllowance + "arrayObj : " + arrayObj);
        for (int i = 0; i < arrayObj.length(); i++)
        {
            JSONObject oj = arrayObj.getJSONObject(i);
            Float value = 0F;
            if (ctx.containsKey("giftAllowance") && oj.has("transactionValue"))	// for
                                                                               	// bank
                                                                               	// gifting
            {
                value = Float.parseFloat(oj.get("transactionValue").toString());
            }
            else if (ctx.containsKey("gifterdataPasses") && oj.has("TransferedBalance")) // for
                                                                                         // datapass
                                                                                         // gifting
            {
                value = Float.parseFloat(oj.get("TransferedBalance").toString());
            }
            String BankName = oj.get("bankName").toString();
            try
            {
                logger_.debug("BankName:" + BankName + "Value:" + value);
                BankTypes bankType = BankTypesLocalServiceUtil.getBankType(BankName);
                if (bankType != null)
                {
                    logCreditHistory(ctx, value, bankType.getBankTypeIndex());
                }
                else
                {
                    logCreditHistory(ctx, value, 0l);
                }
            }
            catch (NoSuchBankTypesException | SystemException e)
            {
                logCreditHistory(ctx, value, 0l);;
            }
        }
    }


    /**
     * Retrieves the operation history for a gifter within the given delegate context.
     * This method compiles a history of all operations related to giving gifts and
     * returns it as a response.
     *
     * @param ctx The delegate context which contains information about the gifter and the
     *            environment.
     * @return A DelegateResponse containing the gifter's operation history.
     * @throws JSONException If there is an issue with JSON parsing during the operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse gifterOperationHistory(DelegateContext ctx) throws JSONException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        long errorCode = GetterUtil.getLong(String.valueOf(ctx.getValue("errorCode")));
        if (errorCode == 0)
        {
            try
            {
                double dataCommission = GetterUtil.getDouble(String.valueOf(ctx.getValue("dataCommission")));
                ctx.setOperationCode("logGiftCredithistory");
                ctx.setValue("subscriberId", ctx.getValue("subscriberId"));
                ctx.setValue("SubscriberIndex",
                        String.valueOf(SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString()).getSubscriberIndex()));
                if (ctx.containsKey("giftAllowance"))
                {
                    ctx.setValue("GiftAllowance", convertBalance(String.valueOf(ctx.getValue("giftAllowance")), dataCommission, ctx));
                }
                else if (ctx.containsKey("gifterdataPasses"))
                {
                    ctx.setValue("GiftAllowance", convertBalance(String.valueOf(ctx.getValue("gifterdataPasses")), dataCommission, ctx));
                }
                ctx.setValue("GiftOperationType", "Debit");
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        else
        {
            ctx.setValue("skipHistoryLog", "true");
        }
        return response;
    }


    /**
     * Retrieves the operation history for a giftee within the given delegate context.
     * This method compiles a history of all operations related to receiving gifts and
     * returns it as a response.
     *
     * @param ctx The delegate context which contains information about the giftee and the
     *            environment.
     * @return A DelegateResponse containing the giftee's operation history.
     * @throws JSONException If there is an issue with JSON parsing during the operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse gifteeOperationHistory(DelegateContext ctx) throws JSONException
    {
        long errorCode = GetterUtil.getLong(String.valueOf(ctx.getValue("errorCode")));
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        if (errorCode == 0)
        {
            try
            {
                ctx.setValue("subscriberId", ctx.getValue("gifteeSubscriberId"));
                ctx.setValue("SubscriberIndex",
                        String.valueOf(SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("gifteeSubscriberId").toString()).getSubscriberIndex()));
                ctx.setValue("GiftOperationType", "credit");
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        return response;
    }


    /**
     * Logs the credit transaction history with the given context, value, and bank type
     * index. This method is responsible for recording the details of credit transactions
     * such as deposits or withdrawals.
     *
     * @param ctx The delegate context which provides the environment for the logging
     *            operation.
     * @param value The amount of credit to be logged.
     * @param bankTypeIndex The index representing the bank type associated with the
     *            credit.
     * @throws SystemException If there is a system-level error preventing the logging
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private void logCreditHistory(DelegateContext ctx, Float value, Long bankTypeIndex) throws SystemException
    {
        try
        {
            String bankType = "";
            String gifterSubscriptionIdentifier = "";
            String gifteeSubscriptionIdentifier = "";
            Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
            if (bankTypeIndex != 0l)
            {
                long bankCategory = BankTypesLocalServiceUtil.getBankCategory(bankTypeIndex);
                bankType = bankCategoryMap.get(String.valueOf(bankCategory));
            }
            else
            {
                bankType = "Data";
            }
            String sourceSubscriberId = String.valueOf(ctx.getValue("subscriberId"));
            String destinationSubscriberId = String.valueOf(ctx.getValue("gifteeSubscriberId"));
            double transferFee = GetterUtil.getDouble(String.valueOf(ctx.getValue("transferFee")));
            double dataCommission = GetterUtil.getDouble(String.valueOf(ctx.getValue("dataCommission")));
            String comments = String.valueOf(ctx.getValue("comments"));
            long sourceSubscriberIndex = SubscriberLocalServiceUtil.getSubscriber(sourceSubscriberId).getSubscriberIndex();
            long destinationSubscriberIndex = SubscriberLocalServiceUtil.getSubscriber(destinationSubscriberId).getSubscriberIndex();
            if (StringUtils.isBlank(ctx.getStringValue("gifterServiceIdentifierValue")))
            {
                List<SubscriptionIdentifier> gifterIdentifierList = SubscriptionIdentifierLocalServiceUtil
                        .getBySubscriberIndex(sourceSubscriberIndex);
                if (!gifterIdentifierList.isEmpty())
                {
                    gifterSubscriptionIdentifier = gifterIdentifierList.get(0).getIdentifierValue();
                    ctx.setValue("gifterServiceIdentifierValue", gifterSubscriptionIdentifier);
                }
            }
            else
            {
                gifterSubscriptionIdentifier = ctx.getStringValue("gifterServiceIdentifierValue");
            }
            if (StringUtils.isBlank(ctx.getStringValue("gifteeServiceIdentifierValue")))
            {
                List<SubscriptionIdentifier> gifterIdentifierList = SubscriptionIdentifierLocalServiceUtil
                        .getBySubscriberIndex(destinationSubscriberIndex);
                if (!gifterIdentifierList.isEmpty())
                {
                    gifteeSubscriptionIdentifier = gifterIdentifierList.get(0).getIdentifierValue();
                    ctx.setValue("gifteeSubscriptionIdentifier", gifteeSubscriptionIdentifier);
                }
            }
            else
            {
                gifteeSubscriptionIdentifier = ctx.getStringValue("gifteeServiceIdentifierValue");;
            }
            logger_.info("gifteeSubscriptionIdentifier : " + gifteeSubscriptionIdentifier + "And gifterSubscriptionIdentifier : "
                    + gifterSubscriptionIdentifier);
            StringBuilder remark = new StringBuilder();
            remark.append(bankType + " transferred from [");
            remark.append(sourceSubscriberId);
            remark.append("] to [");
            remark.append(destinationSubscriberId);
            remark.append("]");
            String remark1 = "";
            if (StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1"))
                remark1 = "Recurring";
            else if (StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("0"))
                remark1 = "One Time";
            if (StringUtils.isNotEmpty(ctx.getStringValue("isParent")) && ctx.getStringValue("isParent").equals("1"))
                remark1 += " MBR";
            if (remark1 != "")
                remark.append("[" + remark1 + "]");
            CreditTransferHistoryLocalServiceUtil.createTransferHistory(sourceSubscriberIndex, destinationSubscriberIndex, bankTypeIndex, value,
                    remark.toString(), comments, transferFee, dataCommission, gifterSubscriptionIdentifier, gifteeSubscriptionIdentifier);
            logger_.info("Credit transfer history logged for PCRF data gift credit");
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
    }


    /**
     * Converts the balance specified in the JSON string to a different value by applying
     * a commission rate. The method parses the JSON string to extract the balance,
     * applies the commission, and returns the modified balance as a string.
     *
     * @param jsonString The JSON string containing the balance to be converted.
     * @param commission The commission rate to be applied to the balance.
     * @param ctx The delegate context for additional information required during
     *            conversion.
     * @throws JSONException If there is an issue with JSON parsing.
     *
     * @AIGeneratedComment.
     */
    public String convertBalance(String jsonString, double commission, DelegateContext ctx) throws JSONException
    {
        JSONArray arrayObj = new JSONArray(jsonString);
        JSONArray newJsonArray = new JSONArray();
        for (int i = 0; i < arrayObj.length(); i++)
        {
            JSONObject oj = arrayObj.getJSONObject(i);
            Float value = 0F;
            if (ctx.containsKey("giftAllowance") && oj.has("transactionValue"))	// for
                                                                               	// bank
                                                                               	// gifting
            {
                value = Float.parseFloat(oj.get("transactionValue").toString());
            }
            else if (ctx.containsKey("gifterdataPasses") && oj.has("TransferedBalance")) // for
                                                                                         // datapass
                                                                                         // gifting
            {
                value = Float.parseFloat(oj.get("TransferedBalance").toString());
            }
            String BankName = oj.get("bankName").toString();
            try
            {
                logger_.debug("BankName:" + BankName + "Value:" + value);
                BankTypes bankType = BankTypesLocalServiceUtil.getBankType(BankName);
                if (bankType != null)
                {
                    oj = new JSONObject();
                    oj.put(BankName, getBalanceWithUnit(value + commission, bankType.getBankCategory()));
                }
            }
            catch (NoSuchBankTypesException | SystemException e)
            {
                oj = new JSONObject();
                oj.put(BankName, getBalanceWithUnit(value + commission, 0l));
            }
            newJsonArray.put(oj);
        }
        return newJsonArray.toString();
    }


    /**
     * Formats the given balance amount with the appropriate currency unit based on the
     * bank type index. The currency unit is determined by mapping the bank type index to
     * a specific currency.
     *
     * @param balance The balance amount to be formatted.
     * @param banktypeindex The index representing the bank type which determines the
     *            currency unit.
     * @return A string representing the formatted balance with the currency unit.
     *
     * @AIGeneratedComment.
     */
    public String getBalanceWithUnit(double balance, long banktypeindex)
    {
        try
        {
            if (banktypeindex == DATA_BANK || banktypeindex == PCRF_DATA)
            {
                return CommonUtils.getInstance().convertBytesToGB_MB_KB(balance);
            }
            else if (banktypeindex == TIME_BANK)
            {
                return CommonUtils.getInstance().convertSecondsToDays_Hrs_Min(balance);
            }
            else if (banktypeindex == WALLET_BANK)
            {
                return currencySymbol + df.format(balance);
            }
        }
        catch (Exception ex)
        {
            logger_.error(ex);
        }
        return ((int) balance) + "";
    }

    private static int WALLET_BANK = 1;
    private static int DATA_BANK = 3;
    private static int PCRF_DATA = 0;
    private static int TIME_BANK = 2;
}
