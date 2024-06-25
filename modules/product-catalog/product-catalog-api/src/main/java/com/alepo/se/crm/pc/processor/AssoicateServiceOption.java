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
 * The class AssociateServiceOption extends a generic entity processor class to associate
 * service options with the plan.
 */
@Component(service = RequestProcessorAbstract.class)
public class AssoicateServiceOption extends GenericEntityProcessor
{

    /**
     * Instantiates a new associate service option.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public AssoicateServiceOption(String configurationParam) throws AlepoCustomException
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
