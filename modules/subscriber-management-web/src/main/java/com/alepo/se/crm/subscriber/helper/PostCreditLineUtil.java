package com.alepo.se.crm.subscriber.helper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.se.workflow.helpers.DateUtil;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.processor.base.SubscriberManagementErrorKeys;
import com.alepo.delegate.vo.CreditLine;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


public class PostCreditLineUtil
{

    private static final String BANK_PREFIX = "bank_";
    private static final String VALIDITY_SUFIX = "_validity";


    public static List<CreditLine> processContextAndValidate(DelegateContext ctx) throws AlepoRollBackException, SystemException
    {
        Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
        List<CreditLine> creditLines = new ArrayList<CreditLine>();
        if (MapUtils.isNotEmpty(ctxRequestMap))
        {
            for (Entry<String, Object> entry : ctxRequestMap.entrySet())
            {
                if (containsBankName(entry))
                {
                    CreditLine creditLine = CreditLine.createCreditLine();
                    String bankName = entry.getKey().replace(BANK_PREFIX, "");
                    creditLine.setBankName(bankName);
                    String creditLineValue = ContextHelperUtil.getString(entry.getValue());
                    creditLine.setCreditLine(GetterUtil.getDouble(creditLineValue, 0));
                    creditLine.setFee(GetterUtil.getDouble(String.valueOf(ctx.getValue("fee")), 0));
                    String durationAndDurationUint = ctx.getStringValue(bankName + VALIDITY_SUFIX);
                    String durations[] = durationAndDurationUint.split(" ");
                    if (durations.length == 2)
                    {
                        creditLine.setDuration(Long.parseLong(durations[0]));
                        creditLine.setDurationUnit(durations[1]);
                        Date expiryDate = DateUtil.calculateValidityDate(ContextHelperUtil.getContextDate(), "credit", creditLine.getDurationUnit(),
                                String.valueOf(creditLine.getDuration()));
                        creditLine.setExpiryDate(expiryDate);
                    }
                    else
                    {
                        throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_VALIDITY, "duration " + durationAndDurationUint);
                    }
                    setServiceIdentifier(ctx, creditLine);
                    validate(creditLine);
                    creditLines.add(creditLine);
                }
            }
        }
        return creditLines;
    }


    private static void validate(CreditLine creditLine) throws AlepoRollBackException
    {
        if (StringUtils.isBlank(creditLine.getBankName()) || creditLine.getExpiryDate() == null || creditLine.getCreditLine() == 0
                || creditLine.getFee() < 0d)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EMPTY_MANDATORY_PARAMETERS, "bankName/expiryDate/creditLine/fee");
        }
    }


    public static boolean containsBankName(Entry<String, Object> entry)
    {
        String key = entry.getKey();
        if (StringUtils.isNotEmpty(key) && key.toLowerCase(Locale.getDefault()).startsWith(BANK_PREFIX))
        {
            return true;
        }
        return false;
    }


    /**
     * Validates and sets the service Identifier.
     * 
     * @param ctx
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    private static void setServiceIdentifier(DelegateContext ctx, CreditLine creditLine) throws AlepoRollBackException, SystemException
    {
        List<ServiceParameters> serviceParamIdentifiers = ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameters();
        for (ServiceParameters serviceIdentifier : serviceParamIdentifiers)
        {
            if (ctx.containsKey(serviceIdentifier.getParameterName()))
            {
                if (serviceIdentifier.getStoreValueIn().contains("ServicesTransactions"))
                {
                    creditLine.setServiceIdentifireName(serviceIdentifier.getParameterName());
                    creditLine.setServiceIdentifireValue(ctx.getStringValue(serviceIdentifier.getParameterName()));
                    return;
                }
                else
                {
                    creditLine.setServiceIdentifireName(serviceIdentifier.getParameterName());
                    creditLine.setServiceIdentifireValue(ctx.getStringValue(serviceIdentifier.getParameterName()));
                }
            }
        }
        if (StringUtils.isBlank(creditLine.getServiceIdentifireName()) || StringUtils.isBlank(creditLine.getServiceIdentifireValue()))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EMPTY_SERVICE_SERVICEIDENTIFIER);
        }
    }
}