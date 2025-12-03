package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Represents a service option that is associated with a generic entity processor. This
 * class provides functionality to process entities with additional service options based
 * on configuration parameters.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AssoicateServiceOption extends GenericEntityProcessor
{

    /**
     * Constructs a new AssoicateServiceOption with the specified configuration parameter.
     * It initializes the service option based on the provided configuration.
     *
     * @param configurationParam The configuration parameter used to set up the service
     *            option.
     * @throws AlepoCustomException If there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public AssoicateServiceOption(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a request using the provided DelegateContext. It handles the business
     * logic associated with the request and returns a DelegateResponse.
     *
     * @param ctx The DelegateContext containing the request and other relevant data
     *            needed for processing.
     * @return The response resulting from processing the request within the given
     *         context.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String planIndex = (String) ctx.getValue("primaryKey");
        String serviceOptionIndex = (String) ctx.getValue("serviceOptionIndex");
        try
        {
            Integer serviceIndex = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(serviceOptionIndex)).getServiceIndex();
            ctx.setValue("serviceIndex", serviceIndex);
            ctx.setValue("planIndex", planIndex);
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_SERVICE_OPTION);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_SERVICE_OPTION);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_SERVICE_OPTION);
        }
        return super.processRequest(ctx);
    }
}
