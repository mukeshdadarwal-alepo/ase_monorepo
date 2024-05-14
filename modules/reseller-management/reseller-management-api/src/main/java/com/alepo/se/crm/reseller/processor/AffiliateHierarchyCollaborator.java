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
 * @author hussain.rana
 *
 *         AffiliateHierarchy extraction related operations are implemented in
 *         AffiliateHierarchyCollaborator which mostly involves string parsing of the
 *         hierarchy json data
 */
public class AffiliateHierarchyCollaborator
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateHierarchyCollaborator.class);
    private final static AtomicInteger integer = new AtomicInteger(1);


    public static AffiliateHierarchyCollaborator getInstance()
    {
        return new AffiliateHierarchyCollaborator();
    }


    /**
     * takes hierarchy json as input removes hierarchy of immediate childs and returns the
     * result
     * 
     * @param hierarchyData
     * @return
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
     * wrapper caller for getChildsFromHierarchy, fetches hierarchy data of parent
     * affiliate then removes given childs hierarchy data from it then proceed further to
     * extract child
     * 
     * @param affiliateIndex
     * @return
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
     * wrapper caller for getChildsFromHierarchy, fetches hierarchy data of the given
     * affiliate and calls getChildsFromHierarchy
     * 
     * @param affiliateIndex
     * @return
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
     * returns comma separated affiliate indexes of all the active immediate childs ,
     * immediate parent ,Root parent of the given affiliate
     * 
     * @param affiliateIndex
     * @return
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
     * wrapper caller of extractChildsAndSiblingChilds
     * 
     * @param indexInfo
     * @return
     */
    public static String fetchChildAndSiblings(String indexInfo)
    {
        logger.info(indexInfo);
        String[] arr = indexInfo.split(StringPool.AMPERSAND);
        return extractChildsAndSiblingChilds(arr[0], Boolean.parseBoolean(arr[1]));
    }


    /**
     * derives comma separated affiliate index from child Hierarchy data with all its
     * siblings and its hierarchy also
     * 
     * @param affiliateIndex
     * @return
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
     * drives child affiliate index from the hierarchy in parallel fashion
     * 
     * @param childHierarchyData
     * @param childAffiliateIndexSet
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


    private static void destroyExecutor(ExecutorService executor)
    {
        executor.shutdownNow();
    }


    private static ExecutorService getExecutor(String callerMethod)
    {
        return Executors.newFixedThreadPool(5, thread -> new Thread(thread,
                Thread.currentThread().getName() + "-AffiliateHierarchyCollaborator-" + callerMethod + "-Thread-" + integer.getAndIncrement()));
    }


    /**
     * recursively go through all the childs of the provided hierarchy and returns String
     * indexes
     * 
     * @param childHierarchyData
     * @param childAffiliateIndexSet
     * @return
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
}
