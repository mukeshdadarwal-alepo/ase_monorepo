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
import java.util.function.Function;
import java.util.stream.Collectors;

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
     * Retrieves the unique identifiers (IDs) of all children subscribers for a given
     * subscriber index.
     *
     * @param subscriberIndex The index of the subscriber to find children IDs for.
     * @return A set of string IDs representing the children subscribers.
     *
     * @AIGeneratedComment.
     */
    public static Set<String> findSubscriberChildrenIds(long subscriberIndex)
    {
        // Use method reference to extract subscriber ID
        return collectChildSubscribers(subscriberIndex, SubscriberHierarchy::getSubscriberId);
    }


    /**
     * Finds the indexes of all children subscribers for a given subscriber index.
     *
     * @param subscriberIndex The index of the subscriber to find children for.
     * @return A set of string indexes representing the children subscribers.
     *
     * @AIGeneratedComment.
     */
    public static Set<String> findSubscriberChildrenIndexes(long subscriberIndex)
    {
        // Use lambda to convert subscriber index to String
        return collectChildSubscribers(subscriberIndex, hierarchy -> String.valueOf(hierarchy.getSubscriberIndex()));
    }


    /**
     * Collects child subscriber data based on a given parent index and applies a mapping
     * function to each. This method is intended to transform the hierarchy data into a
     * specific string representation based on the provided mapper.
     *
     * @param parentIndex The index of the parent subscriber.
     * @param mapper A function that maps the SubscriberHierarchy to a string value.
     * @return A set of mapped string values representing child subscribers.
     *
     * @AIGeneratedComment.
     */
    private static Set<String> collectChildSubscribers(long parentIndex, Function<SubscriberHierarchy, String> mapper)
    {
        /**
         * Initializes an empty set of strings to store child data.
         *
         * @AIGeneratedComment.
         */
        Set<String> childData = new HashSet<>();
        try
        {
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(parentIndex);
            if (subscriberHierarchy.getIsParent() == 1)
            {
                List<SubscriberHierarchy> childHierarchies = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(parentIndex);
                // Collect data from direct children using the provided mapper function
                childData.addAll(childHierarchies.stream().map(mapper).collect(Collectors.toSet()));
                // Recursively collect data from each child's descendants
                childHierarchies.forEach(child -> childData.addAll(collectChildSubscribers(child.getSubscriberIndex(), mapper)));
            }
        }
        catch (PortalException | SystemException e)
        {
            LOGGER.error("Error retrieving subscriber child hierarchy for the parent index: " + parentIndex);
            LOGGER.error("Error Message " + e.getMessage());
        }
        return childData;
    }
}
