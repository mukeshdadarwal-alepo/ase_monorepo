/*
 * Alepo Copyright
 */
package com.alepo.product.ase.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.GenericEntityProcessor;
import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class AssociateServiceOption extends a generic entity processor class to associate service options with the plan.
 */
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


    /* Processes the request.
     * @see com.alepo.delegate.processor.base.GenericEntityProcessor#processRequest(com.alepo.delegate.handler.DelegateContext)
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
