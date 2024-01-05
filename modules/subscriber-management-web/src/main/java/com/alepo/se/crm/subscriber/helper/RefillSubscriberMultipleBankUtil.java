package com.alepo.se.crm.subscriber.helper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.BasicErrorCodes;
import com.alepo.se.workflow.processor.base.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.SubscriberUtil;
import com.alepo.delegate.vo.RefillBank;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


public class RefillSubscriberMultipleBankUtil
{

    private static final Log logger = LogFactoryUtil.getLog(RefillSubscriberMultipleBankUtil.class.getName());
    private static final String BANK_PREFIX = "bank_";
    private static final String VALIDITY_SUFIX = "_validity";
    private static final String BALANCE_SUFIX = "_balance";
    private static final String CREDIT_LIMIT_SUFIX = "_creditLimit";
    private static final String FIXED_VALIDITY_DATE = "_fixedValidityDate";
    private static final String FIXED_START_DATE = "_fixedStartDate";
    private static final String FEATURES_SUFIX = "_features";


    public static List<RefillBank> processContext(DelegateContext ctx) throws AlepoRollBackException, AlepoCustomException
    {
        DelegateResponse response = SubscriberUtil.addSubscriberInContext(ctx);
        if (response.getStatusCode() != 0l)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), response.getStatusKey(), response.getStatusMessage());
        }
        Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
        List<RefillBank> refillBanks = new ArrayList<RefillBank>();
        for (Entry<String, Object> entry : ctxRequestMap.entrySet())
        {
            if (PostCreditLineUtil.containsBankName(entry))
            {
                RefillBank refillBank = new RefillBank();
                String bankName = StringUtils.replace(entry.getKey(), BANK_PREFIX, "");
                refillBank.setBankName(bankName);
                checkForUnlimitedBank(refillBank, entry, ctx);
                processBankValidity(refillBank, ctx);
                refillBank.setCreditLimit(getCreditLimit(bankName, ctx));
                refillBank.setFeatures(getFeatures(bankName, ctx));
                refillBanks.add(refillBank);
            }
        }
        if (refillBanks.size() == 0)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, BANK_PREFIX);
        }
        return refillBanks;
    }


    private static void processBankValidity(RefillBank refillBank, DelegateContext ctx) throws AlepoRollBackException
    {
        String durationAndDurationUint = (String) ctx.getValue(refillBank.getBankName() + VALIDITY_SUFIX);
        String durations[] = durationAndDurationUint.split(" ");
        if (ctx.containsKey(refillBank.getBankName() + FIXED_START_DATE))
        {
            logger.debug("Fixed validity date passed in the request , it will override the validity duration parameters");
            String fixedStart = StringPool.BLANK;
            try
            {
                fixedStart = (String) ctx.getValue(refillBank.getBankName() + FIXED_START_DATE);
                Date fixedStartDate = AjaxHelper.parseDate(fixedStart);
                refillBank.setFixedStartDate(fixedStartDate);
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedStart);
            }
        }
        if (durations.length == 2)
        {
            refillBank.setValidity(Long.parseLong(durations[0]));
            refillBank.setValidityUnit(durations[1]);
            return;
        }
        else if (ctx.containsKey(refillBank.getBankName() + FIXED_VALIDITY_DATE))
        {
            logger.debug("Fixed validity date passed in the request , it will override the validity duration parameters");
            String fixedValidity = StringPool.BLANK;
            try
            {
                fixedValidity = (String) ctx.getValue(refillBank.getBankName() + FIXED_VALIDITY_DATE);
                Date fixedValidityDate = AjaxHelper.parseDate(fixedValidity);
                refillBank.setFixedValidityDate(fixedValidityDate);
                return;
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
            }
        }
        throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_VALIDITY, durationAndDurationUint);
    }


    private static void checkForUnlimitedBank(RefillBank refillBank, Entry<String, Object> entry, DelegateContext ctx) throws AlepoRollBackException
    {
        String isUnlimited = ContextHelperUtil.getString(entry.getValue());
        if (StringUtils.isBlank(isUnlimited))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EMPTY_UNLIMITED_VALUE);
        }
        else
        {
            if (isUnlimited.equalsIgnoreCase("1") || isUnlimited.equalsIgnoreCase("0"))
            {
                refillBank.setIsUnlimited(GetterUtil.getInteger(isUnlimited));
                boolean isunlimited = GetterUtil.getBoolean(isUnlimited);
                if (!isunlimited)
                {
                    refillBank.setBalance(getBalance(refillBank.getBankName(), ctx));
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_UNLIMITED_VALUE);
            }
        }
    }


    private static double getCreditLimit(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + CREDIT_LIMIT_SUFIX)));
    }


    private static double getBalance(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + BALANCE_SUFIX)));
    }


    private static String getFeatures(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getString(ctx.getValue(bankName + FEATURES_SUFIX, "").toString());
    }
}