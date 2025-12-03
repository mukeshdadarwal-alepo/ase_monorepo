/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import static com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes.CODE_PAYMENT_FAILED;
import static com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes.CODE_PAYMENT_POST_PROCESSING_FAILED;

import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.response.S2STransactionResponse;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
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
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class S2SPaymentProcessor extends RequestProcessorAbstract
{

    public S2SPaymentProcessor() throws Exception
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
            WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil
                    .getWebPaymentLogs(GetterUtil.getLong(processedKeyParams.get("paymentLogIndex")));
            // start processing beanshell...
            long gatewayIndex = GetterUtil.getLong(processedKeyParams.get("gatewayIndex"));
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(gatewayIndex);
            Subscriber subscriberObj = null;
            long userIndex = GetterUtil.getLong(processedKeyParams.get("subscriberIndex"));
            if (userIndex == 0)
            {
                subscriberObj = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getString(processedKeyParams.get("subscriberId")));
                userIndex = subscriberObj.getSubscriberIndex();
            }
            else
            {
                subscriberObj = SubscriberLocalServiceUtil.getSubscriber(userIndex);
            }
            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
            S2STransactionResponse paymentResponse = PaymentGatewayUtil.getInstance().processS2SPayment(paymentLog, gatewayConfig, processedKeyParams,
                    subscriberObj, SubscriberDetailObj);
            if (paymentResponse.getPaymentStatus() == S2STransactionResponse.PAYMENT_STATUS.APPROVED)
            {
                paymentLog.setPaymentStatus(paymentResponse.getPaymentStatus().getValue());
                paymentLog.setPaymentGatewayCode("0");
                paymentLog.setPaymentGatewayMessage("Payment Approved");
                // initiate post payment here...
                DelegateContext context = new DelegateContext();
                context.setValue("paymentId", paymentLog.getPaymentLogIndex());
                context.setValue("amount", paymentLog.getAmount() + "");
                context.setValue("transactionFee", paymentLog.getTransactionFee() + "");
                context.setOperationCode(gatewayConfig.getS2sPostAmountOperation());
                context.setValue(Subscriber.class.getName(), subscriberObj);
                context.setValue(SubscriberDetail.class.getName(), SubscriberDetailObj);
                context.setValue("subscriberIndex", paymentLog.getUserIndex() + "");
                context.setValue("subscriberId", processedKeyParams.get("subscriberId") + "");
                context.setValue("transactionType", "Credit");
                context.setValue("postType", "Total");
                context.setValue("paymentMethod", "8");
                context.setValue("paymentInfo10", gatewayConfig.getGatewayIndex());
                context.setValue("paymentInfo9", gatewayConfig.getGatewayName());
                context.setValue("paymentInfo8", paymentLog.getTxn_ref());
                context.setValue("remark", "Online payment posted by customer throught payment gateway " + gatewayConfig.getGatewayName());
                context.setValue("description", "Online payment posted by customer throught payment gateway " + gatewayConfig.getGatewayName());
                context.setValue("gatewayConfig", gatewayConfig);
                context.setValue("paymentLog", paymentLog);
                context.setValue("operationComment", paymentLog.getPostAmountMessage());
                setAdditionalInfo(context, paymentResponse.getResponseData());
                logger_.debug("Adding operation comment to log operations history:: " + paymentLog.getPostAmountMessage());
                DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context, gatewayConfig.getS2sPostAmountOperation());
                paymentLog.setPostAmountStatusCode(delegateResponse.getStatusCode() + "");
                paymentLog.setPostAmountMessage(delegateResponse.getStatusMessage());
                if (delegateResponse.getStatusCode().intValue() == StatusCodeUtil.getInstance().getStatusCode("", BasicErrorCodes.KEY_SUCCESS)
                        .intValue())
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                    response.putKeyparamMap(delegateResponse.getKeyparamMap());
                    PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentSuccessNotifications(), paymentLog, subscriberObj);
                    if (subscriberObj.getState().equals(SubscriberState.PAYMENTPENDING) && subscriberObj.getUserPaymentBalance() >= 0)
                    {
                        subscriberObj.updatePaymentStatus();
                        SubscriberLocalServiceUtil.updateSubscriber(subscriberObj);
                    }
                }
                else
                {
                    paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.POSTPROCESSFAILED.getValue());
                    if ("900100198".equals(String.valueOf(delegateResponse.getStatusCode())))
                    {
                        // response.setStatusKey(String.valueOf(delegateResponse.getStatusCode()),
                        // delegateResponse.getStatusMessage());
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION,
                                String.valueOf(delegateResponse.getStatusCode()));
                        paymentLog.setFailureReason(delegateResponse.getStatusMessage());
                    }
                    else
                    {
                        response.setStatusKey(ctx.getOperationCode(), CODE_PAYMENT_POST_PROCESSING_FAILED,
                                delegateResponse.getStatusCode() + "::" + delegateResponse.getStatusMessage());
                        paymentLog.setFailureReason(delegateResponse.getStatusMessage());
                    }
                    PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog, subscriberObj);
                }
            }
            else if (paymentResponse.getPaymentStatus() == S2STransactionResponse.PAYMENT_STATUS.DECLINED
                    || paymentResponse.getPaymentStatus() == S2STransactionResponse.PAYMENT_STATUS.FAILED)
            {
                paymentLog.setPaymentStatus(paymentResponse.getPaymentStatus().getValue());
                paymentLog.setPaymentGatewayCode(paymentResponse.getGatewayStatusCode());
                paymentLog.setPaymentGatewayMessage(paymentResponse.getGatewayStatusMessage());
                paymentLog.setFailureReason(paymentResponse.getGatewayStatusMessage());
                response.setStatusKey(ctx.getOperationCode(), CODE_PAYMENT_FAILED,
                        paymentResponse.getGatewayStatusCode() + "::" + paymentResponse.getGatewayStatusMessage());
            }
            WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
            if (!paymentResponse.getResponseData().isEmpty())
            {
                for (Entry<String, String> entry : paymentResponse.getResponseData().entrySet())
                {
                    WebPaymentResponseParams param = WebPaymentResponseParamsLocalServiceUtil
                            .createWebPaymentResponseParams(CounterLocalServiceUtil.increment(WebPaymentResponseParams.class.getName()));
                    param.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
                    param.setParameterName(entry.getKey());
                    param.setParameterValue(entry.getValue());
                    WebPaymentResponseParamsLocalServiceUtil.addWebPaymentResponseParams(param);
                }
            }
        }
        catch (RuntimeException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }


    private void setAdditionalInfo(DelegateContext context, Map<String, String> responseData)
    {
        for (Entry<String, String> entry : responseData.entrySet())
        {
            context.setValue(entry.getKey(), entry.getValue());
        }
    }
}