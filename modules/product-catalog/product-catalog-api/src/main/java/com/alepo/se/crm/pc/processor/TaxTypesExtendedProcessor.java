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


@Component(service = RequestProcessorAbstract.class)
public class TaxTypesExtendedProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(TaxTypesExtendedProcessor.class);


    public TaxTypesExtendedProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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


    private void addTaxTypeExtended(DelegateContext ctx)
    {
        TaxTypes taxTypes = (TaxTypes) ctx.getValue(TaxTypes.class.getName());
        if (taxTypes != null)
        {
            ctx.setValue("taxTypeIndex", String.valueOf(taxTypes.getTaxTypeIndex()));
        }
    }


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
