package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.service.PlanContractMappingLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Manages the processing of associations between plans and contracts.
 *
 * Extends RequestProcessorAbstract to utilize the framework's request processing
 * capabilities. This class specifically deals with the logic of associating contracts
 * with various plans within a service provider's infrastructure.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanContractAssociationProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PlanContractAssociationProcessor. Initializes a new instance of the
     * processor which is responsible for handling plan and contract associations. It can
     * throw an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public PlanContractAssociationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming plan contract association request. This method is
     * responsible for handling the request logic and returning the appropriate response.
     * It acts as an entry point for the request processing flow in the
     * PlanContractAssociationProcessor.
     *
     * @param ctx The delegate context containing request data and environmental
     *            information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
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


    /**
     * Creates an association between a plan and a contract in the system. This method
     * takes a context, contract object, and a response container. It performs the
     * necessary logic to associate the given contract with a plan and updates the
     * response accordingly.
     *
     * @param ctx The context of the delegate, providing environmental data.
     * @param contractObj The contract object to associate with a plan.
     * @param response The response object to record any results or errors.
     * @throws AlepoCustomException if there is an issue during the association process.
     *
     * @AIGeneratedComment.
     */
    private void createPlanContractAssoication(DelegateContext ctx, Contract contractObj, DelegateResponse response) throws AlepoCustomException
    {
        // ctx contains pIndex which means request of coming from plan 360 to creating
        // contract and associate with plan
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
