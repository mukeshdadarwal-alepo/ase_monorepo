package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalService;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class TroubleTicketCategoryServiceWrapper extends TroubleTicketCategoryLocalServiceWrapper
{

    public TroubleTicketCategoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TroubleTicketCategoryLocalService troubleTicketCategoryLocalService)
    {
        setWrappedService(troubleTicketCategoryLocalService);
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


    // Custom Method from LocalServiceImpl
    @Override
    public TroubleTicketCategory getTroubleTicketCategory(String ttCategoryName) throws SystemException
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil
                    .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("ttCategoryName").eq(ttCategoryName)));
            return (TroubleTicketCategory) super.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }


    // Base CRUD Operations with Company ID handling
    @Override
    public TroubleTicketCategory addTroubleTicketCategory(TroubleTicketCategory troubleTicketCategory)
    {
        troubleTicketCategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTroubleTicketCategory(troubleTicketCategory);
    }


    @Override
    public TroubleTicketCategory createTroubleTicketCategory(long ttCategoryIndex)
    {
        TroubleTicketCategory category = super.createTroubleTicketCategory(ttCategoryIndex);
        category.setCompanyId(CompanyThreadLocal.getCompanyId());
        return category;
    }


    @Override
    public TroubleTicketCategory fetchTroubleTicketCategory(long ttCategoryIndex)
    {
        TroubleTicketCategory category = super.fetchTroubleTicketCategory(ttCategoryIndex);
        if (category != null && category.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return category;
    }


    @Override
    public TroubleTicketCategory getTroubleTicketCategory(long ttCategoryIndex) throws PortalException
    {
        TroubleTicketCategory category = super.getTroubleTicketCategory(ttCategoryIndex);
        if (category.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TroubleTicketCategory does not exist for current company");
        }
        return category;
    }


    @Override
    public TroubleTicketCategory updateTroubleTicketCategory(TroubleTicketCategory troubleTicketCategory)
    {
        if (troubleTicketCategory.getCompanyId() == 0)
        {
            troubleTicketCategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTroubleTicketCategory(troubleTicketCategory);
    }


    @Override
    public List<TroubleTicketCategory> getTroubleTicketCategories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTroubleTicketCategoriesCount()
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TroubleTicketCategory)
        {
            TroubleTicketCategory category = (TroubleTicketCategory) persistedModel;
            if (category.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TroubleTicketCategory does not exist for current company");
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