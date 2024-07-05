package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.model.TaxTypesExtended;
import com.alepo.se.crm.pc.service.TaxTypesExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The TaxTypesExtendedProcessor class handles the processing of tax type related
 * requests.
 *
 * This class extends the RequestProcessorAbstract and is responsible for implementing the
 * logic to add, update, and delete extended tax type information. It provides the
 * necessary methods to handle the business logic associated with tax type operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TaxTypesExtendedProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(TaxTypesExtendedProcessor.class);


    /**
     * Initializes a new instance of the TaxTypesExtendedProcessor class. This constructor
     * may throw an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public TaxTypesExtendedProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for tax type operations (add, delete, update). This
     * method determines the type of operation to perform based on the delegate context
     * and delegates the operation to the respective method.
     *
     * @param ctx The delegate context containing the request details and operation type.
     * @return The response object containing the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        switch (ctx.getOperationCode())
        {
            case "addTaxTypes" :
                addTaxTypeExtended(ctx);
                break;
            case "deleteTaxTypes" :
                deleteTaxTypeExtended(ctx, delegateResponse);
                break;
            case "updateTaxTypes" :
                updateTaxTypeExtended(ctx, delegateResponse);
                break;
        }
        return delegateResponse;
    }


    /**
     * Adds a new extended tax type to the system using the information provided in the
     * delegate context. The method updates the system state with the new tax type
     * details.
     *
     * @param ctx The delegate context containing the new tax type information to be
     *            added.
     *
     * @AIGeneratedComment.
     */
    private void addTaxTypeExtended(DelegateContext ctx)
    {
        TaxTypes taxTypes = (TaxTypes) ctx.getValue(TaxTypes.class.getName());
        if (taxTypes != null)
        {
            ctx.setValue("taxTypeIndex", String.valueOf(taxTypes.getTaxTypeIndex()));
        }
    }


    /**
     * Deletes the extended tax type information from the system based on the context
     * provided. This method alters the delegate response to reflect the result of the
     * deletion process.
     *
     * @param ctx The delegate context containing identification of the tax type to be
     *            deleted.
     * @param delegateResponse The response object to be updated with the status of the
     *            deletion.
     *
     * @AIGeneratedComment.
     */
    private void deleteTaxTypeExtended(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        TaxTypesExtended extended = TaxTypesExtendedLocalServiceUtil.findByTaxTypeIndex(Long.valueOf(ctx.getStringValue("primaryKey")));
        if (extended != null)
        {
            try
            {
                TaxTypesExtendedLocalServiceUtil.deleteTaxTypesExtended(extended);
            }
            catch (SystemException e)
            {
                logger.error("Error while deleting tax types extended", e);
                delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIELD_TO_DELETE);
            }
        }
    }


    /**
     * Updates the extended tax type information within the given delegate context. This
     * method applies the changes to the tax type details and updates the delegate
     * response accordingly.
     *
     * @param ctx The delegate context containing tax type data and other relevant
     *            information.
     * @param delegateResponse The response object to be updated with the result of the
     *            operation.
     *
     * @AIGeneratedComment.
     */
    private void updateTaxTypeExtended(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        TaxTypesExtended extended = TaxTypesExtendedLocalServiceUtil.findByTaxTypeIndex(Long.valueOf(ctx.getStringValue("taxTypeIndex")));
        if (extended != null)
        {
            ctx.setValue("taxTypeExtendedIndex", String.valueOf(extended.getTaxTypeExtendedIndex()));
        }
        else
        {
            try
            {
                logger.info("Creating new object");
                long counter = CounterLocalServiceUtil.increment(TaxTypesExtended.class.getName());
                TaxTypesExtended object = TaxTypesExtendedLocalServiceUtil.createTaxTypesExtended(counter);
                object.setTaxTypeIndex(1);
                TaxTypesExtendedLocalServiceUtil.addTaxTypesExtended(object);
                ctx.setValue("primaryKey", String.valueOf(counter));
            }
            catch (SystemException e)
            {
                logger.error("Error while creating", e);
                delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SYSTEM_ERROR, "Unable to create Tax Types");
            }
        }
    }
}
