/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.cron;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.notification.processors.factory.ScheduledEventProcessor;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.product.ase.paymentgateway.response.S2STransactionResponse;
import com.alepo.product.ase.paymentgateway.util.PaymentGatewayUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
public class PendingPaymentProcessor implements ScheduledEventProcessor
{
    private static Log logger_ = LogFactoryUtil.getLog(PendingPaymentProcessor.class);
    @Override
    public void processScheduledEvent(String entityIndex, String jobName)
    {
        try
        {
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(entityIndex);
            String retryProcessingQuery = ConfUtil.getInstance().getKeyValue("PaymentGatewayConfig", "RetryProcessingQuery", "");
            int limit = 10000;
            int offset = 0;
            boolean execute = true;
            while (execute)
            {
                retryProcessingQuery = retryProcessingQuery.replace("[GATEWAYINDEX]", "'" + gatewayConfig.getGatewayIndex() + "'");
                List queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(retryProcessingQuery, offset, limit);
                if (queryResultSet.size() > 0)
                {
                    for (Object obj : queryResultSet)
                    {
                        String paymentLogindex = null;
                        if (obj instanceof Object[])
                        {
                            Object[] itemupdates = (Object[]) obj;
                            paymentLogindex = String.valueOf(itemupdates[0]);
                        }
                        else
                        {
                            paymentLogindex = String.valueOf(obj);
                        }
                        WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(GetterUtil.getLong(paymentLogindex));
                        try
                        {
                            Subscriber userObj = SubscriberLocalServiceUtil.getSubscriber(paymentLog.getUserIndex());
                            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(paymentLog.getUserIndex());
                            Map<String, String> requestMap = new HashMap<String, String>();
                            List<WebPaymentRequestParams> requestParma = WebPaymentRequestParamsLocalServiceUtil
                                    .findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
                            for (WebPaymentRequestParams param : requestParma)
                            {
                                requestMap.put(param.getParameterName(), param.getParameterValue());
                            }
                            Map<String, String> responseParams = new HashMap<String, String>();
                            List<WebPaymentResponseParams> responseVar = WebPaymentResponseParamsLocalServiceUtil
                                    .findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
                            for (WebPaymentResponseParams param : responseVar)
                            {
                                responseParams.put(param.getParameterName(), param.getParameterValue());
                            }
                            paymentLog.setRetryCount(paymentLog.getRetryCount() + 1);
                            PaymentGatewayUtil.getInstance().processRetryPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj,
                                    paymentLog, requestMap);
                        }
                        catch (AlepoCustomException ex)
                        {
                            logger_.debug(ex);
                            logger_.error(ex.getErrorMessage());
                            try
                            {
                                paymentLog.setFailureReason(ex.getErrorMessage());
                                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue());
                                paymentLog.setLastProcessingDate(new Date());
                                PaymentGatewayUtil.getInstance().savePaymentLog(paymentLog);
                            }
                            catch (AlepoCustomException ex1)
                            {
                                logger_.debug(ex1);
                                logger_.error(ex1.getMessage());
                            }
                        }
                    }
                    offset += (limit + 1);
                }
                else
                {
                    execute = false;
                }
            }
        }
        catch (Exception ex)
        {
            logger_.debug(ex);
            logger_.error(ex.getMessage());
        }
    }
}