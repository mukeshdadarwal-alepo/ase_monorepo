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
import com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.DiscountPoliciesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the discount policies local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.DiscountPoliciesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPoliciesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.DiscountPolicies", service = AopService.class)
public class DiscountPoliciesLocalServiceImpl extends DiscountPoliciesLocalServiceBaseImpl
{

    /** The Constant REFERRAL. */
    public static final int REFERRAL = 1;
    /** The Constant FLAT. */
    public static final int FLAT = 0;


    /**
     * Checks whether the given discount policy index is of same type (discount type means
     * REFERRAL or FLAT). Returns true if discount policy index is of same type else
     * returns false.
     * 
     * @param discountPolicyIndex the discount policy index
     * @return true or false
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public boolean isDuplicateDiscoutType(String discountPolicyIndex) throws NumberFormatException, SystemException
    {
        String[] dPolicyIndex = discountPolicyIndex.split(",");
        int referralTypeCount = 0;
        int flatTypeCount = 0;
        for (String index : dPolicyIndex)
        {
            int type = 0;
            try
            {
                type = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index)).getType();
            }
            catch (PortalException ex)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_FAILED_TO_ASSOCIATE_DISCOUNT_POLICY);
            }
            if (type == REFERRAL)
            {
                referralTypeCount++;
            }
            else if (type == FLAT)
            {
                flatTypeCount++;
            }
        }
        if (referralTypeCount > 1 || flatTypeCount > 1)
        {
            return true;
        }
        return false;
    }


    /*
     * Adds the discount policies.
     * 
     * @see com.alepo.product.ase.service.base.DiscountPoliciesLocalServiceBaseImpl#
     * addDiscountPolicies(com.alepo.product.ase.model.DiscountPolicies)
     */
    @Override
    public DiscountPolicies addDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException
    {
        DiscountPolicies addDiscountPolicies = super.addDiscountPolicies(discountPolicies);
        return getDiscountPolicies(addDiscountPolicies.getDiscountPolicyName());
    }


    /*
     * Returns the discount policies.
     * 
     * @see
     * com.alepo.product.ase.service.DiscountPoliciesLocalService#getDiscountPolicies(
     * java.lang.String)
     */
    public DiscountPolicies getDiscountPolicies(String discountPolicyName) throws SystemException
    {
        try
        {
            DynamicQuery query = DiscountPoliciesLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("discountPolicyName").eq(discountPolicyName));
            return (DiscountPolicies) DiscountPoliciesLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /*
     * Deletes the discount policies.
     * 
     * @see com.alepo.product.ase.service.base.DiscountPoliciesLocalServiceBaseImpl#
     * deleteDiscountPolicies(com.alepo.product.ase.model.DiscountPolicies)
     */
    @Override
    public DiscountPolicies deleteDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("discountPolicies", discountPolicies.getDiscountPolicyName(), discountPolicies);
        return super.deleteDiscountPolicies(discountPolicies);
    }


    /**
     * Returns the active discount policies. If no active discount policy is available,
     * returns the empty list
     * 
     * @return active discount policies list
     * @throws SystemException
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<DiscountPolicies> getActiveDiscountPolicies() throws SystemException
    {
        DynamicQuery query = DiscountPoliciesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("active").eq(true))
                .addOrder(OrderFactoryUtil.asc("discountPolicyName"));
        return (List) DiscountPoliciesLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Check given disount policy has advance payment promotion type
     * 
     * @param discountPolicyIndex the discount policy index
     * @return true or false
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public boolean isAdvancePaymentPromotionType(long discountPolicyIndex) throws PortalException, SystemException
    {
        DiscountPolicies discountPolicy = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(discountPolicyIndex);
        if (discountPolicy.getType() == 3)
        {
            return true;
        }
        return false;
    }


    public DiscountPolicies getDiscountPoliciesByNoOfRentals(int noOfRentals) throws SystemException
    {
        try
        {
            return this.discountPoliciesPersistence.findBydiscountPoliciesByNoOfRentals(noOfRentals);
        }
        catch (NoSuchDiscountPoliciesException e)
        {
            return null;
        }
    }
}