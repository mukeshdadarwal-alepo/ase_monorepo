package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.LogedInTableauClientIp;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.LogedInTableauClientIpLocalService;
import com.alepo.se.administrator.service.LogedInTableauClientIpLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class LogedInTableauClientIpServiceWrapper extends LogedInTableauClientIpLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(LogedInTableauClientIpServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "LogedInTableauClientIp entity does not belong to the current company";


    public LogedInTableauClientIpServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(LogedInTableauClientIpLocalService logedInTableauClientIpLocalService)
    {
        setWrappedService(logedInTableauClientIpLocalService);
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


    // CRUD Operations
    @Override
    @Indexable(type = IndexableType.REINDEX)
    public LogedInTableauClientIp addLogedInTableauClientIp(LogedInTableauClientIp logedInTableauClientIp) throws SystemException
    {
        logedInTableauClientIp.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addLogedInTableauClientIp(logedInTableauClientIp);
    }


    @Override
    @Transactional(enabled = false)
    public LogedInTableauClientIp createLogedInTableauClientIp(String clientIp)
    {
        LogedInTableauClientIp logedInTableauClientIp = super.createLogedInTableauClientIp(clientIp);
        logedInTableauClientIp.setCompanyId(CompanyThreadLocal.getCompanyId());
        return logedInTableauClientIp;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public LogedInTableauClientIp deleteLogedInTableauClientIp(String clientIp) throws PortalException
    {
        LogedInTableauClientIp logedInTableauClientIp = fetchLogedInTableauClientIp(clientIp);
        if (logedInTableauClientIp == null)
        {
            throw new PortalException("LogedInTableauClientIp with IP " + clientIp + " does not exist");
        }
        if (logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteLogedInTableauClientIp(clientIp);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public LogedInTableauClientIp deleteLogedInTableauClientIp(LogedInTableauClientIp logedInTableauClientIp)
    {
        if (logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteLogedInTableauClientIp(logedInTableauClientIp);
    }


    @Override
    public LogedInTableauClientIp fetchLogedInTableauClientIp(String clientIp)
    {
        LogedInTableauClientIp logedInTableauClientIp = super.fetchLogedInTableauClientIp(clientIp);
        if (logedInTableauClientIp != null && logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch LogedInTableauClientIp belonging to different company");
            return null;
        }
        return logedInTableauClientIp;
    }


    @Override
    public LogedInTableauClientIp getLogedInTableauClientIp(String clientIp) throws PortalException
    {
        LogedInTableauClientIp logedInTableauClientIp = super.getLogedInTableauClientIp(clientIp);
        if (logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return logedInTableauClientIp;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public LogedInTableauClientIp updateLogedInTableauClientIp(LogedInTableauClientIp logedInTableauClientIp)
    {
        if (logedInTableauClientIp.getCompanyId() == 0)
        {
            logedInTableauClientIp.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateLogedInTableauClientIp(logedInTableauClientIp);
    }


    // List and Count methods
    @Override
    public List<LogedInTableauClientIp> getLogedInTableauClientIps(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getLogedInTableauClientIpsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof LogedInTableauClientIp)
        {
            LogedInTableauClientIp logedInTableauClientIp = (LogedInTableauClientIp) persistedModel;
            if (logedInTableauClientIp.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof LogedInTableauClientIp)
        {
            ((LogedInTableauClientIp) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}