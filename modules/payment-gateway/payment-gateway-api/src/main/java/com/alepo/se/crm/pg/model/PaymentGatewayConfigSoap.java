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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentGatewayConfigSoap implements Serializable
{

    public static PaymentGatewayConfigSoap toSoapModel(PaymentGatewayConfig model)
    {
        PaymentGatewayConfigSoap soapModel = new PaymentGatewayConfigSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setGatewayIndex(model.getGatewayIndex());
        soapModel.setGatewayName(model.getGatewayName());
        soapModel.setGatewayURL(model.getGatewayURL());
        soapModel.setIsEnabled(model.isIsEnabled());
        soapModel.setShowCreditCardPanel(model.isShowCreditCardPanel());
        soapModel.setSkipReturedURLValidation(model.isSkipReturedURLValidation());
        soapModel.setGatewayIdentifier(model.getGatewayIdentifier());
        soapModel.setGatewayType(model.getGatewayType());
        soapModel.setParametersBeanshell(model.getParametersBeanshell());
        soapModel.setHashEnabled(model.isHashEnabled());
        soapModel.setHashRequestKey(model.getHashRequestKey());
        soapModel.setHashCalculationType(model.getHashCalculationType());
        soapModel.setResponseValidationType(model.getResponseValidationType());
        soapModel.setHashMethod(model.getHashMethod());
        soapModel.setQueryHashMethod(model.getQueryHashMethod());
        soapModel.setResponseHashMethod(model.getResponseHashMethod());
        soapModel.setHashParamData(model.getHashParamData());
        soapModel.setHashBeanShell(model.getHashBeanShell());
        soapModel.setResponseHashKey(model.getResponseHashKey());
        soapModel.setResponseHashParameters(model.getResponseHashParameters());
        soapModel.setResponseBeanShell(model.getResponseBeanShell());
        soapModel.setResponseStatusKey(model.getResponseStatusKey());
        soapModel.setResponseCancelCodes(model.getResponseCancelCodes());
        soapModel.setResponsePendingCodes(model.getResponsePendingCodes());
        soapModel.setResponseSuccessCodes(model.getResponseSuccessCodes());
        soapModel.setHostedPostPaymentOperation(model.getHostedPostPaymentOperation());
        soapModel.setRetryQueryURL(model.getRetryQueryURL());
        soapModel.setRetryResponseType(model.getRetryResponseType());
        soapModel.setRetryRequestType(model.getRetryRequestType());
        soapModel.setResponseCodeStructure(model.getResponseCodeStructure());
        soapModel.setResponseMessageStructure(model.getResponseMessageStructure());
        soapModel.setCronTextDescription(model.getCronTextDescription());
        soapModel.setCronText(model.getCronText());
        soapModel.setQueryHashRequestKey(model.getQueryHashRequestKey());
        soapModel.setQueryHashParamData(model.getQueryHashParamData());
        soapModel.setQueryHashBeanShell(model.getQueryHashBeanShell());
        soapModel.setS2sBeanShell(model.getS2sBeanShell());
        soapModel.setS2sPostAmountOperation(model.getS2sPostAmountOperation());
        soapModel.setQueryHashCalculationType(model.getQueryHashCalculationType());
        soapModel.setPaymentFailedNotifications(model.getPaymentFailedNotifications());
        soapModel.setPaymentSuccessNotifications(model.getPaymentSuccessNotifications());
        soapModel.setNumberOfRetries(model.getNumberOfRetries());
        soapModel.setResponseValidationEnabled(model.isResponseValidationEnabled());
        soapModel.setRetryProcessingEnabled(model.isRetryProcessingEnabled());
        soapModel.setPostParameterValidationEnabled(model.isPostParameterValidationEnabled());
        soapModel.setQueryHashEnabled(model.isQueryHashEnabled());
        soapModel.setQueryHashInHeader(model.isQueryHashInHeader());
        soapModel.setResponseValidationURL(model.getResponseValidationURL());
        soapModel.setResponseValidURLParameters(model.getResponseValidURLParameters());
        soapModel.setResponseValidHashKey(model.getResponseValidHashKey());
        soapModel.setResponseValidHashParameters(model.getResponseValidHashParameters());
        soapModel.setResponseValidHashMethod(model.getResponseValidHashMethod());
        soapModel.setResponseValidOtherParameters(model.getResponseValidOtherParameters());
        soapModel.setClientId(model.getClientId());
        soapModel.setSecretkey(model.getSecretkey());
        return soapModel;
    }


    public static PaymentGatewayConfigSoap[] toSoapModels(PaymentGatewayConfig[] models)
    {
        PaymentGatewayConfigSoap[] soapModels = new PaymentGatewayConfigSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentGatewayConfigSoap[][] toSoapModels(PaymentGatewayConfig[][] models)
    {
        PaymentGatewayConfigSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentGatewayConfigSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentGatewayConfigSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentGatewayConfigSoap[] toSoapModels(List<PaymentGatewayConfig> models)
    {
        List<PaymentGatewayConfigSoap> soapModels = new ArrayList<PaymentGatewayConfigSoap>(models.size());
        for (PaymentGatewayConfig model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentGatewayConfigSoap[soapModels.size()]);
    }


    public PaymentGatewayConfigSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _gatewayIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setGatewayIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getGatewayIndex()
    {
        return _gatewayIndex;
    }


    public void setGatewayIndex(long gatewayIndex)
    {
        _gatewayIndex = gatewayIndex;
    }


    public String getGatewayName()
    {
        return _gatewayName;
    }


    public void setGatewayName(String gatewayName)
    {
        _gatewayName = gatewayName;
    }


    public String getGatewayURL()
    {
        return _gatewayURL;
    }


    public void setGatewayURL(String gatewayURL)
    {
        _gatewayURL = gatewayURL;
    }


    public boolean getIsEnabled()
    {
        return _isEnabled;
    }


    public boolean isIsEnabled()
    {
        return _isEnabled;
    }


    public void setIsEnabled(boolean isEnabled)
    {
        _isEnabled = isEnabled;
    }


    public boolean getShowCreditCardPanel()
    {
        return _showCreditCardPanel;
    }


    public boolean isShowCreditCardPanel()
    {
        return _showCreditCardPanel;
    }


    public void setShowCreditCardPanel(boolean showCreditCardPanel)
    {
        _showCreditCardPanel = showCreditCardPanel;
    }


    public boolean getSkipReturedURLValidation()
    {
        return _skipReturedURLValidation;
    }


    public boolean isSkipReturedURLValidation()
    {
        return _skipReturedURLValidation;
    }


    public void setSkipReturedURLValidation(boolean skipReturedURLValidation)
    {
        _skipReturedURLValidation = skipReturedURLValidation;
    }


    public String getGatewayIdentifier()
    {
        return _gatewayIdentifier;
    }


    public void setGatewayIdentifier(String gatewayIdentifier)
    {
        _gatewayIdentifier = gatewayIdentifier;
    }


    public int getGatewayType()
    {
        return _gatewayType;
    }


    public void setGatewayType(int gatewayType)
    {
        _gatewayType = gatewayType;
    }


    public String getParametersBeanshell()
    {
        return _parametersBeanshell;
    }


    public void setParametersBeanshell(String parametersBeanshell)
    {
        _parametersBeanshell = parametersBeanshell;
    }


    public boolean getHashEnabled()
    {
        return _hashEnabled;
    }


    public boolean isHashEnabled()
    {
        return _hashEnabled;
    }


    public void setHashEnabled(boolean hashEnabled)
    {
        _hashEnabled = hashEnabled;
    }


    public String getHashRequestKey()
    {
        return _hashRequestKey;
    }


    public void setHashRequestKey(String hashRequestKey)
    {
        _hashRequestKey = hashRequestKey;
    }


    public int getHashCalculationType()
    {
        return _hashCalculationType;
    }


    public void setHashCalculationType(int hashCalculationType)
    {
        _hashCalculationType = hashCalculationType;
    }


    public int getResponseValidationType()
    {
        return _responseValidationType;
    }


    public void setResponseValidationType(int responseValidationType)
    {
        _responseValidationType = responseValidationType;
    }


    public String getHashMethod()
    {
        return _hashMethod;
    }


    public void setHashMethod(String hashMethod)
    {
        _hashMethod = hashMethod;
    }


    public String getQueryHashMethod()
    {
        return _queryHashMethod;
    }


    public void setQueryHashMethod(String queryHashMethod)
    {
        _queryHashMethod = queryHashMethod;
    }


    public String getResponseHashMethod()
    {
        return _responseHashMethod;
    }


    public void setResponseHashMethod(String responseHashMethod)
    {
        _responseHashMethod = responseHashMethod;
    }


    public String getHashParamData()
    {
        return _hashParamData;
    }


    public void setHashParamData(String hashParamData)
    {
        _hashParamData = hashParamData;
    }


    public String getHashBeanShell()
    {
        return _hashBeanShell;
    }


    public void setHashBeanShell(String hashBeanShell)
    {
        _hashBeanShell = hashBeanShell;
    }


    public String getResponseHashKey()
    {
        return _responseHashKey;
    }


    public void setResponseHashKey(String responseHashKey)
    {
        _responseHashKey = responseHashKey;
    }


    public String getResponseHashParameters()
    {
        return _responseHashParameters;
    }


    public void setResponseHashParameters(String responseHashParameters)
    {
        _responseHashParameters = responseHashParameters;
    }


    public String getResponseBeanShell()
    {
        return _responseBeanShell;
    }


    public void setResponseBeanShell(String responseBeanShell)
    {
        _responseBeanShell = responseBeanShell;
    }


    public String getResponseStatusKey()
    {
        return _responseStatusKey;
    }


    public void setResponseStatusKey(String responseStatusKey)
    {
        _responseStatusKey = responseStatusKey;
    }


    public String getResponseCancelCodes()
    {
        return _responseCancelCodes;
    }


    public void setResponseCancelCodes(String responseCancelCodes)
    {
        _responseCancelCodes = responseCancelCodes;
    }


    public String getResponsePendingCodes()
    {
        return _responsePendingCodes;
    }


    public void setResponsePendingCodes(String responsePendingCodes)
    {
        _responsePendingCodes = responsePendingCodes;
    }


    public String getResponseSuccessCodes()
    {
        return _responseSuccessCodes;
    }


    public void setResponseSuccessCodes(String responseSuccessCodes)
    {
        _responseSuccessCodes = responseSuccessCodes;
    }


    public String getHostedPostPaymentOperation()
    {
        return _hostedPostPaymentOperation;
    }


    public void setHostedPostPaymentOperation(String hostedPostPaymentOperation)
    {
        _hostedPostPaymentOperation = hostedPostPaymentOperation;
    }


    public String getRetryQueryURL()
    {
        return _retryQueryURL;
    }


    public void setRetryQueryURL(String retryQueryURL)
    {
        _retryQueryURL = retryQueryURL;
    }


    public String getRetryResponseType()
    {
        return _retryResponseType;
    }


    public void setRetryResponseType(String retryResponseType)
    {
        _retryResponseType = retryResponseType;
    }


    public String getRetryRequestType()
    {
        return _retryRequestType;
    }


    public void setRetryRequestType(String retryRequestType)
    {
        _retryRequestType = retryRequestType;
    }


    public String getResponseCodeStructure()
    {
        return _responseCodeStructure;
    }


    public void setResponseCodeStructure(String responseCodeStructure)
    {
        _responseCodeStructure = responseCodeStructure;
    }


    public String getResponseMessageStructure()
    {
        return _responseMessageStructure;
    }


    public void setResponseMessageStructure(String responseMessageStructure)
    {
        _responseMessageStructure = responseMessageStructure;
    }


    public String getCronTextDescription()
    {
        return _cronTextDescription;
    }


    public void setCronTextDescription(String cronTextDescription)
    {
        _cronTextDescription = cronTextDescription;
    }


    public String getCronText()
    {
        return _cronText;
    }


    public void setCronText(String cronText)
    {
        _cronText = cronText;
    }


    public String getQueryHashRequestKey()
    {
        return _queryHashRequestKey;
    }


    public void setQueryHashRequestKey(String queryHashRequestKey)
    {
        _queryHashRequestKey = queryHashRequestKey;
    }


    public String getQueryHashParamData()
    {
        return _queryHashParamData;
    }


    public void setQueryHashParamData(String queryHashParamData)
    {
        _queryHashParamData = queryHashParamData;
    }


    public String getQueryHashBeanShell()
    {
        return _queryHashBeanShell;
    }


    public void setQueryHashBeanShell(String queryHashBeanShell)
    {
        _queryHashBeanShell = queryHashBeanShell;
    }


    public String getS2sBeanShell()
    {
        return _s2sBeanShell;
    }


    public void setS2sBeanShell(String s2sBeanShell)
    {
        _s2sBeanShell = s2sBeanShell;
    }


    public String getS2sPostAmountOperation()
    {
        return _s2sPostAmountOperation;
    }


    public void setS2sPostAmountOperation(String s2sPostAmountOperation)
    {
        _s2sPostAmountOperation = s2sPostAmountOperation;
    }


    public int getQueryHashCalculationType()
    {
        return _queryHashCalculationType;
    }


    public void setQueryHashCalculationType(int queryHashCalculationType)
    {
        _queryHashCalculationType = queryHashCalculationType;
    }


    public String getPaymentFailedNotifications()
    {
        return _paymentFailedNotifications;
    }


    public void setPaymentFailedNotifications(String paymentFailedNotifications)
    {
        _paymentFailedNotifications = paymentFailedNotifications;
    }


    public String getPaymentSuccessNotifications()
    {
        return _paymentSuccessNotifications;
    }


    public void setPaymentSuccessNotifications(String paymentSuccessNotifications)
    {
        _paymentSuccessNotifications = paymentSuccessNotifications;
    }


    public int getNumberOfRetries()
    {
        return _numberOfRetries;
    }


    public void setNumberOfRetries(int numberOfRetries)
    {
        _numberOfRetries = numberOfRetries;
    }


    public boolean getResponseValidationEnabled()
    {
        return _responseValidationEnabled;
    }


    public boolean isResponseValidationEnabled()
    {
        return _responseValidationEnabled;
    }


    public void setResponseValidationEnabled(boolean responseValidationEnabled)
    {
        _responseValidationEnabled = responseValidationEnabled;
    }


    public boolean getRetryProcessingEnabled()
    {
        return _retryProcessingEnabled;
    }


    public boolean isRetryProcessingEnabled()
    {
        return _retryProcessingEnabled;
    }


    public void setRetryProcessingEnabled(boolean retryProcessingEnabled)
    {
        _retryProcessingEnabled = retryProcessingEnabled;
    }


    public boolean getPostParameterValidationEnabled()
    {
        return _postParameterValidationEnabled;
    }


    public boolean isPostParameterValidationEnabled()
    {
        return _postParameterValidationEnabled;
    }


    public void setPostParameterValidationEnabled(boolean postParameterValidationEnabled)
    {
        _postParameterValidationEnabled = postParameterValidationEnabled;
    }


    public boolean getQueryHashEnabled()
    {
        return _queryHashEnabled;
    }


    public boolean isQueryHashEnabled()
    {
        return _queryHashEnabled;
    }


    public void setQueryHashEnabled(boolean queryHashEnabled)
    {
        _queryHashEnabled = queryHashEnabled;
    }


    public boolean getQueryHashInHeader()
    {
        return _queryHashInHeader;
    }


    public boolean isQueryHashInHeader()
    {
        return _queryHashInHeader;
    }


    public void setQueryHashInHeader(boolean queryHashInHeader)
    {
        _queryHashInHeader = queryHashInHeader;
    }


    public String getResponseValidationURL()
    {
        return _responseValidationURL;
    }


    public void setResponseValidationURL(String responseValidationURL)
    {
        _responseValidationURL = responseValidationURL;
    }


    public String getResponseValidURLParameters()
    {
        return _responseValidURLParameters;
    }


    public void setResponseValidURLParameters(String responseValidURLParameters)
    {
        _responseValidURLParameters = responseValidURLParameters;
    }


    public String getResponseValidHashKey()
    {
        return _responseValidHashKey;
    }


    public void setResponseValidHashKey(String responseValidHashKey)
    {
        _responseValidHashKey = responseValidHashKey;
    }


    public String getResponseValidHashParameters()
    {
        return _responseValidHashParameters;
    }


    public void setResponseValidHashParameters(String responseValidHashParameters)
    {
        _responseValidHashParameters = responseValidHashParameters;
    }


    public String getResponseValidHashMethod()
    {
        return _responseValidHashMethod;
    }


    public void setResponseValidHashMethod(String responseValidHashMethod)
    {
        _responseValidHashMethod = responseValidHashMethod;
    }


    public String getResponseValidOtherParameters()
    {
        return _responseValidOtherParameters;
    }


    public void setResponseValidOtherParameters(String responseValidOtherParameters)
    {
        _responseValidOtherParameters = responseValidOtherParameters;
    }


    public String getClientId()
    {
        return _clientId;
    }


    public void setClientId(String clientId)
    {
        _clientId = clientId;
    }


    public String getSecretkey()
    {
        return _secretkey;
    }


    public void setSecretkey(String secretkey)
    {
        _secretkey = secretkey;
    }

    private long _companyId;
    private long _gatewayIndex;
    private String _gatewayName;
    private String _gatewayURL;
    private boolean _isEnabled;
    private boolean _showCreditCardPanel;
    private boolean _skipReturedURLValidation;
    private String _gatewayIdentifier;
    private int _gatewayType;
    private String _parametersBeanshell;
    private boolean _hashEnabled;
    private String _hashRequestKey;
    private int _hashCalculationType;
    private int _responseValidationType;
    private String _hashMethod;
    private String _queryHashMethod;
    private String _responseHashMethod;
    private String _hashParamData;
    private String _hashBeanShell;
    private String _responseHashKey;
    private String _responseHashParameters;
    private String _responseBeanShell;
    private String _responseStatusKey;
    private String _responseCancelCodes;
    private String _responsePendingCodes;
    private String _responseSuccessCodes;
    private String _hostedPostPaymentOperation;
    private String _retryQueryURL;
    private String _retryResponseType;
    private String _retryRequestType;
    private String _responseCodeStructure;
    private String _responseMessageStructure;
    private String _cronTextDescription;
    private String _cronText;
    private String _queryHashRequestKey;
    private String _queryHashParamData;
    private String _queryHashBeanShell;
    private String _s2sBeanShell;
    private String _s2sPostAmountOperation;
    private int _queryHashCalculationType;
    private String _paymentFailedNotifications;
    private String _paymentSuccessNotifications;
    private int _numberOfRetries;
    private boolean _responseValidationEnabled;
    private boolean _retryProcessingEnabled;
    private boolean _postParameterValidationEnabled;
    private boolean _queryHashEnabled;
    private boolean _queryHashInHeader;
    private String _responseValidationURL;
    private String _responseValidURLParameters;
    private String _responseValidHashKey;
    private String _responseValidHashParameters;
    private String _responseValidHashMethod;
    private String _responseValidOtherParameters;
    private String _clientId;
    private String _secretkey;
}