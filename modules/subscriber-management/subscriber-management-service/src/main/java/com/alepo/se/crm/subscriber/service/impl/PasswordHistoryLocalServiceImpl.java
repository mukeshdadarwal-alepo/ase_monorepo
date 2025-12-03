package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.service.base.PasswordHistoryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The PasswordHistoryLocalServiceImpl class provides a concrete implementation of the
 * PasswordHistoryLocalService interface. It encapsulates the logic for accessing and
 * manipulating password history data stored in the database. This service is used to
 * track the password change history of subscribers within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.PasswordHistory", service = AopService.class)
public class PasswordHistoryLocalServiceImpl extends PasswordHistoryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.PasswordHistoryLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of PasswordHistory entities associated with a given subscriber
     * index. This method is typically used to audit or verify past passwords used by a
     * subscriber.
     * 
     * @param subscriberIndex The unique identifier of the subscriber whose password
     *            history is being queried.
     * @return A list of PasswordHistory objects associated with the subscriber index, or
     *         an empty list if no history is found.
     *
     * @AIGeneratedComment.
     */
    public List<PasswordHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        try
        {
            return passwordHistoryPersistence.findBySubscriberIndex(subscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception e)
        {
            return null;
        }
    }
}
