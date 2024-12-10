package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberAccountException;
import com.alepo.se.crm.subscriber.service.base.SubscriberAccountLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.SubscriberAccount;


/**
 * Provides a concrete implementation of the SubscriberAccountLocalService interface to
 * manage subscriber account data. This service handles business logic related to
 * subscriber accounts, such as retrieval, update, and deletion of account information in
 * a localized context.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberAccount", service = AopService.class)
public class SubscriberAccountLocalServiceImpl extends SubscriberAccountLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberAccountLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberAccountLocalServiceUtil</code>.
     */

    private final static Log logger = LogFactoryUtil.getLog(SubscriberAccountLocalServiceImpl.class);


    /**
     * Retrieves the SubscriberAccount object associated with the given subscriber index.
     * If the subscriber index does not correspond to an existing account, this method may
     * return null or throw an exception, depending on the implementation.
     *
     * @param subscriberIndex The unique index of the subscriber to retrieve the account
     *            for.
     * @return The SubscriberAccount object for the specified subscriber index, or null if
     *         not found.
     *
     * @AIGeneratedComment.
     */
    public SubscriberAccount getSubscriberAccountBySubscriberIndex(long subscriberIndex)
    {
        SubscriberAccount subscriberAccount = null;
        try
        {
            subscriberAccount = this.subscriberAccountPersistence.findBySubscriberAccountBySubscriberIndex(subscriberIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriberAccountException e)
        {
            logger.warn(" SubscriberAccount not found with the given subscriberIndex:" + subscriberIndex + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.warn(" Failed to get SubscriberAccount with the given subscriberIndex:" + subscriberIndex + e.getMessage());
        }
        return subscriberAccount;
    }
}
