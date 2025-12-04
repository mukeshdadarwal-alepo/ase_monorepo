package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalService;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceWrapper;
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
public class DispatchOrderServiceWrapper extends DispatchOrderLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(DispatchOrderServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "DispatchOrder entity does not belong to the current company";


    public DispatchOrderServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DispatchOrderLocalService dispatchOrderLocalService)
    {
        setWrappedService(dispatchOrderLocalService);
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
    public DispatchOrder addDispatchOrder(DispatchOrder dispatchOrder) throws SystemException
    {
        dispatchOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDispatchOrder(dispatchOrder);
    }


    @Override
    public DispatchOrder createDispatchOrder(long dispatchOrderIndex)
    {
        DispatchOrder dispatchOrder = super.createDispatchOrder(dispatchOrderIndex);
        dispatchOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dispatchOrder;
    }


    @Override
    public DispatchOrder deleteDispatchOrder(long dispatchOrderIndex) throws PortalException
    {
        DispatchOrder dispatchOrder = fetchDispatchOrder(dispatchOrderIndex);
        if (dispatchOrder == null)
        {
            throw new PortalException("DispatchOrder with ID " + dispatchOrderIndex + " does not exist");
        }
        if (dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDispatchOrder(dispatchOrderIndex);
    }


    @Override
    public DispatchOrder deleteDispatchOrder(DispatchOrder dispatchOrder) throws SystemException
    {
        if (dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDispatchOrder(dispatchOrder);
    }


    @Override
    public DispatchOrder fetchDispatchOrder(long dispatchOrderIndex)
    {
        DispatchOrder dispatchOrder = super.fetchDispatchOrder(dispatchOrderIndex);
        if (dispatchOrder != null && dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch DispatchOrder belonging to different company");
            return null;
        }
        return dispatchOrder;
    }


    @Override
    public DispatchOrder getDispatchOrder(long dispatchOrderIndex) throws PortalException
    {
        DispatchOrder dispatchOrder = super.getDispatchOrder(dispatchOrderIndex);
        if (dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return dispatchOrder;
    }


    @Override
    public DispatchOrder updateDispatchOrder(DispatchOrder dispatchOrder)
    {
        if (dispatchOrder.getCompanyId() == 0)
        {
            dispatchOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateDispatchOrder(dispatchOrder);
    }


    // List and Count methods
    @Override
    public List<DispatchOrder> getDispatchOrders(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDispatchOrdersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof DispatchOrder)
        {
            DispatchOrder dispatchOrder = (DispatchOrder) persistedModel;
            if (dispatchOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof DispatchOrder)
        {
            ((DispatchOrder) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}