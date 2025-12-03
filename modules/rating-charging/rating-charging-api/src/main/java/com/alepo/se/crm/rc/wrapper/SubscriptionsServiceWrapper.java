package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalService;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceWrapper;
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

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SubscriptionsServiceWrapper extends SubscriptionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriptionsServiceWrapper.class);


    public SubscriptionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriptionsLocalService subscriptionsLocalService)
    {
        setWrappedService(subscriptionsLocalService);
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


    // Custom Methods with Company ID Restrictions
    @Override
    public Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex)
    {
        try
        {
            DynamicQuery dynamicQuery = dynamicQuery().add(PropertyFactoryUtil.forName("subscriberId").eq(subscriberIndex + ""));
            List<Subscriptions> list = dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && !list.isEmpty())
            {
                return list.get(0);
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return null;
    }


    @Override
    public Subscriptions fetchFromDatabase(Subscriptions subscriptions) throws SystemException
    {
        DynamicQuery dynamicQuery = dynamicQuery();
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : " + subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : " + subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : " + subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : " + subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
        }
        dynamicQuery.add(PropertyFactoryUtil.forName("subscriberId").eq(subscriptions.getSubscriberId()));
        List<Subscriptions> list = dynamicQuery(dynamicQuery, 0, 1);
        _logger.debug("Subscriptions .....: " + list.size() + " list:" + list);
        if (list != null && !list.isEmpty())
        {
            return list.get(0);
        }
        throw new SystemException("Subscription record not found with given identifier.");
    }


    @Override
    public Subscriptions fetchSubscriptionByIdentifier(Subscriptions subscriptions) throws SystemException, AlepoRollBackException
    {
        DynamicQuery dynamicQuery = dynamicQuery();
        boolean hasIdentifier = false;
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : " + subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : " + subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : " + subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : " + subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
            hasIdentifier = true;
        }
        if (hasIdentifier)
        {
            List<Subscriptions> list = dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && !list.isEmpty())
            {
                return list.get(0);
            }
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_MISSING_SUBSCRIPTION_IDENTIFIER);
        }
        return null;
    }


    @Override
    public Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException, AlepoRollBackException
    {
        String tableIdentifier = serviceIdentifierName;
        if (tableIdentifier.equalsIgnoreCase("usernai"))
        {
            tableIdentifier = "user_nai";
        }
        else if (tableIdentifier.equalsIgnoreCase("sipuri"))
        {
            tableIdentifier = "sip_uri";
        }
        DynamicQuery dynamicQuery = dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName(tableIdentifier.toLowerCase()).eq(serviceIdentifierValue));
        List<Subscriptions> list = dynamicQuery(dynamicQuery, 0, 1);
        if (list.size() == 1)
        {
            return list.get(0);
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_NO_SUBSCRIPTION_FOUND);
        }
    }


    // Standard CRUD operations with company ID handling
    @Override
    public Subscriptions addSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        subscriptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriptions(subscriptions);
    }


    @Override
    public Subscriptions createSubscriptions(long subscriptionId)
    {
        Subscriptions subscriptions = super.createSubscriptions(subscriptionId);
        subscriptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriptions;
    }


    @Override
    public Subscriptions fetchSubscriptions(long subscriptionId)
    {
        Subscriptions subscriptions = super.fetchSubscriptions(subscriptionId);
        if (subscriptions != null && subscriptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subscriptions;
    }


    @Override
    public Subscriptions getSubscriptions(long subscriptionId) throws PortalException
    {
        Subscriptions subscriptions = super.getSubscriptions(subscriptionId);
        if (subscriptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Subscriptions does not exist for current company");
        }
        return subscriptions;
    }


    @Override
    public Subscriptions updateSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        if (subscriptions.getCompanyId() == 0)
        {
            subscriptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSubscriptions(subscriptions);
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
        if (persistedModel instanceof Subscriptions)
        {
            Subscriptions subscriptions = (Subscriptions) persistedModel;
            if (subscriptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Subscriptions does not exist for current company");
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