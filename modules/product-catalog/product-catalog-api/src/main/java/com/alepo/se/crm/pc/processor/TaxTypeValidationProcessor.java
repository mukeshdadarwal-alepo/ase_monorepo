package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.RegionServiceUtil;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The TaxTypeValidationProcessor class is responsible for validating tax types in
 * processing requests.
 *
 * It extends RequestProcessorAbstract to inherit the request processing framework and
 * adds tax type specific validation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TaxTypeValidationProcessor extends RequestProcessorAbstract
{

    private static List<String> OPERATION_NAME_LIST = Arrays.asList(PipelineOperationsConstants.ADDTAXTYPES,
            PipelineOperationsConstants.UPDATETAXTYPES);


    /**
     * Constructs a new TaxTypeValidationProcessor instance. Initialization involves
     * setting up necessary states or configurations.
     *
     * @throws AlepoCustomException If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public TaxTypeValidationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request using the given delegate context and returns the response. This
     * method encapsulates the core logic for request processing in the
     * TaxTypeValidationProcessor.
     *
     * @param ctx The delegate context containing the request information.
     * @return The processed delegate response.
     *
     * @AIGeneratedComment.
     */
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
     * Validates the tax types within the given delegate context and updates the response
     * accordingly. Throws an exception if validation fails.
     *
     * @param ctx The delegate context containing tax type information.
     * @param response The delegate response to be updated with validation results.
     * @throws AlepoCustomException If validation fails or an error occurs.
     *
     * @AIGeneratedComment.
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
                // Added below condition if state is not set with default value.
                if (!ctx.containsKey("state"))
                {
                    String state = "Agrigento";
                    long companyId = CompanyThreadLocal.getCompanyId();
                    List<Region> regions = RegionServiceUtil.getRegions(true).stream().filter(region -> region.getCompanyId() == companyId)
                            .collect(Collectors.toList());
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
                // Reset GL codes in case of external tax service
                if (taxTypes.isUseExternalTaxService())
                {
                    resetTaxTypeGlCodes(ctx);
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
     * Resets the GL codes for tax types to 0. This method resets taxOneGlCode,
     * taxTwoGlCode and taxThreeGlCode fields when external tax service is used.
     *
     * @param taxTypes The tax types object containing GL codes to reset.
     */
    private void resetTaxTypeGlCodes(DelegateContext ctx)
    {
        ctx.setValue("taxOneGlCode", "0");
        ctx.setValue("taxTwoGlCode", "0");
        ctx.setValue("taxThreeGlCode", "0");
        logger_.info("Reset tax GL codes to 0 for external tax service");
    }


    /**
     * Compares two strings for equality, ensuring neither is null or empty.
     *
     * @param _input1 The first string to compare.
     * @param _input2 The second string to compare.
     * @return True if both strings are non-empty and equal, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean areNonEmptyStringsEquals(String _input1, String _input2)
    {
        String input1 = _input1;
        String input2 = _input2;
        if (StringUtils.isBlank(input1) && StringUtils.isBlank(input2))
        {
            return false;
        }
        input1 = input1 == null ? "" : input1;
        return input1.equals(input2);
    }
}