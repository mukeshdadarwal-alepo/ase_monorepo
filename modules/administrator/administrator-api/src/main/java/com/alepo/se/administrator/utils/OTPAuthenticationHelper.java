package com.alepo.se.administrator.utils;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.util.StringTokenizer;


/**
 * The OTPAuthenticationHelper class provides utility methods to assist in the process of
 * OTP (One-Time Password) authentication. It includes functionalities to decrypt user
 * input, validate it against the stored data, and generate responses based on the outcome
 * of the authentication process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class OTPAuthenticationHelper
{

    private static final Log logger = LogFactoryUtil.getLog(OTPAuthenticationHelper.class);


    /**
     * Authenticates the provided one-time password (OTP) against the expected value
     * stored in the context. This method checks if the decryptedOTP matches the OTP
     * within the DelegateContext. If the authentication is successful, it returns a
     * DelegateResponse with a success status; otherwise, it returns a response indicating
     * failure.
     *
     * @param ctx The DelegateContext containing the expected OTP and other relevant data.
     * @param decryptedOTP The user-provided OTP that has been decrypted and needs to be
     *            authenticated.
     * @return A DelegateResponse indicating the result of the authentication
     *         process. @AIGeneratedComment.
     */
    public static DelegateResponse authenticateOTP(DelegateContext ctx, String decryptedOTP)
    {
        DelegateResponse response = new DelegateResponse();
        LocalDateTime localDateTime = LocalDateTime.now();
        try
        {
            StringTokenizer tokenArray = new StringTokenizer(decryptedOTP);
            if (tokenArray.countTokens() == 2)
            {
                String originalOTP = tokenArray.nextToken();
                String timeStamp = tokenArray.nextToken();
                boolean isExpired = localDateTime.isBefore(LocalDateTime.parse(timeStamp));
                if (!isExpired)
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_OTP_EXPIRED);
                }
                else if (!originalOTP.equalsIgnoreCase(ctx.getStringValue("otp")))
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OTP);
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_VALIDATE_OTP, e.getMessage());
            logger.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
