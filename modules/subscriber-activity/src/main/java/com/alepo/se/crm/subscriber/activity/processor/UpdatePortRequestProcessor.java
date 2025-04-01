package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.enums.PortStatus;
import com.alepo.se.crm.subscriber.model.PortRequests;
import com.alepo.se.crm.subscriber.service.PortRequestsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import org.osgi.service.component.annotations.Component;

import java.util.Date;


@Component(service = RequestProcessorAbstract.class)
public class UpdatePortRequestProcessor extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(UpdatePortRequestProcessor.class);


    public UpdatePortRequestProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            PortRequests portRequest = PortRequestsLocalServiceUtil.getPortRequestsByNumbertoPort(ctx.getStringValue("NumberToPort"));
            if (portRequest == null)
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_PORT_REQUEST_FOUND);
                return response;
            }
            if (ctx.containsKey("validationPIN"))
            {
                String validationPIN = encryptPIN(ctx.getStringValue("validationPIN"));
                portRequest.setValidationPIN(validationPIN);
            }
            portRequest.setPortStatus(PortStatus.valueOf(ctx.getStringValue("portStatus").toUpperCase()).getIntValue());
            portRequest.setRejectionReason(ctx.getStringValue("rejectionReason"));
            portRequest.setLastModifiedDate(new Date());
            PortRequestsLocalServiceUtil.updatePortRequests(portRequest);
            OperationsEvent event = OperationsEventLocalServiceUtil.getOperationsEvent(PipelineOperationsConstants.UPDATEPORTREQUEST);
            if (event != null && event.isOperationHistorySupported() && ctx.containsKey("subscriberId"))
            {
                SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctx);
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error("Failed to update port-in request: " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_PORT_REQUEST);
        }
        return response;
    }


    private String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            logger_.error("Failed to update port-in request: " + e.getMessage());
        }
        return null;
    }
}
