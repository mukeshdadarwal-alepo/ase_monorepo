package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.TieredTariff;
import com.alepo.se.crm.rc.service.TieredTariffLocalService;
import com.alepo.se.crm.rc.service.TieredTariffLocalServiceWrapper;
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
public class TieredTariffServiceWrapper extends TieredTariffLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TieredTariffServiceWrapper.class);


    public TieredTariffServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TieredTariffLocalService tieredTariffLocalService)
    {
        setWrappedService(tieredTariffLocalService);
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


    // Standard CRUD operations with company ID handling
    @Override
    public TieredTariff addTieredTariff(TieredTariff tieredTariff) throws SystemException
    {
        tieredTariff.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTieredTariff(tieredTariff);
    }


    @Override
    public TieredTariff createTieredTariff(long tieredTariffId)
    {
        TieredTariff tieredTariff = super.createTieredTariff(tieredTariffId);
        tieredTariff.setCompanyId(CompanyThreadLocal.getCompanyId());
        return tieredTariff;
    }


    @Override
    public TieredTariff fetchTieredTariff(long tieredTariffId)
    {
        TieredTariff tieredTariff = super.fetchTieredTariff(tieredTariffId);
        if (tieredTariff != null && tieredTariff.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return tieredTariff;
    }


    @Override
    public TieredTariff getTieredTariff(long tieredTariffId) throws PortalException
    {
        TieredTariff tieredTariff = super.getTieredTariff(tieredTariffId);
        if (tieredTariff.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TieredTariff does not exist for current company");
        }
        return tieredTariff;
    }


    @Override
    public TieredTariff updateTieredTariff(TieredTariff tieredTariff) throws SystemException
    {
        if (tieredTariff.getCompanyId() == 0)
        {
            tieredTariff.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTieredTariff(tieredTariff);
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
        if (persistedModel instanceof TieredTariff)
        {
            TieredTariff tieredTariff = (TieredTariff) persistedModel;
            if (tieredTariff.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TieredTariff does not exist for current company");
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