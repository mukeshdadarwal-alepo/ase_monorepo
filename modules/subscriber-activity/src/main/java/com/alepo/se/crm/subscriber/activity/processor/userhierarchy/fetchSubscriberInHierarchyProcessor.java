package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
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


@Component(service = RequestProcessorAbstract.class)
public class fetchSubscriberInHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(fetchSubscriberInHierarchyProcessor.class);
    private final String GET_USERID = "GETUSERIDS";


    public fetchSubscriberInHierarchyProcessor() throws AlepoCustomException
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
                loggedInSubscriberChildList = getAllChildrensInhierarchy(loggedInSubscriberIndex);
                loggedInSubscriberChildList.add(ctx.getStringValue("subscriberId"));
                logger.info(" All Child Subscriber Id List in the Hierarchy :: " + loggedInSubscriberChildList);
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                logger.error(e);
                logger.trace(e);
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
                return;
            }
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,"");
            return;
        }
        String query = SqlQueriesUtil.getInstance().getQuery(GET_USERID);
        StringBuffer whereClause = new StringBuffer();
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
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,"");
            return;
        }
        else
        {
            query = query.replace("WHERE_CLAUSE", whereClause.toString());
            logger.info("Executing query : " + query);
            try
            {
                int maxResultSize = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "maxResultSize", ""), 0);
                logger.info("  maxResultSize : " + maxResultSize);
                List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, maxResultSize);
                for (Object item : items)
                {
                    subscriberIdList.add(String.valueOf(item));
                }
            }
            catch (SystemException e)
            {
                logger.error("Error", e);
            }
        }
        logger.info(" subscriberIdList :: " + subscriberIdList);
        StringBuilder responseStr = new StringBuilder();
        for (String Id : subscriberIdList)
        {
            if (loggedInSubscriberChildList.contains(Id))
            {
                try
                {
                    long subscriberIndex = SubscriberLocalServiceUtil.getSubscriber(Id).getSubscriberIndex();
                    Map<Integer, SubscriberHierarchy> hierarchyMap = SubscriberHierarchyLocalServiceUtil.getHierarchyForSubscriber(subscriberIndex);
                    if (MapUtils.isEmpty(hierarchyMap))
                    {
                        logger.info("Subscriber entry not found in hierarchy");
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
                    responseStr = responseStr.append(createJsonResponseForSearchUserInHierarchy(hierarchies, subscriberIndex).toString());
                }
                catch (SystemException | PortalException | JSONException e)
                {
                    logger.error(e.getMessage());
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


    private Set<String> getAllChildrensInhierarchy(long loggedInSubscriberIndex)
    {
        Set<String> IdList = new HashSet<>();
        addChildren(loggedInSubscriberIndex, IdList);
        return IdList;
    }


    private void addChildren(long parent, Set<String> children)
    {
        try
        {
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(parent);
            if (subscriberHierarchy.getIsParent() == 1)
            {
                List<SubscriberHierarchy> childTicketHierarchyList = SubscriberHierarchyLocalServiceUtil
                        .findByParentSubscriberIndex(subscriberHierarchy.getSubscriberIndex());
                for (SubscriberHierarchy childTicketHierarchy : childTicketHierarchyList)
                {
                    SubscriberHierarchy child = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(childTicketHierarchy.getSubscriberIndex());
                    children.add(child.getSubscriberId());
                    addChildren(child.getSubscriberIndex(), children);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("No SubscriberHierarchy exists with the primary key");
        }
    }


    private List<JSONObject> createJsonResponseForSearchUserInHierarchy(List<SubscriberHierarchy> hierarchies, long subscriberIndex)
            throws JSONException, PortalException, SystemException
    {
        List<JSONObject> array = new ArrayList<>();
        for (SubscriberHierarchy hierarchy : hierarchies)
        {
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(hierarchy.getSubscriberIndex());
            if (subscriberDetail != null)
            {
                JSONObject json = new JSONObject();
                json.put("firstName", subscriberDetail.getFirstName());
                json.put("middleName", subscriberDetail.getMiddleName());
                json.put("lastname", subscriberDetail.getLastName());
                json.put("subscriberId", hierarchy.getSubscriberId());
                json.put("isParent", hierarchy.getIsParent() == 1);
                json.put("isRoot", hierarchy.getIsRoot() == 1);
                json.put("level", hierarchy.getLevel());
                json.put("userIndex", hierarchy.getSubscriberIndex());
                array.add(json);
            }
            else
            {
                logger.info(" subscriber Detail not present for the subscriber tich is in the hierarchy");
            }
        }
        return array;
    }
}
