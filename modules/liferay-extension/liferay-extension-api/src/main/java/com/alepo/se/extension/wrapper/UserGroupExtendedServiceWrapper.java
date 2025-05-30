package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.UserGroupExtended;
import com.alepo.se.extension.service.UserGroupExtendedLocalService;
import com.alepo.se.extension.service.UserGroupExtendedLocalServiceWrapper;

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
public class UserGroupExtendedServiceWrapper extends UserGroupExtendedLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserGroupExtendedServiceWrapper.class);


    public UserGroupExtendedServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserGroupExtendedLocalService userGroupExtendedLocalService)
    {
        setWrappedService(userGroupExtendedLocalService);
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
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // CRUD Operations with Company ID Handling
    @Override
    public UserGroupExtended addUserGroupExtended(UserGroupExtended userGroupExtended)
    {
        userGroupExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserGroupExtended(userGroupExtended);
    }


    @Override
    public UserGroupExtended createUserGroupExtended(long userGroupId)
    {
        UserGroupExtended userGroupExtended = super.createUserGroupExtended(userGroupId);
        userGroupExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userGroupExtended;
    }


    @Override
    public UserGroupExtended fetchUserGroupExtended(long userGroupId)
    {
        UserGroupExtended userGroupExtended = super.fetchUserGroupExtended(userGroupId);
        if (userGroupExtended != null && userGroupExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return userGroupExtended;
    }


    @Override
    public UserGroupExtended getUserGroupExtended(long userGroupId) throws PortalException
    {
        UserGroupExtended userGroupExtended = super.getUserGroupExtended(userGroupId);
        if (userGroupExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("UserGroupExtended does not exist for current company");
        }
        return userGroupExtended;
    }


    @Override
    public UserGroupExtended updateUserGroupExtended(UserGroupExtended userGroupExtended)
    {
        if (userGroupExtended.getCompanyId() == 0)
        {
            userGroupExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateUserGroupExtended(userGroupExtended);
    }


    @Override
    public List<UserGroupExtended> getUserGroupExtendeds(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getUserGroupExtendedsCount()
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
        if (persistedModel instanceof UserGroupExtended)
        {
            UserGroupExtended userGroupExtended = (UserGroupExtended) persistedModel;
            if (userGroupExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("UserGroupExtended does not exist for current company");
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