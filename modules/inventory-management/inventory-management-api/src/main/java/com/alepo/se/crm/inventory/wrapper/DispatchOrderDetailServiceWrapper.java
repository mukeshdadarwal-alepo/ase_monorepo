package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalService;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceWrapper;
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
public class DispatchOrderDetailServiceWrapper extends DispatchOrderDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(DispatchOrderDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "DispatchOrderDetail entity does not belong to the current company";


    public DispatchOrderDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DispatchOrderDetailLocalService dispatchOrderDetailLocalService)
    {
        setWrappedService(dispatchOrderDetailLocalService);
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
    public DispatchOrderDetail addDispatchOrderDetail(DispatchOrderDetail dispatchOrderDetail) throws SystemException
    {
        dispatchOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDispatchOrderDetail(dispatchOrderDetail);
    }


    @Override
    public DispatchOrderDetail createDispatchOrderDetail(long dispatchOrderDetailIndex)
    {
        DispatchOrderDetail dispatchOrderDetail = super.createDispatchOrderDetail(dispatchOrderDetailIndex);
        dispatchOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dispatchOrderDetail;
    }


    @Override
    public DispatchOrderDetail deleteDispatchOrderDetail(long dispatchOrderDetailIndex) throws PortalException
    {
        DispatchOrderDetail dispatchOrderDetail = fetchDispatchOrderDetail(dispatchOrderDetailIndex);
        if (dispatchOrderDetail == null)
        {
            throw new PortalException("DispatchOrderDetail with index " + dispatchOrderDetailIndex + " does not exist");
        }
        if (dispatchOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDispatchOrderDetail(dispatchOrderDetailIndex);
    }


    @Override
    public DispatchOrderDetail fetchDispatchOrderDetail(long dispatchOrderDetailIndex)
    {
        DispatchOrderDetail dispatchOrderDetail = super.fetchDispatchOrderDetail(dispatchOrderDetailIndex);
        if (dispatchOrderDetail != null && dispatchOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return dispatchOrderDetail;
    }


    @Override
    public DispatchOrderDetail getDispatchOrderDetail(long dispatchOrderDetailIndex) throws PortalException
    {
        DispatchOrderDetail dispatchOrderDetail = super.getDispatchOrderDetail(dispatchOrderDetailIndex);
        if (dispatchOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return dispatchOrderDetail;
    }


    @Override
    public List<DispatchOrderDetail> getDispatchOrderDetails(long dispatchOrderIndex) throws SystemException
    {
        return super.getDispatchOrderDetails(dispatchOrderIndex);
    }


    @Override
    public DispatchOrderDetail updateDispatchOrderDetail(DispatchOrderDetail dispatchOrderDetail)
    {
        if (dispatchOrderDetail.getCompanyId() == 0)
        {
            dispatchOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (dispatchOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateDispatchOrderDetail(dispatchOrderDetail);
    }


    @Override
    public List<DispatchOrderDetail> getDispatchOrderDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDispatchOrderDetailsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
        if (persistedModel instanceof DispatchOrderDetail)
        {
            DispatchOrderDetail dispatchOrderDetail = (DispatchOrderDetail) persistedModel;
            if (dispatchOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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