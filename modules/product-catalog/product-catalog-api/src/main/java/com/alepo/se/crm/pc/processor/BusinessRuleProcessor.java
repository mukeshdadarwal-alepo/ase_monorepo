package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The BusinessRuleProcessor class extends the GenericEntityProcessor to provide
 * specialized processing logic for business rule entities. It handles the creation and
 * update of business rules that are used for plan eligibility criteria.
 *
 * @author AI Assistant
 */
@Component(service = RequestProcessorAbstract.class)
public class BusinessRuleProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new BusinessRuleProcessor using the specified configuration parameter.
     *
     * @param configurationParam A string parameter used to configure the
     *            BusinessRuleProcessor.
     * @throws AlepoCustomException if there is an issue with the configuration parameter.
     */
    public BusinessRuleProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a create request for a new business rule within the provided delegate
     * context.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse object encapsulating the result of the create operation.
     * @throws AlepoCustomException if an error occurs during the creation process.
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            String ruleId = GetterUtil.getString(ctx.getValue("ruleId"));
            long companyId = CompanyThreadLocal.getCompanyId();

            // Validate required fields
            if (ruleId == null || ruleId.trim().isEmpty())
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, "Rule ID is required");
            }

            // Check if rule ID already exists
            try
            {
                BusinessRule existingRule = BusinessRuleLocalServiceUtil.getBusinessRuleByRuleId(ruleId, companyId);
                if (existingRule != null)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE,
                            "Rule ID '" + ruleId + "' already exists");
                }
            }
            catch (Exception e)
            {
                // Rule doesn't exist, which is good for creation
            }

            // Use the parent class method to add entity data
            DelegateResponse delegateResponse = addEntityData(ctx, entity, true);

            logger_.debug("Business rule created successfully: " + ruleId);
            delegateResponse.setValue("entity", ctx.getValue("entity"));

            return delegateResponse;
        }
        catch (AlepoCustomException alepoException)
        {
            throw alepoException;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, systemException,
                    systemException.getMessage());
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }


    /**
     * Processes an update request for an existing business rule within the provided
     * delegate context.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entityClass The class of the entity to be updated.
     * @return A DelegateResponse object encapsulating the result of the update operation.
     * @throws AlepoCustomException if an error occurs during the update process.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            // Use the parent class method to update entity data
            DelegateResponse delegateResponse = updateData(ctx, entityClass);

            long businessRuleIndex = GetterUtil.getLong(ctx.getValue("businessRuleIndex"));
            logger_.debug("Business rule updated successfully with index: " + businessRuleIndex);

            return delegateResponse;
        }
        catch (AlepoCustomException alepoException)
        {
            throw alepoException;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, systemException);
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, genericException);
        }
    }
}
