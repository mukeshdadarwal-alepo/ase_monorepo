package com.alepo.se.crm.reseller.processor;

import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_SUCCESS;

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
 * AffiliateAllowedStateUtil contains methods for affiliate state validation
 *
 */
public class AffiliateAllowedStateUtil
{

    /** The Constant logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(AffiliateAllowedStateUtil.class.getName());
    private static final String[] possibleKeys = {"affiliateId", "affiliateName", "subscriberId"};


    /**
     * Fetches affiliate and check if its current state is in one of the states passed in the context
     * 
     * @param ctx
     * @param configurationParams
     * @return DelegateResponse
     */
    public static DelegateResponse validateAffiliateState(DelegateContext ctx, String configurationParams)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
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
     * Fetches affiliate object based on the context 
     * @param ctx
     * @return Affiliates
     * @throws SystemException
     * @throws PortalException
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
     * This method checks if affiliate's current state matches with any 1 of allowed states.
     * 
     * @param affiliate
     * @throws AlepoRollBackException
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
