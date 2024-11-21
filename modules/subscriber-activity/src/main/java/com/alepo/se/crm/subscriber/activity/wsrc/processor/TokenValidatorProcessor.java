package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import java.time.LocalDateTime;
import org.osgi.service.component.annotations.Component;


/**
 * TokenValidatorProcessor is responsible for validating email tokens in the WSRC
 * subsystem. It verifies the authenticity of tokens used in email verification processes
 * by checking both the timestamp and email address contained within the encrypted token.
 *
 * @Component annotation indicates this is an OSGi component providing
 *            RequestProcessorAbstract service
 */
@Component(service = RequestProcessorAbstract.class)
public class TokenValidatorProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for TokenValidatorProcessor. Initializes the processor with no
     * configuration and disabled caching.
     *
     * @throws AlepoCustomException if initialization fails
     */
    public TokenValidatorProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes incoming token validation requests. Validates the source system and
     * processes email verification tokens if present.
     *
     * @param ctx The delegate context containing request parameters
     * @return DelegateResponse containing the result of the validation
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            // Only process requests from WSRC subsystem
            if (!ctx.getSource().equalsIgnoreCase(StringPoolExt.WSRC_SUBSYSTEM) && !ctx.getSource().equalsIgnoreCase(StringPoolExt.SOURCE_WSRC))
            {
                return response;
            }
            // Verify both email and token are present in the request
            if (ctx.containsKey("email") && ctx.containsKey("token"))
            {
                validateTokenAndEmail(ctx, response);
                return response;
            }
        }
        catch (Exception e)
        {
            logger_.error("Error in email verification: " + e.getMessage(), e);
            setFailureResponse(response, ctx);
        }
        return response;
    }


    /**
     * Validates the token and email combination. Decrypts the token, extracts timestamp
     * and email, and performs validation checks.
     *
     * @param ctx The delegate context containing the token and email
     * @param response The response object to be updated based on validation results
     */
    private void validateTokenAndEmail(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String token = ctx.getStringValue("token");
            String providedEmail = ctx.getValue("email").toString();
            // Create decoder and decrypt the token
            EncoderAlgo decoder = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String decryptedOTP = decoder.decrypt(token);
            String[] tokenParts = decryptedOTP.split(" ");
            // Verify token format
            if (tokenParts.length != 2)
            {
                setFailureResponse(response, ctx);
                return;
            }
            String timeStamp = tokenParts[0];
            String tokenEmail = tokenParts[1];
            // Validate both timestamp and email
            if (!isValidTimestamp(timeStamp) || !isValidEmail(tokenEmail, providedEmail))
            {
                setFailureResponse(response, ctx);
                return;
            }
            logger_.info("Email verification successful for: " + providedEmail);
        }
        catch (Exception e)
        {
            logger_.error("Token validation failed: " + e.getMessage(), e);
            setFailureResponse(response, ctx);
        }
    }


    /**
     * Checks if the token's timestamp is still valid (not expired). Compares the token's
     * timestamp with the current time.
     *
     * @param timeStamp The timestamp from the token
     * @return boolean true if timestamp is valid, false if expired
     */
    private boolean isValidTimestamp(String timeStamp)
    {
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.toString().compareTo(timeStamp) <= 0;
    }


    /**
     * Validates if the email in the token matches the provided email. Comparison is
     * case-insensitive.
     *
     * @param tokenEmail The email extracted from the token
     * @param providedEmail The email provided in the request
     * @return boolean true if emails match, false otherwise
     */
    private boolean isValidEmail(String tokenEmail, String providedEmail)
    {
        return tokenEmail.equalsIgnoreCase(providedEmail);
    }


    /**
     * Sets the failure response with an invalid operation status. Used when token
     * validation fails for any reason.
     *
     * @param response The response object to be updated
     * @param ctx The context containing the operation code
     */
    private void setFailureResponse(DelegateResponse response, DelegateContext ctx)
    {
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OPERATION);
    }
}