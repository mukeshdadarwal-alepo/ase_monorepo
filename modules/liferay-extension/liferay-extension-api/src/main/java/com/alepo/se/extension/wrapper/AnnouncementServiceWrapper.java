package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.Announcement;
import com.alepo.se.extension.service.AnnouncementLocalService;
import com.alepo.se.extension.service.AnnouncementLocalServiceWrapper;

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
public class AnnouncementServiceWrapper extends AnnouncementLocalServiceWrapper
{

    public static final Log _logger = LogFactoryUtil.getLog(AnnouncementServiceWrapper.class);


    public AnnouncementServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AnnouncementLocalService announcementLocalService)
    {
        setWrappedService(announcementLocalService);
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
    public Announcement addAnnouncement(Announcement announcement) throws SystemException
    {
        announcement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAnnouncement(announcement);
    }


    @Override
    public Announcement createAnnouncement(long announcementId)
    {
        Announcement announcement = super.createAnnouncement(announcementId);
        announcement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return announcement;
    }


    @Override
    public Announcement fetchAnnouncement(long announcementId)
    {
        Announcement announcement = super.fetchAnnouncement(announcementId);
        if (announcement != null && announcement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return announcement;
    }


    @Override
    public Announcement getAnnouncement(long announcementId) throws PortalException
    {
        Announcement announcement = super.getAnnouncement(announcementId);
        if (announcement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Announcement does not exist for current company");
        }
        return announcement;
    }


    @Override
    public Announcement updateAnnouncement(Announcement announcement)
    {
        if (announcement.getCompanyId() == 0)
        {
            announcement.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateAnnouncement(announcement);
    }


    // List retrieval with company filtering
    @Override
    public List<Announcement> getAnnouncements(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAnnouncementsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery handling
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


    // PersistedModel methods with company ID checks
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Announcement)
        {
            Announcement announcement = (Announcement) persistedModel;
            if (announcement.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Announcement does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL Query passthrough
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}