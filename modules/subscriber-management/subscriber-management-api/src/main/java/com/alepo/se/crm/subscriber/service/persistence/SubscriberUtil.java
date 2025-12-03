package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.Subscriber;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The SubscriberUtil class provides static utility methods for managing Subscriber
 * objects. It includes operations such as updating, querying, and caching of subscriber
 * data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberUtil
{

    /**
     * Clears the cache for all subscribers. This method is used to clear the entire
     * cache, ensuring that subsequent data retrieval will be from the latest state of the
     * database.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * Clears the cache for a specific subscriber. This method is called to ensure that
     * the most up-to-date information is retrieved from the database rather than from a
     * potentially outdated cache.
     *
     * @param subscriber The subscriber for which the cache should be cleared.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache(Subscriber subscriber)
    {
        getPersistence().clearCache(subscriber);
    }


    /**
     * Counts the number of subscribers that match a dynamic query. This method is useful
     * for getting the total number of subscribers that satisfy certain criteria.
     *
     * @param dynamicQuery The dynamic query to execute.
     * @return The number of subscribers that match the criteria of the query.
     *
     * @AIGeneratedComment.
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * Fetches a map of subscribers using a set of primary keys. This method is useful for
     * retrieving multiple subscribers at once by their unique identifiers.
     *
     * @param primaryKeys The set of primary keys representing the subscribers to fetch.
     * @return A map where each key is a primary key and the corresponding value is the
     *         fetched Subscriber.
     *
     * @AIGeneratedComment.
     */
    public static Map<Serializable, Subscriber> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * Retrieves a list of subscribers based on a dynamic query. This method is used for
     * searching subscribers without the need for pagination or sorting.
     *
     * @param dynamicQuery The dynamic query to execute.
     * @return A list of Subscriber objects that match the criteria of the query.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * Retrieves a list of subscribers based on a dynamic query with pagination. This
     * method is suitable for implementing paginated search functionality.
     *
     * @param dynamicQuery The dynamic query to execute.
     * @param start The starting index of the result set.
     * @param end The ending index of the result set.
     * @return A list of Subscriber objects that match the criteria of the query.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Retrieves a list of subscribers based on a dynamic query with pagination and
     * sorting. This method allows for complex searches and filtering with paging and
     * ordered results.
     *
     * @param dynamicQuery The dynamic query to execute.
     * @param start The starting index of the result set.
     * @param end The ending index of the result set.
     * @param orderByComparator The comparator to determine the order of the results.
     * @return A list of Subscriber objects that match the criteria of the query.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Updates the subscriber details in the database. This method is used when only the
     * subscriber information needs to be updated without additional context.
     *
     * @param subscriber The subscriber object that contains the updated information.
     * @return The updated Subscriber object with changes persisted to the database.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber update(Subscriber subscriber)
    {
        return getPersistence().update(subscriber);
    }


    /**
     * Updates the subscriber details in the database and applies additional context from
     * the ServiceContext. This method is used when subscriber information needs to be
     * updated along with service context attributes like audit fields.
     *
     * @param subscriber The subscriber object that contains the updated information.
     * @param serviceContext The service context to apply during the update operation.
     * @return The updated Subscriber object with changes persisted to the database.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber update(Subscriber subscriber, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriber, serviceContext);
    }


    public static Subscriber findBysubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBysubscriberId(subscriberId);
    }


    /**
     * Fetches a subscriber by their subscriber ID.
     *
     * This method is a convenience wrapper that retrieves a subscriber based on their
     * unique subscriber ID. It uses default cache settings and is typically used when the
     * cache preference is not a concern.
     *
     * @param subscriberId The subscriber ID used to locate the subscriber.
     * @return The subscriber with the specified ID, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBysubscriberId(String subscriberId)
    {
        return getPersistence().fetchBysubscriberId(subscriberId);
    }


    /**
     * Fetches a subscriber by subscriber ID, with an option to use cache.
     *
     * This method retrieves a subscriber based on their subscriber ID and allows the
     * caller to specify whether to use the finder cache. Using the cache can reduce
     * database load by reusing previously retrieved data.
     *
     * @param subscriberId The subscriber ID used to locate the subscriber.
     * @param useFinderCache A boolean flag indicating whether to use the finder cache.
     * @return The subscriber with the specified ID, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBysubscriberId(String subscriberId, boolean useFinderCache)
    {
        return getPersistence().fetchBysubscriberId(subscriberId, useFinderCache);
    }


    public static Subscriber removeBysubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().removeBysubscriberId(subscriberId);
    }


    /**
     * Counts the number of records with a specific subscriber ID.
     *
     * This method is used to determine the total number of records in the database that
     * correspond to a particular subscriber ID. This can be useful for validating the
     * uniqueness of subscriber IDs or for audit purposes.
     *
     * @param subscriberId The subscriber ID to count occurrences of.
     * @return The count of records with the specified subscriber ID.
     *
     * @AIGeneratedComment.
     */
    public static int countBysubscriberId(String subscriberId)
    {
        return getPersistence().countBysubscriberId(subscriberId);
    }


    /**
     * Finds a subscriber associated with a specific device token.
     *
     * This method searches for a subscriber who is linked to the given device token. It
     * is expected to return a single subscriber, as device tokens are typically unique to
     * each subscriber.
     *
     * @param deviceToken The device token used to locate the subscriber.
     * @return The subscriber associated with the device token.
     * @throws NoSuchSubscriberException If no subscriber is found with the given device
     *             token.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber findBySubscriberAssociatedWithToken(String deviceToken)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Fetches a subscriber associated with a specific device token.
     *
     * This method retrieves a subscriber who is linked to the given device token. It is a
     * convenience method that uses the default cache settings.
     *
     * @param deviceToken The device token used to filter the subscriber.
     * @return The subscriber associated with the device token, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken)
    {
        return getPersistence().fetchBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Fetches a subscriber associated with a specific device token, with an option to use
     * cache.
     *
     * This method retrieves a subscriber linked to a device token. It allows the caller
     * to specify whether to use the finder cache, which can improve performance by
     * avoiding repeated database queries for the same data.
     *
     * @param deviceToken The device token used to filter the subscriber.
     * @param useFinderCache A boolean flag indicating whether to use the finder cache.
     * @return The subscriber associated with the device token, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberAssociatedWithToken(deviceToken, useFinderCache);
    }


    /**
     * Removes a subscriber associated with a specific device token.
     *
     * This method deletes a subscriber record that is linked to the given device token.
     * It is typically used when a device is no longer in use or when cleaning up
     * subscriber records.
     *
     * @param deviceToken The device token used to identify the subscriber to remove.
     * @return The removed subscriber, or null if no subscriber was found for the token.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber removeBySubscriberAssociatedWithToken(String deviceToken)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().removeBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Counts the number of subscribers associated with a given device token.
     *
     * This method calculates the total number of subscribers that are linked to a
     * specific device token. It is useful for determining the number of devices
     * associated with a single subscriber.
     *
     * @param deviceToken The device token used to filter subscribers.
     * @return The count of subscribers associated with the device token.
     *
     * @AIGeneratedComment.
     */
    public static int countBySubscriberAssociatedWithToken(String deviceToken)
    {
        return getPersistence().countBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Retrieves a list of all subscribers associated with a specific plan.
     *
     * This method fetches all subscribers that are associated with the plan identified by
     * PIndex. It is typically used when the full list of associated subscribers is needed
     * without pagination.
     *
     * @param PIndex The plan index used to filter subscribers.
     * @return A list of subscribers associated with the specified plan.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Retrieves a paginated list of subscribers associated with a specific plan.
     *
     * This method is used to fetch a subset of subscribers based on their plan index. The
     * result is paginated using the provided start and end parameters to limit the number
     * of subscribers returned.
     *
     * @param PIndex The plan index used to filter subscribers.
     * @param start The starting index of the result set to return.
     * @param end The ending index of the result set to return.
     * @return A list of subscribers that are associated with the specified plan within
     *         the given range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end);
    }


    /**
     * Retrieves a paginated list of subscribers associated with a specific plan
     * identified by PIndex, ordered by the provided comparator. This method does not use
     * a finder cache.
     *
     * @param PIndex The index or identifier of the plan for which to find associated
     *            subscribers.
     * @param start The starting index of the result set for pagination.
     * @param end The ending index of the result set for pagination.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @return A list of Subscriber objects associated with the specified plan within the
     *         specified range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end, orderByComparator);
    }


    /**
     * Retrieves a paginated list of subscribers associated with a specific plan
     * identified by PIndex, ordered by the provided comparator. Optionally uses a finder
     * cache to improve performance.
     *
     * @param PIndex The index or identifier of the plan for which to find associated
     *            subscribers.
     * @param start The starting index of the result set for pagination.
     * @param end The ending index of the result set for pagination.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @param useFinderCache A boolean flag indicating whether to use the finder cache.
     * @return A list of Subscriber objects associated with the specified plan within the
     *         specified range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end,
            OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Finds the first subscriber in the order specified by orderByComparator that is
     * associated with the plan identified by PIndex. This method is useful for retrieving
     * the earliest added or modified subscriber for a plan. It differs from
     * fetchBySubscriberAssociatedWithPlan_First by ensuring a result is returned.
     *
     * @param PIndex The index or identifier of the plan.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @return The first Subscriber associated with the specified plan.
     * @throws NoSuchSubscriberException If no such subscriber could be found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber findBySubscriberAssociatedWithPlan_First(long PIndex, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_First(PIndex, orderByComparator);
    }


    /**
     * Fetches the first subscriber in the order specified by orderByComparator that is
     * associated with the plan identified by PIndex. This method is useful for retrieving
     * the earliest added or modified subscriber for a plan.
     *
     * @param PIndex The index or identifier of the plan.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @return The first Subscriber associated with the specified plan or null if none
     *         found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBySubscriberAssociatedWithPlan_First(long PIndex, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAssociatedWithPlan_First(PIndex, orderByComparator);
    }


    /**
     * Finds the last subscriber in the order specified by orderByComparator that is
     * associated with the plan identified by PIndex. This method is useful for retrieving
     * the most recently added or modified subscriber for a plan. It differs from
     * fetchBySubscriberAssociatedWithPlan_Last by ensuring a result is returned.
     *
     * @param PIndex The index or identifier of the plan.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @return The last Subscriber associated with the specified plan.
     * @throws NoSuchSubscriberException If no such subscriber could be found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber findBySubscriberAssociatedWithPlan_Last(long PIndex, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_Last(PIndex, orderByComparator);
    }


    /**
     * Fetches the last subscriber in the order specified by orderByComparator that is
     * associated with the plan identified by PIndex. This method is useful for retrieving
     * the most recently added or modified subscriber for a plan.
     *
     * @param PIndex The index or identifier of the plan.
     * @param orderByComparator The comparator to define the order of the subscribers.
     * @return The last Subscriber associated with the specified plan or null if none
     *         found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchBySubscriberAssociatedWithPlan_Last(long PIndex, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAssociatedWithPlan_Last(PIndex, orderByComparator);
    }


    public static Subscriber[] findBySubscriberAssociatedWithPlan_PrevAndNext(long subscriberIndex, long PIndex,
            OrderByComparator<Subscriber> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_PrevAndNext(subscriberIndex, PIndex, orderByComparator);
    }


    /**
     * Removes all subscribers that are associated with a specific plan identified by
     * PIndex.
     *
     * @param PIndex The index or identifier of the plan from which to remove associated
     *            subscribers.
     *
     * @AIGeneratedComment.
     */
    public static void removeBySubscriberAssociatedWithPlan(long PIndex)
    {
        getPersistence().removeBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Counts the number of subscribers associated with a specific plan identified by
     * PIndex.
     *
     * @param PIndex The index or identifier of the plan for which to count associated
     *            subscribers.
     * @return The number of subscribers associated with the specified plan.
     *
     * @AIGeneratedComment.
     */
    public static int countBySubscriberAssociatedWithPlan(long PIndex)
    {
        return getPersistence().countBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Retrieves a list of all subscribers who are either active or inactive based on the
     * provided userActive flag.
     *
     * @param userActive A boolean flag indicating whether to find active (true) or
     *            inactive (false) subscribers.
     * @return A list of all Subscriber objects that meet the active/inactive criteria.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive)
    {
        return getPersistence().findByActiveSubscriber(userActive);
    }


    /**
     * Retrieves a paginated list of subscribers who are either active or inactive based
     * on the provided userActive flag. The result list is constrained between the indices
     * 'start' and 'end' for pagination purposes.
     *
     * @param userActive A boolean flag indicating whether to find active (true) or
     *            inactive (false) subscribers.
     * @param start The starting index of the result set for pagination.
     * @param end The ending index of the result set for pagination.
     * @return A list of Subscriber objects that meet the active/inactive criteria within
     *         the specified range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end);
    }


    /**
     * Retrieves a range of subscribers with the specified active status, sorted according
     * to the provided comparator. This method is similar to findByActiveSubscriber with
     * useFinderCache but does not provide the option to use the finder cache. It is used
     * to obtain a paginated list of Subscriber entities from the database that have an
     * active status matching the provided boolean flag, using the provided comparator for
     * sorting.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param start The starting index of the range of subscribers to retrieve.
     * @param end The ending index of the range of subscribers to retrieve.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @return A list of subscribers matching the active status within the specified
     *         range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end, orderByComparator);
    }


    /**
     * Retrieves a range of subscribers with the specified active status, sorted according
     * to the provided comparator. This method is used to obtain a paginated list of
     * Subscriber entities from the database that have an active status matching the
     * provided boolean flag, using the provided comparator for sorting and optionally
     * using the finder cache.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param start The starting index of the range of subscribers to retrieve.
     * @param end The ending index of the range of subscribers to retrieve.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @param useFinderCache Whether to use the finder cache for this operation.
     * @return A list of subscribers matching the active status within the specified
     *         range.
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end, OrderByComparator<Subscriber> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Finds the first subscriber with the specified active status according to the order
     * specified by the comparator. Unlike fetchByActiveSubscriber_First, this method
     * throws an exception if no subscriber is found. It is used to retrieve the first
     * Subscriber entity that has an active status matching the provided boolean flag,
     * using the provided comparator for sorting.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @return The first subscriber matching the active status.
     * @throws NoSuchSubscriberException If no subscriber with the active status is found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber findByActiveSubscriber_First(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_First(userActive, orderByComparator);
    }


    /**
     * Fetches the first subscriber with the specified active status according to the
     * order specified by the comparator. This method attempts to retrieve the first
     * Subscriber entity from the cache or the database that has an active status that
     * matches the provided boolean flag, using the provided comparator for sorting.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @return The first subscriber matching the active status, or null if no subscriber
     *         is found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchByActiveSubscriber_First(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchByActiveSubscriber_First(userActive, orderByComparator);
    }


    /**
     * Finds the last subscriber with the specified active status according to the order
     * specified by the comparator. Unlike fetchByActiveSubscriber_Last, this method
     * throws an exception if no subscriber is found. It is used to retrieve the last
     * Subscriber entity that has an active status matching the provided boolean flag,
     * using the provided comparator for sorting.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @return The last subscriber matching the active status.
     * @throws NoSuchSubscriberException If no subscriber with the active status is found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber findByActiveSubscriber_Last(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_Last(userActive, orderByComparator);
    }


    /**
     * Fetches the last subscriber with the specified active status according to the order
     * specified by the comparator. This method attempts to retrieve the last Subscriber
     * entity from the cache or the database that has an active status that matches the
     * provided boolean flag, using the provided comparator for sorting.
     *
     * @param userActive The active status to filter the subscribers by.
     * @param orderByComparator The comparator to determine the order of the subscribers.
     * @return The last subscriber matching the active status, or null if no subscriber is
     *         found.
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchByActiveSubscriber_Last(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchByActiveSubscriber_Last(userActive, orderByComparator);
    }


    public static Subscriber[] findByActiveSubscriber_PrevAndNext(long subscriberIndex, boolean userActive,
            OrderByComparator<Subscriber> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_PrevAndNext(subscriberIndex, userActive, orderByComparator);
    }


    /**
     * Removes all subscribers with the specified active status from the cache. This
     * method is intended to clear cached Subscriber entities that match the provided
     * active status to ensure the cache reflects the current state of the database.
     *
     * @param userActive The active status to match subscribers against when removing from
     *            cache.
     *
     * @AIGeneratedComment.
     */
    public static void removeByActiveSubscriber(boolean userActive)
    {
        getPersistence().removeByActiveSubscriber(userActive);
    }


    /**
     * Counts the number of subscribers with the specified active status. This method
     * queries the database to determine the number of Subscriber entities that have an
     * active status matching the provided boolean flag.
     *
     * @param userActive The active status to filter subscribers by (true for active,
     *            false for inactive).
     * @return The number of subscribers with the specified active status.
     *
     * @AIGeneratedComment.
     */
    public static int countByActiveSubscriber(boolean userActive)
    {
        return getPersistence().countByActiveSubscriber(userActive);
    }


    /**
     * Caches a single subscriber in the entity cache. This method is used to store a
     * Subscriber entity in the cache to improve performance by reducing database access
     * for frequently accessed data.
     *
     * @param subscriber The subscriber to cache.
     *
     * @AIGeneratedComment.
     */
    public static void cacheResult(Subscriber subscriber)
    {
        getPersistence().cacheResult(subscriber);
    }


    /**
     * Caches the list of subscribers in the entity cache. This method is used to store a
     * list of Subscriber entities in the cache to optimize retrieval operations by
     * avoiding unnecessary database queries.
     *
     * @param subscribers The list of subscribers to cache.
     *
     * @AIGeneratedComment.
     */
    public static void cacheResult(List<Subscriber> subscribers)
    {
        getPersistence().cacheResult(subscribers);
    }


    /**
     * Creates a new Subscriber entity with the specified primary key. Does not insert it
     * into the database; this is just a convenience method for creating new entity
     * instances.
     *
     * @param subscriberIndex the primary key for the new Subscriber
     * @return the newly created Subscriber entity
     *
     * @AIGeneratedComment.
     */
    public static Subscriber create(long subscriberIndex)
    {
        return getPersistence().create(subscriberIndex);
    }


    public static Subscriber remove(long subscriberIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().remove(subscriberIndex);
    }


    /**
     * Updates the implementation of a Subscriber entity in the database. This method is
     * used by the persistence layer to perform the actual update operation.
     *
     * @param subscriber the Subscriber entity to update
     * @return the updated Subscriber entity
     *
     * @AIGeneratedComment.
     */
    public static Subscriber updateImpl(Subscriber subscriber)
    {
        return getPersistence().updateImpl(subscriber);
    }


    public static Subscriber findByPrimaryKey(long subscriberIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByPrimaryKey(subscriberIndex);
    }


    /**
     * Fetches the Subscriber entity with the primary key.
     *
     * @param subscriberIndex the primary key of the Subscriber entity to fetch
     * @return the Subscriber entity with the specified primary key or null if it doesn't
     *         exist
     *
     * @AIGeneratedComment.
     */
    public static Subscriber fetchByPrimaryKey(long subscriberIndex)
    {
        return getPersistence().fetchByPrimaryKey(subscriberIndex);
    }


    /**
     * Finds all Subscriber entities in the database.
     *
     * @return a list of all Subscriber entities
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Retrieves all Subscriber entities within the specified range.
     *
     * @param start the starting index of the range of entities to return
     * @param end the ending index of the range of entities to return
     * @return a list of Subscriber entities within the specified range
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Finds all Subscriber entities within the specified range and ordered by the given
     * comparator.
     *
     * @param start the starting index of the range of entities to return
     * @param end the ending index of the range of entities to return
     * @param orderByComparator the comparator to order the results
     * @return a list of Subscriber entities that fall within the specified range and
     *         ordered by the provided comparator
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Finds all Subscriber entities within the specified range and ordered by the given
     * comparator, with the option to use the finder cache.
     *
     * @param start the starting index of the range of entities to return
     * @param end the ending index of the range of entities to return
     * @param orderByComparator the comparator to order the results
     * @param useFinderCache flag indicating whether to use the finder cache
     * @return a list of Subscriber entities that fall within the specified range and
     *         ordered by the provided comparator
     *
     * @AIGeneratedComment.
     */
    public static List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the Subscriber entities from the database.
     *
     * @AIGeneratedComment.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Counts the total number of Subscriber entities in the database.
     *
     * @return the total count of Subscriber entities.
     *
     * @AIGeneratedComment.
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    /**
     * Retrieves the static instance of SubscriberPersistence.
     *
     * @return the static instance of SubscriberPersistence
     *
     * @AIGeneratedComment.
     */
    public static SubscriberPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberPersistence, SubscriberPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberPersistence.class);
        ServiceTracker<SubscriberPersistence, SubscriberPersistence> serviceTracker = new ServiceTracker<SubscriberPersistence, SubscriberPersistence>(
                bundle.getBundleContext(), SubscriberPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}