package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.service.TicketAttachmentsLocalService;
import com.alepo.se.crm.tt.service.TicketAttachmentsLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class TicketAttachmentsServiceWrapper extends TicketAttachmentsLocalServiceWrapper
{

    public TicketAttachmentsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TicketAttachmentsLocalService ticketAttachmentsLocalService)
    {
        setWrappedService(ticketAttachmentsLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // Actionable Dynamic Query Methods
    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    // Custom Implementation Methods
    @Override
    public List<TicketAttachments> getTicketAttachmentsByTicketIndex(long ticketIndex) throws SystemException
    {
        return super.getTicketAttachmentsByTicketIndex(ticketIndex);
    }


    // CRUD Operations with Company ID handling
    @Override
    public TicketAttachments addTicketAttachments(TicketAttachments ticketAttachments) throws SystemException
    {
        ticketAttachments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTicketAttachments(ticketAttachments);
    }


    @Override
    public TicketAttachments createTicketAttachments(long attachmentIndex)
    {
        TicketAttachments ticketAttachments = super.createTicketAttachments(attachmentIndex);
        ticketAttachments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ticketAttachments;
    }


    @Override
    public TicketAttachments fetchTicketAttachments(long attachmentIndex)
    {
        TicketAttachments ticketAttachments = super.fetchTicketAttachments(attachmentIndex);
        if (ticketAttachments != null && ticketAttachments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ticketAttachments;
    }


    @Override
    public TicketAttachments getTicketAttachments(long attachmentIndex) throws PortalException
    {
        TicketAttachments ticketAttachments = super.getTicketAttachments(attachmentIndex);
        if (ticketAttachments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TicketAttachments does not exist for current company");
        }
        return ticketAttachments;
    }


    @Override
    public TicketAttachments updateTicketAttachments(TicketAttachments ticketAttachments)
    {
        if (ticketAttachments.getCompanyId() == 0)
        {
            ticketAttachments.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTicketAttachments(ticketAttachments);
    }


    // List Methods with Company ID handling
    @Override
    public List<TicketAttachments> getTicketAttachmentses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTicketAttachmentsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // PersistedModel Methods with Company ID handling
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TicketAttachments)
        {
            TicketAttachments ticketAttachments = (TicketAttachments) persistedModel;
            if (ticketAttachments.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TicketAttachments does not exist for current company");
            }
        }
        return persistedModel;
    }
}