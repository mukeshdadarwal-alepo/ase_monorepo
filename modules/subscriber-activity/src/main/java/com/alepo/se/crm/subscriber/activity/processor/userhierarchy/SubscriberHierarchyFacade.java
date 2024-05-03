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


public class SubscriberHierarchyFacade
{

    // Logger instance for logging events
    private static final Log LOGGER = LogFactoryUtil.getLog(SubscriberHierarchyFacade.class);


    private SubscriberHierarchyFacade()
    {
        // Private constructor to prevent instantiation
    }


    /**
     * Converts a list of SubscriberHierarchy objects to a list of JSON objects.
     *
     * @param hierarchies The list of SubscriberHierarchy objects to convert.
     * @return A list of JSONObject instances representing the subscriber hierarchies.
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
     * Converts a SubscriberHierarchy and its associated SubscriberDetail to a JSONObject.
     *
     * @param hierarchy The SubscriberHierarchy to convert.
     * @param detail The associated SubscriberDetail.
     * @return A JSONObject representing the combined hierarchy and detail.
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
     * Retrieves all the subscriber IDs under a specific subscriber index.
     * 
     * @param subscriberIndex The index of the subscriber to search under.
     * @return A Set of subscriber IDs found under the specified subscriber.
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
     * Recursively collects the IDs of all children under a given subscriber index.
     *
     * @param parentIndex The index of the parent subscriber.
     * @param childIds The Set to collect the child IDs into.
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
}
