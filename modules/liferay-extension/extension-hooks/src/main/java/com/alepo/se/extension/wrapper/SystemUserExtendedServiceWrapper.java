package com.alepo.se.extension.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalService;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SystemUserExtendedServiceWrapper extends SystemUserExtendedLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SystemUserExtendedServiceWrapper.class);


    public SystemUserExtendedServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        setWrappedService(systemUserExtendedLocalService);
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


    // Entity Management Methods
    @Override
    public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSystemUserExtended(systemUserExtended);
    }


    @Override
    public SystemUserExtended createSystemUserExtended(long userId)
    {
        SystemUserExtended systemUserExtended = super.createSystemUserExtended(userId);
        systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return systemUserExtended;
    }


    @Override
    public SystemUserExtended fetchSystemUserExtended(long userId)
    {
        SystemUserExtended systemUserExtended = super.fetchSystemUserExtended(userId);
        if (systemUserExtended != null && systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return systemUserExtended;
    }


    @Override
    public SystemUserExtended getSystemUserExtended(long userId) throws PortalException
    {
        SystemUserExtended systemUserExtended = super.getSystemUserExtended(userId);
        if (systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("SystemUserExtended does not exist for current company");
        }
        return systemUserExtended;
    }


    @Override
    public List<SystemUserExtended> getSystemUserExtendeds(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSystemUserExtendedsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public SystemUserExtended updateSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        if (systemUserExtended.getCompanyId() == 0)
        {
            systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSystemUserExtended(systemUserExtended);
    }


    // Special handling for User Management
    @Override
    public User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId, String timeZoneId, String firstName,
            String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail,
            List<com.liferay.portal.kernel.model.Address> addresses, List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses,
            List<com.liferay.portal.kernel.model.Phone> phones, List<com.liferay.portal.kernel.model.Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended)
    {
        systemUserExtended.setCompanyId(companyId);
        return super.addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, openId, locale,
                languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle,
                groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones, websites, announcementsDelivers,
                serviceContext, passwordPolicy, systemUserExtended);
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
        if (persistedModel instanceof SystemUserExtended)
        {
            SystemUserExtended systemUserExtended = (SystemUserExtended) persistedModel;
            if (systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("SystemUserExtended does not exist for current company");
            }
        }
        return persistedModel;
    }
}