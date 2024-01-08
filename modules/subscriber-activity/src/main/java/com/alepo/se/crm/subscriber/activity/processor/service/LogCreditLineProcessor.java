package com.alepo.se.crm.subscriber.activity.processor.service;

import java.util.Date;
import java.util.SortedMap;
import java.util.TreeMap;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.model.BankTypes;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.GenericEntityProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.utils.AjaxHelper;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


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
        if(!IsAllowUpfrontRecoveryFlag && isPrepaid)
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
		
		if(isMainWalletBalance) 
		{
			if(ctx.containsKey("oldMainWalletBalance") && ctx.getValue("oldMainWalletBalance") != null) {
				SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
           	 	originalAttributes.put("MAINWALLETBALANCE", ctx.getValue("oldMainWalletBalance"));
           	 	ctx.setValue("originalAttributes", originalAttributes);
		        ctx.setValue("MAINWALLETBALANCE", balance);
			}
			//double newBalance =  balance + GetterUtil.getDouble(ctx.getValue("creditLine").toString(), 0); 
		}
		
        return super.processCreate(ctx, entity);
    }
}