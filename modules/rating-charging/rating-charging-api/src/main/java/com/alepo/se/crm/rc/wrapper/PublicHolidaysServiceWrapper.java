package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.PublicHolidays;
import com.alepo.se.crm.rc.service.PublicHolidaysLocalService;
import com.alepo.se.crm.rc.service.PublicHolidaysLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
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
public class PublicHolidaysServiceWrapper extends PublicHolidaysLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PublicHolidaysServiceWrapper.class);


    public PublicHolidaysServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PublicHolidaysLocalService publicHolidaysLocalService)
    {
        setWrappedService(publicHolidaysLocalService);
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
    public PublicHolidays addPublicHolidays(PublicHolidays publicHolidays)
    {
        publicHolidays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPublicHolidays(publicHolidays);
    }


    @Override
    public PublicHolidays createPublicHolidays(long publicHolidayIndex)
    {
        PublicHolidays publicHolidays = super.createPublicHolidays(publicHolidayIndex);
        publicHolidays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return publicHolidays;
    }


    @Override
    public PublicHolidays updatePublicHolidays(PublicHolidays publicHolidays)
    {
        if (publicHolidays.getCompanyId() == 0)
        {
            publicHolidays.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePublicHolidays(publicHolidays);
    }


    @Override
    public PublicHolidays deletePublicHolidays(long publicHolidayIndex) throws PortalException
    {
        PublicHolidays publicHolidays = super.getPublicHolidays(publicHolidayIndex);
        if (publicHolidays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete PublicHolidays from different company");
        }
        return super.deletePublicHolidays(publicHolidayIndex);
    }


    @Override
    public PublicHolidays deletePublicHolidays(PublicHolidays publicHolidays)
    {
        if (publicHolidays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete PublicHolidays from different company");
            return publicHolidays;
        }
        return super.deletePublicHolidays(publicHolidays);
    }


    @Override
    public PublicHolidays fetchPublicHolidays(long publicHolidayIndex)
    {
        PublicHolidays publicHolidays = super.fetchPublicHolidays(publicHolidayIndex);
        if (publicHolidays != null && publicHolidays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return publicHolidays;
    }


    @Override
    public PublicHolidays getPublicHolidays(long publicHolidayIndex) throws PortalException
    {
        PublicHolidays publicHolidays = super.getPublicHolidays(publicHolidayIndex);
        if (publicHolidays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PublicHolidays does not exist for current company");
        }
        return publicHolidays;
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
        if (persistedModel instanceof PublicHolidays)
        {
            PublicHolidays publicHolidays = (PublicHolidays) persistedModel;
            if (publicHolidays.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PublicHolidays does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<PublicHolidays> getPublicHolidayses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPublicHolidaysesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}