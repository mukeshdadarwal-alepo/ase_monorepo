package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The CheckUpdateAffiliateFlowProcessor class extends the functionality of the
 * RequestProcessorAbstract. It is specifically designed to handle the flow of updating
 * affiliate information in a system. This class may include methods for validating
 * affiliate data, preparing update requests, and interacting with related services or
 * databases to apply the updates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckUpdateAffiliateFlowProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CheckUpdateAffiliateFlowProcessor.class);


    /**
     * Constructor for CheckUpdateAffiliateFlowProcessor. Initializes a new instance of
     * the processor which is responsible for handling affiliate update flows. This may
     * involve setting up necessary state or performing initializations required for the
     * processing.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public CheckUpdateAffiliateFlowProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request within a given delegate context and returns a
     * response. This method is responsible for executing the main business logic
     * associated with the request and producing an appropriate response based on the
     * context provided.
     *
     * @param ctx The delegate context containing information required to process the
     *            request.
     * @return The processed response encapsulating the result of the request handling.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        String associateAffiliateWithPlan = null;
        try
        {
            associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
        }
        catch (SystemException e)
        {
            logger.info("Error while fetching the system parameter value");
            logger.error("Error occurred: " + e.getMessage());
        }
        boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
        if (isAssociateAffiliateWithPlan)
        {
            logger.info("Updating Affiliate with Plan");
            ctx.setOperationCode("updateAffiliatesWithPlan");
        }
        else
        {
            logger.info("Updating Affiliate without Plan");
            ctx.setOperationCode("updateAffiliatesWithoutPlan");
        }
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger.debug("Response:" + response.getStatusCode() + " >> " + response.getStatusMessage());
        return response;
    }
}
