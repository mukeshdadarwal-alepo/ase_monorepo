package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.SubSystems;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.SubSystemsLocalService;
import com.alepo.se.administrator.service.SubSystemsLocalServiceWrapper;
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
public class SubSystemsServiceWrapper extends SubSystemsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubSystemsServiceWrapper.class);


    public SubSystemsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubSystemsLocalService subSystemsLocalService)
    {
        setWrappedService(subSystemsLocalService);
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
    public SubSystems addSubSystems(SubSystems subSystems) throws SystemException
    {
        subSystems.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubSystems(subSystems);
    }


    @Override
    public SubSystems createSubSystems(long subSystemIndex)
    {
        SubSystems subSystems = super.createSubSystems(subSystemIndex);
        subSystems.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subSystems;
    }


    @Override
    public SubSystems updateSubSystems(SubSystems subSystems)
    {
        if (subSystems.getCompanyId() == 0)
        {
            subSystems.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSubSystems(subSystems);
    }


    @Override
    public SubSystems fetchSubSystems(long subSystemIndex)
    {
        SubSystems subSystems = super.fetchSubSystems(subSystemIndex);
        if (subSystems != null && subSystems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subSystems;
    }


    @Override
    public SubSystems getSubSystems(long subSystemIndex) throws PortalException
    {
        SubSystems subSystems = super.getSubSystems(subSystemIndex);
        if (subSystems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("SubSystems does not exist for current company");
        }
        return subSystems;
    }


    // Actionable Dynamic Query methods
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


    // List and Count methods with company restriction
    @Override
    public List<SubSystems> getSubSystemses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubSystemsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods with company check
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubSystems)
        {
            SubSystems subSystems = (SubSystems) persistedModel;
            if (subSystems.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("SubSystems does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL Query passthrough
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}