package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.service.base.TicketAttachmentsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the local service for managing TicketAttachments.
 *
 * This service handles business logic associated with ticket attachments, such as
 * retrieval, storage, and deletion of attachment records for tickets in the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TicketAttachments", service = AopService.class)
public class TicketAttachmentsLocalServiceImpl extends TicketAttachmentsLocalServiceBaseImpl
{

    protected static final Log logger = LogFactoryUtil.getLog(TicketAttachmentsLocalServiceImpl.class);


    /**
     * Retrieves a list of TicketAttachments associated with a given ticket index.
     *
     * @param ticketIndex The index of the ticket for which attachments are to be
     *            retrieved.
     * @return A list of TicketAttachments corresponding to the specified ticket index.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<TicketAttachments> getTicketAttachmentsByTicketIndex(long ticketIndex) throws SystemException
    {
        return this.ticketAttachmentsPersistence.findByTicketAttachmentsByTicketIndex(ticketIndex, CompanyThreadLocal.getCompanyId());
    }
}
