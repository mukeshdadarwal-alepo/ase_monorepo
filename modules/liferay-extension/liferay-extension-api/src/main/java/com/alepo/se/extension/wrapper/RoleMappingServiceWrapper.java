package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalService;
import com.alepo.se.extension.service.RoleMappingLocalServiceWrapper;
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
public class RoleMappingServiceWrapper extends RoleMappingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RoleMappingServiceWrapper.class);


    public RoleMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RoleMappingLocalService roleMappingLocalService)
    {
        setWrappedService(roleMappingLocalService);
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


    // Create/Add Methods
    @Override
    public RoleMapping addRoleMapping(RoleMapping roleMapping) throws SystemException
    {
        roleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRoleMapping(roleMapping);
    }


    @Override
    public RoleMapping createRoleMapping(long mappingIndex)
    {
        RoleMapping roleMapping = super.createRoleMapping(mappingIndex);
        roleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return roleMapping;
    }


    // Fetch/Get Methods
    @Override
    public RoleMapping fetchRoleMapping(long mappingIndex)
    {
        RoleMapping roleMapping = super.fetchRoleMapping(mappingIndex);
        if (roleMapping != null && roleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return roleMapping;
    }


    @Override
    public RoleMapping getRoleMapping(long mappingIndex) throws PortalException
    {
        RoleMapping roleMapping = super.getRoleMapping(mappingIndex);
        if (roleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("RoleMapping does not exist for current company");
        }
        return roleMapping;
    }


    // List Methods
    @Override
    public List<RoleMapping> getRoleMappings(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRoleMappingsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Update Method
    @Override
    public RoleMapping updateRoleMapping(RoleMapping roleMapping)
    {
        if (roleMapping.getCompanyId() == 0)
        {
            roleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateRoleMapping(roleMapping);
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


    // DSL Query Method
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return super.createPersistedModel(primaryKeyObj);
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RoleMapping)
        {
            RoleMapping roleMapping = (RoleMapping) persistedModel;
            if (roleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("RoleMapping does not exist for current company");
            }
        }
        return persistedModel;
    }
}