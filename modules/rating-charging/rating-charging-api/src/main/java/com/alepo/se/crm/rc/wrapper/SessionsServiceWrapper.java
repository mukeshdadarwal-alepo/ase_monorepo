package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.Sessions;
import com.alepo.se.crm.rc.service.SessionsLocalService;
import com.alepo.se.crm.rc.service.SessionsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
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
public class SessionsServiceWrapper extends SessionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SessionsServiceWrapper.class);


    public SessionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SessionsLocalService sessionsLocalService)
    {
        setWrappedService(sessionsLocalService);
    }


    // Custom method from LocalServiceImpl
    @Override
    public long getOnlineSessions()
    {
        return super.getOnlineSessions();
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


    // CRUD Operations with Company ID handling
    @Override
    public Sessions addSessions(Sessions sessions)
    {
        sessions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSessions(sessions);
    }


    @Override
    public Sessions createSessions(String sessionId)
    {
        Sessions sessions = super.createSessions(sessionId);
        sessions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return sessions;
    }


    @Override
    public Sessions updateSessions(Sessions sessions)
    {
        if (sessions.getCompanyId() == 0)
        {
            sessions.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSessions(sessions);
    }


    @Override
    public Sessions deleteSessions(String sessionId) throws PortalException
    {
        Sessions sessions = super.getSessions(sessionId);
        if (sessions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete Sessions from different company");
        }
        return super.deleteSessions(sessionId);
    }


    @Override
    public Sessions deleteSessions(Sessions sessions)
    {
        if (sessions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete Sessions from different company");
            return sessions;
        }
        return super.deleteSessions(sessions);
    }


    @Override
    public Sessions fetchSessions(String sessionId)
    {
        Sessions sessions = super.fetchSessions(sessionId);
        if (sessions != null && sessions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return sessions;
    }


    @Override
    public Sessions getSessions(String sessionId) throws PortalException
    {
        Sessions sessions = super.getSessions(sessionId);
        if (sessions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Sessions does not exist for current company");
        }
        return sessions;
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Sessions)
        {
            Sessions sessions = (Sessions) persistedModel;
            if (sessions.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Sessions does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<Sessions> getSessionses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSessionsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}