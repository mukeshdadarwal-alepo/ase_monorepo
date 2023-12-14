/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the plan service options local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.PlanServiceOptionsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PlanServiceOptions", service = AopService.class)
public class PlanServiceOptionsLocalServiceImpl extends PlanServiceOptionsLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(PlanServiceOptionsLocalServiceImpl.class);


    /*
     * Checks whether the plan service options contains service associated with it.
     * 
     * @see
     * com.alepo.product.ase.service.PlanServiceOptionsLocalService#isServiceAssociated
     * (long)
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


    /*
     * Deletes the plan service options.
     * 
     * @see com.alepo.product.ase.service.base.PlanServiceOptionsLocalServiceBaseImpl#
     * deletePlanServiceOptions(com.alepo.product.ase.model.PlanServiceOptions)
     */
    @Override
    public PlanServiceOptions deletePlanServiceOptions(PlanServiceOptions planServiceOptions) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("planServiceOptions", "", planServiceOptions);
        return super.deletePlanServiceOptions(planServiceOptions);
    }


    /*
     * Creates the service option associated with plan.
     * 
     * @see com.alepo.product.ase.service.PlanServiceOptionsLocalService#
     * createServiceOptionAssociationWithPlan(long,
     * com.alepo.product.ase.model.ServiceOptions)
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
     * Returns the plan service option entity based on plan index, service index and
     * service option index.
     * 
     * @throws NoSuchPlanServiceOptionsException
     */
    public PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return planServiceOptionsPersistence.findByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the plan service option entity based on service option index.
     * 
     * @throws NoSuchPlanServiceOptionsException
     */
    public List<PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return planServiceOptionsPersistence.findByServiceOption(serviceOptionIndex);
    }


    /**
     * Returns the plan service option entity based on plan index
     * 
     * @throws NoSuchPlanServiceOptionsException
     */
    public List<PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex) throws SystemException, NoSuchPlanServiceOptionsException
    {
        return (List<PlanServiceOptions>) this.planServiceOptionsPersistence.findByPlanServiceOptionsByPlan(planIndex);
    }


    /**
     * clone existing PlanServiceOption from existing ServiceOption to new ServiceOption
     */
    public void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, AlepoRollBackException
    {
        List<PlanServiceOptions> planServiceOptionsFees = planServiceOptionsPersistence.findByServiceOption(Long.valueOf(oldServiceOptionIndex));
        for (PlanServiceOptions planServiceOptionsFee : planServiceOptionsFees)
        {
            PlanServiceOptions clonePlanServiceOptionsFee = (PlanServiceOptions) planServiceOptionsFee.clone();
            clonePlanServiceOptionsFee.setPlanServiceOptionIndex(Long.valueOf(CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName())));
            clonePlanServiceOptionsFee.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(clonePlanServiceOptionsFee);
        }
    }
}