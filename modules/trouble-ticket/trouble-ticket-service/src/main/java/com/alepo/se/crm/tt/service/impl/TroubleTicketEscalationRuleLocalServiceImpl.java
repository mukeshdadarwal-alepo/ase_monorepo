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
package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleImpl;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketEscalationRuleLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.SystemException;


/**
 * The implementation of the trouble ticket escalation rule local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRuleLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTicketEscalationRule", service = AopService.class)
public class TroubleTicketEscalationRuleLocalServiceImpl extends TroubleTicketEscalationRuleLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(TroubleTicketEscalationRuleImpl.class);


    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return this.troubleTicketEscalationRulePersistence.findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    /**
     * 
     * @return Escalation rule with combination of Category & Sub category and Category &
     *         any.
     * @throws SystemException
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @Override
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(TroubleTicketEscalationRule.class)
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        return troubleTicketEscalationRuleList;
    }


    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(TroubleTickets ticket, long categoryIndex,
            long subCategoryIndex)
    {
        boolean ttAssignedToAffiliate = ticket.getAssignedAffiliateIndex() > 0;
        logger.info("ticket Assigned To Affiliate : " + ttAssignedToAffiliate);
        List<TroubleTicketEscalationRule> listOfEscalationRule = null;
        try
        {
            if (ttAssignedToAffiliate)
            {
                listOfEscalationRule = getEscalationRuleByCategoryAndSubCategoryForAffiliate(categoryIndex, subCategoryIndex);
            }
            else
            {
                listOfEscalationRule = getEscalationRuleByCategoryAndSubCategoryForDepartment(categoryIndex, subCategoryIndex);
            }
        }
        catch (SystemException e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
        return listOfEscalationRule;
    }


    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForDepartment(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(TroubleTicketEscalationRule.class)
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)))
                .add(PropertyFactoryUtil.forName("assignedTo").eq(false));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        logger.info(" trouble Ticket Escalation Rule For Department : " + troubleTicketEscalationRuleList);
        return troubleTicketEscalationRuleList;
    }


    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForAffiliate(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(TroubleTicketEscalationRule.class)
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)))
                .add(PropertyFactoryUtil.forName("assignedTo").eq(true));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        logger.info(" trouble Ticket Escalation Rule List for Affiliate : " + troubleTicketEscalationRuleList);
        return troubleTicketEscalationRuleList;
    }
}
