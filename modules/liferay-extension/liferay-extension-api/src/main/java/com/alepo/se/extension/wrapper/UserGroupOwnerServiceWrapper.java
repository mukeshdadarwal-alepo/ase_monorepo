package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.UserGroupOwner;
import com.alepo.se.extension.service.UserGroupOwnerLocalService;
import com.alepo.se.extension.service.UserGroupOwnerLocalServiceWrapper;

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
public class UserGroupOwnerServiceWrapper extends UserGroupOwnerLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserGroupOwnerServiceWrapper.class);


    public UserGroupOwnerServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserGroupOwnerLocalService userGroupOwnerLocalService)
    {
        setWrappedService(userGroupOwnerLocalService);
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


    // ActionableDynamicQuery methods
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
    public UserGroupOwner addUserGroupOwner(UserGroupOwner userGroupOwner)
    {
        userGroupOwner.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserGroupOwner(userGroupOwner);
    }


    @Override
    public UserGroupOwner createUserGroupOwner(long userGroupIdIndex)
    {
        UserGroupOwner userGroupOwner = super.createUserGroupOwner(userGroupIdIndex);
        userGroupOwner.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userGroupOwner;
    }


    @Override
    public UserGroupOwner fetchUserGroupOwner(long userGroupIdIndex)
    {
        UserGroupOwner userGroupOwner = super.fetchUserGroupOwner(userGroupIdIndex);
        if (userGroupOwner != null && userGroupOwner.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return userGroupOwner;
    }


    @Override
    public UserGroupOwner getUserGroupOwner(long userGroupIdIndex) throws PortalException
    {
        UserGroupOwner userGroupOwner = super.getUserGroupOwner(userGroupIdIndex);
        if (userGroupOwner.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("UserGroupOwner does not exist for current company");
        }
        return userGroupOwner;
    }


    @Override
    public List<UserGroupOwner> getUserGroupOwners(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getUserGroupOwnersCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


    @Override
    public UserGroupOwner updateUserGroupOwner(UserGroupOwner userGroupOwner)
    {
        if (userGroupOwner.getCompanyId() == 0)
        {
            userGroupOwner.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateUserGroupOwner(userGroupOwner);
    }


    // Other methods requiring company ID checks
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserGroupOwner)
        {
            ((UserGroupOwner) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserGroupOwner)
        {
            UserGroupOwner userGroupOwner = (UserGroupOwner) persistedModel;
            if (userGroupOwner.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("UserGroupOwner does not exist for current company");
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