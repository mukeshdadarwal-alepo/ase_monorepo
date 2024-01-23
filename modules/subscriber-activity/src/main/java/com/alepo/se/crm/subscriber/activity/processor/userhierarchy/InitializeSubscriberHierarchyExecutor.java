package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;

import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

import org.springframework.util.CollectionUtils;


public class InitializeSubscriberHierarchyExecutor implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(InitializeSubscriberHierarchyExecutor.class);
    private final String USERDETAILS_MBRDATA = "MBRDATA.QUERY";
    private int offset;
    private int limit;


    public InitializeSubscriberHierarchyExecutor(int offset, int limit)
    {
        this.offset = offset;
        this.limit = limit;
    }


    @Override
    public void run()
    {
        initializeHierarchy();
    }


    public void initializeHierarchy()
    {
        String query = SqlQueriesUtil.getInstance().getQuery(USERDETAILS_MBRDATA);
        query = query.replace("SELECT_CLAUSE", "userdetails.USERINDEX, USERID, FIRSTNAME, LASTNAME, ISMBR, MBRUSERINDEX");
        query = query.replace("WHERE_CLAUSE", "(ISMBR=1)");
        logger.info("Executing query:" + query);
        try
        {
            List<Object[]> userDetailsList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
            logger.debug("User Details count : " + userDetailsList.size() + " Offset:Limit : " + offset + ":" + limit);
            for (Object userDetails[] : userDetailsList)
            {
                logger.info("Data:" + Arrays.asList(userDetails));
                logger.info("Adding root:" + userDetails[0]);
                addToDB(userDetails);
                populateChild(userDetails);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error", e);
        }
    }


    private void addToDB(Object userDetails[]) throws SystemException
    {
        SubscriberHierarchy sh = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(((BigInteger) userDetails[0]).longValue());
        if (sh == null)
        {
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil
                    .createSubscriberHierarchy(((BigInteger) userDetails[0]).longValue());
            subscriberHierarchy.setSubscriberId((String) userDetails[1]);
            subscriberHierarchy.setSubscriberName((String) userDetails[2] + " " + (String) userDetails[3]);
            subscriberHierarchy.setParentSubscriberIndex(((Integer) userDetails[5]).longValue());
            subscriberHierarchy.setIsRoot((Short) userDetails[4] == 1 ? 1 : 0);
            List<Object> childIndex = SubscriberDetailLocalServiceUtil.dynamicQuery(SubscriberDetailLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq(((BigInteger) userDetails[0]).intValue()))
                    .setProjection(ProjectionFactoryUtil.property("userIndex")));
            if (childIndex != null && !CollectionUtils.isEmpty(childIndex))
            {
                subscriberHierarchy.setIsParent(1);
            }
            else
            {
                subscriberHierarchy.setIsParent(0);
            }
            // if a root user
            if ((Short) userDetails[4] == 1)
            {
                subscriberHierarchy.setRootUserIndex(0);
                subscriberHierarchy.setLevel(0);
            } // If a Non root user
            else if ((Integer) userDetails[5] != 0)
            {
                SubscriberHierarchy parent = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(((Integer) userDetails[5]).longValue());
                if (parent != null)
                {
                    subscriberHierarchy.setRootUserIndex(parent.getIsRoot() == 1 ? parent.getSubscriberIndex() : parent.getRootUserIndex());
                    subscriberHierarchy.setLevel(parent.getLevel() + 1);
                }
                else
                {
                    subscriberHierarchy.setRootUserIndex(((Integer) userDetails[5]).longValue());
                    subscriberHierarchy.setLevel(1);
                }
            }
            SubscriberHierarchyLocalServiceUtil.addSubscriberHierarchy(subscriberHierarchy);
        }
    }


    private void populateChild(Object userDetails[]) throws SystemException
    {
        List<Object> childIndex = SubscriberDetailLocalServiceUtil.dynamicQuery(SubscriberDetailLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("mbrUserIndex").eq(((BigInteger) userDetails[0]).intValue()))
                .setProjection(ProjectionFactoryUtil.property("userIndex")));
        if (childIndex != null)
        {
            for (Object childIdx : childIndex)
            {
                String whereClause = "userdetails.USERINDEX = " + childIdx;
                String query = SqlQueriesUtil.getInstance().getQuery(USERDETAILS_MBRDATA);
                query = query.replace("SELECT_CLAUSE", "userdetails.USERINDEX, USERID, FIRSTNAME, LASTNAME, ISMBR, MBRUSERINDEX");
                query = query.replace("WHERE_CLAUSE", whereClause);
                logger.info("Executing query:" + query);
                List<Object[]> userDetailsList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
                addToDB(userDetailsList.get(0));
                populateChild(userDetailsList.get(0));
            }
        }
    }
}
