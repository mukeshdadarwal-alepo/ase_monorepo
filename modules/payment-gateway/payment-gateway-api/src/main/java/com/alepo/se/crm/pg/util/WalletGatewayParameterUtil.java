package com.alepo.se.crm.pg.util;

import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.liferay.portal.kernel.dao.orm.QueryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;

/**
 * Utility methods for working with wallet gateway parameters and placeholder resolution.
 */
public final class WalletGatewayParameterUtil
{

    private WalletGatewayParameterUtil()
    {
    }


    public static List<PaymentGatewayParameters> getParameters(long gatewayIndex)
    {
        List<PaymentGatewayParameters> filtered = new ArrayList<>();
        List<PaymentGatewayParameters> allParameters = PaymentGatewayParametersLocalServiceUtil
                .getPaymentGatewayParameterses(QueryUtil.ALL_POS, QueryUtil.ALL_POS);
        for (PaymentGatewayParameters parameter : allParameters)
        {
            if (parameter.getGatewayIndex() == gatewayIndex)
            {
                filtered.add(parameter);
            }
        }
        return filtered;
    }


    public static String getParameterValue(List<PaymentGatewayParameters> parameters, String paramName)
    {
        for (PaymentGatewayParameters parameter : parameters)
        {
            if (paramName.equals(parameter.getParameterName()))
            {
                return parameter.getParameterValue();
            }
        }
        return null;
    }


    public static String getParameterValue(List<PaymentGatewayParameters> parameters, String paramName, String defaultValue)
    {
        String value = getParameterValue(parameters, paramName);
        return StringUtils.isNotEmpty(value) ? value : defaultValue;
    }


    public static Map<String, String> buildPlaceholderValues(Subscriber subscriber, SubscriberDetail subscriberDetail, String mobileNumber,
            String amount, String txnRef)
    {
        Map<String, String> values = new HashMap<>();
        values.put("txn_ref", StringUtils.defaultString(txnRef));
        values.put("mobile", StringUtils.defaultString(mobileNumber));
        values.put("amount", StringUtils.defaultString(amount));
        values.put("subscriberid", subscriber != null ? StringUtils.defaultString(subscriber.getSubscriberId()) : "");
        values.put("subscriberindex", subscriber != null ? String.valueOf(subscriber.getSubscriberIndex()) : "");

        String firstName = subscriberDetail != null ? StringUtils.defaultString(subscriberDetail.getFirstName()) : "";
        String lastName = subscriberDetail != null ? StringUtils.defaultString(subscriberDetail.getLastName()) : "";
        String fullName = (firstName + " " + lastName).trim();

        values.put("firstname", firstName);
        values.put("lastname", lastName);
        values.put("fullname", fullName);
        return values;
    }


    public static String resolveTemplate(String template, Map<String, String> baseValues, List<PaymentGatewayParameters> gatewayParameters,
            PaymentGatewayConfig config)
    {
        if (StringUtils.isEmpty(template))
        {
            return template;
        }

        Pattern pattern = Pattern.compile("\\[([a-zA-Z0-9_]+)\\]");
        Matcher matcher = pattern.matcher(template);
        StringBuffer result = new StringBuffer();

        while (matcher.find())
        {
            String rawKey = matcher.group(1);
            String lowerKey = rawKey.toLowerCase();
            String replacement = baseValues.get(lowerKey);

            if (replacement == null)
            {
                replacement = lookupGatewayParameter(gatewayParameters, rawKey);
            }

            if (replacement == null && config != null)
            {
                replacement = lookupConfigValue(config, rawKey);
            }

            if (replacement == null)
            {
                replacement = matcher.group(0);
            }
            else
            {
                replacement = Matcher.quoteReplacement(replacement);
            }

            matcher.appendReplacement(result, replacement);
        }

        matcher.appendTail(result);
        return result.toString();
    }


    private static String lookupGatewayParameter(List<PaymentGatewayParameters> gatewayParameters, String rawKey)
    {
        for (PaymentGatewayParameters parameter : gatewayParameters)
        {
            if (rawKey.equalsIgnoreCase(parameter.getParameterName()))
            {
                return parameter.getParameterValue();
            }
        }
        return null;
    }


    private static String lookupConfigValue(PaymentGatewayConfig config, String rawKey)
    {
        if (rawKey.equalsIgnoreCase("clientId"))
        {
            return StringUtils.defaultString(config.getClientId());
        }
        if (rawKey.equalsIgnoreCase("secretKey"))
        {
            return StringUtils.defaultString(config.getSecretkey());
        }
        if (rawKey.equalsIgnoreCase("gatewayIdentifier"))
        {
            return StringUtils.defaultString(config.getGatewayIdentifier());
        }
        if (rawKey.equalsIgnoreCase("gatewayName"))
        {
            return StringUtils.defaultString(config.getGatewayName());
        }
        if (rawKey.equalsIgnoreCase("gatewayURL"))
        {
            return StringUtils.defaultString(config.getGatewayURL());
        }
        return null;
    }
}


