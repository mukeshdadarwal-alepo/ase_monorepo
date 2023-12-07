/**
 * 
 */
package com.alepo.product.ase.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.product.ase.model.Contract;
import com.alepo.product.ase.service.PlanContractMappingLocalServiceUtil;
import com.liferay.portal.SystemException;


/**
 * @author KailasChougule
 *
 */
public class PlanContractAssociationProcessor extends RequestProcessorAbstract
{

    /**
     * @throws AlepoCustomException
     */
    public PlanContractAssociationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            Contract contractObj = (Contract) ctx.getValue("entity");
            createPlanContractAssoication(ctx, contractObj, response);
        }
        catch (AlepoCustomException alpCustExcp)
        {
            response.setStatus(alpCustExcp);
        }
        return response;
    }


    private void createPlanContractAssoication(DelegateContext ctx, Contract contractObj, DelegateResponse response) throws AlepoCustomException
    {
        // ctx contains pIndex which means request of coming from plan 360 to creating contract and associate with plan
        if (ctx.containsKey("pIndex"))
        {
            String planIndex = (String) ctx.getValue("pIndex");
            logger_.info("plan index " + planIndex + " to assoicate with contract " + contractObj.getName());
            try
            {
                PlanContractMappingLocalServiceUtil.createContractAssociationWithPlan(Long.parseLong(planIndex), contractObj);
                response.setStatusKey("CREATEPLANCONTRACTASSOICATION", ProductCatalogErrorKeys.KEY_SUCCESS);
            }
            catch (NumberFormatException | SystemException excp)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_ASSOCIATE_CONTRACT_WITH_PLAN, excp);
            }
        }
    }
}
