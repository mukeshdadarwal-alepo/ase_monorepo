package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.service.base.AppliedEscalationRuleLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing applied escalation rules.
 *
 * This service handles the business logic for operations related to applied escalation
 * rules, such as retrieving and counting rules associated with trouble tickets.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.AppliedEscalationRule", service = AopService.class)
public class AppliedEscalationRuleLocalServiceImpl extends AppliedEscalationRuleLocalServiceBaseImpl
{

    /**
     * Finds all applied escalation rules associated with a specific trouble ticket.
     *
     * @param troubleTicketIndex The index of the trouble ticket whose escalation rules
     *            are to be retrieved.
     * @return A list of AppliedEscalationRule objects associated with the trouble ticket.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<AppliedEscalationRule> findByTroubleTicket(long troubleTicketIndex) throws SystemException
    {
        return this.appliedEscalationRulePersistence.findByEscalationByTroubleTicket(troubleTicketIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the count of applied escalation rules for a given trouble ticket.
     *
     * @param troubleTicketIndex The index of the trouble ticket for which to count the
     *            applied escalation rules.
     * @return The number of applied escalation rules associated with the trouble ticket.
     *
     * @AIGeneratedComment.
     */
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
