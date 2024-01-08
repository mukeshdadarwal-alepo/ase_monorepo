/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import java.time.LocalDateTime;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.security.EncoderAlgo;
import com.alepo.security.EncoderFactory;


// TODO: Auto-generated Javadoc
/**
 * The class RequestPasswordProcessor extends a request processor class to request
 * password operation.
 */
public class RequestPasswordProcessor extends RequestProcessor
{

    /**
     * Instantiates a new WSC login processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public RequestPasswordProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            logger_.info("Checking subscriber info...");
            if (StringUtils.isEmpty(subscriberDetail.getEmail()) && StringUtils.isEmpty(subscriberDetail.getMobile()))
            {
                logger_.info("SUBSCRIBER_CONTACT_INFO_MISSING");
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_CONTACT_INFO_MISSING, "email / mobile");
                return response;
            }
            // Setting Request Password Token & expire
            EncoderAlgo encodeAlgo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            int tokenExpiry = NumberUtils.toInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "TokenExpiry"));
            LocalDateTime localDateTime = LocalDateTime.now();
            localDateTime = localDateTime.plusSeconds(tokenExpiry);
            String subscriberIndex = "";
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriberIndex = ctx.getStringValue("subscriberIndex");
            }
            String token = encodeAlgo.encrypt(localDateTime + " " + subscriberIndex);
            ctx.setValue("reset_password_token", token);
            response.setValue("reset_password_token", token);
            response.setStatusKey("requestPassword", SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey("requestPassword", SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
