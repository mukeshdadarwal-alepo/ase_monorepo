package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.service.EscalationJobLocalService;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceWrapper;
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
public class EscalationJobServiceWrapper extends EscalationJobLocalServiceWrapper
{

    public EscalationJobServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EscalationJobLocalService escalationJobLocalService)
    {
        setWrappedService(escalationJobLocalService);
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


    // Custom methods from LocalServiceImpl
    @Override
    public EscalationJob findByTrroubleTicket(long troubleTicketIndex) throws NoSuchEscalationJobException, SystemException
    {
        return super.findByTrroubleTicket(troubleTicketIndex);
    }


    // Actionable Dynamic Query methods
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


    // CRUD Operations with Company ID handling
    @Override
    public EscalationJob addEscalationJob(EscalationJob escalationJob) throws SystemException
    {
        escalationJob.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEscalationJob(escalationJob);
    }


    @Override
    public EscalationJob createEscalationJob(long escalationJobIndex)
    {
        EscalationJob escalationJob = super.createEscalationJob(escalationJobIndex);
        escalationJob.setCompanyId(CompanyThreadLocal.getCompanyId());
        return escalationJob;
    }


    @Override
    public EscalationJob updateEscalationJob(EscalationJob escalationJob)
    {
        if (escalationJob.getCompanyId() == 0)
        {
            escalationJob.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEscalationJob(escalationJob);
    }


    @Override
    public EscalationJob getEscalationJob(long escalationJobIndex) throws PortalException
    {
        EscalationJob escalationJob = super.getEscalationJob(escalationJobIndex);
        if (escalationJob.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new NoSuchEscalationJobException("EscalationJob does not exist for current company");
        }
        return escalationJob;
    }


    @Override
    public EscalationJob fetchEscalationJob(long escalationJobIndex)
    {
        EscalationJob escalationJob = super.fetchEscalationJob(escalationJobIndex);
        if (escalationJob != null && escalationJob.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return escalationJob;
    }


    // List retrieval methods with company ID restrictions
    @Override
    public List<EscalationJob> getEscalationJobs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEscalationJobsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EscalationJob)
        {
            EscalationJob escalationJob = (EscalationJob) persistedModel;
            if (escalationJob.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new NoSuchEscalationJobException("EscalationJob does not exist for current company");
            }
        }
        return persistedModel;
    }
}