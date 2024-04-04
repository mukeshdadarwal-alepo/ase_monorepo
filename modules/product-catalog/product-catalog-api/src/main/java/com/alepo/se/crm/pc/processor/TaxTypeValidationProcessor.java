package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.service.RegionServiceUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class TaxTypeValidationProcessor extends RequestProcessorAbstract
{

    /** The OPERATION_NAME_LIST constant */
    private static List<String> OPERATION_NAME_LIST = Arrays.asList(PipelineOperationsConstants.ADDTAXTYPES,
            PipelineOperationsConstants.UPDATETAXTYPES);


    public TaxTypeValidationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            if (OPERATION_NAME_LIST.contains(operation))
            {
                validateTaxTypesObject(ctx, response);
            }
        }
        catch (AlepoCustomException ex)
        {
            response.setStatusKey(operation, ex.getMessage());
            logger_.error("Error while Validating TaxType Object ", ex);
        }
        return response;
    }


    /**
     * Method to validate taxTypes object and description of tax1, tax2, tax3.
     *
     * @param ctx the DelegateContext
     * @param response the DelegateResponse
     * @throws AlepoCustomException the AlepoCustomException
     */
    private void validateTaxTypesObject(DelegateContext ctx, DelegateResponse response) throws AlepoCustomException
    {
        try
        {
            Object entityObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(TaxTypes.class));
            TaxTypes taxTypes = (TaxTypes) entityObj;
            if (taxTypes != null)
            {
                String desc1 = taxTypes.getTaxOneDesc();
                String desc2 = taxTypes.getTaxTwoDesc();
                String desc3 = taxTypes.getTaxThreeDesc();
                boolean result1 = areNonEmptyStringsEquals(desc1, desc2);
                boolean result2 = areNonEmptyStringsEquals(desc2, desc3);
                boolean result3 = areNonEmptyStringsEquals(desc1, desc3);
                if (result1 || result2 || result3)
                {
                    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_TAX_DESCRIPTION_NOT_UNIQUE);
                }
                //Added below condition if state is not set with default value.
                if (!ctx.containsKey("state"))
                {
                	String state="Agrigento";
                	
                    List<Region> regions = RegionServiceUtil.getRegions(true);
                    for (Region region : regions)
                    {
                        if (region.getName().equalsIgnoreCase(state))
                        {
                            logger_.info("regionId:" + region.getRegionId());
                            ctx.setValue("state", region.getRegionId());
                            break;
                        }
                    }
                }
            }
        }
        catch (ClassNotFoundException noClass)
        {
            logger_.error(noClass);
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_CONFIG_PARAM_MISSING, noClass, noClass.getMessage());
        }
        catch (AlepoCustomException oException)
        {
            logger_.error(oException);
            throw new AlepoCustomException(ctx.getOperationCode(), oException.getErrorKey(), oException, oException.getMessage());
        }
        catch (RuntimeException invoTarget)
        {
            if (invoTarget.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) invoTarget.getCause();
                throw new AlepoCustomException(ctx.getOperationCode(), rollbackException);
            }
            else if (invoTarget.getCause().getCause() instanceof ORMException)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_DATABASE_ERROR, invoTarget,
                        invoTarget.getCause().getCause().getMessage());
            }
            logger_.error(invoTarget);
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_INVALID_PARAMETER_VALUE, invoTarget,
                    invoTarget.getMessage());
        }
    }


    /**
     * Method to check if non empty strings are equal.
     *
     * @param input1 the input1 string.
     * @param input2 the input2 string.
     * @return true if both strings are not empty and equal.
     */
    private boolean areNonEmptyStringsEquals(String _input1, String _input2)
    {
        String input1 = _input1;
        String input2 = _input2;
        if (StringUtils.isBlank(input1) && StringUtils.isBlank(input2))
        {
            return false;
        }
        /* To avoid potential null pointer exception */
        input1 = input1 == null ? "" : input1;
        return input1.equals(input2);
    }
}