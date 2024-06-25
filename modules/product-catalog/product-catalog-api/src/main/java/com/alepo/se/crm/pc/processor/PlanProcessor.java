/*
 * Alepo Copyright
 */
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
 * The class PlanProcessor instantiate a new plan processor and adds/updates the plans,
 * tags and tokens.
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanProcessor extends GenericEntityProcessor
{

    /**
     * Instantiates a new plan processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public PlanProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Adds the plan, tags and tokens respectively.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return delegateResponse
     * @throws AlepoCustomException the alepo custom exception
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
     * Updates the plan, tags and tokens respectively.
     *
     * @param ctx the ctx
     * @param entityClass the entity class
     * @return delegateResponse
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = updateData(ctx, entityClass);
            Plan planObj = PlanLocalServiceUtil.getPlan(ctx.getValue("planName").toString());
            // deleteing existing tags and tokens for plan
            TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, planObj.getPlanIndex());
            logger_.debug("Tags and tokens entry deleted successfully for plan::" + planObj.getPlanName());
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(planObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken").toString());
            logger_.debug("Tags and tokens entry updated successfully for plan::" + planObj.getPlanName());
            LocationPlanMappingLocalServiceUtil.removePlanLocationMapping(planObj.getPlanIndex());
            LocationPlanMappingLocalServiceUtil.createPlanLocationMapping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productLocations")));
            AffiliatePlanLocalServiceUtil.removeAffiliatePlanMapping(planObj.getPlanIndex());
            AffiliatePlanLocalServiceUtil.createAffiliatePlanMaping(planObj.getPlanIndex(), (String) ctx.getValue("productAffiliates"));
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
