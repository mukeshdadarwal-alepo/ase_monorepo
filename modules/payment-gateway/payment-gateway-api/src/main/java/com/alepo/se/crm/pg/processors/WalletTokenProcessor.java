/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Wallet Token Processor for generating authentication tokens
 * 
 * @author Alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class WalletTokenProcessor extends RequestProcessorAbstract
{

    public WalletTokenProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            String gatewayIdentifier = ctx.getStringValue("gatewayIdentifier");
            if (StringUtils.isEmpty(gatewayIdentifier))
            {
                gatewayIdentifier = "WALLETPAY";
            }
            long companyId = GetterUtil.getLong(ctx.getKeyparamMap().get("companyId"));
            // Find gateway by name since there's no finder for identifier
            PaymentGatewayConfig gatewayConfig = null;
            try
            {
                gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayIdentifier);
            }
            catch (Exception e)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_NOT_CONFIGURED);
                return response;
            }
            if (!gatewayConfig.isIsEnabled())
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_DISABLED);
                return response;
            }
            // Validate gateway type is wallet (3)
            if (gatewayConfig.getGatewayType() != 3)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_CONFIG_INCOMPLETE);
                return response;
            }
            String token = generateToken(gatewayConfig, companyId);
            if (token == null)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TOKEN_GENERATION_FAILED);
                return response;
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            response.setValue("token", token);
            ctx.setValue("token", token);
            response.setValue("gatewayIndex", gatewayConfig.getGatewayIndex());
        }
        catch (Exception e)
        {
            logger_.error("Error generating generic wallet token: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TOKEN_GENERATION_FAILED, e.getMessage());
        }
        return response;
    }


    /**
     * Generates authentication token using configured parameters
     */
    private String generateToken(PaymentGatewayConfig gatewayConfig, long companyId) throws Exception
    {
        // Get configured parameters
        List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
        // Find token endpoint from parameters
        String tokenEndpoint = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "token_endpoint");
        if (StringUtils.isEmpty(tokenEndpoint))
        {
            tokenEndpoint = "token"; // Default fallback
        }
        String url = gatewayConfig.getGatewayURL() + tokenEndpoint;
        // Get client credentials
        String clientId = gatewayConfig.getClientId();
        String secretKey = gatewayConfig.getSecretkey();

        // Get header names from configuration
        Map<String, String> headers = new HashMap<>();
        
        String clientIdHeader = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "CLIENT_ID_HEADER");
        if (StringUtils.isNotEmpty(clientIdHeader))
        {
            headers.put(clientIdHeader, clientId);
        }
        
        String secretKeyHeader = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "SECRET_KEY_HEADER");
        if (StringUtils.isNotEmpty(secretKeyHeader))
        {
            headers.put(secretKeyHeader, secretKey);
        }
        
        for (PaymentGatewayParameters headerParam : parameters)
        {
            if (headerParam.getGatewayIndex() != gatewayConfig.getGatewayIndex())
            {
                continue;
            }
            
            String parameterName = headerParam.getParameterName();
            if (StringUtils.endsWithIgnoreCase(parameterName, "_HEADER")
                    && !StringUtils.equalsIgnoreCase(parameterName, "CLIENT_ID_HEADER")
                    && !StringUtils.equalsIgnoreCase(parameterName, "SECRET_KEY_HEADER"))
            {
                String headerName = parameterName.substring(0, parameterName.length() - "_HEADER".length());
                String headerValue = headerParam.getParameterValue();
                
                if (StringUtils.isNotEmpty(headerName) && StringUtils.isNotEmpty(headerValue))
                {
                    headers.put(headerName, headerValue);
                }
            }
        }
        // Empty body for Wortispay token request
        String requestBody = "";
        logger_.info("Requesting token from: " + url);
        JSONObject response = RestHttpClient.invokeRestAPI(url, requestBody, "POST", headers);
        int statusCode = response.getInt("statusCode");
        String responseBody = response.getString("responseBody");
        logger_.info("Token response status: " + statusCode);
        if (statusCode == 200 || statusCode == 201)
        {
            JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
            
            // Get token field name from configuration
            String tokenFieldName = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "TOKEN_RESPONSE_FIELD");
            String accessToken = null;
            
            if (StringUtils.isNotEmpty(tokenFieldName))
            {
                accessToken = jsonResponse.getString(tokenFieldName);
            }
            
            // Fallback to common field names if not configured or empty
            if (StringUtils.isEmpty(accessToken))
            {
                accessToken = jsonResponse.getString("access_token");
            }
            if (StringUtils.isEmpty(accessToken))
            {
                accessToken = jsonResponse.getString("token");
            }
            if (StringUtils.isEmpty(accessToken))
            {
                accessToken = jsonResponse.getString("accessToken");
            }
            if (StringUtils.isNotEmpty(accessToken))
            {
                logger_.info("Token generated successfully");
                return accessToken;
            }
            else
            {
                logger_.error("Token not found in response: " + responseBody);
                return null;
            }
        }
        else
        {
            logger_.error("Failed to generate token. Status: " + statusCode + ", Response: " + responseBody);
            return null;
        }
    }


    /**
     * Finds a parameter value by name from the list of parameters
     */
    private String findParameterValue(List<PaymentGatewayParameters> parameters, long gatewayIndex, String paramName)
    {
        for (PaymentGatewayParameters param : parameters)
        {
            if (param.getGatewayIndex() == gatewayIndex && paramName.equals(param.getParameterName()))
            {
                return param.getParameterValue();
            }
        }
        return null;
    }
}