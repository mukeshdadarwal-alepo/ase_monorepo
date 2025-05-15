package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.HolidayPolicy;
import com.alepo.se.crm.rc.service.HolidayPolicyLocalService;
import com.alepo.se.crm.rc.service.HolidayPolicyLocalServiceWrapper;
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
public class HolidayPolicyServiceWrapper extends HolidayPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(HolidayPolicyServiceWrapper.class);


    public HolidayPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(HolidayPolicyLocalService holidayPolicyLocalService)
    {
        setWrappedService(holidayPolicyLocalService);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public HolidayPolicy deleteHolidayPolicy(HolidayPolicy holidayPolicy) throws SystemException
    {
        if (holidayPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException("Cannot delete HolidayPolicy from different company");
        }
        return super.deleteHolidayPolicy(holidayPolicy);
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
    public HolidayPolicy addHolidayPolicy(HolidayPolicy holidayPolicy)
    {
        holidayPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addHolidayPolicy(holidayPolicy);
    }


    @Override
    public HolidayPolicy createHolidayPolicy(long holidayPolicyIndex)
    {
        HolidayPolicy holidayPolicy = super.createHolidayPolicy(holidayPolicyIndex);
        holidayPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return holidayPolicy;
    }


    @Override
    public HolidayPolicy updateHolidayPolicy(HolidayPolicy holidayPolicy)
    {
        if (holidayPolicy.getCompanyId() == 0)
        {
            holidayPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateHolidayPolicy(holidayPolicy);
    }


    @Override
    public HolidayPolicy deleteHolidayPolicy(long holidayPolicyIndex) throws PortalException
    {
        HolidayPolicy holidayPolicy = super.getHolidayPolicy(holidayPolicyIndex);
        if (holidayPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete HolidayPolicy from different company");
        }
        return super.deleteHolidayPolicy(holidayPolicyIndex);
    }


    @Override
    public HolidayPolicy fetchHolidayPolicy(long holidayPolicyIndex)
    {
        HolidayPolicy holidayPolicy = super.fetchHolidayPolicy(holidayPolicyIndex);
        if (holidayPolicy != null && holidayPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return holidayPolicy;
    }


    @Override
    public HolidayPolicy getHolidayPolicy(long holidayPolicyIndex) throws PortalException
    {
        HolidayPolicy holidayPolicy = super.getHolidayPolicy(holidayPolicyIndex);
        if (holidayPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("HolidayPolicy does not exist for current company");
        }
        return holidayPolicy;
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof HolidayPolicy)
        {
            HolidayPolicy holidayPolicy = (HolidayPolicy) persistedModel;
            if (holidayPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("HolidayPolicy does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<HolidayPolicy> getHolidayPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getHolidayPoliciesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}