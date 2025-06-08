package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;


/**
 * Handles the processing of credit line retrieval requests.
 *
 * This class extends RequestProcessorAbstract to implement the logic for processing
 * credit line requests. It provides methods to validate and process credit line data,
 * ensuring compliance with business rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetCreditLineProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetCreditLineProcessor. Initializes the processor for handling
     * credit line retrieval requests. It may throw an AlepoCustomException if the
     * initialization fails.
     *
     * @throws AlepoCustomException if initialization of the processor encounters issues.
     *
     * @AIGeneratedComment.
     */
    public GetCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request in the context of credit line management. This
     * method orchestrates the validation, processing, and response generation for credit
     * line-related requests within the given DelegateContext.
     *
     * @param ctx The delegate context that contains the request details.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        CreditLineStatement creditLineStatement = null;
        try
        {
            if (ctx.containsKey("transactionId") && operation.equalsIgnoreCase("ResetCreditLine"))
            {
                creditLineStatement = CreditLineStatementLocalServiceUtil.getSubscribersCreditLineByTransactionId(
                        GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))), false, String.valueOf(ctx.getValue("transactionId")));
            }
            else
            {
                creditLineStatement = CreditLineStatementLocalServiceUtil
                        .getUnrecoveredCreditLine(GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))), false);
            }
        }
        catch (SystemException | AlepoRollBackException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        response = validateIfDriveAccountValidityExist(ctx);
        if (response.getStatusCode() != 0)
        {
            return response;
        }
        if (creditLineStatement != null)
        {
            logger_.info("Credit line need to reset:" + creditLineStatement.getStatementIndex() + ",for Subscriber:"
                    + creditLineStatement.getSubscriberIndex());
            response = validateIfRecoveryPossible(creditLineStatement, ctx);
            if (response.getStatusCode() != 0)
            {
                return response;
            }
            response = validateMultipleCreditLinePurchase(creditLineStatement, ctx);
            if (response.getStatusCode() != 0)
            {
                return response;
            }
            if (creditLineStatement.getBankInstanceIndex() == 0l)
            {
                ctx.setValue("pcrfCreditLine", "pcrfCreditLine");
            }
            if (!ctx.containsKey("primaryKey"))
            {
                ctx.setValue("primaryKey", String.valueOf(creditLineStatement.getPrimaryKey()));
            }
            if (!ctx.containsKey("resetBy"))
            {
                ctx.setValue("resetBy", creditLineStatement.getPerformedBy());
            }
            int isRecovery = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("RecoverCreditLine", "Recovery", "Message.properties"));
            if (isRecovery != 0 && creditLineStatement.getCreditLine() > 0)
            {
                ctx.setValue("DataToRecover", String.valueOf((long) creditLineStatement.getCreditLine()));
                ctx.setValue("isFFMCall", "true");
            }
            else
            {
                ctx.setValue("isFFMCall", "false");
            }
        }
        else
        {
            if (operation.equalsIgnoreCase("ResetCreditLine"))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE);
            }
            else
            {
                ctx.setValue("isFFMCall", "false");
            }
        }
        return response;
    }


    /**
     * Validates whether recovery of funds is possible for a given CreditLineStatement.
     * This method assesses the conditions under which fund recovery can occur within the
     * provided DelegateContext.
     *
     * @param creditLineStatement The credit line statement to evaluate for recovery.
     * @param context The context of the delegate to consider during validation.
     * @return A DelegateResponse object with the outcome of the recovery validation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateIfRecoveryPossible(CreditLineStatement creditLineStatement, DelegateContext context)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (!context.containsKey("pcOfferJSON") || context.containsKey("isCreditLineRecharge"))
        {
            logger_.info("Early exit: Missing pcOfferJSON or isCreditLineRecharge present in context");
            return response;
        }
        try
        {
            String pcOfferJsonString = context.getStringValue("pcOfferJSON");
            logger_.debug("PcOfferJSON content: " + pcOfferJsonString);
            JSONObject moneyDetails = new JSONObject(pcOfferJsonString).getJSONObject("features").getJSONArray("money").getJSONObject(0);
            String bankName = moneyDetails.getString("type");
            BankTypes bankType = BankTypesLocalServiceUtil.getBankType(bankName);
            logger_.debug("Bank details - Type: " + bankType + ", Name: " + bankName);
            boolean isValidBankType = bankType.isWalletBank() && StringUtils.isNotBlank(bankType.getCreditLimitTokenLabel())
                    && bankType.getCreditLimitTokenLabel().equalsIgnoreCase("UBP");
            if (!isValidBankType)
            {
                logger_.info("Exiting: Invalid bank type detected");
                return response;
            }
            double creditAmount = fetchAmount(moneyDetails.getString("value"), context);
            double recoveryCharge = creditLineStatement.getChargeToRecover();
            logger_.info("Financial details - Credit amount: " + creditAmount + ", Recovery charge: " + recoveryCharge);
            if (creditAmount < recoveryCharge)
            {
                logger_.info("Insufficient credit detected. Setting error status in response");
                response.setStatusKey(context.getOperationCode(), SubscriberActivityErrorKeys.KEY_MINIMUM_OFFER_RECHARGE_FOR_CREDITLINE,
                        String.valueOf(recoveryCharge));
            }
        }
        catch (Exception e)
        {
            logger_.error("Exception occurred during recovery eligibility validation: ", e);
            logger_.debug("Exception cause details: " + e.getCause());
            response.setStatusKey(context.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_THE_CREDITLINE_RECOVERY);
        }
        return response;
    }


    /**
     * Validates if a Drive account is valid within the given DelegateContext. This method
     * checks for the existence and validity of a Drive account associated with the
     * context.
     *
     * @param ctx The context of the delegate containing the Drive account to validate.
     * @return A DelegateResponse object indicating whether the Drive account is valid.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateIfDriveAccountValidityExist(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            boolean isDriveAccountValidityExist = false;
            String serviceIdentifier = "";
            for (String identifier : ServicesTransactionsLocalServiceUtil.getAllowedServiceIdentifiers())
            {
                if (ctx.containsKey(identifier) && ctx.getValue(identifier) != null)
                {
                    logger_.info("Get Service transaction by using [ " + identifier + " ] service identifier and identifier value is : "
                            + ctx.getValue(identifier));
                    serviceIdentifier = identifier;
                    break;
                }
            }
            if (StringUtils.isNotBlank(serviceIdentifier))
            {
                isDriveAccountValidityExist = ServicesTransactionsLocalServiceUtil
                        .isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                                serviceIdentifier.toLowerCase(), (String) ctx.getValue(serviceIdentifier));
            }
            logger_.info(isDriveAccountValidityExist + " isDriveAccountValidityExist flag");
            if (isDriveAccountValidityExist)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DRIVE_ACCOUNT_VALIDITY_EXISTS);
            }
        }
        catch (Exception e)
        {
            logger_.debug(e.getCause());
        }
        return response;
    }


    /**
     * Fetches and converts the string representation of an amount to a double. This
     * method parses the string and handles the conversion, taking into account the
     * context-specific formatting rules.
     *
     * @param amountSTR The string representation of the amount to fetch.
     * @param ctx The delegate context which may contain formatting rules.
     * @return The numeric value of the amount as a double.
     *
     * @AIGeneratedComment.
     */
    private double fetchAmount(String amountSTR, DelegateContext ctx)
    {
        logger_.debug(amountSTR);
        if (amountSTR.contains("PRICE") && ctx.containsKey("itemCostTotal"))
        {
            String[] priceArr = amountSTR.split("\\*");
            double multiplier = GetterUtil.getDouble(priceArr[1], 0);
            double price = GetterUtil.getDouble(ctx.getStringValue("itemCostTotal"), 0);
            return price * multiplier;
        }
        return GetterUtil.getDouble(amountSTR);
    }


    /**
     * Validates the purchase of multiple credit lines based on the provided
     * CreditLineStatement. This method checks for business rules and conditions specific
     * to credit line purchases within the given DelegateContext.
     *
     * @param _creditLineStatement The credit line statement to validate.
     * @param ctx The context of the delegate within which the validation occurs.
     * @return A DelegateResponse object containing validation results.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateMultipleCreditLinePurchase(CreditLineStatement _creditLineStatement, DelegateContext ctx)
    {
        CreditLineStatement creditLineStatement = _creditLineStatement;
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (!ctx.containsKey("isCreditLineRecharge"))
        {
            return response;
        }
        if (creditLineStatement.getChargeToRecover() > 0)
        {
            logger_.info("You already have active credit line. You cannot purchase another credit line");
            response.setStatusKey(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_MULTIPLE_CREDIT_LINE);
            return response;
        }
        else
        {
            try
            {
                creditLineStatement = CreditLineStatementLocalServiceUtil
                        .getNotExpiredRecoveredCreditLine(GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))), true, AjaxHelper.getCurrentDateTime());
                if (creditLineStatement != null)
                {
                    logger_.info("You already have active credit line. You cannot purchase another credit line");
                    response.setStatusKey(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_MULTIPLE_CREDIT_LINE);
                    return response;
                }
            }
            catch (Exception e)
            {
                logger_.error("Error occurred: " + e.getMessage());
            }
        }
        return response;
    }
}
