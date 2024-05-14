package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.SortedMap;
import java.util.TreeMap;


public class LogCreditLineProcessor extends GenericEntityProcessor
{

    public LogCreditLineProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        String bankName = "";
        boolean isPrepaid = false;
        boolean IsAllowUpfrontRecoveryFlag = false;
        boolean isMainWalletBalance = false;
        double balance = 0;
        if (ctx.containsKey("bankName"))
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            bankName = GetterUtil.getString(String.valueOf(ctx.getValue("bankName")));
            try
            {
                isPrepaid = subscriber.isPrepaid();
                BankInstances bankInstance = BankInstancesLocalServiceUtil.getBankInstancesByBankTypeName(bankName, subscriber.getSubscriberIndex());
                ctx.setValue("bankInstanceIndex", bankInstance.getBankInstanceIndex());
                String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                        "AllowUpfrontRecovery");
                IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
                BankTypes banktype = BankTypesLocalServiceUtil.getBankTypes(bankInstance.getBankTypeIndex());
                if (bankInstance.getValidityDate().after(ContextHelperUtil.getContextDate())
                        || (banktype.isWalletBank() && "UBP".equalsIgnoreCase(banktype.getCreditLimitTokenLabel())))
                {
                    isMainWalletBalance = true;
                    balance = bankInstance.getBalance();
                }
            }
            catch (SystemException | AlepoRollBackException e)
            {
                throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS, bankName);
            }
            catch (PortalException exception)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
            }
        }
        int isRecovery = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("RecoverCreditLine", "Recovery", "Message.properties"));
        if (isRecovery == 0)
        {
            ctx.setValue("reset", true);
        }
        if (!IsAllowUpfrontRecoveryFlag && isPrepaid)
        {
            logger_.info("feeRecovered will happen in next recharge : ");
            ctx.setValue("feeRecovered", false);
            ctx.setValue("chargeToRecover", ctx.getValue("charge"));
        }
        else
        {
            logger_.info("feeRecovered already from subscriber : ");
            ctx.setValue("feeRecovered", true);
            ctx.setValue("chargeToRecover", 0);
        }
        int seconds = GetterUtil.getInteger(ctx.getValue("validity").toString(), 0);
        int diffDays = seconds / (24 * 3600);
        ctx.setValue("validity", diffDays + " Day(s)");
        if (isMainWalletBalance && ctx.containsKey("oldMainWalletBalance") && ctx.getValue("oldMainWalletBalance") != null)
        {
            SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
            originalAttributes.put("MAINWALLETBALANCE", ctx.getValue("oldMainWalletBalance"));
            ctx.setValue("originalAttributes", originalAttributes);
            ctx.setValue("MAINWALLETBALANCE", balance);
            // double newBalance = balance +
            // GetterUtil.getDouble(ctx.getValue("creditLine").toString(), 0);
        }
        ctx.setValue("transactionId", MDCHelper.get("RequestId"));
        return super.processCreate(ctx, entity);
    }
}