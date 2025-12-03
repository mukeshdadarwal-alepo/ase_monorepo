package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalService;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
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
public class TieredTariffPolicyServiceWrapper extends TieredTariffPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TieredTariffPolicyServiceWrapper.class);


    public TieredTariffPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TieredTariffPolicyLocalService tieredTariffPolicyLocalService)
    {
        setWrappedService(tieredTariffPolicyLocalService);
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


    // Custom Methods from ServiceImpl with company ID restrictions
    @Override
    public TieredTariffPolicy getTieredTariffPolicy(String name)
    {
        TieredTariffPolicy tieredTariffPolicyObj = null;
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        try
        {
            List<TieredTariffPolicy> list = dynamicQuery(query);
            if (list != null && !list.isEmpty())
            {
                return list.get(0);
            }
        }
        catch (SystemException e)
        {
            _logger.error(e);
            tieredTariffPolicyObj = null;
        }
        return tieredTariffPolicyObj;
    }


    @Override
    public List<TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
        return dynamicQuery(query);
    }


    @Override
    public List<TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("ratingGroupidentifier").eq(ratingGroupIdentifier));
        return dynamicQuery(query);
    }


    // Standard CRUD operations with company ID handling
    @Override
    public TieredTariffPolicy addTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        tieredTariffPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTieredTariffPolicy(tieredTariffPolicy);
    }


    @Override
    public TieredTariffPolicy createTieredTariffPolicy(long tieredTariffPolicyId)
    {
        TieredTariffPolicy tieredTariffPolicy = super.createTieredTariffPolicy(tieredTariffPolicyId);
        tieredTariffPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return tieredTariffPolicy;
    }


    @Override
    public TieredTariffPolicy fetchTieredTariffPolicy(long tieredTariffPolicyId)
    {
        TieredTariffPolicy tieredTariffPolicy = super.fetchTieredTariffPolicy(tieredTariffPolicyId);
        if (tieredTariffPolicy != null && tieredTariffPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return tieredTariffPolicy;
    }


    @Override
    public TieredTariffPolicy getTieredTariffPolicy(long tieredTariffPolicyId) throws PortalException
    {
        TieredTariffPolicy tieredTariffPolicy = super.getTieredTariffPolicy(tieredTariffPolicyId);
        if (tieredTariffPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TieredTariffPolicy does not exist for current company");
        }
        return tieredTariffPolicy;
    }


    @Override
    public TieredTariffPolicy updateTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        if (tieredTariffPolicy.getCompanyId() == 0)
        {
            tieredTariffPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTieredTariffPolicy(tieredTariffPolicy);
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


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TieredTariffPolicy)
        {
            TieredTariffPolicy tieredTariffPolicy = (TieredTariffPolicy) persistedModel;
            if (tieredTariffPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TieredTariffPolicy does not exist for current company");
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