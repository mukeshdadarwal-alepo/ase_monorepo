package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalService;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceWrapper;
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
public class PortletFieldsPermissionServiceWrapper extends PortletFieldsPermissionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PortletFieldsPermissionServiceWrapper.class);


    public PortletFieldsPermissionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PortletFieldsPermissionLocalService portletFieldsPermissionLocalService)
    {
        setWrappedService(portletFieldsPermissionLocalService);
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


    // Entity Management Methods
    @Override
    public PortletFieldsPermission addPortletFieldsPermission(PortletFieldsPermission portletFieldsPermission)
    {
        portletFieldsPermission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPortletFieldsPermission(portletFieldsPermission);
    }


    @Override
    public PortletFieldsPermission createPortletFieldsPermission(long id)
    {
        PortletFieldsPermission portletFieldsPermission = super.createPortletFieldsPermission(id);
        portletFieldsPermission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return portletFieldsPermission;
    }


    @Override
    public PortletFieldsPermission fetchPortletFieldsPermission(long id)
    {
        PortletFieldsPermission portletFieldsPermission = super.fetchPortletFieldsPermission(id);
        if (portletFieldsPermission != null && portletFieldsPermission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return portletFieldsPermission;
    }


    @Override
    public PortletFieldsPermission getPortletFieldsPermission(long id) throws PortalException
    {
        PortletFieldsPermission portletFieldsPermission = super.getPortletFieldsPermission(id);
        if (portletFieldsPermission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PortletFieldsPermission does not exist for current company");
        }
        return portletFieldsPermission;
    }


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


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PortletFieldsPermission)
        {
            PortletFieldsPermission portletFieldsPermission = (PortletFieldsPermission) persistedModel;
            if (portletFieldsPermission.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PortletFieldsPermission does not exist for current company");
            }
        }
        return persistedModel;
    }
}