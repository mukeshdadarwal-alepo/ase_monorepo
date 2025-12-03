package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalService;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceWrapper;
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
public class PortletFieldsPermissionServiceWrapper extends PortletFieldsPermissionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PortletFieldsPermissionServiceWrapper.class);


    public PortletFieldsPermissionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PortletFieldsPermissionLocalService service)
    {
        setWrappedService(service);
    }


    // Dynamic query methods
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


    // Custom finder methods with company ID handling
    @Override
    public List<PortletFieldsPermission> getByPortletNameAndRoleName(String portletName, String roleName) throws SystemException
    {
        return super.getByPortletNameAndRoleName(portletName, roleName);
    }


    // Basic CRUD operations with company ID handling
    @Override
    public PortletFieldsPermission addPortletFieldsPermission(PortletFieldsPermission portletFieldsPermission) throws SystemException
    {
        portletFieldsPermission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPortletFieldsPermission(portletFieldsPermission);
    }


    @Override
    public PortletFieldsPermission createPortletFieldsPermission(long id)
    {
        PortletFieldsPermission permission = super.createPortletFieldsPermission(id);
        permission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return permission;
    }


    @Override
    public PortletFieldsPermission updatePortletFieldsPermission(PortletFieldsPermission portletFieldsPermission)
    {
        if (portletFieldsPermission.getCompanyId() == 0)
        {
            portletFieldsPermission.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePortletFieldsPermission(portletFieldsPermission);
    }


    @Override
    public PortletFieldsPermission fetchPortletFieldsPermission(long id)
    {
        PortletFieldsPermission permission = super.fetchPortletFieldsPermission(id);
        if (permission != null && permission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return permission;
    }


    @Override
    public PortletFieldsPermission getPortletFieldsPermission(long id) throws PortalException
    {
        PortletFieldsPermission permission = super.getPortletFieldsPermission(id);
        if (permission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PortletFieldsPermission does not exist for current company");
        }
        return permission;
    }


    // List retrieval methods with company ID handling
    @Override
    public List<PortletFieldsPermission> getPortletFieldsPermissions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPortletFieldsPermissionsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable dynamic query methods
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PortletFieldsPermission)
        {
            PortletFieldsPermission permission = (PortletFieldsPermission) persistedModel;
            if (permission.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PortletFieldsPermission does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL query passthrough
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}