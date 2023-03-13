/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.actions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;
import org.apache.commons.lang.StringUtils;
import com.alepo.action.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.processor.base.AdminErrorCodes;
import com.alepo.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.product.ase.paymentgateway.cron.PendingPaymentProcessor;
import com.alepo.product.ase.paymentgateway.util.PaymentGatewayUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;
public class PaymentGatewayAction extends GenericCRUDPortlet
{
    private static String GATEWAYGROUP = "PAYMENTGATEWAY_GROUP";
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, "CMD", StringPool.BLANK);
        if (cmd.equalsIgnoreCase("createGateway"))
        {
            return createGateway(req, url, entity);
        }
        else if (cmd.equalsIgnoreCase("updateGateway"))
        {
            return updateGateway(req, url, entity);
        }
        else if (cmd.equalsIgnoreCase("postAmount"))
        {
            return postAmount(req, url, entity);
        }
        else if (cmd.equalsIgnoreCase("retryProcess"))
        {
            return retryProcess(req, url, entity);
        }
        else if (cmd.equalsIgnoreCase("deletedependentcheck"))
        {
            return processDelete(req,entity);
        }
        else
        {
            return new ActionResponseClass(99999, "Invalid action");
        }
    }
    private ActionResponseClass retryProcess(ActionRequest req, PortletURL url, Class<?> entity)
    {
        long paymentLogIndex = ParamUtil.getLong(req, "paymentLogIndex");
        try
        {
            WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(paymentLogIndex);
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
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(paymentLog.getGatewayIndex());
            PaymentGatewayUtil.getInstance().processRetryPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
            return new ActionResponseClass(0, "Request processed successfully");
        }
        catch (RuntimeException ex)
        {
            return new ActionResponseClass(9999, "Failed to process request");
        }
        catch (Exception ex)
        {
            return new ActionResponseClass(9999, "Failed to process request");
        }
    }
    private ActionResponseClass postAmount(ActionRequest req, PortletURL url, Class<?> entity)
    {
        long paymentLogIndex = ParamUtil.getLong(req, "paymentLogIndex");
        try
        {
            WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(paymentLogIndex);
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(paymentLog.getGatewayIndex());
            Subscriber userObj = SubscriberLocalServiceUtil.getSubscriber(paymentLog.getUserIndex());
            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(paymentLog.getUserIndex());
            PaymentGatewayUtil.getInstance().processManuallyPayment(gatewayConfig, userObj, SubscriberDetailObj, paymentLog);
            return new ActionResponseClass(0, "Request processed successfully");
        }
        catch (RuntimeException ex)
        {
            return new ActionResponseClass(9999, "Failed to process request");
        }
        catch (Exception ex)
        {
            return new ActionResponseClass(9999, "Failed to process request");
        }
    }
    @Override
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            String[] pKeys = req.getParameterValues("deleteItem");
            if ((pKeys != null) && (pKeys.length != 0))
            {
                for (int i = 0; i < pKeys.length; i++)
                {
                    PaymentGatewayConfig paymentGatewayConfig = PaymentGatewayConfigLocalServiceUtil
                            .getPaymentGatewayConfig(GetterUtil.getLong(pKeys[i]));
                    unregisterRequeryScheduler(paymentGatewayConfig.getGatewayName());
                }
            }
            return super.processDelete(req, entity);
        }
        catch (RuntimeException e)
        {
            throw new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAIELD_TO_DELETE, e, e.getMessage());
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAIELD_TO_DELETE, e, e.getMessage());
        }
    }
    private ActionResponseClass updateGateway(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        long gatewayIndex = ParamUtil.getLong(req, "gatewayIndex");
        // get old cron text...
        PaymentGatewayConfig paymentGatewayConfig = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(gatewayIndex);
        String oldCronText = null, newCronText = null;
        if (paymentGatewayConfig.getRetryProcessingEnabled())
        {
            oldCronText = paymentGatewayConfig.getCronText();
        }
        if (ParamUtil.getBoolean(req, "retryProcessingEnabled"))
        {
            newCronText = ParamUtil.getString(req, "cronText");
        }
        String oldIdentifier = paymentGatewayConfig.getGatewayName();
        ActionResponseClass response = processUpdate(req, entity);
        if (response.getStatusCode() == 0)
        {
            PaymentGatewayParametersLocalServiceUtil.deleteByGatewayIndex(((PaymentGatewayConfig) response.getEntity()).getGatewayIndex());
            addRequestParameters(response, req);
            if (!StringUtils.isEmpty(oldCronText))
            {
                // remove old scheduler
                unregisterRequeryScheduler(oldIdentifier);
            }
            if (!StringUtils.isEmpty(newCronText))
            {
                // add new scheduler
                registerRequeryScheduler((PaymentGatewayConfig) response.getEntity());
            }
            return new ActionResponseClass(0, "Payment gateway configurations saved successfully");
        }
        else
        {
            return response;
        }
    }
    private void addRequestParameters(ActionResponseClass response, ActionRequest req) throws Exception
    {
        int paramCounter = ParamUtil.getInteger(req, "parameterCounter");
        for (int i = 1; i <= paramCounter; i++)
        {
            String paramName = ParamUtil.getString(req, "parameterName_" + i);
            if (!StringUtils.isEmpty(paramName))
            {
                String paramValue = ParamUtil.getString(req, "parameterValue_" + i, StringPool.BLANK);
                PaymentGatewayParameters paramObj = PaymentGatewayParametersLocalServiceUtil
                        .createPaymentGatewayParameters(CounterLocalServiceUtil.increment(PaymentGatewayParameters.class.getName()));
                paramObj.setGatewayIndex(((PaymentGatewayConfig) response.getEntity()).getGatewayIndex());
                paramObj.setParameterName(paramName);
                paramObj.setParameterValue(paramValue);
                paramObj.setRequestParam((ParamUtil.getBoolean(req, "requestParam_" + i)));
                PaymentGatewayParametersLocalServiceUtil.addPaymentGatewayParameters(paramObj);
            }
        }
    }
    private ActionResponseClass createGateway(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass response = processCreate(req, entity);
        if (response.getStatusCode() == 0)
        {
            try
            {
                addRequestParameters(response, req);
                // add scheduler for failed processing
                if (ParamUtil.getBoolean(req, "retryProcessingEnabled"))
                {
                    if (!StringUtils.isEmpty(ParamUtil.getString(req, "cronText")))
                    {
                        registerRequeryScheduler((PaymentGatewayConfig) response.getEntity());
                    }
                }
                return new ActionResponseClass(0, "Payment gateway configurations saved successfully");
            }
            catch (Exception ex)
            {
                try
                {
                    PaymentGatewayConfigLocalServiceUtil.deletePaymentGatewayConfig(((PaymentGatewayConfig) response.getEntity()).getGatewayIndex());
                }
                catch (Exception ex1)
                {
                    logger.trace("Failed to delete configuration ", ex1);
                }
                throw ex;
            }
        }
        else
        {
            return response;
        }
    }
    private void unregisterRequeryScheduler(String identifier) throws Exception
    {
        NotificationSchedulerFactory factory = NotificationSchedulerFactory.getInstance();
        factory.removeScheduledJob(identifier, PendingPaymentProcessor.class.getName());
    }
    private void registerRequeryScheduler(PaymentGatewayConfig entity) throws Exception
    {
        NotificationSchedulerFactory factory = NotificationSchedulerFactory.getInstance();
        factory.scheduleEvent(entity.getGatewayName(), entity.getCronText(), PendingPaymentProcessor.class.getName());
    }
}