package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalService;
import com.alepo.se.extension.service.LoginTrackerLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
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
public class LoginTrackerServiceWrapper extends LoginTrackerLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(LoginTrackerServiceWrapper.class);


    public LoginTrackerServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(LoginTrackerLocalService loginTrackerLocalService)
    {
        setWrappedService(loginTrackerLocalService);
    }


    // Dynamic Query Methods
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Basic CRUD Operations
    @Override
    public LoginTracker addLoginTracker(LoginTracker loginTracker)
    {
        loginTracker.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addLoginTracker(loginTracker);
    }


    @Override
    public LoginTracker createLoginTracker(long loginTrackerIndex)
    {
        LoginTracker loginTracker = super.createLoginTracker(loginTrackerIndex);
        loginTracker.setCompanyId(CompanyThreadLocal.getCompanyId());
        return loginTracker;
    }


    @Override
    public LoginTracker fetchLoginTracker(long loginTrackerIndex)
    {
        LoginTracker loginTracker = super.fetchLoginTracker(loginTrackerIndex);
        if (loginTracker != null && loginTracker.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return loginTracker;
    }


    @Override
    public LoginTracker getLoginTracker(long loginTrackerIndex) throws PortalException
    {
        LoginTracker loginTracker = super.getLoginTracker(loginTrackerIndex);
        if (loginTracker.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("LoginTracker does not exist for current company");
        }
        return loginTracker;
    }


    @Override
    public List<LoginTracker> getLoginTrackers(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getLoginTrackersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public LoginTracker updateLoginTracker(LoginTracker loginTracker)
    {
        if (loginTracker.getCompanyId() == 0)
        {
            loginTracker.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateLoginTracker(loginTracker);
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
        if (persistedModel instanceof LoginTracker)
        {
            LoginTracker loginTracker = (LoginTracker) persistedModel;
            if (loginTracker.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("LoginTracker does not exist for current company");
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