package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.service.SubscriberNotificationPreferencesLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberNotificationPreferencesLocalServiceWrapper;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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
public class SubscriberNotificationPreferencesServiceWrapper extends SubscriberNotificationPreferencesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberNotificationPreferencesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberNotificationPreferences does not exist for current company";


    public SubscriberNotificationPreferencesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberNotificationPreferencesLocalService service)
    {
        setWrappedService(service);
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


    // Override custom finder methods from implementation
    @Override
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex)
    {
        try
        {
            return super.findByEventNameAndSubscriberIndex(eventName, subscriberIndex);
        }
        catch (Exception e)
        {
            _logger.debug("Error finding notification preferences", e);
            return null;
        }
    }


    @Override
    public List<SubscriberNotificationPreferences> findByEventName(String eventName)
    {
        try
        {
            return super.findByEventName(eventName);
        }
        catch (Exception e)
        {
            _logger.debug("Error finding notification preferences by event name", e);
            return null;
        }
    }


    @Override
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex)
    {
        try
        {
            return super.findBySubscriberIndex(subscriberIndex);
        }
        catch (Exception e)
        {
            _logger.debug("Error finding notification preferences by subscriber index", e);
            return null;
        }
    }


    // CRUD Operations
    @Override
    public SubscriberNotificationPreferences addSubscriberNotificationPreferences(SubscriberNotificationPreferences preferences)
            throws SystemException
    {
        preferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberNotificationPreferences(preferences);
    }


    @Override
    public SubscriberNotificationPreferences createSubscriberNotificationPreferences(SubscriberNotificationPreferencesPK preferencesKey)
    {
        SubscriberNotificationPreferences preferences = super.createSubscriberNotificationPreferences(preferencesKey);
        preferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return preferences;
    }


    @Override
    public SubscriberNotificationPreferences updateSubscriberNotificationPreferences(SubscriberNotificationPreferences preferences)
    {
        if (preferences.getCompanyId() == 0)
        {
            preferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberNotificationPreferences(preferences);
    }


    @Override
    public SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(SubscriberNotificationPreferencesPK preferencesKey)
            throws PortalException
    {
        SubscriberNotificationPreferences preferences = fetchSubscriberNotificationPreferences(preferencesKey);
        if (preferences == null)
        {
            throw new PortalException("Notification preferences not found with key: " + preferencesKey);
        }
        if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberNotificationPreferences(preferencesKey);
    }


    @Override
    public SubscriberNotificationPreferences fetchSubscriberNotificationPreferences(SubscriberNotificationPreferencesPK preferencesKey)
    {
        SubscriberNotificationPreferences preferences = super.fetchSubscriberNotificationPreferences(preferencesKey);
        if (preferences != null && preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return preferences;
    }


    @Override
    public SubscriberNotificationPreferences getSubscriberNotificationPreferences(SubscriberNotificationPreferencesPK preferencesKey)
            throws PortalException
    {
        SubscriberNotificationPreferences preferences = super.getSubscriberNotificationPreferences(preferencesKey);
        if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return preferences;
    }


    // List and Count methods
    @Override
    public List<SubscriberNotificationPreferences> getSubscriberNotificationPreferenceses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberNotificationPreferencesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberNotificationPreferences)
        {
            SubscriberNotificationPreferences preferences = (SubscriberNotificationPreferences) persistedModel;
            if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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