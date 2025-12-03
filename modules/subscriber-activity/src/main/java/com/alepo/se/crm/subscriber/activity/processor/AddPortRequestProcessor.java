package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class AddPortRequestProcessor extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(AddPortRequestProcessor.class);


    public AddPortRequestProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if (ctx.containsKey("validationPIN"))
            {
                String validationPIN = encryptPIN(ctx.getStringValue("validationPIN"));
                ctx.setValue("validationPIN", validationPIN);
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_PORT_REQUEST);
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
            logger_.error("Error occurred: " + e.getMessage());
        }
        return null;
    }
}