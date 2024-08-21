package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * The SubscriberHierarchyFacade class provides static utility methods for managing and
 * transforming subscriber hierarchy data.
 *
 * This class includes methods to convert hierarchies to JSON, find child subscriber IDs,
 * and other related operations. It serves as a facade to abstract the complexities of
 * subscriber hierarchy manipulation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberHierarchyFacade
{

    // Logger instance for logging events
    private static final Log LOGGER = LogFactoryUtil.getLog(SubscriberHierarchyFacade.class);


    /**
     * Private constructor to prevent instantiation of this utility class. The class is
     * designed to provide static methods and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private SubscriberHierarchyFacade()
    {
        // Private constructor to prevent instantiation
    }


    /**
     * Converts a list of SubscriberHierarchy objects into a list of JSONObjects. This
     * method is typically used to prepare data for JSON-based APIs or data storage.
     *
     * @param hierarchies The list of SubscriberHierarchy objects to convert.
     * @return A List of JSONObjects representing the subscriber hierarchies.
     *
     * @AIGeneratedComment.
     */
    public static List<JSONObject> convertHierarchiesToJsonList(List<SubscriberHierarchy> hierarchies)
    {
        List<JSONObject> jsonObjects = new ArrayList<>();
        for (SubscriberHierarchy hierarchy : hierarchies)
        {
            SubscriberDetail subscriberDetail = null;
            try
            {
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(hierarchy.getSubscriberIndex());
            }
            catch (PortalException | SystemException e)
            {
                LOGGER.error("Failed fetching subscriber detail for index: " + hierarchy.getSubscriberIndex());
                LOGGER.error("Error Message " + e.getMessage());
            }
            if (subscriberDetail != null)
            {
                try
                {
                    jsonObjects.add(convertHierarchyToJson(hierarchy, subscriberDetail));
                }
                catch (JSONException e)
                {
                    LOGGER.error("Failed creating the subscriber hierarchy json for index: " + hierarchy.getSubscriberIndex());
                    LOGGER.error("Error Message " + e.getMessage());
                }
            }
            else
            {
                LOGGER.warn("No subscriber detail found for index: " + hierarchy.getSubscriberIndex());
            }
        }
        return jsonObjects;
    }


    /**
     * Converts a single subscriber hierarchy and its details into a JSONObject. This
     * method is used to serialize the hierarchy data for further processing or storage.
     *
     * @param hierarchy The SubscriberHierarchy object to convert.
     * @param detail The SubscriberDetail object containing additional information.
     * @return A JSONObject representing the hierarchy and its details.
     * @throws JSONException If any JSON processing error occurs.
     *
     * @AIGeneratedComment.
     */
    private static JSONObject convertHierarchyToJson(SubscriberHierarchy hierarchy, SubscriberDetail detail) throws JSONException
    {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("firstName", detail.getFirstName());
        jsonObject.put("middleName", detail.getMiddleName());
        jsonObject.put("lastName", detail.getLastName());
        jsonObject.put("subscriberId", hierarchy.getSubscriberId());
        jsonObject.put("isParent", hierarchy.getIsParent() == 1);
        jsonObject.put("isRoot", hierarchy.getIsRoot() == 1);
        jsonObject.put("level", hierarchy.getLevel());
        jsonObject.put("userIndex", hierarchy.getSubscriberIndex());
        return jsonObject;
    }


    /**
     * Finds and returns a Set of IDs for all children subscribers of the given subscriber
     * index. This method acts as a public interface to initiate the collection of child
     * subscriber IDs.
     *
     * @param subscriberIndex The index of the subscriber whose child IDs are to be found.
     * @return A Set containing the IDs of all children subscribers.
     *
     * @AIGeneratedComment.
     */
    public static Set<String> findSubscriberChildrenIds(long subscriberIndex)
    {
        Set<String> childSubscriberIds = new HashSet<>();
        // Populate the set with child IDs using a recursive method to traverse the
        // hierarchy.
        collectChildSubscriberIds(subscriberIndex, childSubscriberIds);
        return childSubscriberIds;
    }
    
    /**
     * Finds and returns a Set of Indexes for all children subscribers of the given subscriber
     * index. This method acts as a public interface to initiate the collection of child
     * subscriber Indexes.
     *
     * @param subscriberIndex The index of the subscriber whose child Indexes are to be found.
     * @return A Set containing the Indexes of all children subscribers.
     *
     * @AIGeneratedComment.
     */
    public static Set<String> findSubscriberChildrenIndexes(long subscriberIndex)
    {
        Set<String> childSubscriberIndexes = new HashSet<>();
        // Populate the set with child Indexes using a recursive method to traverse the hierarchy
        collectChildSubscriberIndexes(subscriberIndex, childSubscriberIndexes);
        return childSubscriberIndexes;
    }


    /**
     * Recursively collects the IDs of all child subscribers given the parent subscriber's
     * index. The method iterates through child elements and aggregates their IDs into the
     * provided Set.
     *
     * @param parentIndex The index of the parent subscriber.
     * @param childIds The Set to which child subscriber IDs are added.
     *
     * @AIGeneratedComment.
     */
    private static void collectChildSubscriberIds(long parentIndex, Set<String> childIds)
    {
        try
        {
            // Retrieve the subscriber hierarchy for the given parent index
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(parentIndex);
            // Proceed only if the subscriber is marked as a parent
            if (subscriberHierarchy.getIsParent() == 1)
            {
                // Find all direct children of the parent subscriber
                List<SubscriberHierarchy> childHierarchies = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(parentIndex);
                // Iterate over each child hierarchy
                for (SubscriberHierarchy childHierarchy : childHierarchies)
                {
                    // Add the child subscriber ID to the set
                    childIds.add(childHierarchy.getSubscriberId());
                    // Recursively collect the IDs of any further descendants
                    collectChildSubscriberIds(childHierarchy.getSubscriberIndex(), childIds);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            // Handle and log any exceptions encountered during the process
            LOGGER.error("Error retrieving subscriber child hierarchy for the parent index: " + parentIndex);
            LOGGER.error("Error Message " + e.getMessage());
        }
    }
    
    /**
     * Recursively collects the Indexes of all child subscribers given the parent subscriber's
     * index. The method iterates through child elements and aggregates their Indexes into the
     * provided Set.
     *
     * @param parentIndex The index of the parent subscriber.
     * @param childIds The Set to which child subscriber Indexes are added.
     *
     * @AIGeneratedComment.
     */
    private static void collectChildSubscriberIndexes(long parentIndex, Set<String> childIndexes)
    {
        try
        {
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(parentIndex);
            if (subscriberHierarchy.getIsParent() == 1)
            {
                List<SubscriberHierarchy> childHierarchies = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(parentIndex);
                for (SubscriberHierarchy childHierarchy : childHierarchies)
                {
                    childIndexes.add(String.valueOf(childHierarchy.getSubscriberIndex()));
                    collectChildSubscriberIndexes(childHierarchy.getSubscriberIndex(), childIndexes);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            LOGGER.error("Error retrieving subscriber child hierarchy for the parent index: " + parentIndex);
            LOGGER.error("Error Message " + e.getMessage());
        }
    }
}
