/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.processor.base.RatingErrorKeys;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.TieredTariffPolicyLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the tiered tariff policy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.rc.service.TieredTariffPolicyLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.rc.model.TieredTariffPolicy",
	service = AopService.class
)
public class TieredTariffPolicyLocalServiceImpl
	extends TieredTariffPolicyLocalServiceBaseImpl {

    /**
     * Deletes the tiered tariff policy with given tiered tariff policy object
     * if it's not associated with CUG.
     * 
     * @param tieredTariffPolicy the tiered tariff policy
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public TieredTariffPolicy addTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException, AlepoRollBackException
    {
        processUniqueChecksOnRatePlan("addTieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy.getServiceIdentifier(),
                tieredTariffPolicy.getRatingGroupidentifier());
        TieredTariffPolicy tieredTariffPolicyNewObj = super.addTieredTariffPolicy(tieredTariffPolicy);
        return getTieredTariffPolicy(tieredTariffPolicyNewObj.getName());
    }


    @Override
    public TieredTariffPolicy updateTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException, AlepoRollBackException
    {
        processUniqueChecksOnRatePlan("updateTieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy.getServiceIdentifier(),
                tieredTariffPolicy.getRatingGroupidentifier());
        return super.updateTieredTariffPolicy(tieredTariffPolicy);
    }


    public TieredTariffPolicy deleteTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("tieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy);
        return super.deleteTieredTariffPolicy(tieredTariffPolicy);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.TieredTariffPolicyLocalService#getTieredTariffPolicy
     * (java.lang.String)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public TieredTariffPolicy getTieredTariffPolicy(String name)
    {
        TieredTariffPolicy tieredTariffPolicyObj = null;
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        try
        {
            List<TieredTariffPolicy> list = (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
            if (list != null && !list.isEmpty())
                return (TieredTariffPolicy) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (SystemException e)
        {
            tieredTariffPolicyObj = null;
        }
        return tieredTariffPolicyObj;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.TieredTariffPolicyLocalService#
     * getTieredTariffPolicyByServiceIdentifier(int)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery().add(
                PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
        return (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.TieredTariffPolicyLocalService#
     * getTieredTariffPolicyByRatingGroupIdentifier(int)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery().add(
                PropertyFactoryUtil.forName("ratingGroupidentifier").eq(ratingGroupIdentifier));
        return (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Processes the unique check on rate plan.
     * 
     * @param operationName the operation name
     * @param name the name
     * @param serviceIdentifier the service identifier
     * @param ratingGroupIdentifier the rating group identifier
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    private void processUniqueChecksOnRatePlan(String operationName, String name, Integer serviceIdentifier, Integer ratingGroupIdentifier)
            throws AlepoRollBackException, SystemException
    {
        RatePlan ratePlanObj = null;
        try
        {
            ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(name);
        }
        catch (Exception se)
        {
            ratePlanObj = null;
        }
        if (null != ratePlanObj && name.equalsIgnoreCase(ratePlanObj.getName()))
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_NAME_IN_RATE_PLAN);
        }
        List<RatePlan> ratePlanList = null;
        List<TieredTariffPolicy> tieredTariffPolicyList = null;
        try
        {
            if (null != serviceIdentifier && serviceIdentifier != 0)
            {
                try
                {
                    ratePlanList = RatePlanLocalServiceUtil.getRatePlanByServiceIdentifier(serviceIdentifier);
                    tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
                }
                catch (SystemException se)
                {
                    ratePlanList = null;
                }
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        if (ratePlanList != null && !ratePlanList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null)
        {
            if (operationName.equalsIgnoreCase("updateTieredTariffPolicy") && tieredTariffPolicyList.size() > 1)
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
            else if (operationName.equalsIgnoreCase("addTieredTariffPolicy") && !tieredTariffPolicyList.isEmpty())
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
        }
        ratePlanList = null;
        tieredTariffPolicyList = null;
        try
        {
            if (null != ratingGroupIdentifier && ratingGroupIdentifier != 0)
            {
                try
                {
                    ratePlanList = RatePlanLocalServiceUtil.getRatePlanByRatingGroupIdentifier(ratingGroupIdentifier);
                    tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
                }
                catch (SystemException se)
                {
                    ratePlanList = null;
                }
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        if (ratePlanList != null && !ratePlanList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            if (operationName.equalsIgnoreCase("updateTieredTariffPolicy") && tieredTariffPolicyList.size() > 1)
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
            else if (operationName.equalsIgnoreCase("addTieredTariffPolicy") && !tieredTariffPolicyList.isEmpty())
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
        }
    }
}