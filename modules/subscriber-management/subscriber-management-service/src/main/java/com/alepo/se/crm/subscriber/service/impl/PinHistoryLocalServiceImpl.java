package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.service.base.PinHistoryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing pin histories. This class
 * handles the business logic for storing and retrieving pin change records specific to
 * subscribers. It extends the base service implementation class that provides the
 * connection to the persistence layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.PinHistory", service = AopService.class)
public class PinHistoryLocalServiceImpl extends PinHistoryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.PinHistoryLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.PinHistoryLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of PinHistory objects associated with a given subscriber index.
     * This method is typically used to fetch the pin change history for a specific
     * subscriber.
     * 
     * @param subscriberIndex The index of the subscriber whose pin history is being
     *            requested.
     * @return A list of PinHistory objects corresponding to the subscriber's pin changes.
     *
     * @AIGeneratedComment.
     */
    public List<PinHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        try
        {
            return pinHistoryPersistence.findBySubscriberIndex(subscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception e)
        {
            return null;
        }
    }
}
