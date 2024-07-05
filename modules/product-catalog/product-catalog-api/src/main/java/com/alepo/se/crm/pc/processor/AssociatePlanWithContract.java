package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


/**
 * The AssociatePlanWithContract class is responsible for the business logic that
 * associates plans with contracts within a system. It extends GenericEntityProcessor to
 * leverage common processing capabilities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AssociatePlanWithContract extends GenericEntityProcessor
{

    /**
     * Associates a plan with a contract based on the provided configuration parameter.
     *
     * @param configurationParam The configuration parameter that guides the association
     *            process.
     * @throws AlepoCustomException if the association process fails due to invalid
     *             configuration or other issues.
     *
     * @AIGeneratedComment.
     */
    public AssociatePlanWithContract(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a delegate request using the provided context.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        String contractIndexString = (String) ctx.getStringValue("primaryKey");
        Long contractIndex;
        if (contractIndexString != null && !contractIndexString.isEmpty())
        {
            contractIndex = Long.parseLong((String) ctx.getStringValue("primaryKey"));
        }
        else
        {
            contractIndex = (Long) ctx.getValue("primaryKey");
        }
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
