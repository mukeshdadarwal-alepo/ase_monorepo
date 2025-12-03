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
package com.alepo.se.crm.pg.model.impl;

import com.alepo.se.crm.pg.model.PaymentGatewayConfig;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PaymentGatewayConfig in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentGatewayConfigCacheModel implements CacheModel<PaymentGatewayConfig>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentGatewayConfigCacheModel))
        {
            return false;
        }
        PaymentGatewayConfigCacheModel paymentGatewayConfigCacheModel = (PaymentGatewayConfigCacheModel) object;
        if (gatewayIndex == paymentGatewayConfigCacheModel.gatewayIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, gatewayIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(113);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", gatewayIndex=");
        sb.append(gatewayIndex);
        sb.append(", gatewayName=");
        sb.append(gatewayName);
        sb.append(", gatewayURL=");
        sb.append(gatewayURL);
        sb.append(", isEnabled=");
        sb.append(isEnabled);
        sb.append(", showCreditCardPanel=");
        sb.append(showCreditCardPanel);
        sb.append(", skipReturedURLValidation=");
        sb.append(skipReturedURLValidation);
        sb.append(", gatewayIdentifier=");
        sb.append(gatewayIdentifier);
        sb.append(", gatewayType=");
        sb.append(gatewayType);
        sb.append(", parametersBeanshell=");
        sb.append(parametersBeanshell);
        sb.append(", hashEnabled=");
        sb.append(hashEnabled);
        sb.append(", hashRequestKey=");
        sb.append(hashRequestKey);
        sb.append(", hashCalculationType=");
        sb.append(hashCalculationType);
        sb.append(", responseValidationType=");
        sb.append(responseValidationType);
        sb.append(", hashMethod=");
        sb.append(hashMethod);
        sb.append(", queryHashMethod=");
        sb.append(queryHashMethod);
        sb.append(", responseHashMethod=");
        sb.append(responseHashMethod);
        sb.append(", hashParamData=");
        sb.append(hashParamData);
        sb.append(", hashBeanShell=");
        sb.append(hashBeanShell);
        sb.append(", responseHashKey=");
        sb.append(responseHashKey);
        sb.append(", responseHashParameters=");
        sb.append(responseHashParameters);
        sb.append(", responseBeanShell=");
        sb.append(responseBeanShell);
        sb.append(", responseStatusKey=");
        sb.append(responseStatusKey);
        sb.append(", responseCancelCodes=");
        sb.append(responseCancelCodes);
        sb.append(", responsePendingCodes=");
        sb.append(responsePendingCodes);
        sb.append(", responseSuccessCodes=");
        sb.append(responseSuccessCodes);
        sb.append(", hostedPostPaymentOperation=");
        sb.append(hostedPostPaymentOperation);
        sb.append(", retryQueryURL=");
        sb.append(retryQueryURL);
        sb.append(", retryResponseType=");
        sb.append(retryResponseType);
        sb.append(", retryRequestType=");
        sb.append(retryRequestType);
        sb.append(", responseCodeStructure=");
        sb.append(responseCodeStructure);
        sb.append(", responseMessageStructure=");
        sb.append(responseMessageStructure);
        sb.append(", cronTextDescription=");
        sb.append(cronTextDescription);
        sb.append(", cronText=");
        sb.append(cronText);
        sb.append(", queryHashRequestKey=");
        sb.append(queryHashRequestKey);
        sb.append(", queryHashParamData=");
        sb.append(queryHashParamData);
        sb.append(", queryHashBeanShell=");
        sb.append(queryHashBeanShell);
        sb.append(", s2sBeanShell=");
        sb.append(s2sBeanShell);
        sb.append(", s2sPostAmountOperation=");
        sb.append(s2sPostAmountOperation);
        sb.append(", queryHashCalculationType=");
        sb.append(queryHashCalculationType);
        sb.append(", paymentFailedNotifications=");
        sb.append(paymentFailedNotifications);
        sb.append(", paymentSuccessNotifications=");
        sb.append(paymentSuccessNotifications);
        sb.append(", numberOfRetries=");
        sb.append(numberOfRetries);
        sb.append(", responseValidationEnabled=");
        sb.append(responseValidationEnabled);
        sb.append(", retryProcessingEnabled=");
        sb.append(retryProcessingEnabled);
        sb.append(", postParameterValidationEnabled=");
        sb.append(postParameterValidationEnabled);
        sb.append(", queryHashEnabled=");
        sb.append(queryHashEnabled);
        sb.append(", queryHashInHeader=");
        sb.append(queryHashInHeader);
        sb.append(", responseValidationURL=");
        sb.append(responseValidationURL);
        sb.append(", responseValidURLParameters=");
        sb.append(responseValidURLParameters);
        sb.append(", responseValidHashKey=");
        sb.append(responseValidHashKey);
        sb.append(", responseValidHashParameters=");
        sb.append(responseValidHashParameters);
        sb.append(", responseValidHashMethod=");
        sb.append(responseValidHashMethod);
        sb.append(", responseValidOtherParameters=");
        sb.append(responseValidOtherParameters);
        sb.append(", clientId=");
        sb.append(clientId);
        sb.append(", secretkey=");
        sb.append(secretkey);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PaymentGatewayConfig toEntityModel()
    {
        PaymentGatewayConfigImpl paymentGatewayConfigImpl = new PaymentGatewayConfigImpl();
        paymentGatewayConfigImpl.setCompanyId(companyId);
        paymentGatewayConfigImpl.setGatewayIndex(gatewayIndex);
        if (gatewayName == null)
        {
            paymentGatewayConfigImpl.setGatewayName("");
        }
        else
        {
            paymentGatewayConfigImpl.setGatewayName(gatewayName);
        }
        if (gatewayURL == null)
        {
            paymentGatewayConfigImpl.setGatewayURL("");
        }
        else
        {
            paymentGatewayConfigImpl.setGatewayURL(gatewayURL);
        }
        paymentGatewayConfigImpl.setIsEnabled(isEnabled);
        paymentGatewayConfigImpl.setShowCreditCardPanel(showCreditCardPanel);
        paymentGatewayConfigImpl.setSkipReturedURLValidation(skipReturedURLValidation);
        if (gatewayIdentifier == null)
        {
            paymentGatewayConfigImpl.setGatewayIdentifier("");
        }
        else
        {
            paymentGatewayConfigImpl.setGatewayIdentifier(gatewayIdentifier);
        }
        paymentGatewayConfigImpl.setGatewayType(gatewayType);
        if (parametersBeanshell == null)
        {
            paymentGatewayConfigImpl.setParametersBeanshell("");
        }
        else
        {
            paymentGatewayConfigImpl.setParametersBeanshell(parametersBeanshell);
        }
        paymentGatewayConfigImpl.setHashEnabled(hashEnabled);
        if (hashRequestKey == null)
        {
            paymentGatewayConfigImpl.setHashRequestKey("");
        }
        else
        {
            paymentGatewayConfigImpl.setHashRequestKey(hashRequestKey);
        }
        paymentGatewayConfigImpl.setHashCalculationType(hashCalculationType);
        paymentGatewayConfigImpl.setResponseValidationType(responseValidationType);
        if (hashMethod == null)
        {
            paymentGatewayConfigImpl.setHashMethod("");
        }
        else
        {
            paymentGatewayConfigImpl.setHashMethod(hashMethod);
        }
        if (queryHashMethod == null)
        {
            paymentGatewayConfigImpl.setQueryHashMethod("");
        }
        else
        {
            paymentGatewayConfigImpl.setQueryHashMethod(queryHashMethod);
        }
        if (responseHashMethod == null)
        {
            paymentGatewayConfigImpl.setResponseHashMethod("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseHashMethod(responseHashMethod);
        }
        if (hashParamData == null)
        {
            paymentGatewayConfigImpl.setHashParamData("");
        }
        else
        {
            paymentGatewayConfigImpl.setHashParamData(hashParamData);
        }
        if (hashBeanShell == null)
        {
            paymentGatewayConfigImpl.setHashBeanShell("");
        }
        else
        {
            paymentGatewayConfigImpl.setHashBeanShell(hashBeanShell);
        }
        if (responseHashKey == null)
        {
            paymentGatewayConfigImpl.setResponseHashKey("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseHashKey(responseHashKey);
        }
        if (responseHashParameters == null)
        {
            paymentGatewayConfigImpl.setResponseHashParameters("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseHashParameters(responseHashParameters);
        }
        if (responseBeanShell == null)
        {
            paymentGatewayConfigImpl.setResponseBeanShell("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseBeanShell(responseBeanShell);
        }
        if (responseStatusKey == null)
        {
            paymentGatewayConfigImpl.setResponseStatusKey("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseStatusKey(responseStatusKey);
        }
        if (responseCancelCodes == null)
        {
            paymentGatewayConfigImpl.setResponseCancelCodes("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseCancelCodes(responseCancelCodes);
        }
        if (responsePendingCodes == null)
        {
            paymentGatewayConfigImpl.setResponsePendingCodes("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponsePendingCodes(responsePendingCodes);
        }
        if (responseSuccessCodes == null)
        {
            paymentGatewayConfigImpl.setResponseSuccessCodes("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseSuccessCodes(responseSuccessCodes);
        }
        if (hostedPostPaymentOperation == null)
        {
            paymentGatewayConfigImpl.setHostedPostPaymentOperation("");
        }
        else
        {
            paymentGatewayConfigImpl.setHostedPostPaymentOperation(hostedPostPaymentOperation);
        }
        if (retryQueryURL == null)
        {
            paymentGatewayConfigImpl.setRetryQueryURL("");
        }
        else
        {
            paymentGatewayConfigImpl.setRetryQueryURL(retryQueryURL);
        }
        if (retryResponseType == null)
        {
            paymentGatewayConfigImpl.setRetryResponseType("");
        }
        else
        {
            paymentGatewayConfigImpl.setRetryResponseType(retryResponseType);
        }
        if (retryRequestType == null)
        {
            paymentGatewayConfigImpl.setRetryRequestType("");
        }
        else
        {
            paymentGatewayConfigImpl.setRetryRequestType(retryRequestType);
        }
        if (responseCodeStructure == null)
        {
            paymentGatewayConfigImpl.setResponseCodeStructure("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseCodeStructure(responseCodeStructure);
        }
        if (responseMessageStructure == null)
        {
            paymentGatewayConfigImpl.setResponseMessageStructure("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseMessageStructure(responseMessageStructure);
        }
        if (cronTextDescription == null)
        {
            paymentGatewayConfigImpl.setCronTextDescription("");
        }
        else
        {
            paymentGatewayConfigImpl.setCronTextDescription(cronTextDescription);
        }
        if (cronText == null)
        {
            paymentGatewayConfigImpl.setCronText("");
        }
        else
        {
            paymentGatewayConfigImpl.setCronText(cronText);
        }
        if (queryHashRequestKey == null)
        {
            paymentGatewayConfigImpl.setQueryHashRequestKey("");
        }
        else
        {
            paymentGatewayConfigImpl.setQueryHashRequestKey(queryHashRequestKey);
        }
        if (queryHashParamData == null)
        {
            paymentGatewayConfigImpl.setQueryHashParamData("");
        }
        else
        {
            paymentGatewayConfigImpl.setQueryHashParamData(queryHashParamData);
        }
        if (queryHashBeanShell == null)
        {
            paymentGatewayConfigImpl.setQueryHashBeanShell("");
        }
        else
        {
            paymentGatewayConfigImpl.setQueryHashBeanShell(queryHashBeanShell);
        }
        if (s2sBeanShell == null)
        {
            paymentGatewayConfigImpl.setS2sBeanShell("");
        }
        else
        {
            paymentGatewayConfigImpl.setS2sBeanShell(s2sBeanShell);
        }
        if (s2sPostAmountOperation == null)
        {
            paymentGatewayConfigImpl.setS2sPostAmountOperation("");
        }
        else
        {
            paymentGatewayConfigImpl.setS2sPostAmountOperation(s2sPostAmountOperation);
        }
        paymentGatewayConfigImpl.setQueryHashCalculationType(queryHashCalculationType);
        if (paymentFailedNotifications == null)
        {
            paymentGatewayConfigImpl.setPaymentFailedNotifications("");
        }
        else
        {
            paymentGatewayConfigImpl.setPaymentFailedNotifications(paymentFailedNotifications);
        }
        if (paymentSuccessNotifications == null)
        {
            paymentGatewayConfigImpl.setPaymentSuccessNotifications("");
        }
        else
        {
            paymentGatewayConfigImpl.setPaymentSuccessNotifications(paymentSuccessNotifications);
        }
        paymentGatewayConfigImpl.setNumberOfRetries(numberOfRetries);
        paymentGatewayConfigImpl.setResponseValidationEnabled(responseValidationEnabled);
        paymentGatewayConfigImpl.setRetryProcessingEnabled(retryProcessingEnabled);
        paymentGatewayConfigImpl.setPostParameterValidationEnabled(postParameterValidationEnabled);
        paymentGatewayConfigImpl.setQueryHashEnabled(queryHashEnabled);
        paymentGatewayConfigImpl.setQueryHashInHeader(queryHashInHeader);
        if (responseValidationURL == null)
        {
            paymentGatewayConfigImpl.setResponseValidationURL("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidationURL(responseValidationURL);
        }
        if (responseValidURLParameters == null)
        {
            paymentGatewayConfigImpl.setResponseValidURLParameters("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidURLParameters(responseValidURLParameters);
        }
        if (responseValidHashKey == null)
        {
            paymentGatewayConfigImpl.setResponseValidHashKey("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidHashKey(responseValidHashKey);
        }
        if (responseValidHashParameters == null)
        {
            paymentGatewayConfigImpl.setResponseValidHashParameters("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidHashParameters(responseValidHashParameters);
        }
        if (responseValidHashMethod == null)
        {
            paymentGatewayConfigImpl.setResponseValidHashMethod("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidHashMethod(responseValidHashMethod);
        }
        if (responseValidOtherParameters == null)
        {
            paymentGatewayConfigImpl.setResponseValidOtherParameters("");
        }
        else
        {
            paymentGatewayConfigImpl.setResponseValidOtherParameters(responseValidOtherParameters);
        }
        if (clientId == null)
        {
            paymentGatewayConfigImpl.setClientId("");
        }
        else
        {
            paymentGatewayConfigImpl.setClientId(clientId);
        }
        if (secretkey == null)
        {
            paymentGatewayConfigImpl.setSecretkey("");
        }
        else
        {
            paymentGatewayConfigImpl.setSecretkey(secretkey);
        }
        paymentGatewayConfigImpl.resetOriginalValues();
        return paymentGatewayConfigImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        gatewayIndex = objectInput.readLong();
        gatewayName = objectInput.readUTF();
        gatewayURL = objectInput.readUTF();
        isEnabled = objectInput.readBoolean();
        showCreditCardPanel = objectInput.readBoolean();
        skipReturedURLValidation = objectInput.readBoolean();
        gatewayIdentifier = objectInput.readUTF();
        gatewayType = objectInput.readInt();
        parametersBeanshell = objectInput.readUTF();
        hashEnabled = objectInput.readBoolean();
        hashRequestKey = objectInput.readUTF();
        hashCalculationType = objectInput.readInt();
        responseValidationType = objectInput.readInt();
        hashMethod = objectInput.readUTF();
        queryHashMethod = objectInput.readUTF();
        responseHashMethod = objectInput.readUTF();
        hashParamData = objectInput.readUTF();
        hashBeanShell = objectInput.readUTF();
        responseHashKey = objectInput.readUTF();
        responseHashParameters = objectInput.readUTF();
        responseBeanShell = objectInput.readUTF();
        responseStatusKey = objectInput.readUTF();
        responseCancelCodes = objectInput.readUTF();
        responsePendingCodes = objectInput.readUTF();
        responseSuccessCodes = objectInput.readUTF();
        hostedPostPaymentOperation = objectInput.readUTF();
        retryQueryURL = objectInput.readUTF();
        retryResponseType = objectInput.readUTF();
        retryRequestType = objectInput.readUTF();
        responseCodeStructure = objectInput.readUTF();
        responseMessageStructure = objectInput.readUTF();
        cronTextDescription = objectInput.readUTF();
        cronText = objectInput.readUTF();
        queryHashRequestKey = objectInput.readUTF();
        queryHashParamData = objectInput.readUTF();
        queryHashBeanShell = objectInput.readUTF();
        s2sBeanShell = objectInput.readUTF();
        s2sPostAmountOperation = objectInput.readUTF();
        queryHashCalculationType = objectInput.readInt();
        paymentFailedNotifications = objectInput.readUTF();
        paymentSuccessNotifications = objectInput.readUTF();
        numberOfRetries = objectInput.readInt();
        responseValidationEnabled = objectInput.readBoolean();
        retryProcessingEnabled = objectInput.readBoolean();
        postParameterValidationEnabled = objectInput.readBoolean();
        queryHashEnabled = objectInput.readBoolean();
        queryHashInHeader = objectInput.readBoolean();
        responseValidationURL = objectInput.readUTF();
        responseValidURLParameters = objectInput.readUTF();
        responseValidHashKey = objectInput.readUTF();
        responseValidHashParameters = objectInput.readUTF();
        responseValidHashMethod = objectInput.readUTF();
        responseValidOtherParameters = objectInput.readUTF();
        clientId = objectInput.readUTF();
        secretkey = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(gatewayIndex);
        if (gatewayName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gatewayName);
        }
        if (gatewayURL == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gatewayURL);
        }
        objectOutput.writeBoolean(isEnabled);
        objectOutput.writeBoolean(showCreditCardPanel);
        objectOutput.writeBoolean(skipReturedURLValidation);
        if (gatewayIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gatewayIdentifier);
        }
        objectOutput.writeInt(gatewayType);
        if (parametersBeanshell == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parametersBeanshell);
        }
        objectOutput.writeBoolean(hashEnabled);
        if (hashRequestKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hashRequestKey);
        }
        objectOutput.writeInt(hashCalculationType);
        objectOutput.writeInt(responseValidationType);
        if (hashMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hashMethod);
        }
        if (queryHashMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryHashMethod);
        }
        if (responseHashMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseHashMethod);
        }
        if (hashParamData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hashParamData);
        }
        if (hashBeanShell == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hashBeanShell);
        }
        if (responseHashKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseHashKey);
        }
        if (responseHashParameters == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseHashParameters);
        }
        if (responseBeanShell == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseBeanShell);
        }
        if (responseStatusKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseStatusKey);
        }
        if (responseCancelCodes == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseCancelCodes);
        }
        if (responsePendingCodes == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responsePendingCodes);
        }
        if (responseSuccessCodes == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseSuccessCodes);
        }
        if (hostedPostPaymentOperation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hostedPostPaymentOperation);
        }
        if (retryQueryURL == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(retryQueryURL);
        }
        if (retryResponseType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(retryResponseType);
        }
        if (retryRequestType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(retryRequestType);
        }
        if (responseCodeStructure == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseCodeStructure);
        }
        if (responseMessageStructure == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseMessageStructure);
        }
        if (cronTextDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cronTextDescription);
        }
        if (cronText == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cronText);
        }
        if (queryHashRequestKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryHashRequestKey);
        }
        if (queryHashParamData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryHashParamData);
        }
        if (queryHashBeanShell == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryHashBeanShell);
        }
        if (s2sBeanShell == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(s2sBeanShell);
        }
        if (s2sPostAmountOperation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(s2sPostAmountOperation);
        }
        objectOutput.writeInt(queryHashCalculationType);
        if (paymentFailedNotifications == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentFailedNotifications);
        }
        if (paymentSuccessNotifications == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentSuccessNotifications);
        }
        objectOutput.writeInt(numberOfRetries);
        objectOutput.writeBoolean(responseValidationEnabled);
        objectOutput.writeBoolean(retryProcessingEnabled);
        objectOutput.writeBoolean(postParameterValidationEnabled);
        objectOutput.writeBoolean(queryHashEnabled);
        objectOutput.writeBoolean(queryHashInHeader);
        if (responseValidationURL == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidationURL);
        }
        if (responseValidURLParameters == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidURLParameters);
        }
        if (responseValidHashKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidHashKey);
        }
        if (responseValidHashParameters == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidHashParameters);
        }
        if (responseValidHashMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidHashMethod);
        }
        if (responseValidOtherParameters == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseValidOtherParameters);
        }
        if (clientId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(clientId);
        }
        if (secretkey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(secretkey);
        }
    }

    public long companyId;
    public long gatewayIndex;
    public String gatewayName;
    public String gatewayURL;
    public boolean isEnabled;
    public boolean showCreditCardPanel;
    public boolean skipReturedURLValidation;
    public String gatewayIdentifier;
    public int gatewayType;
    public String parametersBeanshell;
    public boolean hashEnabled;
    public String hashRequestKey;
    public int hashCalculationType;
    public int responseValidationType;
    public String hashMethod;
    public String queryHashMethod;
    public String responseHashMethod;
    public String hashParamData;
    public String hashBeanShell;
    public String responseHashKey;
    public String responseHashParameters;
    public String responseBeanShell;
    public String responseStatusKey;
    public String responseCancelCodes;
    public String responsePendingCodes;
    public String responseSuccessCodes;
    public String hostedPostPaymentOperation;
    public String retryQueryURL;
    public String retryResponseType;
    public String retryRequestType;
    public String responseCodeStructure;
    public String responseMessageStructure;
    public String cronTextDescription;
    public String cronText;
    public String queryHashRequestKey;
    public String queryHashParamData;
    public String queryHashBeanShell;
    public String s2sBeanShell;
    public String s2sPostAmountOperation;
    public int queryHashCalculationType;
    public String paymentFailedNotifications;
    public String paymentSuccessNotifications;
    public int numberOfRetries;
    public boolean responseValidationEnabled;
    public boolean retryProcessingEnabled;
    public boolean postParameterValidationEnabled;
    public boolean queryHashEnabled;
    public boolean queryHashInHeader;
    public String responseValidationURL;
    public String responseValidURLParameters;
    public String responseValidHashKey;
    public String responseValidHashParameters;
    public String responseValidHashMethod;
    public String responseValidOtherParameters;
    public String clientId;
    public String secretkey;
}