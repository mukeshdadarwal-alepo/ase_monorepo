/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.pg.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PaymentGatewayConfig}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayConfig
 * @generated
 */
public class PaymentGatewayConfigWrapper extends BaseModelWrapper<PaymentGatewayConfig>
        implements
            ModelWrapper<PaymentGatewayConfig>,
            PaymentGatewayConfig
{

    public PaymentGatewayConfigWrapper(PaymentGatewayConfig paymentGatewayConfig)
    {
        super(paymentGatewayConfig);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("gatewayIndex", getGatewayIndex());
        attributes.put("gatewayName", getGatewayName());
        attributes.put("gatewayURL", getGatewayURL());
        attributes.put("isEnabled", isIsEnabled());
        attributes.put("showCreditCardPanel", isShowCreditCardPanel());
        attributes.put("skipReturedURLValidation", isSkipReturedURLValidation());
        attributes.put("gatewayIdentifier", getGatewayIdentifier());
        attributes.put("gatewayType", getGatewayType());
        attributes.put("parametersBeanshell", getParametersBeanshell());
        attributes.put("hashEnabled", isHashEnabled());
        attributes.put("hashRequestKey", getHashRequestKey());
        attributes.put("hashCalculationType", getHashCalculationType());
        attributes.put("responseValidationType", getResponseValidationType());
        attributes.put("hashMethod", getHashMethod());
        attributes.put("queryHashMethod", getQueryHashMethod());
        attributes.put("responseHashMethod", getResponseHashMethod());
        attributes.put("hashParamData", getHashParamData());
        attributes.put("hashBeanShell", getHashBeanShell());
        attributes.put("responseHashKey", getResponseHashKey());
        attributes.put("responseHashParameters", getResponseHashParameters());
        attributes.put("responseBeanShell", getResponseBeanShell());
        attributes.put("responseStatusKey", getResponseStatusKey());
        attributes.put("responseCancelCodes", getResponseCancelCodes());
        attributes.put("responsePendingCodes", getResponsePendingCodes());
        attributes.put("responseSuccessCodes", getResponseSuccessCodes());
        attributes.put("hostedPostPaymentOperation", getHostedPostPaymentOperation());
        attributes.put("retryQueryURL", getRetryQueryURL());
        attributes.put("retryResponseType", getRetryResponseType());
        attributes.put("retryRequestType", getRetryRequestType());
        attributes.put("responseCodeStructure", getResponseCodeStructure());
        attributes.put("responseMessageStructure", getResponseMessageStructure());
        attributes.put("cronTextDescription", getCronTextDescription());
        attributes.put("cronText", getCronText());
        attributes.put("queryHashRequestKey", getQueryHashRequestKey());
        attributes.put("queryHashParamData", getQueryHashParamData());
        attributes.put("queryHashBeanShell", getQueryHashBeanShell());
        attributes.put("s2sBeanShell", getS2sBeanShell());
        attributes.put("s2sPostAmountOperation", getS2sPostAmountOperation());
        attributes.put("queryHashCalculationType", getQueryHashCalculationType());
        attributes.put("paymentFailedNotifications", getPaymentFailedNotifications());
        attributes.put("paymentSuccessNotifications", getPaymentSuccessNotifications());
        attributes.put("numberOfRetries", getNumberOfRetries());
        attributes.put("responseValidationEnabled", isResponseValidationEnabled());
        attributes.put("retryProcessingEnabled", isRetryProcessingEnabled());
        attributes.put("postParameterValidationEnabled", isPostParameterValidationEnabled());
        attributes.put("queryHashEnabled", isQueryHashEnabled());
        attributes.put("queryHashInHeader", isQueryHashInHeader());
        attributes.put("responseValidationURL", getResponseValidationURL());
        attributes.put("responseValidURLParameters", getResponseValidURLParameters());
        attributes.put("responseValidHashKey", getResponseValidHashKey());
        attributes.put("responseValidHashParameters", getResponseValidHashParameters());
        attributes.put("responseValidHashMethod", getResponseValidHashMethod());
        attributes.put("responseValidOtherParameters", getResponseValidOtherParameters());
        attributes.put("clientId", getClientId());
        attributes.put("secretkey", getSecretkey());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long gatewayIndex = (Long) attributes.get("gatewayIndex");
        if (gatewayIndex != null)
        {
            setGatewayIndex(gatewayIndex);
        }
        String gatewayName = (String) attributes.get("gatewayName");
        if (gatewayName != null)
        {
            setGatewayName(gatewayName);
        }
        String gatewayURL = (String) attributes.get("gatewayURL");
        if (gatewayURL != null)
        {
            setGatewayURL(gatewayURL);
        }
        Boolean isEnabled = (Boolean) attributes.get("isEnabled");
        if (isEnabled != null)
        {
            setIsEnabled(isEnabled);
        }
        Boolean showCreditCardPanel = (Boolean) attributes.get("showCreditCardPanel");
        if (showCreditCardPanel != null)
        {
            setShowCreditCardPanel(showCreditCardPanel);
        }
        Boolean skipReturedURLValidation = (Boolean) attributes.get("skipReturedURLValidation");
        if (skipReturedURLValidation != null)
        {
            setSkipReturedURLValidation(skipReturedURLValidation);
        }
        String gatewayIdentifier = (String) attributes.get("gatewayIdentifier");
        if (gatewayIdentifier != null)
        {
            setGatewayIdentifier(gatewayIdentifier);
        }
        Integer gatewayType = (Integer) attributes.get("gatewayType");
        if (gatewayType != null)
        {
            setGatewayType(gatewayType);
        }
        String parametersBeanshell = (String) attributes.get("parametersBeanshell");
        if (parametersBeanshell != null)
        {
            setParametersBeanshell(parametersBeanshell);
        }
        Boolean hashEnabled = (Boolean) attributes.get("hashEnabled");
        if (hashEnabled != null)
        {
            setHashEnabled(hashEnabled);
        }
        String hashRequestKey = (String) attributes.get("hashRequestKey");
        if (hashRequestKey != null)
        {
            setHashRequestKey(hashRequestKey);
        }
        Integer hashCalculationType = (Integer) attributes.get("hashCalculationType");
        if (hashCalculationType != null)
        {
            setHashCalculationType(hashCalculationType);
        }
        Integer responseValidationType = (Integer) attributes.get("responseValidationType");
        if (responseValidationType != null)
        {
            setResponseValidationType(responseValidationType);
        }
        String hashMethod = (String) attributes.get("hashMethod");
        if (hashMethod != null)
        {
            setHashMethod(hashMethod);
        }
        String queryHashMethod = (String) attributes.get("queryHashMethod");
        if (queryHashMethod != null)
        {
            setQueryHashMethod(queryHashMethod);
        }
        String responseHashMethod = (String) attributes.get("responseHashMethod");
        if (responseHashMethod != null)
        {
            setResponseHashMethod(responseHashMethod);
        }
        String hashParamData = (String) attributes.get("hashParamData");
        if (hashParamData != null)
        {
            setHashParamData(hashParamData);
        }
        String hashBeanShell = (String) attributes.get("hashBeanShell");
        if (hashBeanShell != null)
        {
            setHashBeanShell(hashBeanShell);
        }
        String responseHashKey = (String) attributes.get("responseHashKey");
        if (responseHashKey != null)
        {
            setResponseHashKey(responseHashKey);
        }
        String responseHashParameters = (String) attributes.get("responseHashParameters");
        if (responseHashParameters != null)
        {
            setResponseHashParameters(responseHashParameters);
        }
        String responseBeanShell = (String) attributes.get("responseBeanShell");
        if (responseBeanShell != null)
        {
            setResponseBeanShell(responseBeanShell);
        }
        String responseStatusKey = (String) attributes.get("responseStatusKey");
        if (responseStatusKey != null)
        {
            setResponseStatusKey(responseStatusKey);
        }
        String responseCancelCodes = (String) attributes.get("responseCancelCodes");
        if (responseCancelCodes != null)
        {
            setResponseCancelCodes(responseCancelCodes);
        }
        String responsePendingCodes = (String) attributes.get("responsePendingCodes");
        if (responsePendingCodes != null)
        {
            setResponsePendingCodes(responsePendingCodes);
        }
        String responseSuccessCodes = (String) attributes.get("responseSuccessCodes");
        if (responseSuccessCodes != null)
        {
            setResponseSuccessCodes(responseSuccessCodes);
        }
        String hostedPostPaymentOperation = (String) attributes.get("hostedPostPaymentOperation");
        if (hostedPostPaymentOperation != null)
        {
            setHostedPostPaymentOperation(hostedPostPaymentOperation);
        }
        String retryQueryURL = (String) attributes.get("retryQueryURL");
        if (retryQueryURL != null)
        {
            setRetryQueryURL(retryQueryURL);
        }
        String retryResponseType = (String) attributes.get("retryResponseType");
        if (retryResponseType != null)
        {
            setRetryResponseType(retryResponseType);
        }
        String retryRequestType = (String) attributes.get("retryRequestType");
        if (retryRequestType != null)
        {
            setRetryRequestType(retryRequestType);
        }
        String responseCodeStructure = (String) attributes.get("responseCodeStructure");
        if (responseCodeStructure != null)
        {
            setResponseCodeStructure(responseCodeStructure);
        }
        String responseMessageStructure = (String) attributes.get("responseMessageStructure");
        if (responseMessageStructure != null)
        {
            setResponseMessageStructure(responseMessageStructure);
        }
        String cronTextDescription = (String) attributes.get("cronTextDescription");
        if (cronTextDescription != null)
        {
            setCronTextDescription(cronTextDescription);
        }
        String cronText = (String) attributes.get("cronText");
        if (cronText != null)
        {
            setCronText(cronText);
        }
        String queryHashRequestKey = (String) attributes.get("queryHashRequestKey");
        if (queryHashRequestKey != null)
        {
            setQueryHashRequestKey(queryHashRequestKey);
        }
        String queryHashParamData = (String) attributes.get("queryHashParamData");
        if (queryHashParamData != null)
        {
            setQueryHashParamData(queryHashParamData);
        }
        String queryHashBeanShell = (String) attributes.get("queryHashBeanShell");
        if (queryHashBeanShell != null)
        {
            setQueryHashBeanShell(queryHashBeanShell);
        }
        String s2sBeanShell = (String) attributes.get("s2sBeanShell");
        if (s2sBeanShell != null)
        {
            setS2sBeanShell(s2sBeanShell);
        }
        String s2sPostAmountOperation = (String) attributes.get("s2sPostAmountOperation");
        if (s2sPostAmountOperation != null)
        {
            setS2sPostAmountOperation(s2sPostAmountOperation);
        }
        Integer queryHashCalculationType = (Integer) attributes.get("queryHashCalculationType");
        if (queryHashCalculationType != null)
        {
            setQueryHashCalculationType(queryHashCalculationType);
        }
        String paymentFailedNotifications = (String) attributes.get("paymentFailedNotifications");
        if (paymentFailedNotifications != null)
        {
            setPaymentFailedNotifications(paymentFailedNotifications);
        }
        String paymentSuccessNotifications = (String) attributes.get("paymentSuccessNotifications");
        if (paymentSuccessNotifications != null)
        {
            setPaymentSuccessNotifications(paymentSuccessNotifications);
        }
        Integer numberOfRetries = (Integer) attributes.get("numberOfRetries");
        if (numberOfRetries != null)
        {
            setNumberOfRetries(numberOfRetries);
        }
        Boolean responseValidationEnabled = (Boolean) attributes.get("responseValidationEnabled");
        if (responseValidationEnabled != null)
        {
            setResponseValidationEnabled(responseValidationEnabled);
        }
        Boolean retryProcessingEnabled = (Boolean) attributes.get("retryProcessingEnabled");
        if (retryProcessingEnabled != null)
        {
            setRetryProcessingEnabled(retryProcessingEnabled);
        }
        Boolean postParameterValidationEnabled = (Boolean) attributes.get("postParameterValidationEnabled");
        if (postParameterValidationEnabled != null)
        {
            setPostParameterValidationEnabled(postParameterValidationEnabled);
        }
        Boolean queryHashEnabled = (Boolean) attributes.get("queryHashEnabled");
        if (queryHashEnabled != null)
        {
            setQueryHashEnabled(queryHashEnabled);
        }
        Boolean queryHashInHeader = (Boolean) attributes.get("queryHashInHeader");
        if (queryHashInHeader != null)
        {
            setQueryHashInHeader(queryHashInHeader);
        }
        String responseValidationURL = (String) attributes.get("responseValidationURL");
        if (responseValidationURL != null)
        {
            setResponseValidationURL(responseValidationURL);
        }
        String responseValidURLParameters = (String) attributes.get("responseValidURLParameters");
        if (responseValidURLParameters != null)
        {
            setResponseValidURLParameters(responseValidURLParameters);
        }
        String responseValidHashKey = (String) attributes.get("responseValidHashKey");
        if (responseValidHashKey != null)
        {
            setResponseValidHashKey(responseValidHashKey);
        }
        String responseValidHashParameters = (String) attributes.get("responseValidHashParameters");
        if (responseValidHashParameters != null)
        {
            setResponseValidHashParameters(responseValidHashParameters);
        }
        String responseValidHashMethod = (String) attributes.get("responseValidHashMethod");
        if (responseValidHashMethod != null)
        {
            setResponseValidHashMethod(responseValidHashMethod);
        }
        String responseValidOtherParameters = (String) attributes.get("responseValidOtherParameters");
        if (responseValidOtherParameters != null)
        {
            setResponseValidOtherParameters(responseValidOtherParameters);
        }
        String clientId = (String) attributes.get("clientId");
        if (clientId != null)
        {
            setClientId(clientId);
        }
        String secretkey = (String) attributes.get("secretkey");
        if (secretkey != null)
        {
            setSecretkey(secretkey);
        }
    }


    /**
     * Returns the client ID of this payment gateway config.
     *
     * @return the client ID of this payment gateway config
     */
    @Override
    public String getClientId()
    {
        return model.getClientId();
    }


    /**
     * Returns the company ID of this payment gateway config.
     *
     * @return the company ID of this payment gateway config
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cron text of this payment gateway config.
     *
     * @return the cron text of this payment gateway config
     */
    @Override
    public String getCronText()
    {
        return model.getCronText();
    }


    /**
     * Returns the cron text description of this payment gateway config.
     *
     * @return the cron text description of this payment gateway config
     */
    @Override
    public String getCronTextDescription()
    {
        return model.getCronTextDescription();
    }


    /**
     * Returns the gateway identifier of this payment gateway config.
     *
     * @return the gateway identifier of this payment gateway config
     */
    @Override
    public String getGatewayIdentifier()
    {
        return model.getGatewayIdentifier();
    }


    /**
     * Returns the gateway index of this payment gateway config.
     *
     * @return the gateway index of this payment gateway config
     */
    @Override
    public long getGatewayIndex()
    {
        return model.getGatewayIndex();
    }


    /**
     * Returns the gateway name of this payment gateway config.
     *
     * @return the gateway name of this payment gateway config
     */
    @Override
    public String getGatewayName()
    {
        return model.getGatewayName();
    }


    /**
     * Returns the gateway type of this payment gateway config.
     *
     * @return the gateway type of this payment gateway config
     */
    @Override
    public int getGatewayType()
    {
        return model.getGatewayType();
    }


    /**
     * Returns the gateway url of this payment gateway config.
     *
     * @return the gateway url of this payment gateway config
     */
    @Override
    public String getGatewayURL()
    {
        return model.getGatewayURL();
    }


    /**
     * Returns the hash bean shell of this payment gateway config.
     *
     * @return the hash bean shell of this payment gateway config
     */
    @Override
    public String getHashBeanShell()
    {
        return model.getHashBeanShell();
    }


    /**
     * Returns the hash calculation type of this payment gateway config.
     *
     * @return the hash calculation type of this payment gateway config
     */
    @Override
    public int getHashCalculationType()
    {
        return model.getHashCalculationType();
    }


    /**
     * Returns the hash enabled of this payment gateway config.
     *
     * @return the hash enabled of this payment gateway config
     */
    @Override
    public boolean getHashEnabled()
    {
        return model.getHashEnabled();
    }


    /**
     * Returns the hash method of this payment gateway config.
     *
     * @return the hash method of this payment gateway config
     */
    @Override
    public String getHashMethod()
    {
        return model.getHashMethod();
    }


    /**
     * Returns the hash param data of this payment gateway config.
     *
     * @return the hash param data of this payment gateway config
     */
    @Override
    public String getHashParamData()
    {
        return model.getHashParamData();
    }


    /**
     * Returns the hash request key of this payment gateway config.
     *
     * @return the hash request key of this payment gateway config
     */
    @Override
    public String getHashRequestKey()
    {
        return model.getHashRequestKey();
    }


    /**
     * Returns the hosted post payment operation of this payment gateway config.
     *
     * @return the hosted post payment operation of this payment gateway config
     */
    @Override
    public String getHostedPostPaymentOperation()
    {
        return model.getHostedPostPaymentOperation();
    }


    /**
     * Returns the is enabled of this payment gateway config.
     *
     * @return the is enabled of this payment gateway config
     */
    @Override
    public boolean getIsEnabled()
    {
        return model.getIsEnabled();
    }


    /**
     * Returns the number of retries of this payment gateway config.
     *
     * @return the number of retries of this payment gateway config
     */
    @Override
    public int getNumberOfRetries()
    {
        return model.getNumberOfRetries();
    }


    /**
     * Returns the parameters beanshell of this payment gateway config.
     *
     * @return the parameters beanshell of this payment gateway config
     */
    @Override
    public String getParametersBeanshell()
    {
        return model.getParametersBeanshell();
    }


    /**
     * Returns the payment failed notifications of this payment gateway config.
     *
     * @return the payment failed notifications of this payment gateway config
     */
    @Override
    public String getPaymentFailedNotifications()
    {
        return model.getPaymentFailedNotifications();
    }


    /**
     * Returns the payment success notifications of this payment gateway config.
     *
     * @return the payment success notifications of this payment gateway config
     */
    @Override
    public String getPaymentSuccessNotifications()
    {
        return model.getPaymentSuccessNotifications();
    }


    /**
     * Returns the post parameter validation enabled of this payment gateway config.
     *
     * @return the post parameter validation enabled of this payment gateway config
     */
    @Override
    public boolean getPostParameterValidationEnabled()
    {
        return model.getPostParameterValidationEnabled();
    }


    /**
     * Returns the primary key of this payment gateway config.
     *
     * @return the primary key of this payment gateway config
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the query hash bean shell of this payment gateway config.
     *
     * @return the query hash bean shell of this payment gateway config
     */
    @Override
    public String getQueryHashBeanShell()
    {
        return model.getQueryHashBeanShell();
    }


    /**
     * Returns the query hash calculation type of this payment gateway config.
     *
     * @return the query hash calculation type of this payment gateway config
     */
    @Override
    public int getQueryHashCalculationType()
    {
        return model.getQueryHashCalculationType();
    }


    /**
     * Returns the query hash enabled of this payment gateway config.
     *
     * @return the query hash enabled of this payment gateway config
     */
    @Override
    public boolean getQueryHashEnabled()
    {
        return model.getQueryHashEnabled();
    }


    /**
     * Returns the query hash in header of this payment gateway config.
     *
     * @return the query hash in header of this payment gateway config
     */
    @Override
    public boolean getQueryHashInHeader()
    {
        return model.getQueryHashInHeader();
    }


    /**
     * Returns the query hash method of this payment gateway config.
     *
     * @return the query hash method of this payment gateway config
     */
    @Override
    public String getQueryHashMethod()
    {
        return model.getQueryHashMethod();
    }


    /**
     * Returns the query hash param data of this payment gateway config.
     *
     * @return the query hash param data of this payment gateway config
     */
    @Override
    public String getQueryHashParamData()
    {
        return model.getQueryHashParamData();
    }


    /**
     * Returns the query hash request key of this payment gateway config.
     *
     * @return the query hash request key of this payment gateway config
     */
    @Override
    public String getQueryHashRequestKey()
    {
        return model.getQueryHashRequestKey();
    }


    /**
     * Returns the response bean shell of this payment gateway config.
     *
     * @return the response bean shell of this payment gateway config
     */
    @Override
    public String getResponseBeanShell()
    {
        return model.getResponseBeanShell();
    }


    /**
     * Returns the response cancel codes of this payment gateway config.
     *
     * @return the response cancel codes of this payment gateway config
     */
    @Override
    public String getResponseCancelCodes()
    {
        return model.getResponseCancelCodes();
    }


    /**
     * Returns the response code structure of this payment gateway config.
     *
     * @return the response code structure of this payment gateway config
     */
    @Override
    public String getResponseCodeStructure()
    {
        return model.getResponseCodeStructure();
    }


    /**
     * Returns the response hash key of this payment gateway config.
     *
     * @return the response hash key of this payment gateway config
     */
    @Override
    public String getResponseHashKey()
    {
        return model.getResponseHashKey();
    }


    /**
     * Returns the response hash method of this payment gateway config.
     *
     * @return the response hash method of this payment gateway config
     */
    @Override
    public String getResponseHashMethod()
    {
        return model.getResponseHashMethod();
    }


    /**
     * Returns the response hash parameters of this payment gateway config.
     *
     * @return the response hash parameters of this payment gateway config
     */
    @Override
    public String getResponseHashParameters()
    {
        return model.getResponseHashParameters();
    }


    /**
     * Returns the response message structure of this payment gateway config.
     *
     * @return the response message structure of this payment gateway config
     */
    @Override
    public String getResponseMessageStructure()
    {
        return model.getResponseMessageStructure();
    }


    /**
     * Returns the response pending codes of this payment gateway config.
     *
     * @return the response pending codes of this payment gateway config
     */
    @Override
    public String getResponsePendingCodes()
    {
        return model.getResponsePendingCodes();
    }


    /**
     * Returns the response status key of this payment gateway config.
     *
     * @return the response status key of this payment gateway config
     */
    @Override
    public String getResponseStatusKey()
    {
        return model.getResponseStatusKey();
    }


    /**
     * Returns the response success codes of this payment gateway config.
     *
     * @return the response success codes of this payment gateway config
     */
    @Override
    public String getResponseSuccessCodes()
    {
        return model.getResponseSuccessCodes();
    }


    /**
     * Returns the response validation enabled of this payment gateway config.
     *
     * @return the response validation enabled of this payment gateway config
     */
    @Override
    public boolean getResponseValidationEnabled()
    {
        return model.getResponseValidationEnabled();
    }


    /**
     * Returns the response validation type of this payment gateway config.
     *
     * @return the response validation type of this payment gateway config
     */
    @Override
    public int getResponseValidationType()
    {
        return model.getResponseValidationType();
    }


    /**
     * Returns the response validation url of this payment gateway config.
     *
     * @return the response validation url of this payment gateway config
     */
    @Override
    public String getResponseValidationURL()
    {
        return model.getResponseValidationURL();
    }


    /**
     * Returns the response valid hash key of this payment gateway config.
     *
     * @return the response valid hash key of this payment gateway config
     */
    @Override
    public String getResponseValidHashKey()
    {
        return model.getResponseValidHashKey();
    }


    /**
     * Returns the response valid hash method of this payment gateway config.
     *
     * @return the response valid hash method of this payment gateway config
     */
    @Override
    public String getResponseValidHashMethod()
    {
        return model.getResponseValidHashMethod();
    }


    /**
     * Returns the response valid hash parameters of this payment gateway config.
     *
     * @return the response valid hash parameters of this payment gateway config
     */
    @Override
    public String getResponseValidHashParameters()
    {
        return model.getResponseValidHashParameters();
    }


    /**
     * Returns the response valid other parameters of this payment gateway config.
     *
     * @return the response valid other parameters of this payment gateway config
     */
    @Override
    public String getResponseValidOtherParameters()
    {
        return model.getResponseValidOtherParameters();
    }


    /**
     * Returns the response valid url parameters of this payment gateway config.
     *
     * @return the response valid url parameters of this payment gateway config
     */
    @Override
    public String getResponseValidURLParameters()
    {
        return model.getResponseValidURLParameters();
    }


    /**
     * Returns the retry processing enabled of this payment gateway config.
     *
     * @return the retry processing enabled of this payment gateway config
     */
    @Override
    public boolean getRetryProcessingEnabled()
    {
        return model.getRetryProcessingEnabled();
    }


    /**
     * Returns the retry query url of this payment gateway config.
     *
     * @return the retry query url of this payment gateway config
     */
    @Override
    public String getRetryQueryURL()
    {
        return model.getRetryQueryURL();
    }


    /**
     * Returns the retry request type of this payment gateway config.
     *
     * @return the retry request type of this payment gateway config
     */
    @Override
    public String getRetryRequestType()
    {
        return model.getRetryRequestType();
    }


    /**
     * Returns the retry response type of this payment gateway config.
     *
     * @return the retry response type of this payment gateway config
     */
    @Override
    public String getRetryResponseType()
    {
        return model.getRetryResponseType();
    }


    /**
     * Returns the s2s bean shell of this payment gateway config.
     *
     * @return the s2s bean shell of this payment gateway config
     */
    @Override
    public String getS2sBeanShell()
    {
        return model.getS2sBeanShell();
    }


    /**
     * Returns the s2s post amount operation of this payment gateway config.
     *
     * @return the s2s post amount operation of this payment gateway config
     */
    @Override
    public String getS2sPostAmountOperation()
    {
        return model.getS2sPostAmountOperation();
    }


    /**
     * Returns the secretkey of this payment gateway config.
     *
     * @return the secretkey of this payment gateway config
     */
    @Override
    public String getSecretkey()
    {
        return model.getSecretkey();
    }


    /**
     * Returns the show credit card panel of this payment gateway config.
     *
     * @return the show credit card panel of this payment gateway config
     */
    @Override
    public boolean getShowCreditCardPanel()
    {
        return model.getShowCreditCardPanel();
    }


    /**
     * Returns the skip retured url validation of this payment gateway config.
     *
     * @return the skip retured url validation of this payment gateway config
     */
    @Override
    public boolean getSkipReturedURLValidation()
    {
        return model.getSkipReturedURLValidation();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is hash enabled.
     *
     * @return <code>true</code> if this payment gateway config is hash enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isHashEnabled()
    {
        return model.isHashEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is is enabled.
     *
     * @return <code>true</code> if this payment gateway config is is enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsEnabled()
    {
        return model.isIsEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is post parameter
     * validation enabled.
     *
     * @return <code>true</code> if this payment gateway config is post parameter
     *         validation enabled; <code>false</code> otherwise
     */
    @Override
    public boolean isPostParameterValidationEnabled()
    {
        return model.isPostParameterValidationEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is query hash enabled.
     *
     * @return <code>true</code> if this payment gateway config is query hash enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isQueryHashEnabled()
    {
        return model.isQueryHashEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is query hash in header.
     *
     * @return <code>true</code> if this payment gateway config is query hash in header;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isQueryHashInHeader()
    {
        return model.isQueryHashInHeader();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is response validation
     * enabled.
     *
     * @return <code>true</code> if this payment gateway config is response validation
     *         enabled; <code>false</code> otherwise
     */
    @Override
    public boolean isResponseValidationEnabled()
    {
        return model.isResponseValidationEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is retry processing
     * enabled.
     *
     * @return <code>true</code> if this payment gateway config is retry processing
     *         enabled; <code>false</code> otherwise
     */
    @Override
    public boolean isRetryProcessingEnabled()
    {
        return model.isRetryProcessingEnabled();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is show credit card panel.
     *
     * @return <code>true</code> if this payment gateway config is show credit card panel;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isShowCreditCardPanel()
    {
        return model.isShowCreditCardPanel();
    }


    /**
     * Returns <code>true</code> if this payment gateway config is skip retured url
     * validation.
     *
     * @return <code>true</code> if this payment gateway config is skip retured url
     *         validation; <code>false</code> otherwise
     */
    @Override
    public boolean isSkipReturedURLValidation()
    {
        return model.isSkipReturedURLValidation();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the client ID of this payment gateway config.
     *
     * @param clientId the client ID of this payment gateway config
     */
    @Override
    public void setClientId(String clientId)
    {
        model.setClientId(clientId);
    }


    /**
     * Sets the company ID of this payment gateway config.
     *
     * @param companyId the company ID of this payment gateway config
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cron text of this payment gateway config.
     *
     * @param cronText the cron text of this payment gateway config
     */
    @Override
    public void setCronText(String cronText)
    {
        model.setCronText(cronText);
    }


    /**
     * Sets the cron text description of this payment gateway config.
     *
     * @param cronTextDescription the cron text description of this payment gateway config
     */
    @Override
    public void setCronTextDescription(String cronTextDescription)
    {
        model.setCronTextDescription(cronTextDescription);
    }


    /**
     * Sets the gateway identifier of this payment gateway config.
     *
     * @param gatewayIdentifier the gateway identifier of this payment gateway config
     */
    @Override
    public void setGatewayIdentifier(String gatewayIdentifier)
    {
        model.setGatewayIdentifier(gatewayIdentifier);
    }


    /**
     * Sets the gateway index of this payment gateway config.
     *
     * @param gatewayIndex the gateway index of this payment gateway config
     */
    @Override
    public void setGatewayIndex(long gatewayIndex)
    {
        model.setGatewayIndex(gatewayIndex);
    }


    /**
     * Sets the gateway name of this payment gateway config.
     *
     * @param gatewayName the gateway name of this payment gateway config
     */
    @Override
    public void setGatewayName(String gatewayName)
    {
        model.setGatewayName(gatewayName);
    }


    /**
     * Sets the gateway type of this payment gateway config.
     *
     * @param gatewayType the gateway type of this payment gateway config
     */
    @Override
    public void setGatewayType(int gatewayType)
    {
        model.setGatewayType(gatewayType);
    }


    /**
     * Sets the gateway url of this payment gateway config.
     *
     * @param gatewayURL the gateway url of this payment gateway config
     */
    @Override
    public void setGatewayURL(String gatewayURL)
    {
        model.setGatewayURL(gatewayURL);
    }


    /**
     * Sets the hash bean shell of this payment gateway config.
     *
     * @param hashBeanShell the hash bean shell of this payment gateway config
     */
    @Override
    public void setHashBeanShell(String hashBeanShell)
    {
        model.setHashBeanShell(hashBeanShell);
    }


    /**
     * Sets the hash calculation type of this payment gateway config.
     *
     * @param hashCalculationType the hash calculation type of this payment gateway config
     */
    @Override
    public void setHashCalculationType(int hashCalculationType)
    {
        model.setHashCalculationType(hashCalculationType);
    }


    /**
     * Sets whether this payment gateway config is hash enabled.
     *
     * @param hashEnabled the hash enabled of this payment gateway config
     */
    @Override
    public void setHashEnabled(boolean hashEnabled)
    {
        model.setHashEnabled(hashEnabled);
    }


    /**
     * Sets the hash method of this payment gateway config.
     *
     * @param hashMethod the hash method of this payment gateway config
     */
    @Override
    public void setHashMethod(String hashMethod)
    {
        model.setHashMethod(hashMethod);
    }


    /**
     * Sets the hash param data of this payment gateway config.
     *
     * @param hashParamData the hash param data of this payment gateway config
     */
    @Override
    public void setHashParamData(String hashParamData)
    {
        model.setHashParamData(hashParamData);
    }


    /**
     * Sets the hash request key of this payment gateway config.
     *
     * @param hashRequestKey the hash request key of this payment gateway config
     */
    @Override
    public void setHashRequestKey(String hashRequestKey)
    {
        model.setHashRequestKey(hashRequestKey);
    }


    /**
     * Sets the hosted post payment operation of this payment gateway config.
     *
     * @param hostedPostPaymentOperation the hosted post payment operation of this payment
     *            gateway config
     */
    @Override
    public void setHostedPostPaymentOperation(String hostedPostPaymentOperation)
    {
        model.setHostedPostPaymentOperation(hostedPostPaymentOperation);
    }


    /**
     * Sets whether this payment gateway config is is enabled.
     *
     * @param isEnabled the is enabled of this payment gateway config
     */
    @Override
    public void setIsEnabled(boolean isEnabled)
    {
        model.setIsEnabled(isEnabled);
    }


    /**
     * Sets the number of retries of this payment gateway config.
     *
     * @param numberOfRetries the number of retries of this payment gateway config
     */
    @Override
    public void setNumberOfRetries(int numberOfRetries)
    {
        model.setNumberOfRetries(numberOfRetries);
    }


    /**
     * Sets the parameters beanshell of this payment gateway config.
     *
     * @param parametersBeanshell the parameters beanshell of this payment gateway config
     */
    @Override
    public void setParametersBeanshell(String parametersBeanshell)
    {
        model.setParametersBeanshell(parametersBeanshell);
    }


    /**
     * Sets the payment failed notifications of this payment gateway config.
     *
     * @param paymentFailedNotifications the payment failed notifications of this payment
     *            gateway config
     */
    @Override
    public void setPaymentFailedNotifications(String paymentFailedNotifications)
    {
        model.setPaymentFailedNotifications(paymentFailedNotifications);
    }


    /**
     * Sets the payment success notifications of this payment gateway config.
     *
     * @param paymentSuccessNotifications the payment success notifications of this
     *            payment gateway config
     */
    @Override
    public void setPaymentSuccessNotifications(String paymentSuccessNotifications)
    {
        model.setPaymentSuccessNotifications(paymentSuccessNotifications);
    }


    /**
     * Sets whether this payment gateway config is post parameter validation enabled.
     *
     * @param postParameterValidationEnabled the post parameter validation enabled of this
     *            payment gateway config
     */
    @Override
    public void setPostParameterValidationEnabled(boolean postParameterValidationEnabled)
    {
        model.setPostParameterValidationEnabled(postParameterValidationEnabled);
    }


    /**
     * Sets the primary key of this payment gateway config.
     *
     * @param primaryKey the primary key of this payment gateway config
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the query hash bean shell of this payment gateway config.
     *
     * @param queryHashBeanShell the query hash bean shell of this payment gateway config
     */
    @Override
    public void setQueryHashBeanShell(String queryHashBeanShell)
    {
        model.setQueryHashBeanShell(queryHashBeanShell);
    }


    /**
     * Sets the query hash calculation type of this payment gateway config.
     *
     * @param queryHashCalculationType the query hash calculation type of this payment
     *            gateway config
     */
    @Override
    public void setQueryHashCalculationType(int queryHashCalculationType)
    {
        model.setQueryHashCalculationType(queryHashCalculationType);
    }


    /**
     * Sets whether this payment gateway config is query hash enabled.
     *
     * @param queryHashEnabled the query hash enabled of this payment gateway config
     */
    @Override
    public void setQueryHashEnabled(boolean queryHashEnabled)
    {
        model.setQueryHashEnabled(queryHashEnabled);
    }


    /**
     * Sets whether this payment gateway config is query hash in header.
     *
     * @param queryHashInHeader the query hash in header of this payment gateway config
     */
    @Override
    public void setQueryHashInHeader(boolean queryHashInHeader)
    {
        model.setQueryHashInHeader(queryHashInHeader);
    }


    /**
     * Sets the query hash method of this payment gateway config.
     *
     * @param queryHashMethod the query hash method of this payment gateway config
     */
    @Override
    public void setQueryHashMethod(String queryHashMethod)
    {
        model.setQueryHashMethod(queryHashMethod);
    }


    /**
     * Sets the query hash param data of this payment gateway config.
     *
     * @param queryHashParamData the query hash param data of this payment gateway config
     */
    @Override
    public void setQueryHashParamData(String queryHashParamData)
    {
        model.setQueryHashParamData(queryHashParamData);
    }


    /**
     * Sets the query hash request key of this payment gateway config.
     *
     * @param queryHashRequestKey the query hash request key of this payment gateway
     *            config
     */
    @Override
    public void setQueryHashRequestKey(String queryHashRequestKey)
    {
        model.setQueryHashRequestKey(queryHashRequestKey);
    }


    /**
     * Sets the response bean shell of this payment gateway config.
     *
     * @param responseBeanShell the response bean shell of this payment gateway config
     */
    @Override
    public void setResponseBeanShell(String responseBeanShell)
    {
        model.setResponseBeanShell(responseBeanShell);
    }


    /**
     * Sets the response cancel codes of this payment gateway config.
     *
     * @param responseCancelCodes the response cancel codes of this payment gateway config
     */
    @Override
    public void setResponseCancelCodes(String responseCancelCodes)
    {
        model.setResponseCancelCodes(responseCancelCodes);
    }


    /**
     * Sets the response code structure of this payment gateway config.
     *
     * @param responseCodeStructure the response code structure of this payment gateway
     *            config
     */
    @Override
    public void setResponseCodeStructure(String responseCodeStructure)
    {
        model.setResponseCodeStructure(responseCodeStructure);
    }


    /**
     * Sets the response hash key of this payment gateway config.
     *
     * @param responseHashKey the response hash key of this payment gateway config
     */
    @Override
    public void setResponseHashKey(String responseHashKey)
    {
        model.setResponseHashKey(responseHashKey);
    }


    /**
     * Sets the response hash method of this payment gateway config.
     *
     * @param responseHashMethod the response hash method of this payment gateway config
     */
    @Override
    public void setResponseHashMethod(String responseHashMethod)
    {
        model.setResponseHashMethod(responseHashMethod);
    }


    /**
     * Sets the response hash parameters of this payment gateway config.
     *
     * @param responseHashParameters the response hash parameters of this payment gateway
     *            config
     */
    @Override
    public void setResponseHashParameters(String responseHashParameters)
    {
        model.setResponseHashParameters(responseHashParameters);
    }


    /**
     * Sets the response message structure of this payment gateway config.
     *
     * @param responseMessageStructure the response message structure of this payment
     *            gateway config
     */
    @Override
    public void setResponseMessageStructure(String responseMessageStructure)
    {
        model.setResponseMessageStructure(responseMessageStructure);
    }


    /**
     * Sets the response pending codes of this payment gateway config.
     *
     * @param responsePendingCodes the response pending codes of this payment gateway
     *            config
     */
    @Override
    public void setResponsePendingCodes(String responsePendingCodes)
    {
        model.setResponsePendingCodes(responsePendingCodes);
    }


    /**
     * Sets the response status key of this payment gateway config.
     *
     * @param responseStatusKey the response status key of this payment gateway config
     */
    @Override
    public void setResponseStatusKey(String responseStatusKey)
    {
        model.setResponseStatusKey(responseStatusKey);
    }


    /**
     * Sets the response success codes of this payment gateway config.
     *
     * @param responseSuccessCodes the response success codes of this payment gateway
     *            config
     */
    @Override
    public void setResponseSuccessCodes(String responseSuccessCodes)
    {
        model.setResponseSuccessCodes(responseSuccessCodes);
    }


    /**
     * Sets whether this payment gateway config is response validation enabled.
     *
     * @param responseValidationEnabled the response validation enabled of this payment
     *            gateway config
     */
    @Override
    public void setResponseValidationEnabled(boolean responseValidationEnabled)
    {
        model.setResponseValidationEnabled(responseValidationEnabled);
    }


    /**
     * Sets the response validation type of this payment gateway config.
     *
     * @param responseValidationType the response validation type of this payment gateway
     *            config
     */
    @Override
    public void setResponseValidationType(int responseValidationType)
    {
        model.setResponseValidationType(responseValidationType);
    }


    /**
     * Sets the response validation url of this payment gateway config.
     *
     * @param responseValidationURL the response validation url of this payment gateway
     *            config
     */
    @Override
    public void setResponseValidationURL(String responseValidationURL)
    {
        model.setResponseValidationURL(responseValidationURL);
    }


    /**
     * Sets the response valid hash key of this payment gateway config.
     *
     * @param responseValidHashKey the response valid hash key of this payment gateway
     *            config
     */
    @Override
    public void setResponseValidHashKey(String responseValidHashKey)
    {
        model.setResponseValidHashKey(responseValidHashKey);
    }


    /**
     * Sets the response valid hash method of this payment gateway config.
     *
     * @param responseValidHashMethod the response valid hash method of this payment
     *            gateway config
     */
    @Override
    public void setResponseValidHashMethod(String responseValidHashMethod)
    {
        model.setResponseValidHashMethod(responseValidHashMethod);
    }


    /**
     * Sets the response valid hash parameters of this payment gateway config.
     *
     * @param responseValidHashParameters the response valid hash parameters of this
     *            payment gateway config
     */
    @Override
    public void setResponseValidHashParameters(String responseValidHashParameters)
    {
        model.setResponseValidHashParameters(responseValidHashParameters);
    }


    /**
     * Sets the response valid other parameters of this payment gateway config.
     *
     * @param responseValidOtherParameters the response valid other parameters of this
     *            payment gateway config
     */
    @Override
    public void setResponseValidOtherParameters(String responseValidOtherParameters)
    {
        model.setResponseValidOtherParameters(responseValidOtherParameters);
    }


    /**
     * Sets the response valid url parameters of this payment gateway config.
     *
     * @param responseValidURLParameters the response valid url parameters of this payment
     *            gateway config
     */
    @Override
    public void setResponseValidURLParameters(String responseValidURLParameters)
    {
        model.setResponseValidURLParameters(responseValidURLParameters);
    }


    /**
     * Sets whether this payment gateway config is retry processing enabled.
     *
     * @param retryProcessingEnabled the retry processing enabled of this payment gateway
     *            config
     */
    @Override
    public void setRetryProcessingEnabled(boolean retryProcessingEnabled)
    {
        model.setRetryProcessingEnabled(retryProcessingEnabled);
    }


    /**
     * Sets the retry query url of this payment gateway config.
     *
     * @param retryQueryURL the retry query url of this payment gateway config
     */
    @Override
    public void setRetryQueryURL(String retryQueryURL)
    {
        model.setRetryQueryURL(retryQueryURL);
    }


    /**
     * Sets the retry request type of this payment gateway config.
     *
     * @param retryRequestType the retry request type of this payment gateway config
     */
    @Override
    public void setRetryRequestType(String retryRequestType)
    {
        model.setRetryRequestType(retryRequestType);
    }


    /**
     * Sets the retry response type of this payment gateway config.
     *
     * @param retryResponseType the retry response type of this payment gateway config
     */
    @Override
    public void setRetryResponseType(String retryResponseType)
    {
        model.setRetryResponseType(retryResponseType);
    }


    /**
     * Sets the s2s bean shell of this payment gateway config.
     *
     * @param s2sBeanShell the s2s bean shell of this payment gateway config
     */
    @Override
    public void setS2sBeanShell(String s2sBeanShell)
    {
        model.setS2sBeanShell(s2sBeanShell);
    }


    /**
     * Sets the s2s post amount operation of this payment gateway config.
     *
     * @param s2sPostAmountOperation the s2s post amount operation of this payment gateway
     *            config
     */
    @Override
    public void setS2sPostAmountOperation(String s2sPostAmountOperation)
    {
        model.setS2sPostAmountOperation(s2sPostAmountOperation);
    }


    /**
     * Sets the secretkey of this payment gateway config.
     *
     * @param secretkey the secretkey of this payment gateway config
     */
    @Override
    public void setSecretkey(String secretkey)
    {
        model.setSecretkey(secretkey);
    }


    /**
     * Sets whether this payment gateway config is show credit card panel.
     *
     * @param showCreditCardPanel the show credit card panel of this payment gateway
     *            config
     */
    @Override
    public void setShowCreditCardPanel(boolean showCreditCardPanel)
    {
        model.setShowCreditCardPanel(showCreditCardPanel);
    }


    /**
     * Sets whether this payment gateway config is skip retured url validation.
     *
     * @param skipReturedURLValidation the skip retured url validation of this payment
     *            gateway config
     */
    @Override
    public void setSkipReturedURLValidation(boolean skipReturedURLValidation)
    {
        model.setSkipReturedURLValidation(skipReturedURLValidation);
    }


    @Override
    protected PaymentGatewayConfigWrapper wrap(PaymentGatewayConfig paymentGatewayConfig)
    {
        return new PaymentGatewayConfigWrapper(paymentGatewayConfig);
    }
}