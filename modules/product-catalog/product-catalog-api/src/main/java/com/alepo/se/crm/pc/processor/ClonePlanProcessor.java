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


/**
 * The ClonePlanProcessor class handles the cloning of plan objects within a system.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic to clone plans, including their associated mappings, service options, and other
 * related data. It is designed to handle complex cloning operations that may involve
 * multiple steps and validation checks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ClonePlanProcessor extends RequestProcessorAbstract
{

    /**
     * Utility class instance for CRUD operations. This instance provides access to common
     * create, read, update, and delete operations that are used throughout the
     * ClonePlanProcessor.
     *
     * @AIGeneratedComment.
     */
    private CRUDUtil crudUtil = new CRUDUtil();


    /**
     * Constructor for ClonePlanProcessor. Initializes the processor and may throw a
     * custom exception if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ClonePlanProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request within a given delegate context. This method is the entry point
     * for handling requests in the ClonePlanProcessor, where it interprets the context
     * and delegates to specific processing methods.
     *
     * @param ctx The delegate context containing the request details.
     * @return A response object encapsulating the outcome of the request processing.
     *
     * @AIGeneratedComment.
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
     * Creates a clone of an existing plan with a new name. This method utilizes the
     * provided DelegateContext to perform the cloning operation, resulting in a new plan
     * object that is a duplicate of the oldPlanObj with the specified newPlanName.
     *
     * @param newPlanName The name for the cloned plan.
     * @param oldPlanObj The original plan object to be cloned.
     * @param ctx The delegate context to perform the cloning within.
     * @return The newly cloned Plan object.
     *
     * @AIGeneratedComment.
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
     * Clones the service options associated with a plan. This method duplicates the
     * service options of the plan identified by planIndexForClone, ensuring proper
     * exception handling for system and portal errors, as well as rollbacks in case of
     * failures.
     *
     * @param planObj The plan object to clone service options from.
     * @param planIndexForClone The index of the plan used as a template for cloning.
     * @throws SystemException if a system error occurs during the cloning process.
     * @throws PortalException if a portal error occurs during the cloning process.
     * @throws AlepoRollBackException if the cloning process must be rolled back due to an
     *             error.
     *
     * @AIGeneratedComment.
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
     * Clones affiliate plan associations for a given plan. This method creates duplicates
     * of the affiliate plan associations of the specified plan, referred to by
     * planIndexForClone, while managing exceptions that may occur during the process.
     *
     * @param planObj The plan object whose affiliate plans are to be cloned.
     * @param planIndexForClone The index of the original plan to clone the affiliate
     *            plans from.
     * @throws SystemException if there is a system-level issue during cloning.
     * @throws PortalException if there is a portal-level issue during cloning.
     * @throws AlepoRollBackException if a rollback is necessary due to an error.
     *
     * @AIGeneratedComment.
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
     * Clones the location-plan mapping for a given plan. This method is responsible for
     * duplicating the associations between locations and the specified plan, identified
     * by planIndexForClone, while ensuring that system and portal exceptions are properly
     * handled.
     *
     * @param planObj The plan object whose location-plan mapping needs to be cloned.
     * @param planIndexForClone The index of the plan to be used as a reference for
     *            cloning.
     * @throws SystemException if a system-level error occurs.
     * @throws PortalException if a portal-level error occurs.
     * @throws AlepoRollBackException if the operation needs to be rolled back due to an
     *             error.
     *
     * @AIGeneratedComment.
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


    /**
     * Validates the uniqueness of a column within a context. This method checks if the
     * data in the specified uniqueColumn already exists within the context provided by
     * ctx. If the uniqueness constraint is violated, it throws an exception.
     *
     * @param ctx The delegate context in which the uniqueness should be checked.
     * @param uniqueColumn The name of the column to check for uniqueness.
     * @throws Exception if the uniqueness check fails or other errors occur.
     *
     * @AIGeneratedComment.
     */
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
