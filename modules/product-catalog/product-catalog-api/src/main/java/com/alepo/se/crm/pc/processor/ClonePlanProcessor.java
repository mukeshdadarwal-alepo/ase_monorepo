package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.AffiliatePlan;
import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.CRUDOperationVO;
import com.alepo.se.workflow.helper.CRUDUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.GenericEntityHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.SimpleDateFormat;
import java.util.List;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class ClonePlanProcessor extends RequestProcessorAbstract
{

    private CRUDUtil crudUtil = new CRUDUtil();


    /**
     * Instantiates a new adds the ClonePlanProcessor processor.
     * 
     * @throws AlepoCustomException the exception
     */
    public ClonePlanProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * 
     * The processRequest method clones the plan record and persist it to database.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SUCCESS);
        long planIndexForClone = Long.parseLong(ctx.getStringValue("planIndexForClone"));
        String newPlanName = ctx.getStringValue("planName");
        try
        {
            Plan oldPlanObject = PlanLocalServiceUtil.getPlan(planIndexForClone);
            processUniqueCheck(ctx, "planName");
            ctx.setValue("oldObject", oldPlanObject);
            Plan newPlanObj = addClonedPlan(newPlanName, oldPlanObject, ctx);
            response.setValue("entity", newPlanObj);
            ctx.setValue("newObject", newPlanObj);
            if (ctx.containsKey("tagToken"))
            {
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(newPlanObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken").toString());
            }
            clonePlanServiceOptions(newPlanObj, planIndexForClone);
            cloneAffiliatePlans(newPlanObj, planIndexForClone);
            cloneLocationPlanMapping(newPlanObj, planIndexForClone);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_PLAN, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_PLAN, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_PLAN, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PLAN_NAME_ALREADY_EXIST, e.getMessage());
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_PLAN, e.getMessage());
        }
        return response;
    }


    /**
     * 
     * The addClonedPlan method adds the plan record and persist it to database.
     * 
     * @param Plan and PlanIndex
     */
    public Plan addClonedPlan(String newPlanName, Plan oldPlanObj, DelegateContext ctx)
            throws SystemException, AlepoRollBackException, NoSuchPlanException
    {
        Plan clonePlan = (Plan) oldPlanObj.clone();
        clonePlan.setPlanName(newPlanName);
        clonePlan.setPlanIndex(CounterLocalServiceUtil.increment(Plan.class.getName()));
        clonePlan.setBillingPolicyIndex(oldPlanObj.getBillingPolicyIndex());
        clonePlan.setDescription(oldPlanObj.getDescription());
        clonePlan.setActive(oldPlanObj.getActive());
        clonePlan.setAutoApprove(oldPlanObj.getAutoApprove());
        clonePlan.setCustomInfo1(oldPlanObj.getCustomInfo1());
        clonePlan.setCustomInfo2(oldPlanObj.getCustomInfo2());
        clonePlan.setCustomInfo3(oldPlanObj.getCustomInfo3());
        clonePlan.setCustomInfo4(oldPlanObj.getCustomInfo4());
        clonePlan.setAllowedRoles(oldPlanObj.getAllowedRoles());
        if (!ctx.getStringValue("startDate").isEmpty())
        {
            clonePlan.setStartDate(GetterUtil.getDate(oldPlanObj.getStartDate().toString(), new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss")));
        }
        if (!ctx.getStringValue("endDate").isEmpty())
        {
            clonePlan.setEndDate(GetterUtil.getDate(oldPlanObj.getEndDate().toString(), new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss")));
        }
        clonePlan.setAvailableOnDays(oldPlanObj.getAvailableOnDays());
        logger_.info("Plan cloned successfully.");
        return PlanLocalServiceUtil.addPlan(clonePlan);
    }


    /**
     * 
     * The clonePlanServiceOptions method adds the PlanServiceOptions record and persist
     * it to database.
     * 
     * @param Plan and PlanIndex
     */
    private void clonePlanServiceOptions(Plan planObj, long planIndexForClone) throws SystemException, PortalException, AlepoRollBackException
    {
        List<PlanServiceOptions> planServiceOptionsList = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptionsListByPlan(planIndexForClone);
        for (PlanServiceOptions PlanServiceOptions : planServiceOptionsList)
        {
            PlanServiceOptions clonedPlanServiceOptions = (PlanServiceOptions) PlanServiceOptions.clone();
            clonedPlanServiceOptions.setPlanIndex(planObj.getPlanIndex());
            clonedPlanServiceOptions.setPlanServiceOptionIndex(CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName()));
            PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(clonedPlanServiceOptions);
            logger_.info("PlanServiceOptions cloned successfully.");
        }
    }


    /**
     * 
     * The cloneAffiliatePlans method adds the AffiliatePlan record and persist it to
     * database.
     * 
     * @param Plan and PlanIndex
     */
    private void cloneAffiliatePlans(Plan planObj, long planIndexForClone) throws SystemException, PortalException, AlepoRollBackException
    {
        List<AffiliatePlan> affiliatePlanList = AffiliatePlanLocalServiceUtil.getAffiliatePlans(planIndexForClone);
        for (AffiliatePlan affiliatePlan : affiliatePlanList)
        {
            AffiliatePlan clonedAffiliatePlan = (AffiliatePlan) affiliatePlan.clone();
            clonedAffiliatePlan.setPlanIndex(planObj.getPlanIndex());
            clonedAffiliatePlan.setAffiliatePlanIndex(CounterLocalServiceUtil.increment(AffiliatePlan.class.getName()));
            AffiliatePlanLocalServiceUtil.addAffiliatePlan(clonedAffiliatePlan);
            logger_.info("AffiliatePlan cloned successfully.");
        }
    }


    /**
     * 
     * The cloneLocationPlanMapping method adds the LocationPlanMapping record and persist
     * it to database.
     * 
     * @param Plan and PlanIndex
     */
    private void cloneLocationPlanMapping(Plan planObj, long planIndexForClone) throws SystemException, PortalException, AlepoRollBackException
    {
        List<LocationPlanMapping> locationPlanMappingList = LocationPlanMappingLocalServiceUtil.getPlanLocationList(planIndexForClone);
        for (LocationPlanMapping locationPlanMapping : locationPlanMappingList)
        {
            LocationPlanMapping clonedLocationPlanMapping = (LocationPlanMapping) locationPlanMapping.clone();
            clonedLocationPlanMapping.setPlanIndex(planObj.getPlanIndex());
            clonedLocationPlanMapping.setLocationPlanMappingIndex(CounterLocalServiceUtil.increment(LocationPlanMapping.class.getName()));
            LocationPlanMappingLocalServiceUtil.addLocationPlanMapping(clonedLocationPlanMapping);
            logger_.info("LocationPlanMapping cloned successfully.");
        }
    }


    private void processUniqueCheck(DelegateContext ctx, String uniqueColumn) throws Exception
    {
        Class<?> entityClass = GenericEntityHelper.validEntityClass("com.alepo.se.crm.pc.model.Plan");
        Object entityImplObject = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entityClass));
        CRUDOperationVO uniqueCheckRequest = new CRUDOperationVO();
        uniqueCheckRequest.setEntity(entityClass);
        uniqueCheckRequest.setOperationCode(ctx.getOperationCode());
        uniqueCheckRequest.setUser(ctx.getUser());
        uniqueCheckRequest.setUniqueCheckColumns(uniqueColumn);
        uniqueCheckRequest.setEntityImplObject(entityImplObject);
        crudUtil.processUniqueCheck(uniqueCheckRequest);
    }
}
