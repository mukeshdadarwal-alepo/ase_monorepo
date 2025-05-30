package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.PortletFieldsTable;
import com.alepo.se.extension.service.PortletFieldsTableLocalService;
import com.alepo.se.extension.service.PortletFieldsTableLocalServiceWrapper;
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
public class PortletFieldsTableServiceWrapper extends PortletFieldsTableLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PortletFieldsTableServiceWrapper.class);


    public PortletFieldsTableServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PortletFieldsTableLocalService service)
    {
        setWrappedService(service);
    }


    // Dynamic Query Methods with Company ID Restrictions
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


    // Add/Create methods with Company ID handling
    @Override
    public PortletFieldsTable addPortletFieldsTable(PortletFieldsTable portletFieldsTable) throws SystemException
    {
        portletFieldsTable.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPortletFieldsTable(portletFieldsTable);
    }


    @Override
    public PortletFieldsTable createPortletFieldsTable(long id)
    {
        PortletFieldsTable portletFieldsTable = super.createPortletFieldsTable(id);
        portletFieldsTable.setCompanyId(CompanyThreadLocal.getCompanyId());
        return portletFieldsTable;
    }


    // Fetch/Get methods with Company ID verification
    @Override
    public PortletFieldsTable fetchPortletFieldsTable(long id)
    {
        PortletFieldsTable portletFieldsTable = super.fetchPortletFieldsTable(id);
        if (portletFieldsTable != null && portletFieldsTable.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return portletFieldsTable;
    }


    @Override
    public PortletFieldsTable getPortletFieldsTable(long id) throws PortalException
    {
        PortletFieldsTable portletFieldsTable = super.getPortletFieldsTable(id);
        if (portletFieldsTable.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PortletFieldsTable does not exist for current company");
        }
        return portletFieldsTable;
    }


    // Update method with Company ID handling
    @Override
    public PortletFieldsTable updatePortletFieldsTable(PortletFieldsTable portletFieldsTable)
    {
        if (portletFieldsTable.getCompanyId() == 0)
        {
            portletFieldsTable.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePortletFieldsTable(portletFieldsTable);
    }


    // List retrieval methods with Company ID restriction
    @Override
    public List<PortletFieldsTable> getPortletFieldsTables(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPortletFieldsTablesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // Persisted model methods with Company ID verification
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PortletFieldsTable)
        {
            PortletFieldsTable portletFieldsTable = (PortletFieldsTable) persistedModel;
            if (portletFieldsTable.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PortletFieldsTable does not exist for current company");
            }
        }
        return persistedModel;
    }


    // Custom method from LocalServiceImpl
    @Override
    public List<PortletFieldsTable> getByPortletName(String portletName) throws SystemException
    {
        return super.getByPortletName(portletName);
    }


    // Other utility methods
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}