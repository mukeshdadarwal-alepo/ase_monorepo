package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Utility class for managing and validating the allowed states of affiliates. This class
 * provides static methods to check and validate the state of an affiliate against a set
 * of configuration parameters. It is designed to ensure that affiliates are operating
 * within their allowed states.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AffiliateAllowedStateUtil
{

    private static final Log logger_ = LogFactoryUtil.getLog(AffiliateAllowedStateUtil.class.getName());
    private static final String[] possibleKeys = {"affiliateId", "affiliateName", "subscriberId"};


    /**
     * Validates the affiliate's state within the delegate context against the provided
     * configuration parameters. This method is responsible for ensuring that the
     * affiliate's state adheres to the rules defined in the configuration parameters. It
     * returns a response indicating the result of the validation.
     *
     * @param ctx The delegate context that provides the environment and data for the
     *            validation.
     * @param configurationParams The string containing the configuration parameters
     *            against which to validate the affiliate's state.
     * @return A DelegateResponse indicating the success or failure of the validation.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse validateAffiliateState(DelegateContext ctx, String configurationParams)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Affiliates affiliate = null;
        try
        {
            affiliate = fetchAffiliate(ctx);
            if (affiliate != null)
            {
                checkAffiliateState(affiliate, configurationParams);
            }
        }
        catch (PortalException portalException)
        {
            logger_.error(portalException);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException systemException)
        {
            logger_.error(systemException);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (AlepoRollBackException arException)
        {
            logger_.error(arException);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), arException));
        }
        return response;
    }


    /**
     * Fetches the affiliate information from the delegate context. This method retrieves
     * the affiliate details based on the context provided and is expected to be called
     * within a specific delegate execution environment where the context contains
     * necessary data.
     *
     * @param ctx The delegate context that holds the execution environment and data.
     * @return The Affiliates object retrieved from the context.
     * @throws SystemException if there is a system-level failure during the operation.
     * @throws PortalException if there is an issue specific to the portal environment.
     *
     * @AIGeneratedComment.
     */
    private static Affiliates fetchAffiliate(DelegateContext ctx) throws SystemException, PortalException
    {
        if (ctx.containsKey("AffiliateIndex"))
        {
            return AffiliatesLocalServiceUtil.getAffiliates(GetterUtil.getLong(ctx.getStringValue("AffiliateIndex")));
        }
        for (String affiliateNamekey : possibleKeys)
        {
            if (ctx.containsKey(affiliateNamekey))
            {
                return AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue(affiliateNamekey));
            }
        }
        return null;
    }


    /**
     * Checks if the given affiliate's state is allowed based on the provided
     * configuration parameters. The method parses the configuration parameters to
     * determine the valid states and compares them with the affiliate's current state,
     * throwing an exception if the state is not allowed.
     *
     * @param affiliate The affiliate object whose state is to be checked.
     * @param configurationParams The string containing the configuration parameters that
     *            define allowed states.
     * @throws InvalidStateException if the affiliate's state is not within the allowed
     *             states as per the configuration.
     *
     * @AIGeneratedComment.
     */
    public static void checkAffiliateState(Affiliates affiliate, String configurationParams)
            throws AlepoRollBackException, PortalException, SystemException
    {
        String allowedStates = configurationParams;
        String affiliateState = AffiliateState.valueOf(affiliate.getAccountStatus()).toString();
        logger_.info("Affiliate current state : " + affiliateState);
        for (String state : allowedStates.split(","))
        {
            if (affiliateState.equals(state))
            {
                return;
            }
        }
        logger_.info("Affiliate in [ " + affiliateState + " ] state, So this state is not allowed to perform this operaton.");
        throw new AlepoRollBackException(ResellerErrorCode.AFFILIATE_OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, affiliateState);
    }
}
