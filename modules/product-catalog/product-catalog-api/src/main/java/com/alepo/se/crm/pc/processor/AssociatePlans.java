/*
 * Alepo Copyright
 */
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
 * The class AssociatePlans extends a generic entity processor class to associate plan
 * with the service option.
 */
@Component(service = RequestProcessorAbstract.class)
public class AssociatePlans extends GenericEntityProcessor
{

    /**
     * Instantiates a new associate plan.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public AssociatePlans(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /*
     * Processes the request.
     *
     * @see
     * com.alepo.delegate.processor.base.GenericEntityProcessor#processRequest(com.alepo.
     * delegate.handler.DelegateContext)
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
