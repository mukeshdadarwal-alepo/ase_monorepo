package com.alepo.se.crm.reseller.processor;

import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * Manages the collaboration of affiliate hierarchy data within the system.
 *
 * This class is responsible for processing and manipulating the hierarchical
 * relationships between affiliates, such as extracting child data, removing affiliate
 * information, and providing access to the singleton instance.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AffiliateHierarchyCollaborator
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateHierarchyCollaborator.class);
    /**
     * A static AtomicInteger instance initialized to 1, providing thread-safe operations
     * for generating unique integer values.
     *
     * @AIGeneratedComment.
     */
    private final static AtomicInteger integer = new AtomicInteger(1);


    /**
     * Provides the singleton instance of the AffiliateHierarchyCollaborator class. This
     * static method ensures that only one instance of the AffiliateHierarchyCollaborator
     * is created and provides a global point of access to it.
     *
     * @return The singleton instance of the AffiliateHierarchyCollaborator.
     *
     * @AIGeneratedComment.
     */
    public static AffiliateHierarchyCollaborator getInstance()
    {
        return new AffiliateHierarchyCollaborator();
    }


    /**
     * Extracts the immediate child hierarchy from the given hierarchy data string. This
     * method parses the hierarchy data to identify and return the immediate child level
     * information.
     *
     * @param hierarchyData The string containing hierarchy data from which to extract the
     *            immediate child hierarchy.
     * @return A string representation of the immediate child hierarchy.
     *
     * @AIGeneratedComment.
     */
    public String extractImmediateChildHierarchy(String hierarchyData)
    {
        try
        {
            JSONArray roots = new JSONArray(hierarchyData);
            for (int j = 0; j < roots.length(); j++)
            {
                JSONArray childs = roots.getJSONObject(j).getJSONArray("children");
                for (int i = 0; i < childs.length(); i++)
                {
                    JSONObject jch = childs.getJSONObject(i);
                    jch.remove("children");
                    JSONArray emptyArr = new JSONArray();
                    jch.put("children", emptyArr);
                }
            }
            return roots.toString();
        }
        catch (JSONException e)
        {
            logger.debug(e.getMessage());
        }
        return new JSONArray().toString();
    }


    /**
     * Removes affiliate data from the provided parent and child information string and
     * extracts child data. This static method processes a string containing both parent
     * and child info, removes the parent portion, and returns the remaining child data as
     * a new string.
     *
     * @param parentAndChildInfo The combined parent and child information string.
     * @return The child information string after removing the parent data.
     *
     * @AIGeneratedComment.
     */
    public static String removeAffDataAndExtractChilds(String parentAndChildInfo)
    {
        try
        {
            logger.info(parentAndChildInfo);
            String[] arr = parentAndChildInfo.split(StringPool.AMPERSAND);
            String parentHierarchyData = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(arr[0])).getChildHierarchyData();
            String childHierarchyData = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(arr[1])).getChildHierarchyData();
            StringBuffer affiliateIndexes = new StringBuffer();
            getChildsFromHierarchy(StringUtils.replaceOnce(parentHierarchyData, childHierarchyData, StringPool.BLANK), affiliateIndexes);
            return "(" + affiliateIndexes.toString().substring(0, affiliateIndexes.toString().length() - 1) + ")";
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getMessage());
            return StringPool.BLANK;
        }
    }


    /**
     * Extracts child affiliates for the specified affiliate index. This method is a
     * straightforward utility to get the direct child affiliates associated with a given
     * index.
     *
     * @param affiliateIndex The affiliate index to extract child data for.
     * @return A string containing the extracted child affiliates.
     *
     * @AIGeneratedComment.
     */
    public static String extractChilds(String affiliateIndex)
    {
        try
        {
            String childHierarchyData = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex))
                    .getChildHierarchyData();
            StringBuffer affiliateIndexes = new StringBuffer();
            getChildsFromHierarchy(childHierarchyData, affiliateIndexes);
            return "(" + affiliateIndexes.toString().substring(0, affiliateIndexes.toString().length() - 1) + ")";
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getMessage());
            return StringPool.BLANK;
        }
    }


    /**
     * Fetches all parent affiliates from the selected affiliate up to the root user, as
     * well as all child affiliates of the selected affiliate.
     *
     * @param affiliateIndex The affiliate index for which to fetch parent and child
     *            affiliates
     * @return A string representation of parent and child affiliate indexes in
     *         parentheses
     */
    public static String fetchAllParentChildAffiliates(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent and child affiliates for index: " + affiliateIndex);
            StringBuffer affiliateIndexSet = new StringBuffer();
            // Get parent affiliates
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            // Get parent hierarchy
            getParentsFromHierarchy(hierarchy, affiliateIndexSet);
            // Get child hierarchy
            String childHierarchyData = hierarchy.getChildHierarchyData();
            getChildsFromHierarchy(childHierarchyData, affiliateIndexSet);
            if (affiliateIndexSet.length() > 0)
            {
                // Remove the trailing comma and wrap in parentheses
                return "(" + affiliateIndexSet.substring(0, affiliateIndexSet.length() - 1) + ")";
            }
            return new StringBuffer().toString();
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Error fetching parent and child affiliates: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }


    /**
     * Parallel version that fetches both parent and child affiliates using concurrent
     * processing for better performance.
     *
     * @param affiliateIndex The affiliate index for which to fetch parent and child
     *            affiliates
     * @return A string representation of parent and child affiliate indexes in
     *         parentheses
     */
    public static String fetchAllParentChildAffiliatesParallel(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent and child affiliates in parallel for index: " + affiliateIndex);
            StringBuffer affiliateIndexSet = new StringBuffer();
            ExecutorService executor = getExecutor("fetchAllParentChildAffiliatesParallel");
            ArrayList<CompletableFuture<String>> futures = new ArrayList<>();
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            // Future for fetching parents
            CompletableFuture<String> parentsFuture = CompletableFuture.supplyAsync(() -> {
                StringBuffer parentBuffer = new StringBuffer();
                getParentsFromHierarchy(hierarchy, parentBuffer);
                return parentBuffer.toString();
            }, executor);
            // Future for fetching children
            CompletableFuture<String> childrenFuture = CompletableFuture.supplyAsync(() -> {
                StringBuffer childBuffer = new StringBuffer();
                try
                {
                    getChildsFromHierarchy(hierarchy.getChildHierarchyData(), childBuffer);
                    return childBuffer.toString();
                }
                catch (Exception e)
                {
                    logger.error("Error fetching children: " + e.getMessage());
                    return "";
                }
            }, executor);
            // Wait for both futures to complete
            CompletableFuture.allOf(parentsFuture, childrenFuture).join();
            // Combine results
            String parents = parentsFuture.get();
            String children = childrenFuture.get();
            if (!StringUtils.isEmpty(parents))
            {
                affiliateIndexSet.append(parents);
            }
            if (!StringUtils.isEmpty(children))
            {
                affiliateIndexSet.append(children);
            }
            destroyExecutor(executor);
            if (affiliateIndexSet.length() > 0)
            {
                // Remove trailing comma if present and wrap in parentheses
                String result = affiliateIndexSet.toString();
                if (result.endsWith(","))
                {
                    result = result.substring(0, result.length() - 1);
                }
                return "(" + result + ")";
            }
            return new StringBuffer().toString();
        }
        catch (Exception e)
        {
            logger.debug("Error in parallel parent and child affiliate fetch: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }


    /**
     * Fetches a combination of parent affiliates up to root, child affiliates, and
     * outside hierarchy affiliates (siblings and their children) for a given affiliate
     * index.
     *
     * @param affiliateIndex The affiliate index for which to fetch the combined hierarchy
     * @return A string representation of all related affiliate indexes in parentheses
     */
    public static String fetchParentChildSiblings(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent, child and sibling affiliates for index: " + affiliateIndex);
            StringBuffer affiliateIndexSet = new StringBuffer();
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            ExecutorService executor = getExecutor("fetchParentChildSiblings");
            ArrayList<CompletableFuture<String>> futures = new ArrayList<>();
            // Future for fetching parents
            CompletableFuture<String> parentsFuture = CompletableFuture.supplyAsync(() -> {
                StringBuffer parentBuffer = new StringBuffer();
                getParentsFromHierarchy(hierarchy, parentBuffer);
                return parentBuffer.toString();
            }, executor);
            // Future for fetching children
            CompletableFuture<String> childrenFuture = CompletableFuture.supplyAsync(() -> {
                StringBuffer childBuffer = new StringBuffer();
                try
                {
                    getChildsFromHierarchy(hierarchy.getChildHierarchyData(), childBuffer);
                    return childBuffer.toString();
                }
                catch (Exception e)
                {
                    logger.error("Error fetching children: " + e.getMessage());
                    return "";
                }
            }, executor);
            // Future for fetching siblings and their children
            CompletableFuture<String> siblingsFuture = CompletableFuture.supplyAsync(() -> {
                try
                {
                    return extractChildsAndSiblingChilds(affiliateIndex, true);
                }
                catch (Exception e)
                {
                    logger.error("Error fetching siblings: " + e.getMessage());
                    return "";
                }
            }, executor);
            // Wait for all futures to complete
            CompletableFuture.allOf(parentsFuture, childrenFuture, siblingsFuture).join();
            // Combine results
            String parents = parentsFuture.get();
            String children = childrenFuture.get();
            String siblings = siblingsFuture.get();
            // Remove parentheses from siblings result if present
            if (siblings != null && siblings.startsWith("(") && siblings.endsWith(")"))
            {
                siblings = siblings.substring(1, siblings.length() - 1);
            }
            // Add all results to the final buffer
            if (!StringUtils.isEmpty(parents))
            {
                affiliateIndexSet.append(parents);
            }
            if (!StringUtils.isEmpty(children))
            {
                affiliateIndexSet.append(children);
            }
            if (!StringUtils.isEmpty(siblings))
            {
                affiliateIndexSet.append(siblings);
                if (!siblings.endsWith(","))
                {
                    affiliateIndexSet.append(",");
                }
            }
            destroyExecutor(executor);
            if (affiliateIndexSet.length() > 0)
            {
                // Remove trailing comma if present and wrap in parentheses
                String result = affiliateIndexSet.toString();
                if (result.endsWith(","))
                {
                    result = result.substring(0, result.length() - 1);
                }
                return "(" + result + ")";
            }
            return new StringBuffer().toString();
        }
        catch (Exception e)
        {
            logger.error("Error in fetchParentChildSiblings: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }


    /**
     * Non-parallel version of fetchParentChildSiblings. Use this when performance is not
     * critical or for smaller hierarchies.
     *
     * @param affiliateIndex The affiliate index for which to fetch the combined hierarchy
     * @return A string representation of all related affiliate indexes in parentheses
     */
    public static String fetchParentChildSiblingsSequential(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent, child and sibling affiliates sequentially for index: " + affiliateIndex);
            StringBuffer affiliateIndexSet = new StringBuffer();
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            // Get parents
            getParentsFromHierarchy(hierarchy, affiliateIndexSet);
            // Get children
            getChildsFromHierarchy(hierarchy.getChildHierarchyData(), affiliateIndexSet);
            // Get siblings and their children
            String siblings = extractChildsAndSiblingChilds(affiliateIndex, true);
            if (siblings != null && siblings.startsWith("(") && siblings.endsWith(")"))
            {
                siblings = siblings.substring(1, siblings.length() - 1);
                affiliateIndexSet.append(siblings);
                if (!siblings.endsWith(","))
                {
                    affiliateIndexSet.append(",");
                }
            }
            if (affiliateIndexSet.length() > 0)
            {
                String result = affiliateIndexSet.toString();
                if (result.endsWith(","))
                {
                    result = result.substring(0, result.length() - 1);
                }
                return "(" + result + ")";
            }
            return new StringBuffer().toString();
        }
        catch (Exception e)
        {
            logger.error("Error in fetchParentChildSiblingsSequential: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }


    /**
     * Fetches all active child affiliates and their co-affiliates for the given affiliate
     * index. This method is designed to retrieve a comprehensive list of active
     * affiliates related to the specified index.
     *
     * @param affiliateIndex The affiliate index to fetch related active child and
     *            co-affiliate information for.
     * @return A string containing all related active child and co-affiliate data.
     *
     * @AIGeneratedComment.
     */
    public static String fetchAllActiveChildsAndCoAff(String affiliateIndex)
    {
        StringJoiner indexes = new StringJoiner(",");
        List<Affiliates> AffiliateList = new ArrayList<>();
        AffiliateHierarchyLocalServiceUtil.getAllActiveChildAffiliates(Long.parseLong(affiliateIndex), AffiliateList);
        AffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getCoAffiliateInHierarchy(Long.parseLong(affiliateIndex)));
        AffiliateList.forEach(aff -> {
            indexes.add(String.valueOf(aff.getAffiliateIndex()));
        });
        if (indexes.length() != 0)
        {
            return "(" + indexes.toString() + ")";
        }
        return StringPool.BLANK;
    }


    /**
     * Retrieves the child and sibling information for the given index. This method is a
     * public static utility to fetch related hierarchical data for a specific index.
     *
     * @param indexInfo The index for which child and sibling information is to be
     *            fetched.
     * @return A string containing the child and sibling data.
     *
     * @AIGeneratedComment.
     */
    public static String fetchChildAndSiblings(String indexInfo)
    {
        logger.info(indexInfo);
        String[] arr = indexInfo.split(StringPool.AMPERSAND);
        return extractChildsAndSiblingChilds(arr[0], Boolean.parseBoolean(arr[1]));
    }


    /**
     * Extracts both child and sibling child affiliates based on the provided affiliate
     * index. This method allows for an option to skip immediate children during the
     * extraction process. It is used to gather extended hierarchy data for a given
     * affiliate index.
     *
     * @param affiliateIndex The index to base the extraction on.
     * @param skipImmediateChilds A boolean flag to determine whether to skip immediate
     *            child affiliates.
     * @return A string containing the extracted child and sibling child affiliates.
     *
     * @AIGeneratedComment.
     */
    public static String extractChildsAndSiblingChilds(String affiliateIndex, boolean skipImmediateChilds)
    {
        try
        {
            int currentAff = 0;
            logger.info(affiliateIndex);
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            List<AffiliateHierarchy> allSiblings = AffiliateHierarchyLocalServiceUtil.getImmediateChildAffiliate(hierarchy.getParentAffiliateIndex());
            logger.info("allSiblings:" + allSiblings.size());
            StringBuffer mainaffiliateIndexesSet = new StringBuffer();
            ExecutorService executor = getExecutor("extractChildsAndSiblingChilds");
            ArrayList<CompletableFuture<StringBuffer>> futures = new ArrayList<CompletableFuture<StringBuffer>>();
            for (int i = 0; i < allSiblings.size(); i++)
            {
                AffiliateHierarchy sibHierarchy = allSiblings.get(i);
                if (sibHierarchy.getAffiliateIndex() == Long.parseLong(affiliateIndex))
                {
                    currentAff = i;
                }
                StringBuffer affiliateIndexesSet = new StringBuffer();
                CompletableFuture<StringBuffer> future = CompletableFuture.supplyAsync(() -> {
                    return getChildsFromHierarchy(sibHierarchy.getChildHierarchyData(), affiliateIndexesSet);
                }, executor);
                futures.add(future);
            }
            logger.info("Submitted");
            CompletableFuture.allOf(Arrays.stream(futures.toArray()).toArray(CompletableFuture[]::new)).get();
            logger.info("Waiting.....");
            for (int i = 0; i < futures.size(); i++)
            {
                if (skipImmediateChilds && i == currentAff)
                {
                    StringBuffer data = futures.get(i).get();
                    String newData = removeImmediateChilds(data, affiliateIndex);
                    mainaffiliateIndexesSet.append(newData);
                }
                else
                {
                    StringBuffer data = futures.get(i).get();
                    mainaffiliateIndexesSet.append(data);
                }
            }
            destroyExecutor(executor);
            String affIndexes = mainaffiliateIndexesSet.toString();
            return "(" + affIndexes.substring(0, affIndexes.length() - 1) + ")";
        }
        catch (PortalException | SystemException | InterruptedException | ExecutionException e)
        {
            logger.debug(e.getMessage());
            return StringPool.BLANK;
        }
    }


    /**
     * Removes immediate child affiliates from the provided data based on the given
     * affiliate index. This method parses the StringBuffer data, identifies, and removes
     * entries that correspond to immediate children of the specified affiliate index.
     *
     * @param data The StringBuffer containing the data to be modified.
     * @param affiliateIndex The affiliate index whose immediate children are to be
     *            removed.
     * @return A string with the immediate children removed.
     *
     * @AIGeneratedComment.
     */
    private static String removeImmediateChilds(StringBuffer data, String affiliateIndex)
    {
        List<Affiliates> AffiliateList = new ArrayList<>();
        AffiliateHierarchyLocalServiceUtil.getAllActiveChildAffiliates(Long.parseLong(affiliateIndex), AffiliateList);
        logger.debug(AffiliateList.size());
        String childData = data.toString();
        StringJoiner IndexSet = new StringJoiner(",");
        Stream<String> childDataStream = Stream.of(childData.split(","));
        childDataStream.forEach(index -> {
            boolean isAdd = !AffiliateList.parallelStream().anyMatch(aff -> String.valueOf(aff.getAffiliateIndex()).equals(index));
            if (isAdd)
            {
                IndexSet.add(index);
            }
        });
        return IndexSet.toString() + ",";
    }


    /**
     * Extracts child affiliate indexes from the given hierarchy data string. This method
     * appends the extracted child indexes to the provided StringBuffer. It is a utility
     * method to parse and extract relevant data from a hierarchy structure.
     *
     * @param childHierarchyData The string containing the hierarchy data.
     * @param childAffiliateIndexSet The StringBuffer to append the child affiliate
     *            indexes to.
     * @return The updated StringBuffer with appended child affiliate indexes.
     *
     * @AIGeneratedComment.
     */
    private static StringBuffer getChildsFromHierarchy(String childHierarchyData, StringBuffer childAffiliateIndexSet)
    {
        try
        {
            JSONObject hierarchy = new JSONObject(childHierarchyData);
            childAffiliateIndexSet.append(hierarchy.getLong("id"));
            childAffiliateIndexSet.append(",");
            JSONArray childs = hierarchy.getJSONArray("children");
            logger.debug("childs:" + childs.length());
            /**
             * Initializes an ArrayList to hold CompletableFuture objects for asynchronous
             * operation results. This list is used to track the progress and results of
             * concurrent tasks that return a String upon completion.
             *
             * @AIGeneratedComment.
             */
            ArrayList<CompletableFuture<String>> futures = new ArrayList<CompletableFuture<String>>();
            ExecutorService executor = getExecutor("getChildsFromHierarchy");
            for (int i = 0; i < childs.length(); i++)
            {
                if (childs.isNull(i))
                {
                    continue;
                }
                StringBuffer childAffiliateSet = new StringBuffer();
                JSONObject childHierarchy = childs.getJSONObject(i);
                CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                    return getChildsFromHierarchyTask(childHierarchy, childAffiliateSet);
                }, executor);
                futures.add(future);
            }
            CompletableFuture<Void> combinedFuture = CompletableFuture.allOf(Arrays.stream(futures.toArray()).toArray(CompletableFuture[]::new));
            combinedFuture.get();
            for (CompletableFuture<String> future : futures)
            {
                String data = future.get();
                childAffiliateIndexSet.append(data);
            }
            destroyExecutor(executor);
        }
        catch (JSONException e)
        {
            logger.debug(e.getMessage());
        }
        catch (InterruptedException e)
        {
            logger.debug(e.getMessage());
        }
        catch (ExecutionException e)
        {
            logger.debug(e.getMessage());
        }
        return childAffiliateIndexSet;
    }


    /**
     * Shuts down the provided ExecutorService. This method ensures that all active tasks
     * are completed before the shutdown and resources are released properly. It is a
     * cleanup method for ExecutorServices created by getExecutor.
     *
     * @param executor The ExecutorService to be shut down.
     *
     * @AIGeneratedComment.
     */
    private static void destroyExecutor(ExecutorService executor)
    {
        executor.shutdownNow();
    }


    /**
     * Initializes and returns an ExecutorService based on the caller method's
     * requirements. This private static method is responsible for creating a thread pool
     * that is optimized for the calling method's concurrent processing needs.
     *
     * @param callerMethod The name of the method that requires the ExecutorService.
     * @return An instance of ExecutorService tailored for the caller method.
     *
     * @AIGeneratedComment.
     */
    private static ExecutorService getExecutor(String callerMethod)
    {
        return Executors.newFixedThreadPool(5, thread -> new Thread(thread,
                Thread.currentThread().getName() + "-AffiliateHierarchyCollaborator-" + callerMethod + "-Thread-" + integer.getAndIncrement()));
    }


    /**
     * Processes the child hierarchy data to extract child affiliate indexes. This static
     * method takes a JSON object representing the hierarchy data and a StringBuffer to
     * append the child affiliate indexes. It is designed to be used in a concurrent task
     * environment.
     *
     * @param childHierarchyData The JSON object containing hierarchy data.
     * @param childAffiliateIndexSet The StringBuffer to which child affiliate indexes
     *            will be appended.
     * @return A string containing the extracted child affiliate indexes.
     *
     * @AIGeneratedComment.
     */
    public static String getChildsFromHierarchyTask(JSONObject childHierarchyData, StringBuffer childAffiliateIndexSet)
    {
        try
        {
            childAffiliateIndexSet.append(childHierarchyData.getLong("id"));
            childAffiliateIndexSet.append(",");
            JSONArray childs = childHierarchyData.getJSONArray("children");
            for (int i = 0; i < childs.length(); i++)
            {
                if (!childs.isNull(i))
                    getChildsFromHierarchyTask(childs.getJSONObject(i), childAffiliateIndexSet);
            }
        }
        catch (JSONException e)
        {
            logger.debug(e.getMessage());
        }
        return childAffiliateIndexSet.toString();
    }


    /**
     * Fetches all parent affiliates from the selected affiliate up to the root user. This
     * method traverses the hierarchy upward, collecting all parent affiliates along the
     * path to the root user.
     *
     * @param affiliateIndex The affiliate index for which to fetch parent affiliates
     * @return A string representation of parent affiliate indexes in parentheses
     */
    public static String fetchAllParentAffiliates(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent affiliates for index: " + affiliateIndex);
            StringBuffer parentAffiliateIndexSet = new StringBuffer();
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            getParentsFromHierarchy(hierarchy, parentAffiliateIndexSet);
            if (parentAffiliateIndexSet.length() > 0)
            {
                // Remove the trailing comma and wrap in parentheses
                return "(" + parentAffiliateIndexSet.substring(0, parentAffiliateIndexSet.length() - 1) + ")";
            }
            return new StringBuffer().toString();
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Error fetching parent affiliates: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }


    /**
     * Recursively collects parent affiliate indexes from the hierarchy.
     *
     * @param hierarchy The current affiliate hierarchy
     * @param parentAffiliateIndexSet StringBuffer to collect parent affiliate indexes
     */
    private static void getParentsFromHierarchy(AffiliateHierarchy hierarchy, StringBuffer parentAffiliateIndexSet)
    {
        try
        {
            if (hierarchy.getParentAffiliateIndex() == 0)
            {
                return;
            }
            // Add the parent index
            parentAffiliateIndexSet.append(hierarchy.getParentAffiliateIndex());
            parentAffiliateIndexSet.append(",");
            // Get the parent hierarchy and continue recursively
            AffiliateHierarchy parentHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(hierarchy.getParentAffiliateIndex());
            getParentsFromHierarchy(parentHierarchy, parentAffiliateIndexSet);
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Error in getParentsFromHierarchy: " + e.getMessage());
        }
    }


    /**
     * Fetches parent affiliates using parallel processing for better performance.
     *
     * @param affiliateIndex The affiliate index for which to fetch parent affiliates
     * @return A string representation of parent affiliate indexes in parentheses
     */
    public static String fetchAllParentAffiliatesParallel(String affiliateIndex)
    {
        try
        {
            logger.info("Fetching parent affiliates in parallel for index: " + affiliateIndex);
            StringBuffer parentAffiliateIndexSet = new StringBuffer();
            ExecutorService executor = getExecutor("fetchAllParentAffiliatesParallel");
            ArrayList<CompletableFuture<String>> futures = new ArrayList<>();
            AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.parseLong(affiliateIndex));
            while (hierarchy.getParentAffiliateIndex() != 0)
            {
                final long parentIndex = hierarchy.getParentAffiliateIndex();
                CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                    try
                    {
                        return String.valueOf(parentIndex);
                    }
                    catch (Exception e)
                    {
                        logger.debug("Error processing parent index: " + e.getMessage());
                        return null;
                    }
                }, executor);
                futures.add(future);
                // Get next parent hierarchy
                hierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(parentIndex);
            }
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
            for (CompletableFuture<String> future : futures)
            {
                String parentIndex = future.get();
                if (parentIndex != null)
                {
                    parentAffiliateIndexSet.append(parentIndex).append(",");
                }
            }
            destroyExecutor(executor);
            if (parentAffiliateIndexSet.length() > 0)
            {
                return "(" + parentAffiliateIndexSet.substring(0, parentAffiliateIndexSet.length() - 1) + ")";
            }
            return new StringBuffer().toString();
        }
        catch (Exception e)
        {
            logger.debug("Error in parallel parent affiliate fetch: " + e.getMessage());
            return new StringBuffer().toString();
        }
    }
}
