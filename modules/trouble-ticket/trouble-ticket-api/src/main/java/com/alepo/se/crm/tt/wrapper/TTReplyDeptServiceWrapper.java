package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalService;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalServiceWrapper;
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
public class TTReplyDeptServiceWrapper extends TTReplyDeptLocalServiceWrapper
{

    public TTReplyDeptServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TTReplyDeptLocalService ttReplyDeptLocalService)
    {
        setWrappedService(ttReplyDeptLocalService);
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


    // CRUD Operations with Company ID handling
    @Override
    public TTReplyDept addTTReplyDept(TTReplyDept ttReplyDept) throws SystemException
    {
        ttReplyDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTTReplyDept(ttReplyDept);
    }


    @Override
    public TTReplyDept createTTReplyDept(long ttReplyDeptIndex)
    {
        TTReplyDept ttReplyDept = super.createTTReplyDept(ttReplyDeptIndex);
        ttReplyDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttReplyDept;
    }


    @Override
    public TTReplyDept updateTTReplyDept(TTReplyDept ttReplyDept)
    {
        if (ttReplyDept.getCompanyId() == 0)
        {
            ttReplyDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTTReplyDept(ttReplyDept);
    }


    // Fetch and Get methods with Company ID verification
    @Override
    public TTReplyDept fetchTTReplyDept(long ttReplyDeptIndex)
    {
        TTReplyDept ttReplyDept = super.fetchTTReplyDept(ttReplyDeptIndex);
        if (ttReplyDept != null && ttReplyDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ttReplyDept;
    }


    @Override
    public TTReplyDept getTTReplyDept(long ttReplyDeptIndex) throws PortalException
    {
        TTReplyDept ttReplyDept = super.getTTReplyDept(ttReplyDeptIndex);
        if (ttReplyDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TTReplyDept does not exist for current company");
        }
        return ttReplyDept;
    }


    // Custom method from LocalServiceImpl with company ID handling already implemented
    @Override
    public List<TTReplyDept> getTTReplyDeptByStandardReplyIndex(long ttStandardReplyIndex) throws SystemException
    {
        return super.getTTReplyDeptByStandardReplyIndex(ttStandardReplyIndex);
    }


    // List and Count methods with company ID restriction
    @Override
    public List<TTReplyDept> getTTReplyDepts(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTTReplyDeptsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods with company ID verification
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TTReplyDept)
        {
            TTReplyDept ttReplyDept = (TTReplyDept) persistedModel;
            if (ttReplyDept.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TTReplyDept does not exist for current company");
            }
        }
        return persistedModel;
    }
}