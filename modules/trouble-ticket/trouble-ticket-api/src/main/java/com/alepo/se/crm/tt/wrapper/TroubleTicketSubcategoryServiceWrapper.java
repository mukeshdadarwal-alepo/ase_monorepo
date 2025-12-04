package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalService;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class TroubleTicketSubcategoryServiceWrapper extends TroubleTicketSubcategoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TroubleTicketSubcategoryServiceWrapper.class);


    public TroubleTicketSubcategoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TroubleTicketSubcategoryLocalService troubleTicketSubcategoryLocalService)
    {
        setWrappedService(troubleTicketSubcategoryLocalService);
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


    // Override custom finder method from impl
    @Override
    public TroubleTicketSubcategory getTroubleTicketSubcategory(String ttSubcategoryName) throws SystemException
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil
                    .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("ttSubcategoryName").eq(ttSubcategoryName)));
            List<TroubleTicketSubcategory> results = super.dynamicQuery(query);
            return results.isEmpty() ? null : results.get(0);
        }
        catch (Exception ex)
        {
            _logger.error("Error retrieving trouble ticket subcategory: " + ttSubcategoryName, ex);
            return null;
        }
    }


    // Override methods that need company ID handling
    @Override
    public TroubleTicketSubcategory addTroubleTicketSubcategory(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        troubleTicketSubcategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTroubleTicketSubcategory(troubleTicketSubcategory);
    }


    @Override
    public TroubleTicketSubcategory createTroubleTicketSubcategory(long ttSubcategoryIndex)
    {
        TroubleTicketSubcategory subcategory = super.createTroubleTicketSubcategory(ttSubcategoryIndex);
        subcategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subcategory;
    }


    @Override
    public TroubleTicketSubcategory fetchTroubleTicketSubcategory(long ttSubcategoryIndex)
    {
        TroubleTicketSubcategory subcategory = super.fetchTroubleTicketSubcategory(ttSubcategoryIndex);
        if (subcategory != null && subcategory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subcategory;
    }


    @Override
    public TroubleTicketSubcategory getTroubleTicketSubcategory(long ttSubcategoryIndex) throws PortalException
    {
        TroubleTicketSubcategory subcategory = super.getTroubleTicketSubcategory(ttSubcategoryIndex);
        if (subcategory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TroubleTicketSubcategory does not exist for current company");
        }
        return subcategory;
    }


    @Override
    public List<TroubleTicketSubcategory> getTroubleTicketSubcategories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTroubleTicketSubcategoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public TroubleTicketSubcategory updateTroubleTicketSubcategory(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        if (troubleTicketSubcategory.getCompanyId() == 0)
        {
            troubleTicketSubcategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTroubleTicketSubcategory(troubleTicketSubcategory);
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
        if (persistedModel instanceof TroubleTicketSubcategory)
        {
            TroubleTicketSubcategory subcategory = (TroubleTicketSubcategory) persistedModel;
            if (subcategory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TroubleTicketSubcategory does not exist for current company");
            }
        }
        return persistedModel;
    }
}