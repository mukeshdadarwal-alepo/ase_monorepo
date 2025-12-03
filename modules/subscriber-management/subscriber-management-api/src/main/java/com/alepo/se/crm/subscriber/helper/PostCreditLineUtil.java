package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.pojo.CreditLine;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The PostCreditLineUtil class provides utility methods for post-processing of credit
 * lines. It includes functionality to validate credit lines, set service identifiers, and
 * handle context-related operations that are necessary after the initial creation or
 * update of credit lines.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PostCreditLineUtil
{

    private static final String BANK_PREFIX = "bank_";
    private static final String VALIDITY_SUFIX = "_validity";


    /**
     * Processes the delegate context to extract credit lines and validates them. This
     * method iterates through the context, identifies credit line objects, validates each
     * one, and returns a list of validated credit lines. It throws exceptions for invalid
     * data or system errors.
     *
     * @param ctx The delegate context containing credit line information to be processed
     *            and validated.
     * @return A list of validated credit lines extracted from the context.
     * @throws AlepoRollBackException if any credit line fails validation.
     * @throws SystemException if a system-level error occurs during processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Validates the provided credit line for business rule compliance. This method checks
     * the credit line against predefined rules and criteria. If the credit line does not
     * meet the validation criteria, an AlepoRollBackException is thrown.
     *
     * @param creditLine The credit line object to be validated.
     * @throws AlepoRollBackException if the credit line does not meet the validation
     *             criteria.
     *
     * @AIGeneratedComment.
     */
    private static void validate(CreditLine creditLine) throws AlepoRollBackException
    {
        if (StringUtils.isBlank(creditLine.getBankName()) || creditLine.getExpiryDate() == null || creditLine.getCreditLine() == 0
                || creditLine.getFee() < 0d)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EMPTY_MANDATORY_PARAMETERS, "bankName/expiryDate/creditLine/fee");
        }
    }


    /**
     * Checks if the provided entry contains a bank name as part of its value. This method
     * is typically used to filter entries based on the presence of bank-related
     * information. It returns true if the bank name is found within the entry's value,
     * false otherwise.
     *
     * @param entry The entry to be checked for the presence of a bank name.
     * @return true if the bank name is present in the entry's value; false otherwise.
     *
     * @AIGeneratedComment.
     */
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
     * Assigns a unique service identifier to the provided credit line within the given
     * context. This method extracts necessary information from the context and the credit
     * line to generate and set the service identifier. It may throw an exception if the
     * operation cannot be completed due to system-level issues or if the credit line data
     * is invalid.
     *
     * @param ctx The delegate context containing environmental data.
     * @param creditLine The credit line object to which the service identifier will be
     *            assigned.
     * @throws AlepoRollBackException if any rollback conditions are met during the
     *             process.
     * @throws SystemException if a system-level error prevents the assignment of the
     *             service identifier.
     *
     * @AIGeneratedComment.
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