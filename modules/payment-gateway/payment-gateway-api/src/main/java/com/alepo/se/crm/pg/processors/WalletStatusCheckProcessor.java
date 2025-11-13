/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.util.WalletGatewayParameterUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Processor to trigger wallet payment status checks via API calls.
 *
 * This allows clients to invoke the status polling flow directly by providing the
 * transactionId (code_paiement) and optional gatewayIdentifier.
 *
 * On completion, the processor responds with the latest payment status and gateway
 * message.
 *
 * @author Alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class WalletStatusCheckProcessor extends RequestProcessorAbstract
{

    public WalletStatusCheckProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            String transactionId = ctx.getStringValue("transactionId");
            if (StringUtils.isEmpty(transactionId))
            {
                transactionId = ctx.getStringValue("code_paiement");
            }
            if (StringUtils.isEmpty(transactionId))
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TRANSACTION_ID_REQUIRED);
                return response;
            }
            String gatewayIdentifier = ctx.getStringValue("gatewayIdentifier");
            if (StringUtils.isEmpty(gatewayIdentifier))
            {
                gatewayIdentifier = "WALLETPAY";
            }
            PaymentGatewayConfig gatewayConfig;
            try
            {
                gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayIdentifier);
            }
            catch (PortalException e)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_NOT_CONFIGURED);
                return response;
            }
            if (!gatewayConfig.isIsEnabled() || gatewayConfig.getGatewayType() != 3)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_CONFIG_INCOMPLETE);
                return response;
            }
            WebPaymentLogs paymentLog = findPaymentLog(transactionId);
            if (paymentLog == null)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TRANSACTION_NOT_FOUND);
                return response;
            }
            List<PaymentGatewayParameters> gatewayParameters = WalletGatewayParameterUtil.getParameters(gatewayConfig.getGatewayIndex());
            JSONObject statusResponse = WalletPaymentStatusHandler.performSingleStatusCheck(gatewayConfig, transactionId, paymentLog,
                    gatewayParameters);
            response.setValue("data", statusResponse.toString());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error("Error executing wallet status check processor", e);
            response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_STATUS_CHECK_FAILED, e.getMessage());
        }
        return response;
    }


    private WebPaymentLogs findPaymentLog(String transactionId) throws PortalException
    {
        DynamicQuery dynamicQuery = WebPaymentLogsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(RestrictionsFactoryUtil.eq("txn_ref", transactionId));
        List<WebPaymentLogs> paymentLogs = WebPaymentLogsLocalServiceUtil.dynamicQuery(dynamicQuery);
        if (!paymentLogs.isEmpty())
        {
            return paymentLogs.get(0);
        }
        return null;
    }


    private Subscriber getSubscriberSafely(long subscriberIndex)
    {
        try
        {
            return SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        }
        catch (PortalException e)
        {
            return null;
        }
    }


    private SubscriberDetail getSubscriberDetailSafely(long subscriberIndex)
    {
        try
        {
            return SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        }
        catch (PortalException e)
        {
            return null;
        }
    }
}
