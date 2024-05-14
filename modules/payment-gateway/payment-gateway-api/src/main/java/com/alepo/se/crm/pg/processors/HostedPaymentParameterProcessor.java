/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.util.GatewayParameterParser;
import com.alepo.se.crm.pg.util.GatewayParameterVO;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class HostedPaymentParameterProcessor extends RequestProcessorAbstract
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
                processedKeyParams = PaymentGatewayUtil.getInstance().setSubscriberParameters(processedKeyParams);
                userIndex = GetterUtil.getLong(processedKeyParams.get("subscriberIndex"));
            }
            else
            {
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
                WebPaymentRequestParams requestParma = WebPaymentRequestParamsLocalServiceUtil
                        .createWebPaymentRequestParams(CounterLocalServiceUtil.increment(WebPaymentRequestParams.class.getName()));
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
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }
}