package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalService;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceWrapper;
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
public class SystemUserExtendedServiceWrapper extends SystemUserExtendedLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SystemUserExtendedServiceWrapper.class);


    public SystemUserExtendedServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        setWrappedService(systemUserExtendedLocalService);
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
    public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended) throws SystemException
    {
        systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSystemUserExtended(systemUserExtended);
    }


    @Override
    public SystemUserExtended updateSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        if (systemUserExtended.getCompanyId() == 0)
        {
            systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSystemUserExtended(systemUserExtended);
    }


    @Override
    public SystemUserExtended fetchSystemUserExtended(long userId)
    {
        SystemUserExtended systemUserExtended = super.fetchSystemUserExtended(userId);
        if (systemUserExtended != null && systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return systemUserExtended;
    }


    @Override
    public SystemUserExtended getSystemUserExtended(long userId) throws PortalException
    {
        SystemUserExtended systemUserExtended = super.getSystemUserExtended(userId);
        if (systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("SystemUserExtended does not exist for current company");
        }
        return systemUserExtended;
    }


    @Override
    public List<SystemUserExtended> getSystemUserExtendeds(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSystemUserExtendedsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SystemUserExtended)
        {
            SystemUserExtended systemUserExtended = (SystemUserExtended) persistedModel;
            if (systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("SystemUserExtended does not exist for current company");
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