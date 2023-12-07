/**
 * 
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


/**
 * @author alepo
 *
 * The class AssociatePlanWithContract extends a generic entity processor class to associate plan with the contract.
 */
public class AssociatePlanWithContract extends GenericEntityProcessor
{

    /**
     * Instantiates a new associate plan.
     * 
     * @param configurationParam
     * @throws AlepoCustomException
     */
    public AssociatePlanWithContract(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }
    
    /* (non-Javadoc)
     * @see com.alepo.delegate.processor.base.GenericEntityProcessor#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        Long contractIndex = Long.parseLong((String) ctx.getStringValue("primaryKey"));
        try
        {
            logger_.info("Selected Contract : " + contractIndex);
            ctx.setValue("contractIndex", contractIndex);
        }
        catch (Exception exception)
        {
            logger_.error(exception);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ASSOCIATE_PLAN, exception.getMessage());
        }
        return super.processRequest(ctx);
    }
}
