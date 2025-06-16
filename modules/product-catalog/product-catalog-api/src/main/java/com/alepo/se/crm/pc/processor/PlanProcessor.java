package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PlanProcessor class extends the GenericEntityProcessor to provide specialized
 * processing logic for plan-related entities. It is designed to handle the complexities
 * associated with plan operations such as creation, update, and deletion, while ensuring
 * compliance with business rules and system configurations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new PlanProcessor using the specified configuration parameter. The
     * configuration parameter typically defines settings and rules specific to the
     * processing of plans, which may include aspects like validation criteria, processing
     * steps, and other operational parameters.
     *
     * @param configurationParam A string parameter used to configure the PlanProcessor.
     * @throws AlepoCustomException if there is an issue with the configuration parameter.
     *
     * @AIGeneratedComment.
     */
    public PlanProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a create request for a new entity within the provided delegate context.
     * This method is responsible for the entire lifecycle of entity creation including
     * validation, persistence, and the application of any business logic specific to the
     * entity being created.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse object encapsulating the result of the create operation.
     * @throws AlepoCustomException if an error occurs during the creation process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = addEntityData(ctx, entity, true);
            Plan planObj = null;
            planObj = PlanLocalServiceUtil.getPlan(ctx.getValue("planName").toString());
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(planObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken", StringPool.BLANK).toString());
            delegateResponse.setValue("entity", ctx.getValue("entity"));
            logger_.debug("Tags and tokens entry added successfully for plan::" + planObj.getPlanName());
            LocationPlanMappingLocalServiceUtil.createPlanLocationMapping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productLocations")));
            AffiliatePlanLocalServiceUtil.createAffiliatePlanMaping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productAffiliates")));
            if (null != ctx.getValue("serviceOptionIndex") && StringUtils.isNotBlank((String) ctx.getValue("serviceOptionIndex")))
            {
                long serviceOptionIndex = GetterUtil.getLong((String) ctx.getValue("serviceOptionIndex"));
                Integer serviceIndex = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex).getServiceIndex();
                long planIndex = planObj.getPlanIndex();
                logger_.debug("ServiceOptionIndex :: " + serviceOptionIndex + "  &  Plan Index :: " + planIndex);
                long counter = CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName());
                PlanServiceOptions planServiceOptions = PlanServiceOptionsLocalServiceUtil.createPlanServiceOptions(counter);
                planServiceOptions.setServiceIndex(serviceIndex);
                planServiceOptions.setServiceOptionIndex(serviceOptionIndex);
                planServiceOptions.setPlanIndex(planIndex);
                PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(planServiceOptions);
                logger_.debug("Plan name " + planObj.getPlanName() + " associated successfully with service option index " + serviceOptionIndex);
            }
            return delegateResponse;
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
     * Processes an update request for a given entity class within the provided delegate
     * context. It handles the logic necessary to update the entity in the system,
     * including validation, persistence, and any additional business rules specific to
     * the entity being updated.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entityClass The class of the entity to be updated.
     * @return A DelegateResponse object encapsulating the result of the update operation.
     * @throws AlepoCustomException if an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = updateData(ctx, entityClass);
            Plan planObj = PlanLocalServiceUtil.getPlan(ctx.getValue("planName").toString());
            // Only add tags and tokens if tagToken parameter exists
            if (ctx.containsKey("tagToken") && ctx.getValue("tagToken") != null)
            {
                // deleteing existing tags and tokens for plan
                TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, planObj.getPlanIndex());
                logger_.debug("Tags and tokens entry deleted successfully for plan::" + planObj.getPlanName());
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(planObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken").toString());
                logger_.debug("Tags and tokens entry updated successfully for plan::" + planObj.getPlanName());
            }
            // Handle location mappings if productLocations parameter exists
            if (ctx.containsKey("productLocations") && ctx.getValue("productLocations") != null)
            {
                LocationPlanMappingLocalServiceUtil.removePlanLocationMapping(planObj.getPlanIndex());
                LocationPlanMappingLocalServiceUtil.createPlanLocationMapping(planObj.getPlanIndex(),
                        String.valueOf(ctx.getValue("productLocations")));
            }
            // Handle affiliate mappings if productAffiliates parameter exists
            if (ctx.containsKey("productAffiliates") && ctx.getValue("productAffiliates") != null)
            {
                AffiliatePlanLocalServiceUtil.removeAffiliatePlanMapping(planObj.getPlanIndex());
                AffiliatePlanLocalServiceUtil.createAffiliatePlanMaping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productAffiliates")));
            }
            return delegateResponse;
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
