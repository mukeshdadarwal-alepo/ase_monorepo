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
package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.RatePlanLocalServiceBaseImpl;
import com.alepo.se.crm.rc.utils.RatingChargingUtils;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the rate plan local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.rc.service.RatePlanLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.RatePlan", service = AopService.class)
public class RatePlanLocalServiceImpl extends RatePlanLocalServiceBaseImpl
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.RatePlanLocalServiceBaseImpl#addRatePlan(com.
     * alepo.product.ase.model.RatePlan)
     */
    @Override
    public RatePlan addRatePlan(RatePlan ratePlan) throws SystemException
    {
        RatePlan ratePlanObj = convertQuataValues(ratePlan);
        processUniqueChecksOnTieredTariffPolicy("AddRatePlan", ratePlanObj.getName(), ratePlanObj.getServiceIdentifier(),
                ratePlanObj.getRatingGroupIdentifier());
        RatePlan ratePlanNewObj = super.addRatePlan(ratePlan);
        return getRatePlan(ratePlanNewObj.getName());
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.RatePlanLocalServiceBaseImpl#updateRatePlan(com.
     * alepo.product.ase.model.RatePlan)
     */
    @Override
    public RatePlan updateRatePlan(RatePlan ratePlan) throws SystemException
    {
        RatePlan ratePlanObj = convertQuataValues(ratePlan);
        processUniqueChecksOnTieredTariffPolicy("UpdateRatePlan", ratePlanObj.getName(), ratePlanObj.getServiceIdentifier(),
                ratePlanObj.getRatingGroupIdentifier());
        return super.updateRatePlan(ratePlanObj);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.RatePlanLocalService#getRatePlan(java.lang.String)
     */
    public RatePlan getRatePlan(String name) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        List<RatePlan> ratePlan = (List) RatePlanLocalServiceUtil.dynamicQuery(query);
        if (ratePlan.size() > 0)
        {
            return ratePlan.get(0);
        }
        else
        {
            return null;
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.RatePlanLocalServiceBaseImpl#deleteRatePlan(com.
     * alepo.product.ase.model.RatePlan)
     */
    @Override
    public RatePlan deleteRatePlan(RatePlan ratePlan) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("ratePlan", ratePlan.getName(), ratePlan);
        RatingChargingUtils.validateServiceOptionDependencies(ratePlan.getName());
        return super.deleteRatePlan(ratePlan);
    }


    /**
     * Converts the rate plan quota value.
     *
     * @param ratePlan the rate plan
     * @return the rate plan
     */
    private RatePlan convertQuataValues(RatePlan ratePlan)
    {
        double quota = 0;
        int quotaUnit;
        if (ratePlan.getQuota() != 0)
        {
            quotaUnit = ratePlan.getQuotaUnit();
            quota = ratePlan.getQuota();
            quota = RatingChargingUtils.convertQuota(quota, quotaUnit);
        }
        ratePlan.setQuota(quota);
        double quotaThreshold = 0;
        int quotaThresholdUnit;
        if (ratePlan.getQuotaThreshold() != 0)
        {
            quotaThresholdUnit = ratePlan.getQuotaThresholdUnit();
            quotaThreshold = ratePlan.getQuotaThreshold();
            quotaThreshold = RatingChargingUtils.convertQuota(quotaThreshold, quotaThresholdUnit);
        }
        ratePlan.setQuotaThreshold(quotaThreshold);
        return ratePlan;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.RatePlanLocalService#getRatePlanByServiceIdentifier(
     * int)
     */
    public List<RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
        return (List) RatePlanLocalServiceUtil.dynamicQuery(query);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.RatePlanLocalService#
     * getRatePlanByRatingGroupIdentifier(int)
     */
    public List<RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("ratingGroupIdentifier").eq(ratingGroupIdentifier));
        return (List) RatePlanLocalServiceUtil.dynamicQuery(query);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.RatePlanLocalService#
     * getRatePlanByRatingGroupIdentifier(int)
     */
    public RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier) throws SystemException
    {
        return this.ratePlanPersistence.fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier);
    }


    /**
     * Processes the unique checks on tiered tariff policy.
     *
     * @param operationName the operation name
     * @param name the name
     * @param serviceIdentifier the service identifier
     * @param ratingGroupIdentifier the rating group identifier
     * @throws AlepoRollBackException the alepo roll back exception
     */
    private void processUniqueChecksOnTieredTariffPolicy(String operationName, String name, Integer serviceIdentifier, Integer ratingGroupIdentifier)
            throws AlepoRollBackException
    {
        TieredTariffPolicy tieredTariffPolicyObj = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(name);
        if (null != tieredTariffPolicyObj && name.equalsIgnoreCase(tieredTariffPolicyObj.getName()))
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_NAME_IN_TIEREDTARIFF_POLICY);
        }
        List<TieredTariffPolicy> tieredTariffPolicyList = null;
        try
        {
            if (null != serviceIdentifier)
            {
                tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_RATE_PLAN, nfe);
        }
        catch (SystemException se)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        tieredTariffPolicyList = null;
        try
        {
            if (null != ratingGroupIdentifier)
            {
                tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        catch (SystemException se)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
    }
}
