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

import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanContractMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ContractLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the contract local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ContractLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ContractLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Contract", service = AopService.class)
public class ContractLocalServiceImpl extends ContractLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(ContractLocalServiceImpl.class);


    /**
     * Returns the contract object based on contract name.
     * 
     * @param name
     * @return
     * @throws SystemException
     */
    public Contract findByName(String name) throws SystemException
    {
        return this.contractPersistence.fetchByName(name);
    }


    /**
     * This method return the contract list which is associated with service option. But
     * Service option must be associated with any plan otherwise this method return null.
     * 
     * @param serviceOptionIndex
     * @return list
     * @throws SystemException
     */
    public List<Contract> getContractsByServiceOptionPlan(long serviceOptionIndex) throws SystemException
    {
        List<Contract> contractList = null;
        List<PlanServiceOptions> planObjectList = null;
        List<PlanContractMapping> planContractObjectList = null;
        try
        {
            planObjectList = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptionsByServiceOption(serviceOptionIndex);
        }
        catch (NoSuchPlanServiceOptionsException e)
        {
            logger.error("No Such Plan and service option mapping.");
        }
        if (null != planObjectList && CollectionUtils.isNotEmpty(planObjectList))
        {
            Set<Long> planSet = planObjectList.stream().map(PlanServiceOptions::getPlanIndex).collect(Collectors.toSet());
            DynamicQuery queryPlanContractMapping = PlanContractMappingLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("planIndex").in(planSet));
            planContractObjectList = (List) PlanContractMappingLocalServiceUtil.dynamicQuery(queryPlanContractMapping);
            if (null != planContractObjectList && CollectionUtils.isNotEmpty(planContractObjectList))
            {
                Set<Long> contractSet = planContractObjectList.stream().map(PlanContractMapping::getContractIndex).collect(Collectors.toSet());
                DynamicQuery queryContract = ContractLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("contractIndex").in(contractSet));
                contractList = (List) ContractLocalServiceUtil.dynamicQuery(queryContract);
            }
        }
        logger.debug("Plan Contract list : " + contractList);
        return contractList;
    }


    public List<Contract> getContractsByName(String name) throws SystemException
    {
        List<Contract> contractList = null;
        DynamicQuery contract = ContractLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        contractList = (List) ContractLocalServiceUtil.dynamicQuery(contract);
        logger.debug("Contract list : " + contractList);
        return contractList;
    }
}