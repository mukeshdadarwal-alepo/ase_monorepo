/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.response.S2STransactionResponse;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class ProcessHostedPaymentProcessor extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    public ProcessHostedPaymentProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        // create payment log...
        WebPaymentLogs paymentLog = null;
        PaymentGatewayConfig gatewayConfig = null;
        Subscriber subscriberObj = null;
        try
        {
            String parametersRequired[] = {"paymentLogIndex"};
            PaymentGatewayUtil.getInstance().checkParametersPresentInContext(parametersRequired, ctx.getKeyparamMap());
            // save context parameters...
            paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(GetterUtil.getLong((String) ctx.getValue("paymentLogIndex")));
            // check is processing...
            if (paymentLog.getPaymentStatus() != S2STransactionResponse.PAYMENT_STATUS.NOTPROCESSED.getValue())
            {
                throw new AlepoCustomException(ctx.getOperationCode(), PaymentGatewayCodes.CODE_RESPONSE_PROCESSING);
            }
            try
            {
                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.PROCESSING.getValue());
                WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
            }
            catch (Exception ex)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), PaymentGatewayCodes.CODE_RESPONSE_PROCESSING);
            }
            Map<String, String> requestMap = new HashMap<String, String>();
            List<WebPaymentRequestParams> requestParma = WebPaymentRequestParamsLocalServiceUtil
                    .findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
            for (WebPaymentRequestParams param : requestParma)
            {
                requestMap.put(param.getParameterName(), param.getParameterValue());
            }
            gatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(paymentLog.getGatewayIndex());
            logger.debug("Gateway configuration : " + gatewayConfig);
            final Map<String, String> responseParams = PaymentGatewayUtil.getInstance().fetchContextParams(ctx.getKeyparamMap());
            logger.debug("Gateway response : " + responseParams);
            if (gatewayConfig.isResponseValidationEnabled())
            {
                if (gatewayConfig.getResponseValidationType() == 3)
                {
                    logger.info("Response validation using Get transaction Data URL");
                    PaymentGatewayUtil.getInstance().validateResponse(gatewayConfig, responseParams, paymentLog, requestMap);
                }
            }
            for (Entry<String, String> entry : responseParams.entrySet())
            {
                WebPaymentResponseParams responseParma = WebPaymentResponseParamsLocalServiceUtil
                        .createWebPaymentResponseParams(CounterLocalServiceUtil.increment(WebPaymentResponseParams.class.getName()));
                responseParma.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
                responseParma.setParameterName(entry.getKey());
                responseParma.setParameterValue(entry.getValue());
                WebPaymentResponseParamsLocalServiceUtil.addWebPaymentResponseParams(responseParma);
            }
            subscriberObj = SubscriberLocalServiceUtil.getSubscriber(paymentLog.getUserIndex());
            ctx.setValue("subscriberIndex", subscriberObj.getSubscriberIndex());
            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(paymentLog.getUserIndex());
            // validate response...
            if (gatewayConfig.isResponseValidationEnabled())
            {
                PaymentGatewayUtil.getInstance().validateResponse(gatewayConfig, responseParams, subscriberObj, SubscriberDetailObj, paymentLog,
                        requestMap);
            }
            PaymentGatewayUtil.getInstance().processResponse(gatewayConfig, responseParams, subscriberObj, SubscriberDetailObj, paymentLog,
                    requestMap);
            if (subscriberObj.getState().equals(SubscriberState.PAYMENTPENDING) && subscriberObj.getUserPaymentBalance() >= 0)
            {
                subscriberObj.updatePaymentStatus();
                SubscriberLocalServiceUtil.updateSubscriber(subscriberObj);
            }
            PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentSuccessNotifications(), paymentLog, subscriberObj);
            Map<String, Object> responseKeyparamMap = response.getKeyparamMap();
            logger.debug("Before change Response Key param Map : " + responseKeyparamMap);
            responseKeyparamMap.putAll(responseParams);
            response.putKeyparamMap(responseKeyparamMap);
            logger.debug("After change Response Key param Map : " + responseKeyparamMap);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger.debug(ex);
            logger.error(ex.getErrorMessage());
            if (paymentLog != null)
            {
                try
                {
                    paymentLog.setFailureReason(ex.getErrorMessage());
                    if (ex.getErrorCode().intValue() == StatusCodeUtil.getInstance()
                            .getStatusCode(ctx.getOperationCode(), PaymentGatewayCodes.CODE_PAYMENT_POST_PROCESSING_FAILED).intValue())
                    {
                        paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.POSTPROCESSFAILED.getValue());
                        if (gatewayConfig != null)
                        {
                            PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog,
                                    subscriberObj);
                        }
                    }
                    else if (ex.getErrorCode().intValue() == StatusCodeUtil.getInstance()
                            .getStatusCode(ctx.getOperationCode(), PaymentGatewayCodes.CODE_PAYMENT_CANCELLED).intValue())
                    {
                        paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.CANCELLED.getValue());
                    }
                    else if ("900100198".equals(String.valueOf(ex.getErrorKey())))
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION,
                                String.valueOf(ex.getErrorMessage()));
                    }
                    else
                    {
                        paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue());
                    }
                    paymentLog.setLastProcessingDate(new Date());
                    PaymentGatewayUtil.getInstance().savePaymentLog(paymentLog);
                }
                catch (AlepoCustomException ex1)
                {
                    logger.debug(ex1);
                    logger.error(ex1.getMessage());
                }
                response.setStatus(ex);
            }
        }
        catch (Exception ex)
        {
            logger.debug(ex);
            logger.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }
}