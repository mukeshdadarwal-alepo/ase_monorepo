package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.service.base.EscalationJobLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing EscalationJob entities.
 *
 * This class implements the business logic for creating, retrieving, updating, and
 * deleting EscalationJob entities. It extends the base service implementation to use the
 * underlying persistence mechanisms provided by the EscalationJobLocalServiceBaseImpl.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.EscalationJob", service = AopService.class)
public class EscalationJobLocalServiceImpl extends EscalationJobLocalServiceBaseImpl
{

    /**
     * Retrieves the EscalationJob associated with the given trouble ticket index.
     *
     * @param troubleTicketIndex The index of the trouble ticket.
     * @return The EscalationJob corresponding to the specified trouble ticket index.
     * @throws NoSuchEscalationJobException if no EscalationJob is found for the given
     *             index.
     * @throws SystemException if a system-level error occurs during the operation.
     *
     * @AIGeneratedComment.
     */
    public EscalationJob findByTrroubleTicket(long troubleTicketIndex) throws NoSuchEscalationJobException, SystemException
    {
        return this.escalationJobPersistence.findByEscalationJobByTroubleTicket(troubleTicketIndex, CompanyThreadLocal.getCompanyId());
    }
}
