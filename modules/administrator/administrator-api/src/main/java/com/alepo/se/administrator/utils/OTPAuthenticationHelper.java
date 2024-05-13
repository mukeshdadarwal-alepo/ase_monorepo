package com.alepo.se.administrator.utils;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.util.StringTokenizer;


public class OTPAuthenticationHelper
{

    private static final Log logger = LogFactoryUtil.getLog(OTPAuthenticationHelper.class);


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
