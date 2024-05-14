package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.helper.RefillSubscriberMultipleBankUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


public class RefillFacade
{

    private static final Log logger = LogFactoryUtil.getLog(RefillSubscriberMultipleBankUtil.class.getName());


    public RefillBank validateBankRefill(DelegateContext ctx, RefillBank refillBank) throws SystemException, AlepoRollBackException, PortalException
    {
        String bankName = GetterUtil.getString(ctx.getValue("bankName").toString());
        refillBank.setBankName(BankTypesLocalServiceUtil.getBankType(bankName).getBankName());
        setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
        setAndValidateSubscriptions(refillBank, (Subscriber) ctx.getValue(Subscriber.class.getName()));
        setDefaultValueInContex(ctx, refillBank);
        checkForUnlimitedBank(refillBank);
        validateBalance(refillBank.getBalance());
        validateBalance(refillBank.getCreditLimit());
        validateDuration(refillBank.getValidity());
        refillBank.setFeatures(GetterUtil.getString(ctx.getValue("features", "").toString()));
        return refillBank;
    }


    public void validatedRefillBank(RefillBank refillBank, Subscriber subscriber) throws AlepoRollBackException, SystemException
    {
        validateBalance(refillBank.getBalance());
        validateBalance(refillBank.getCreditLimit());
        validateDuration(refillBank.getValidity());
        validateDurationOption(refillBank.getValidityUnit());
        setAndValidateSubscriptions(refillBank, subscriber);
    }


    public void setAndValidateSubscriptions(RefillBank refillBank, Subscriber subscriber) throws SystemException, AlepoRollBackException
    {
        refillBank.setCrmSystemId(subscriber.getSubscriberIndex() + "");
    }


    private void checkForUnlimitedBank(RefillBank refillBank)
    {
        if (refillBank.getIsUnlimited() == 1)
        {
            refillBank.setBalance(0);
        }
    }


    public void setAndValidateServiceIdentifier(Map<String, Object> ctx, RefillBank refillBank)
            throws SystemException, AlepoRollBackException, PortalException
    {
        List<ServiceParameters> serviceIdentifiers = ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameters();
        for (ServiceParameters serviceIdentifier : serviceIdentifiers)
        {
            if (ctx.containsKey(serviceIdentifier.getParameterName()))
            {
                if (serviceIdentifier.getStoreValueIn().contains("ServicesTransactions"))
                {
                    refillBank.setServiceIdentifierName(serviceIdentifier.getParameterName());
                    refillBank.setServiceIdentifierValue(String.valueOf(ctx.get(serviceIdentifier.getParameterName())));
                    return;
                }
                else
                {
                    refillBank.setServiceIdentifierName(serviceIdentifier.getParameterName());
                    refillBank.setServiceIdentifierValue(String.valueOf(ctx.get(serviceIdentifier.getParameterName())));
                }
            }
        }
        if (StringUtils.isBlank(refillBank.getServiceIdentifierName()) || StringUtils.isBlank(refillBank.getServiceIdentifierValue()))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EMPTY_SERVICE_SERVICEIDENTIFIER);
        }
    }


    private void setDefaultValueInContex(DelegateContext ctx, RefillBank refillBank) throws AlepoRollBackException
    {
        refillBank.setBalance(GetterUtil.getDouble(ctx.getValue("balance", "0").toString()));
        refillBank.setCreditLimit(GetterUtil.getDouble(ctx.getValue("CreditLimit", "0").toString()));
        refillBank.setIsUnlimited(GetterUtil.getInteger(ctx.getValue("IsUnlimited", "0").toString()));
        refillBank.setValidityUnit(GetterUtil.getString(ctx.getValue("ValidityUnit", "seconds").toString()));
        refillBank.setValidity(GetterUtil.getInteger(ctx.getValue("Validity", "0").toString()));
        refillBank.setContexDate(ctx.getDateStamp());
        if (ctx.containsKey("maxValidity"))
        {
            String maxValidity = (String) ctx.getValue("maxValidity");
            if (maxValidity.equalsIgnoreCase("false"))
            {
                refillBank.setMaxValidity(false);
            }
        }
        if (ctx.containsKey("fixedStartDate"))
        {
            logger.debug("Fixed Start date passed in the request");
            String fixedValidity = StringPool.BLANK;
            try
            {
                fixedValidity = (String) ctx.getValue("fixedStartDate");
                Date fixedValidityDate = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat(), Locale.getDefault()).parse(fixedValidity);
                refillBank.setFixedStartDate(fixedValidityDate);
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
            }
        }
        if (ctx.containsKey("fixedValidityDate"))
        {
            logger.debug("Fixed validity date passed in the request , it will override the validity duration parameters");
            String fixedValidity = StringPool.BLANK;
            try
            {
                fixedValidity = (String) ctx.getValue("fixedValidityDate");
                Date fixedValidityDate = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat(), Locale.getDefault()).parse(fixedValidity);
                refillBank.setFixedValidityDate(fixedValidityDate);
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
            }
        }
    }


    public void validateDurationOption(String durationOption) throws AlepoRollBackException
    {
        if (durationOption.equalsIgnoreCase("Days") || durationOption.equalsIgnoreCase("Months") || durationOption.equalsIgnoreCase("Minutes")
                || durationOption.equalsIgnoreCase("Seconds"))
        {
            return;
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION_OPTION, durationOption);
        }
    }


    public void validateDuration(long duration) throws AlepoRollBackException
    {
        if (duration < 0l)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION, String.valueOf(duration));
        }
    }


    public void validateBalance(double balance) throws AlepoRollBackException
    {
        if (balance < 0)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_AMOUNT, String.valueOf(balance));
        }
    }


    public void setMaxValidity(DelegateContext ctx, RefillBank refillBank)
    {
        String maxValidity = (String) ctx.getValue("maxValidity");
        if ("false".equalsIgnoreCase(maxValidity))
        {
            refillBank.setMaxValidity(false);
        }
    }
}
