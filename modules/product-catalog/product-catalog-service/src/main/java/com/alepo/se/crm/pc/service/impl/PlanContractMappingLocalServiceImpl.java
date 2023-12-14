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

import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.PlanContractMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the plan contract mapping local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.PlanContractMappingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMappingLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PlanContractMapping", service = AopService.class)
public class PlanContractMappingLocalServiceImpl extends PlanContractMappingLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(PlanContractMappingLocalServiceImpl.class);


    public List<PlanContractMapping> findByPlan(long planIndex) throws SystemException
    {
        return this.planContractMappingPersistence.findByPlanContracts(planIndex);
    }


    public List<Contract> getContractsByPlan(long planIndex)
    {
        List<Contract> listContract = null;
        List<PlanContractMapping> findByPlanList;
        try
        {
            findByPlanList = findByPlan(planIndex);
            if (findByPlanList != null && !findByPlanList.isEmpty())
            {
                logger.debug("List found plan are accociated with contract");
                listContract = new ArrayList<Contract>();
                for (PlanContractMapping obj : findByPlanList)
                    listContract.add(ContractLocalServiceUtil.getContract(obj.getContractIndex()));
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.debug("No contract found with this planindex : " + planIndex);
            logger.error(e.getMessage());
        }
        return listContract;
    }


    public PlanContractMapping createContractAssociationWithPlan(long planIndex, Contract contractObj) throws SystemException
    {
        PlanContractMapping planContractMappingObj = createPlanContractMapping(
                CounterLocalServiceUtil.increment(PlanContractMapping.class.getName()));
        planContractMappingObj.setPlanIndex(planIndex);
        planContractMappingObj.setContractIndex(contractObj.getContractIndex());
        return super.addPlanContractMapping(planContractMappingObj);
    }
}