/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.processors;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.model.PaymentGatewayConfig;
import com.alepo.product.ase.model.PaymentGatewayParameters;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.model.WebPaymentLogs;
import com.alepo.product.ase.model.WebPaymentRequestParams;
import com.alepo.product.ase.paymentgateway.util.GatewayParameterParser;
import com.alepo.product.ase.paymentgateway.util.GatewayParameterVO;
import com.alepo.product.ase.paymentgateway.util.PaymentGatewayUtil;
import com.alepo.product.ase.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.product.ase.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.product.ase.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.utils.UIHelper;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;


public class HostedPaymentParameterProcessor extends RequestProcessor
{

    public HostedPaymentParameterProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        // create payment log...
        try
        {
            Map<String, String> processedKeyParams = PaymentGatewayUtil.getInstance().decryptMap(ctx.getKeyparamMap());
            String parametersRequired[] = {"paymentLogIndex"};
            PaymentGatewayUtil.getInstance().checkParametersPresentInContext(parametersRequired, processedKeyParams);
            WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil
                    .getWebPaymentLogs(GetterUtil.getLong(processedKeyParams.get("paymentLogIndex")));
            // start processing beanshell...
            long gatewayIndex = GetterUtil.getLong(processedKeyParams.get("gatewayIndex"));
            long userIndex = 0l;
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(gatewayIndex);
            if (StringUtils.isEmpty(processedKeyParams.get("subscriberIndex")))
            {
                processedKeyParams =  PaymentGatewayUtil.getInstance().setSubscriberParameters(processedKeyParams);
                userIndex = GetterUtil.getLong(processedKeyParams.get("subscriberIndex"));
            }else{
                userIndex = GetterUtil.getLong(processedKeyParams.get("subscriberIndex"));
            }
            ctx.setValue("subscriberIndex", userIndex);
            Subscriber userObj = SubscriberLocalServiceUtil.getSubscriber(userIndex);
            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
            List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.findByGatewayIndex(gatewayConfig.getGatewayIndex());
            GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, processedKeyParams, userObj, SubscriberDetailObj, paymentLog);
            Map<String, GatewayParameterVO> processGatewayParameters = parser.processParameters(parameters);
            Map<String, String> processedMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            for (Entry<String, GatewayParameterVO> entry : processGatewayParameters.entrySet())
            {
                if (entry.getValue().isRequstParameter())
                {
                    processedMap.put(entry.getKey(), entry.getValue().getParameterValue());
                }
                WebPaymentRequestParams requestParma = WebPaymentRequestParamsLocalServiceUtil.createWebPaymentRequestParams(CounterLocalServiceUtil
                        .increment(WebPaymentRequestParams.class.getName()));
                requestParma.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
                requestParma.setParameterName(entry.getValue().getParameterName());
                requestParma.setParameterValue(entry.getValue().getParameterValue());
                WebPaymentRequestParamsLocalServiceUtil.addWebPaymentRequestParams(requestParma);
            }
            Map<String, String>[] rowMap = new Map[1];
            rowMap[0] = processedMap;
            response.setValue("rowMap", rowMap);
            Map<String, Object> logData = UIHelper.getObjectPropertiesAsMap(paymentLog);
            for (Entry<String, Object> entry : logData.entrySet())
            {
                response.setValue(entry.getKey(), entry.getValue());
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.debug(ex);
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (Exception ex)
        {
            logger_.debug(ex);
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }
}
