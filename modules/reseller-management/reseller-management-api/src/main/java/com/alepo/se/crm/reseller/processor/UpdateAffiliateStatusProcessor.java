package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * Handles the processing of affiliate status update requests.
 *
 * This class extends RequestProcessorAbstract and provides specific implementation for
 * updating the status of affiliates based on incoming requests. It is responsible for
 * validating the request context and applying the necessary business logic to perform the
 * update.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
@Component(service = RequestProcessorAbstract.class)
public class UpdateAffiliateStatusProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UpdateAffiliateStatusProcessor. Initializes a new instance of the
     * processor which is responsible for updating affiliate statuses.
     * 
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public UpdateAffiliateStatusProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to update an affiliate's status. This method serves
     * as an entry point for request processing and delegates to updateAffiliateStatus.
     *
     * @param ctx The context of the delegate request, containing necessary information
     *            for processing.
     * @return A response object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return updateAffiliateStatus(ctx);
    }


    /**
     * Updates the status of an affiliate based on the provided context. This private
     * method is typically called within the processRequest method.
     *
     * @param ctx The context containing information required to update the affiliate
     *            status.
     * @return A response object encapsulating the result of the update operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse updateAffiliateStatus(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            AffiliateStatusHelper affiliateStatusHelper = AffiliateStatusHelper.getInstance();
            affiliateStatusHelper.updateAffiliateStatus(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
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
