package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.base.SubscriberHierarchyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing subscriber hierarchies. This
 * class handles business logic associated with subscriber hierarchy operations. It
 * extends the SubscriberHierarchyLocalServiceBaseImpl to utilize common service
 * functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberHierarchy", service = AopService.class)
public class SubscriberHierarchyLocalServiceImpl extends SubscriberHierarchyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil</code
     * >.
     */

    private final static Log logger = LogFactoryUtil.getLog(SubscriberHierarchyLocalServiceImpl.class);


    /**
     * Retrieves the SubscriberHierarchy object associated with the specified subscriber
     * index. This method is used to fetch the hierarchy information of a single
     * subscriber based on their index.
     *
     * @param SubscriberIndex The index of the subscriber whose hierarchy information is
     *            being requested.
     * @return The SubscriberHierarchy object for the given subscriber index, or null if
     *         it does not exist.
     *
     * @AIGeneratedComment.
     */
    public SubscriberHierarchy findBySubscriberIndex(long SubscriberIndex)
    {
        try
        {
            return this.subscriberHierarchyPersistence.findBySubscriberIndex(SubscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException | NoSuchSubscriberHierarchyException e)
        {
            return null;
        }
    }


    /**
     * Finds and returns the SubscriberHierarchy object associated with the given
     * subscriber ID. This method provides a way to retrieve hierarchy data based on a
     * subscriber's unique identifier.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @return The SubscriberHierarchy object corresponding to the given subscriber ID, or
     *         null if not found.
     *
     * @AIGeneratedComment.
     */
    public SubscriberHierarchy findBySubscriberId(String subscriberId)
    {
        try
        {
            return this.subscriberHierarchyPersistence.findBySubscriberId(subscriberId, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException | NoSuchSubscriberHierarchyException e)
        {
            return null;
        }
    }


    /**
     * Finds and returns a list of SubscriberHierarchy objects that have the specified
     * subscriber index as their parent. This method is typically used to retrieve all
     * direct children in the hierarchy.
     *
     * @param parentSubscriberIndex The subscriber index of the parent for which child
     *            hierarchies are to be found.
     * @return A list of SubscriberHierarchy objects that are children of the specified
     *         parent subscriber.
     * @throws SystemException If there is a system-level error during the operation.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex) throws SystemException
    {
        try
        {
            return this.subscriberHierarchyPersistence.findByParentSubscriberIndex(parentSubscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a map of subscriber hierarchy levels and their corresponding
     * SubscriberHierarchy objects for a given subscriber. The map's keys represent the
     * hierarchy levels, and the values are the SubscriberHierarchy objects at each level.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the hierarchy is
     *            to be retrieved.
     * @return A Map where the keys are integers representing hierarchy levels and the
     *         values are SubscriberHierarchy objects.
     *
     * @AIGeneratedComment.
     */
    public Map<Integer, SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex)
    {
        Map<Integer, SubscriberHierarchy> levelMap = new TreeMap<>();
        logger.info("Getting Hierarchy for Subscriber " + subscriberIndex);
        try
        {
            SubscriberHierarchy hierarchy = getSubscriberHierarchy(subscriberIndex);
            if (hierarchy == null)
            {
                logger.info("Subscriber Hierarchy not found for user.");
                return levelMap;
            }
            int level = hierarchy.getLevel();
            levelMap.put(level, hierarchy);
            Long parentIndex = hierarchy.getParentSubscriberIndex();
            while (parentIndex != 0)
            {
                SubscriberHierarchy subHierarchy = getSubscriberHierarchy(parentIndex);
                if (subHierarchy != null)
                {
                    parentIndex = subHierarchy.getParentSubscriberIndex();
                    levelMap.put(subHierarchy.getLevel(), subHierarchy);
                }
            }
            return levelMap;
        }
        catch (Exception ex)
        {
            logger.error("Error while fetching subscriber hierarchy for index " + subscriberIndex, ex);
            return null;
        }
    }
}
