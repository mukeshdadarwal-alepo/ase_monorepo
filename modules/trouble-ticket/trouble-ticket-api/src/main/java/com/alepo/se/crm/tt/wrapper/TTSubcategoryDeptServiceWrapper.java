package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalService;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class TTSubcategoryDeptServiceWrapper extends TTSubcategoryDeptLocalServiceWrapper
{

    public TTSubcategoryDeptServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TTSubcategoryDeptLocalService ttSubcategoryDeptLocalService)
    {
        setWrappedService(ttSubcategoryDeptLocalService);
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


    // CRUD Operations
    @Override
    public TTSubcategoryDept addTTSubcategoryDept(TTSubcategoryDept ttSubcategoryDept)
    {
        ttSubcategoryDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTTSubcategoryDept(ttSubcategoryDept);
    }


    @Override
    public TTSubcategoryDept createTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        TTSubcategoryDept ttSubcategoryDept = super.createTTSubcategoryDept(ttSubcategoryDeptIndex);
        ttSubcategoryDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttSubcategoryDept;
    }


    @Override
    public TTSubcategoryDept updateTTSubcategoryDept(TTSubcategoryDept ttSubcategoryDept)
    {
        if (ttSubcategoryDept.getCompanyId() == 0)
        {
            ttSubcategoryDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTTSubcategoryDept(ttSubcategoryDept);
    }


    // Fetch and Get Methods
    @Override
    public TTSubcategoryDept fetchTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        TTSubcategoryDept ttSubcategoryDept = super.fetchTTSubcategoryDept(ttSubcategoryDeptIndex);
        if (ttSubcategoryDept != null && ttSubcategoryDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ttSubcategoryDept;
    }


    @Override
    public TTSubcategoryDept getTTSubcategoryDept(long ttSubcategoryDeptIndex) throws PortalException
    {
        TTSubcategoryDept ttSubcategoryDept = super.getTTSubcategoryDept(ttSubcategoryDeptIndex);
        if (ttSubcategoryDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TTSubcategoryDept does not exist for current company");
        }
        return ttSubcategoryDept;
    }


    // List and Count Methods
    @Override
    public List<TTSubcategoryDept> getTTSubcategoryDepts(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTTSubcategoryDeptsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public List<TTSubcategoryDept> getSubcategoryDept(long subcategoryIndex) throws SystemException
    {
        return super.getSubcategoryDept(subcategoryIndex);
    }


    @Override
    public List<TTSubcategoryDept> findByCategoryDepartment(long categoryIndex) throws SystemException
    {
        return super.findByCategoryDepartment(categoryIndex);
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


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TTSubcategoryDept)
        {
            TTSubcategoryDept ttSubcategoryDept = (TTSubcategoryDept) persistedModel;
            if (ttSubcategoryDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TTSubcategoryDept does not exist for current company");
            }
        }
        return persistedModel;
    }
}