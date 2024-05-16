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

import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.service.base.AppliedEscalationRuleLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the applied escalation rule local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRuleLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.AppliedEscalationRule", service = AopService.class)
public class AppliedEscalationRuleLocalServiceImpl extends AppliedEscalationRuleLocalServiceBaseImpl
{

    public List<AppliedEscalationRule> findByTroubleTicket(long troubleTicketIndex) throws SystemException
    {
        return this.appliedEscalationRulePersistence.findByEscalationByTroubleTicket(troubleTicketIndex);
    }


    public int getAppliedEscalationRuleCount(long troubleTicketIndex)
    {
        int count = 0;
        try
        {
            List<AppliedEscalationRule> list = findByTroubleTicket(troubleTicketIndex);
            if (list != null && !list.isEmpty())
            {
                count = list.size();
            }
            return count;
        }
        catch (SystemException e)
        {
            count = 0;
        }
        return count;
    }
}
