package com.alepo.se.crm.reseller.processor;


import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateAffiliateStatusProcessor manages inventory transfer movement from one location to another.
 */
@SuppressWarnings("serial")
public class UpdateAffiliateStatusProcessor extends RequestProcessor
{

    /**
     * Instantiates new UpdateAffiliateStatus processor.
     * 
     * @throws Exception the exception
     */
    public UpdateAffiliateStatusProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return updateAffiliateStatus(ctx);
    }


    /**
     * Accepts the delegate context and update affiliate account status.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse updateAffiliateStatus(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            AffiliateStatusHelper affiliateStatusHelper = AffiliateStatusHelper.getInstance();
            affiliateStatusHelper.updateAffiliateStatus(ctx);
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED_TO_UPDATE_AFFILIATE_STATUS, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED_TO_UPDATE_AFFILIATE_STATUS, e.getMessage());
        }
        
        return response;
    }
}















