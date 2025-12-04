package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException;
import com.alepo.se.crm.subscriber.model.SMDPRequestLogs;
import com.alepo.se.crm.subscriber.service.SMDPRequestLogsLocalService;
import com.alepo.se.crm.subscriber.service.SMDPRequestLogsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SMDPRequestLogsServiceWrapper extends SMDPRequestLogsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SMDPRequestLogsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SMDPRequestLogs entity does not belong to the current company";


    public SMDPRequestLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SMDPRequestLogsLocalService smdpRequestLogsLocalService)
    {
        setWrappedService(smdpRequestLogsLocalService);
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


    // Custom Finder Method
    @Override
    public SMDPRequestLogs getSMDPRequestLogsByTransactionId(String transactionId) throws NoSuchSMDPRequestLogsException
    {
        return super.getSMDPRequestLogsByTransactionId(transactionId);
        // Note: No need to add company ID restriction here as it's already handled in the
        // persistence layer
    }


    // CRUD Operations
    @Override
    public SMDPRequestLogs addSMDPRequestLogs(SMDPRequestLogs smdpRequestLogs) throws SystemException
    {
        smdpRequestLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSMDPRequestLogs(smdpRequestLogs);
    }


    @Override
    public SMDPRequestLogs createSMDPRequestLogs(long smdpRequestLogIndex)
    {
        SMDPRequestLogs smdpRequestLogs = super.createSMDPRequestLogs(smdpRequestLogIndex);
        smdpRequestLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return smdpRequestLogs;
    }


    @Override
    public SMDPRequestLogs deleteSMDPRequestLogs(long smdpRequestLogIndex) throws PortalException
    {
        SMDPRequestLogs smdpRequestLogs = fetchSMDPRequestLogs(smdpRequestLogIndex);
        if (smdpRequestLogs == null)
        {
            throw new PortalException("SMDPRequestLogs with index " + smdpRequestLogIndex + " does not exist");
        }
        if (smdpRequestLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSMDPRequestLogs(smdpRequestLogIndex);
    }


    @Override
    public SMDPRequestLogs fetchSMDPRequestLogs(long smdpRequestLogIndex)
    {
        SMDPRequestLogs smdpRequestLogs = super.fetchSMDPRequestLogs(smdpRequestLogIndex);
        if (smdpRequestLogs != null && smdpRequestLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SMDPRequestLogs belonging to different company");
            return null;
        }
        return smdpRequestLogs;
    }


    @Override
    public SMDPRequestLogs getSMDPRequestLogs(long smdpRequestLogIndex) throws PortalException
    {
        SMDPRequestLogs smdpRequestLogs = super.getSMDPRequestLogs(smdpRequestLogIndex);
        if (smdpRequestLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return smdpRequestLogs;
    }


    @Override
    public SMDPRequestLogs updateSMDPRequestLogs(SMDPRequestLogs smdpRequestLogs)
    {
        if (smdpRequestLogs.getCompanyId() == 0)
        {
            smdpRequestLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (smdpRequestLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSMDPRequestLogs(smdpRequestLogs);
    }


    // List and Count Methods
    @Override
    public List<SMDPRequestLogs> getSMDPRequestLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSMDPRequestLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SMDPRequestLogs)
        {
            SMDPRequestLogs smdpRequestLogs = (SMDPRequestLogs) persistedModel;
            if (smdpRequestLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}