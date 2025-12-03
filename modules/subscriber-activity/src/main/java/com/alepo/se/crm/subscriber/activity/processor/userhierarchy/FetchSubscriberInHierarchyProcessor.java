package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeMap;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of requests to fetch subscribers within a hierarchy.
 *
 * This class extends RequestProcessorAbstract and is specifically designed to manage the
 * retrieval of subscriber hierarchy information from the database and present it in a
 * structured format. It defines methods for processing requests, handling search
 * operations, and creating JSON responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberInHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log LOGGER = LogFactoryUtil.getLog(FetchSubscriberInHierarchyProcessor.class);
    private final static String GET_USERID = "GETUSERIDS";
    private final static String CHILD_SUBSCRIBER_ID = "childSubscriberId";
    private final static String FIRST_NAME = "firstName";
    private final static String LAST_NAME = "lastName";
    private final static String SUBSCRIBER_ID = "subscriberId";


    /**
     * Constructor for FetchSubscriberInHierarchyProcessor. Initializes a new instance of
     * the processor which is responsible for fetching subscriber hierarchy. It may throw
     * an AlepoCustomException if the initialization fails.
     *
     * @throws AlepoCustomException if initialization of the processor fails.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberInHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the fetch subscriber in hierarchy request and returns the response. This
     * method is the entry point for handling the request to fetch subscriber hierarchy
     * information.
     *
     * @param ctx The delegate context containing the request data.
     * @return The DelegateResponse containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        searchUserInHierarchy(ctx, delegateResponse);
        return delegateResponse;
    }


    /**
     * Searches for a user within a subscriber hierarchy and updates the delegate response
     * accordingly. This method uses the context to perform the search and populates the
     * response with the result of the search operation.
     *
     * @param ctx The delegate context containing necessary information for the search.
     * @param delegateResponse The response object to be updated with the search results.
     *
     * @AIGeneratedComment.
     */
    private void searchUserInHierarchy(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        Set<String> subscriberIdList = new HashSet<>();
        Set<String> loggedInSubscriberChildList = new HashSet<>();
        if (ctx.containsKey(SUBSCRIBER_ID))
        {
            try
            {
                long loggedInSubscriberIndex = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue(SUBSCRIBER_ID)).getSubscriberIndex();
                loggedInSubscriberChildList = getAllChildrensInHierarchy(loggedInSubscriberIndex);
                loggedInSubscriberChildList.add(ctx.getStringValue(SUBSCRIBER_ID));
                LOGGER.info(" All Child Subscriber Id List in the Hierarchy :: " + loggedInSubscriberChildList);
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                LOGGER.error("Error Message " + e.getMessage());
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
                return;
            }
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, SUBSCRIBER_ID);
            return;
        }
        String query = SqlQueriesUtil.getInstance().getQuery(GET_USERID);
        StringBuilder whereClause = new StringBuilder();
        if (ctx.containsKey(CHILD_SUBSCRIBER_ID) && !StringUtils.isBlank(ctx.getStringValue(CHILD_SUBSCRIBER_ID)))
        {
            whereClause.append(" and " + "users.USERID='" + ctx.getStringValue(CHILD_SUBSCRIBER_ID) + "'");
        }
        if (ctx.containsKey(FIRST_NAME) && !StringUtils.isBlank(ctx.getStringValue(FIRST_NAME)))
        {
            whereClause.append(" and " + "userdetails.FIRSTNAME='" + ctx.getStringValue(FIRST_NAME) + "'");
        }
        if (ctx.containsKey(LAST_NAME) && !StringUtils.isBlank(ctx.getStringValue(LAST_NAME)))
        {
            whereClause.append(" and " + "userdetails.LASTNAME='" + ctx.getStringValue(LAST_NAME) + "'");
        }
        if (whereClause.length() == 0)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,
                    new StringJoiner("/").add(CHILD_SUBSCRIBER_ID).add(FIRST_NAME).add(LAST_NAME).toString());
            return;
        }
        else
        {
            query = query.replace("WHERE_CLAUSE", whereClause.toString());
            LOGGER.info("Executing query : " + query);
            try
            {
                int maxResultSize = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "maxResultSize", ""), 0);
                LOGGER.info("  maxResultSize : " + maxResultSize);
                List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, maxResultSize);
                for (Object item : items)
                {
                    subscriberIdList.add(String.valueOf(item));
                }
            }
            catch (SystemException e)
            {
                LOGGER.error("Error while executing the custom query.");
                LOGGER.error("Error Message " + e.getMessage());
            }
        }
        LOGGER.info(" subscriberIdList :: " + subscriberIdList);
        StringBuilder responseStr = new StringBuilder();
        for (String subscriberId : subscriberIdList)
        {
            if (loggedInSubscriberChildList.contains(subscriberId))
            {
                try
                {
                    long subscriberIndex = SubscriberLocalServiceUtil.getSubscriber(subscriberId).getSubscriberIndex();
                    Map<Integer, SubscriberHierarchy> hierarchyMap = SubscriberHierarchyLocalServiceUtil.getHierarchyForSubscriber(subscriberIndex);
                    if (MapUtils.isEmpty(hierarchyMap))
                    {
                        LOGGER.info("Subscriber entry not found in hierarchy");
                        return;
                    }
                    Map<Integer, SubscriberHierarchy> reverseMap = new TreeMap<>(Collections.reverseOrder());
                    reverseMap.putAll(hierarchyMap);
                    List<SubscriberHierarchy> hierarchies = new ArrayList<>();
                    for (Map.Entry<Integer, SubscriberHierarchy> entry : reverseMap.entrySet())
                    {
                        SubscriberHierarchy value = entry.getValue();
                        hierarchies.add(value);
                    }
                    if (responseStr.length() != 0)
                    {
                        responseStr = responseStr.append(",");
                    }
                    responseStr = responseStr.append(createJsonResponseForSearchUserInHierarchy(hierarchies).toString());
                }
                catch (SystemException | PortalException | JSONException e)
                {
                    LOGGER.error("Error while creating the json list response for subscriber Id " + subscriberId);
                    LOGGER.error("Error Message " + e.getMessage());
                }
            }
        }
        if (responseStr.length() != 0)
        {
            delegateResponse.setValue("SubscriberHierarchy", "[" + responseStr + "]");
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
        }
    }


    /**
     * Retrieves a set of all child subscriber identifiers in a hierarchy given a parent
     * subscriber index. This method is used to collect all the children under a given
     * subscriber in the hierarchy for further processing.
     *
     * @param subscriberIndex The index of the subscriber whose children are to be
     *            fetched.
     * @return A set of strings containing the children's subscriber identifiers.
     *
     * @AIGeneratedComment.
     */
    private Set<String> getAllChildrensInHierarchy(long subscriberIndex)
    {
        return SubscriberHierarchyFacade.findSubscriberChildrenIds(subscriberIndex);
    }


    /**
     * Constructs a list of JSONObjects representing the user hierarchy data. This method
     * iterates through the list of SubscriberHierarchy objects and converts each one into
     * a JSONObject suitable for client-side consumption.
     *
     * @param hierarchies The list of SubscriberHierarchy objects to convert.
     * @return A list of JSONObjects representing the hierarchy data.
     *
     * @AIGeneratedComment.
     */
    private List<JSONObject> createJsonResponseForSearchUserInHierarchy(List<SubscriberHierarchy> hierarchies)
            throws JSONException, PortalException, SystemException
    {
        return SubscriberHierarchyFacade.convertHierarchiesToJsonList(hierarchies);
    }
}