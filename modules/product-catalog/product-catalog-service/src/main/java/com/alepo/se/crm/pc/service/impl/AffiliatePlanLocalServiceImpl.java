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

import com.alepo.se.crm.pc.model.AffiliatePlan;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.AffiliatePlanLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the affiliate plan local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.AffiliatePlanLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlanLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.AffiliatePlan", service = AopService.class)
public class AffiliatePlanLocalServiceImpl extends AffiliatePlanLocalServiceBaseImpl
{

    /*
     * Creates the affiliate plan mapping.
     * 
     * @see
     * com.alepo.product.ase.service.AffiliatePlanLocalService#createAffiliatePlanMaping(
     * long, java.lang.String)
     */
    public void createAffiliatePlanMaping(long planIndex, String affiliateIndex) throws SystemException
    {
        if (StringUtils.isNotBlank(affiliateIndex))
        {
            String[] affiliateIndexices = affiliateIndex.split(",");
            for (String affiliateId : affiliateIndexices)
            {
                if ("ALL".equalsIgnoreCase(affiliateId))
                {
                    createMapping("0", planIndex);
                    break;
                }
                else
                {
                    createMapping(affiliateId, planIndex);
                }
            }
        }
    }


    /**
     * Creates the mapping.
     *
     * @param affiliateId the affiliate id
     * @param planIndex the plan index
     * @throws SystemException the system exception
     */
    private void createMapping(String affiliateId, long planIndex) throws SystemException
    {
        AffiliatePlan affiliatePlan = AffiliatePlanLocalServiceUtil.createAffiliatePlan(0L);
        affiliatePlan.setAffiliatePlanIndex(CounterLocalServiceUtil.increment(AffiliatePlan.class.getName()));
        affiliatePlan.setPlanIndex(planIndex);
        affiliatePlan.setAffiliateIndex(Long.parseLong(affiliateId));
        super.addAffiliatePlan(affiliatePlan);
    }


    /*
     * Removes the affiliate plan mapping.
     * 
     * @see
     * com.alepo.product.ase.service.AffiliatePlanLocalService#removeAffiliatePlanMapping(
     * long)
     */
    public void removeAffiliatePlanMapping(long planIndex) throws SystemException
    {
        List<AffiliatePlan> affiliatePlans = getAffiliatePlans(planIndex);
        if (!affiliatePlans.isEmpty())
        {
            for (AffiliatePlan affilaitePlan : affiliatePlans)
            {
                super.deleteAffiliatePlan(affilaitePlan);
            }
        }
    }


    /*
     * Returns the affiliate plan.
     * 
     * @see
     * com.alepo.product.ase.service.AffiliatePlanLocalService#getAffiliatePlans(long)
     */
    public List<AffiliatePlan> getAffiliatePlans(long planIndex) throws SystemException
    {
        return this.affiliatePlanPersistence.findByAffiliatePlans(planIndex);
    }


    /*
     * Returns the affiliate list.
     * 
     * @see com.alepo.product.ase.service.AffiliatePlanLocalService#getAffiliates(long)
     */
    public List<Long> getAffiliates(long planIndex) throws SystemException
    {
        List<Long> affiliateList = new ArrayList<Long>();
        List<AffiliatePlan> affiliatePlans = getAffiliatePlans(planIndex);
        for (AffiliatePlan affilaitePlan : affiliatePlans)
        {
            affiliateList.add(affilaitePlan.getAffiliateIndex());
        }
        return affiliateList;
    }
}