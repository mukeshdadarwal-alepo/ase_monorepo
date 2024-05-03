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
import java.util.TreeMap;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberInHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log LOGGER = LogFactoryUtil.getLog(FetchSubscriberInHierarchyProcessor.class);
    private final static String GET_USERID = "GETUSERIDS";


    public FetchSubscriberInHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        searchUserInHierarchy(ctx, delegateResponse);
        return delegateResponse;
    }


    private void searchUserInHierarchy(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        Set<String> subscriberIdList = new HashSet<>();
        Set<String> loggedInSubscriberChildList = new HashSet<>();
        if (ctx.containsKey("subscriberId"))
        {
            try
            {
                long loggedInSubscriberIndex = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("subscriberId")).getSubscriberIndex();
                loggedInSubscriberChildList = getAllChildrensInHierarchy(loggedInSubscriberIndex);
                loggedInSubscriberChildList.add(ctx.getStringValue("subscriberId"));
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
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "");
            return;
        }
        String query = SqlQueriesUtil.getInstance().getQuery(GET_USERID);
        StringBuilder whereClause = new StringBuilder();
        if (ctx.containsKey("childSubscriberId") && !StringUtils.isBlank(ctx.getStringValue("childSubscriberId")))
        {
            whereClause.append(" and " + "users.USERID='" + ctx.getStringValue("childSubscriberId") + "'");
        }
        if (ctx.containsKey("firstName") && !StringUtils.isBlank(ctx.getStringValue("firstName")))
        {
            whereClause.append(" and " + "userdetails.FIRSTNAME='" + ctx.getStringValue("firstName") + "'");
        }
        if (ctx.containsKey("lastName") && !StringUtils.isBlank(ctx.getStringValue("lastName")))
        {
            whereClause.append(" and " + "userdetails.LASTNAME='" + ctx.getStringValue("lastName") + "'");
        }
        if (whereClause.length() == 0)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "");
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
            delegateResponse.setValue("SubscriberHierarchy", responseStr);
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
        }
    }


    private Set<String> getAllChildrensInHierarchy(long subscriberIndex)
    {
        return SubscriberHierarchyFacade.findSubscriberChildrenIds(subscriberIndex);
    }


    private List<JSONObject> createJsonResponseForSearchUserInHierarchy(List<SubscriberHierarchy> hierarchies)
            throws JSONException, PortalException, SystemException
    {
        return SubscriberHierarchyFacade.convertHierarchiesToJsonList(hierarchies);
    }
}