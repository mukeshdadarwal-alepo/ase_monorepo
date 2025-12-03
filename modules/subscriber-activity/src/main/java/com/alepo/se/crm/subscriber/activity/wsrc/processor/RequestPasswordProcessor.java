package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import java.time.LocalDateTime;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;


/**
 * The RequestPasswordProcessor class handles password requests and extends the
 * functionality of RequestProcessorAbstract. It provides specific logic required to
 * process password-related requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RequestPasswordProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for RequestPasswordProcessor which initializes the processor. It may
     * throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails due to custom business
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public RequestPasswordProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request using the provided delegate context and returns the response.
     * The method is protected and meant to be called within the class hierarchy. It
     * encapsulates the core business logic for handling a specific type of request.
     *
     * @param ctx The delegate context containing request data and necessary context for
     *            processing.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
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
