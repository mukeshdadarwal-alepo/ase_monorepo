package com.alepo.se.crm.subscriber.activity.processor.bank;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.BankTypes;
import com.alepo.product.ase.model.CreditLineStatement;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.CreditLineStatementLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class GetCreditLineProcessor extends RequestProcessor
{

    public GetCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
            e.printStackTrace();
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


    private DelegateResponse validateIfRecoveryPossible(CreditLineStatement creditLineStatement, DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (!ctx.containsKey("pcOfferJSON") || ctx.containsKey("isCreditLineRecharge"))
            return response;
        try
        {
            JSONObject pcOffer = new JSONObject(ctx.getStringValue("pcOfferJSON"));
            JSONObject features = new JSONObject(pcOffer.getString("features"));
            JSONObject moneyDetails = (JSONObject) features.getJSONArray("money").get(0);
            String bankName = moneyDetails.getString("type");
            BankTypes banktype = BankTypesLocalServiceUtil.getBankType(bankName);
            if (!(banktype.isWalletBank() && StringUtils.isNotBlank(banktype.getCreditLimitTokenLabel())
                    && banktype.getCreditLimitTokenLabel().equalsIgnoreCase("UBP")))
            {
                return response;
            }
            double amountToCredit = fetchAmount(moneyDetails.getString("value"), ctx);
            logger_.debug(amountToCredit);
            if (amountToCredit < creditLineStatement.getChargeToRecover())
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MINIMUM_OFFER_RECHARGE_FOR_CREDITLINE,
                        String.valueOf(creditLineStatement.getChargeToRecover()));
            }
        }
        catch (Exception e)
        {
            logger_.debug(e.getCause());
        }
        return response;
    }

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
                isDriveAccountValidityExist = ServicesTransactionsLocalServiceUtil.isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),serviceIdentifier.toLowerCase(),
                        (String) ctx.getValue(serviceIdentifier));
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
                        .getNotExpiredRecoveredCreditLine(GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))), true, new Date());
                if (creditLineStatement != null)
                {
                    logger_.info("You already have active credit line. You cannot purchase another credit line");
                    response.setStatusKey(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_MULTIPLE_CREDIT_LINE);
                    return response;
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        return response;
    }
}
