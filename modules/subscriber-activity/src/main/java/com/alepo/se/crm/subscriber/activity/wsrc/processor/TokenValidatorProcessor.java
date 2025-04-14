package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class TokenValidatorProcessor extends RequestProcessorAbstract
{

    public TokenValidatorProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        if (DelegateContext.SOURCE_WSRC.equalsIgnoreCase(ctx.getUser().getScreenName())
                || DelegateContext.WSRC_SUBSYSTEM.equalsIgnoreCase(ctx.getUser().getScreenName()))
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String decryptToken;
            try
            {
                decryptToken = algo.decrypt(ctx.getStringValue("token"));
                String[] tokens = validateToken(ctx, decryptToken);
                if (tokens != null && tokens.length > 3)
                {
                    if (PipelineOperationsConstants.UPDATECONTACTDETAILS.equals(ctx.getOperationCode()))
                    {
                        ctx.setValue("email", tokens[2]);
                    }
                    if (PipelineOperationsConstants.LINKSUBSCRIBER.equals(ctx.getOperationCode()))
                    {
                        ctx.setValue("childAccountIndex", tokens[3]);
                    }
                }
                else
                {
                    response = createErrorResponse(ctx, response);
                }
            }
            catch (Exception e)
            {
                response = createErrorResponse(ctx, response);
                logger_.error("Error occurred in token validation: " + e.getMessage());
            }
        }
        return response;
    }


    private String[] validateToken(DelegateContext ctx, String decryptToken)
    {
        try
        {
            String[] tokens = decryptToken.split("\\s+");
            return tokens;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred in token validation" + e.getMessage());
        }
        return null;
    }


    private DelegateResponse createErrorResponse(DelegateContext ctx, DelegateResponse response)
    {
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, "token");
        return response;
    }
}