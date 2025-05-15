package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.PlanServiceOptionsLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing plan service options. This class
 * implements the business logic for creating, retrieving, updating, and deleting the
 * associations between plans and service options.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PlanServiceOptions", service = AopService.class)
public class PlanServiceOptionsLocalServiceImpl extends PlanServiceOptionsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PlanServiceOptionsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(PlanServiceOptionsLocalServiceImpl.class);


    /**
     * Checks if a service is associated with any plan service options. This method is
     * used to determine whether a particular service is currently in use within any plan,
     * which is useful for validation before service modifications or deletions.
     *
     * @param serviceIndex The index of the service to check for associations.
     * @return True if the service is associated with any plan service options, false
     *         otherwise.
     * @throws SystemException If there is a system-level error during the check.
     *
     * @AIGeneratedComment.
     */
    public boolean isServiceAssociated(long serviceIndex) throws SystemException
    {
        List<Object> serviceAccountList = PlanServiceOptionsLocalServiceUtil.dynamicQuery(
                PlanServiceOptionsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceIndex)));
        if (serviceAccountList.size() == 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Deletes an existing plan service options association from the database. This method
     * is used to remove the linkage between a plan and service options, which may be
     * necessary when a service option is no longer offered or a plan is being
     * decommissioned.
     *
     * @param planServiceOptions The PlanServiceOptions object representing the
     *            association to delete.
     * @return The deleted PlanServiceOptions object.
     * @throws SystemException If there is a system-level error during the delete
     *             operation.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    @Override
    public PlanServiceOptions deletePlanServiceOptions(PlanServiceOptions planServiceOptions) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("planServiceOptions", "", planServiceOptions);
        return super.deletePlanServiceOptions(planServiceOptions);
    }


    /**
     * Creates an association between a plan and a service option. This method facilitates
     * the linking of a specific service option to a plan, which is a common operation
     * during plan setup and modification.
     *
     * @param planIndex The index of the plan to which the service option will be
     *            associated.
     * @param serviceOption The ServiceOptions object representing the service option to
     *            be associated.
     * @return The created PlanServiceOptions object representing the new association.
     *
     * @AIGeneratedComment.
     */
    public PlanServiceOptions createServiceOptionAssociationWithPlan(long planIndex, ServiceOptions serviceOption)
            throws SystemException, AlepoRollBackException
    {
        PlanServiceOptions planServiceOption = createPlanServiceOptions(CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName()));
        planServiceOption.setPlanIndex(planIndex);
        planServiceOption.setServiceIndex(serviceOption.getServiceIndex());
        planServiceOption.setServiceOptionIndex(serviceOption.getServiceOptionIndex());
        return super.addPlanServiceOptions(planServiceOption);
    }


    /**
     * Adds a new plan service options association to the database. This method is used to
     * create a new linkage between a plan and service options, which is essential for
     * configuring plan offerings.
     *
     * @param planServiceOptions The PlanServiceOptions object containing the association
     *            details to add.
     * @return The newly created PlanServiceOptions object with a generated identifier.
     * @throws SystemException If there is a system-level error during the add operation.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public PlanServiceOptions addPlanServiceOptions(PlanServiceOptions planServiceOptions) throws SystemException, AlepoRollBackException
    {
        planServiceOptions.setNew(true);
        try
        {
            PlanServiceOptions planServiceOptionsObj = getPlanServiceOptions(planServiceOptions.getPlanIndex(), planServiceOptions.getServiceIndex(),
                    planServiceOptions.getServiceOptionIndex());
            if (planServiceOptionsObj != null)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLICATE_ENTRY);
            }
        }
        catch (NoSuchPlanServiceOptionsException e)
        {
            logger.error("No PlanServiceOptions found");
        }
        return planServiceOptionsPersistence.update(planServiceOptions);
    }


    /**
     * Retrieves a specific plan service option using plan index, service index, and
     * service option index. This method allows for precise retrieval of a plan service
     * option, which is useful when editing or viewing detailed information about a plan's
     * service option.
     *
     * @param planIndex The index of the plan to which the service option is associated.
     * @param serviceIndex The index of the service within the plan.
     * @param serviceOptionIndex The index of the service option to be retrieved.
     * @return The PlanServiceOptions object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return planServiceOptionsPersistence.findByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of plan service options for a specific service option index. This
     * method is primarily used to obtain all plans that include a particular service
     * option, which can be useful in plan management and reporting.
     *
     * @param serviceOptionIndex The index of the service option for which plans are to be
     *            retrieved.
     * @return A list of PlanServiceOptions that include the specified service option
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return planServiceOptionsPersistence.findByServiceOption(serviceOptionIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of plan service options associated with a given plan index. This
     * method is used to fetch all service options linked to a specific plan, which could
     * be used for displaying or editing plan details.
     *
     * @param planIndex The index of the plan for which service options are to be
     *            retrieved.
     * @return A list of PlanServiceOptions associated with the specified plan index.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     * @throws NoSuchPlanServiceOptionsException If no service options are found for the
     *             given plan index.
     *
     * @AIGeneratedComment.
     */
    public List<PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex) throws SystemException, NoSuchPlanServiceOptionsException
    {
        return (List<PlanServiceOptions>) this.planServiceOptionsPersistence.findByPlanServiceOptionsByPlan(planIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Clones the plan service option from an old service option index to a new service
     * option index. This method is used to duplicate the configuration of a plan service
     * option for a different service option.
     *
     * @param oldServiceOptionIndex The index of the existing service option to clone
     *            from.
     * @param newServiceOptionIndex The index where the new cloned service option will be
     *            created.
     * @throws SystemException If there is a system-level error during the clone
     *             operation.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, AlepoRollBackException
    {
        List<PlanServiceOptions> planServiceOptionsFees = planServiceOptionsPersistence.findByServiceOption(Long.valueOf(oldServiceOptionIndex),
                CompanyThreadLocal.getCompanyId());
        for (PlanServiceOptions planServiceOptionsFee : planServiceOptionsFees)
        {
            PlanServiceOptions clonePlanServiceOptionsFee = (PlanServiceOptions) planServiceOptionsFee.clone();
            clonePlanServiceOptionsFee.setPlanServiceOptionIndex(Long.valueOf(CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName())));
            clonePlanServiceOptionsFee.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(clonePlanServiceOptionsFee);
        }
    }
}
