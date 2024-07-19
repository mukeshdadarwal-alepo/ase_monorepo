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
 * The AssociatePlans class extends the functionality of GenericEntityProcessor to handle
 * the association of plans.
 *
 * This class is responsible for processing and applying business logic related to plan
 * association based on configuration parameters.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AssociatePlans extends GenericEntityProcessor
{

    /**
     * Constructs an instance of AssociatePlans with the specified configuration
     * parameter.
     *
     * @param configurationParam The configuration parameter that influences plan
     *            association logic.
     * @throws AlepoCustomException If any issue arises during the creation of the
     *             AssociatePlans instance.
     *
     * @AIGeneratedComment.
     */
    public AssociatePlans(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a request using the provided delegate context and returns a response.
     *
     * @param ctx The delegate context containing request information and necessary state
     *            for processing.
     * @return The processed response encapsulating the outcome of the request handling.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        Long serviceOptionIndex = Long.parseLong((String) ctx.getStringValue("primaryKey"));
        Integer serviceIndex;
        try
        {
            serviceIndex = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex).getServiceIndex();
            ctx.setValue("serviceIndex", serviceIndex);
            ctx.setValue("serviceOptionIndex", serviceOptionIndex);
        }
        catch (PortalException exception)
        {
            logger_.error(exception);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_PLAN, exception.getMessage());
        }
        catch (SystemException exception)
        {
            logger_.error(exception);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_PLAN, exception.getMessage());
        }
        return super.processRequest(ctx);
    }
}
