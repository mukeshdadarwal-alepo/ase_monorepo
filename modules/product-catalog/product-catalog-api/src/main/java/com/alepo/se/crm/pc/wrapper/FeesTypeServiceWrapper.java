package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchFeesTypeException;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.service.FeesTypeLocalService;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceWrapper;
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
public class FeesTypeServiceWrapper extends FeesTypeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(FeesTypeServiceWrapper.class);


    public FeesTypeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(FeesTypeLocalService feesTypeLocalService)
    {
        setWrappedService(feesTypeLocalService);
    }


    // Dynamic query methods with company ID restrictions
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Custom finder methods - using persistence directly as they already handle company
    // ID
    @Override
    public FeesType findByName(String name) throws NoSuchFeesTypeException, SystemException
    {
        return super.findByName(name);
    }


    @Override
    public FeesType findByGLCode(int glCode)
    {
        return super.findByGLCode(glCode);
    }


    @Override
    public List<FeesType> findByFeeCategory(int category)
    {
        return super.findByFeeCategory(category);
    }


    // Base operations with company ID handling
    @Override
    public FeesType addFeesType(FeesType feesType)
    {
        feesType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addFeesType(feesType);
    }


    @Override
    public FeesType createFeesType(long feeTypeIndex)
    {
        FeesType feesType = super.createFeesType(feeTypeIndex);
        feesType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return feesType;
    }


    @Override
    public FeesType fetchFeesType(long feeTypeIndex)
    {
        FeesType feesType = super.fetchFeesType(feeTypeIndex);
        if (feesType != null && feesType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return feesType;
    }


    @Override
    public FeesType getFeesType(long feeTypeIndex) throws PortalException
    {
        FeesType feesType = super.getFeesType(feeTypeIndex);
        if (feesType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("FeesType does not exist for current company");
        }
        return feesType;
    }


    @Override
    public List<FeesType> getFeesTypes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getFeesTypesCount()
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
        if (persistedModel instanceof FeesType)
        {
            FeesType feesType = (FeesType) persistedModel;
            if (feesType.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("FeesType does not exist for current company");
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