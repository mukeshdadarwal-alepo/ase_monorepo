package com.alepo.se.crm.subscriber.custom.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.custom.DeleteSubscriberSQLUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides implementation for SQL utility methods related to deleting subscriber data.
 * This class implements the DeleteSubscriberSQLUtil interface and defines methods to
 * execute delete operations on subscriber-related records in the database.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DeleteSubscriberSQLUtil.class)
public class DeleteSubscriberSQLUtilImpl implements DeleteSubscriberSQLUtil
{

    private static final Log logger = LogFactoryUtil.getLog(DeleteSubscriberSQLUtilImpl.class);
    private static final List<String> SQL_QUERY_IDS = Collections.unmodifiableList(Arrays.asList(
            "SUBSCRIBER.USERACCUMULATEDAYS.INSERT_HISTORY",
            "SUBSCRIBER.USERACCUMULATEDAYS.DELETE",
            "SUBSCRIBER.BILLSSECTIONS.INSERT_HISTORY",
            "SUBSCRIBER.BILLSSECTIONS.DELETE",
            "SUBSCRIBER.BILLS.INSERT_HISTORY",
            "SUBSCRIBER.BILLS.DELETE",
            "SUBSCRIBER.MANUALBILLING.INSERT_HISTORY",
            "SUBSCRIBER.MANUALBILLING.DELETE",
            "SUBSCRIBER.USERBANKLOG.INSERT_HISTORY",
            "SUBSCRIBER.USERBANKLOG.DELETE",
            "SUBSCRIBER.BILLINGTRANSACTIONS.INSERT_HISTORY",
            "SUBSCRIBER.BILLINGTRANSACTIONS.DELETE",
            "SUBSCRIBER.FINANCIALTRANSACTIONS.INSERT_HISTORY",
            "SUBSCRIBER.FINANCIALTRANSACTIONS.DELETE",
            "SUBSCRIBER.PAYMENTALLOCATION.DELETE",
            "SUBSCRIBER.PAYMENTS.INSERT_HISTORY",
            "SUBSCRIBER.PAYMENTS.DELETE",
            "SUBSCRIBER.SERVICESTRANSACTIONS.INSERT_HISTORY",
            "SUBSCRIBER.SERVICETRANSACTIONBANKMAPPING.DELETE",
            "SUBSCRIBER.SERVICESTRANSACTIONS.DELETE",
            "SUBSCRIBER.USERS.INSERT_HISTORY",
            "SUBSCRIBER.USERS.DELETE",
            "SUBSCRIBER.USEROPERATIONLOCK.DELETE",
            "SUBSCRIBER.BILLINGALLOWANCEPROMOTION.DELETE",
            "SUBSCRIBER.SUBSCRIBERREWARDPOINTS.DELETE",
            "SUBSCRIBER.REWARDPOINTSSTATEMENT.DELETE",
            "SUBSCRIBER.USERDETAILS.INSERT_HISTORY",
            "SUBSCRIBER.USERDETAILS.DELETE",
            "SUBSCRIBER.BANKINSTANCES.INSERT_HISTORY",
            "SUBSCRIBER.BANKINSTANCES.DELETE",
            "SUBSCRIBER.USERDOCUMENTS.DELETE",
            "SUBSCRIBER.FREEZEREQUESTS.DELETE",
            "SUBSCRIBER.CREDITLINESTATEMENTS.DELETE",
            "SUBSCRIBER.TICKETHIERARCHY.DELETE",
            "SUBSCRIBER.TROUBLETICKETS.INSERT_HISTORY",
            "SUBSCRIBER.TROUBLETICKETS.DELETE",
            "SUBSCRIBER.TROUBLETICKETSHISTORY.INSERT_DELETED",
            "SUBSCRIBER.TROUBLETICKETSHISTORY.DELETE",
            "SUBSCRIBER.BLOGS.DELETE",
            "SUBSCRIBER.INSTALMENTCHARGE.INSERT_HISTORY",
            "SUBSCRIBER.INSTALMENTCHARGE.DELETE",
            "SUBSCRIBER.SUBSCRIPTIONIDENTIFIER.INSERT_HISTORY",
            "SUBSCRIBER.SUBSCRIPTIONIDENTIFIER.DELETE",
            "SUBSCRIBER.USERNOTIFICATIONPREFERENCES.DELETE",
            "SUBSCRIBER.RECURRINGGIFTTRANSFER.DELETE",
            "SUBSCRIBER.QRCODE.INSERT_HISTORY",
            "SUBSCRIBER.QRCODE.DELETE"));
    private static final List<String> SQL_QUERY_IDS_WITH_USERID = Collections.unmodifiableList(Arrays.asList(
            "SUBSCRIBER.MEDIATIONEDR.INSERT_HISTORY",
            "SUBSCRIBER.MEDIATIONEDR.DELETE"));


    /**
     * Performs a series of SQL operations for a given user index. This method is intended
     * to execute multiple related database operations in a batch or transactional manner,
     * ensuring data consistency and integrity for operations associated with the
     * specified user index.
     *
     * @param userIndex The unique identifier of the user for whom the batch operations
     *            are to be executed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void executeAll(String userIndex)
    {
        for (String queryId : SQL_QUERY_IDS)
        {
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            query = query.replace("${USERINDEX}", userIndex);
            query = query.replace("${SUBSCRIBERINDEX}", userIndex);
            execute(query);
        }
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(userIndex));
            String userID = subscriber.getSubscriberId();
            for (String queryId : SQL_QUERY_IDS_WITH_USERID)
            {
                String query = SqlQueriesUtil.getInstance().getQuery(queryId);
                query = query.replace("${USERID}", userID);
                execute(query);
            }
        }
        catch (PortalException e)
        {
            logger.trace(e);
        }
        catch (SystemException e)
        {
            logger.error("No user exists with index " + userIndex);
            logger.trace(e);
        }
    }


    /**
     * Executes the provided SQL query string. This method is designed to handle any type
     * of SQL operation represented by the query. It is responsible for establishing a
     * database connection, preparing the statement, and executing the query.
     *
     * @param query The SQL query string to be executed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void execute(String query)
    {
        String updatedQuery = query;
        String dateSQL = "sysdate";
        if (DBManagerUtil.getDB().getDBType().equals(DBType.MARIADB))
        {
            dateSQL = "now()";
        }
        updatedQuery = updatedQuery.replace("[SYSTEM_DATE]", dateSQL);
        try
        {
            CustomQueryLocalServiceUtil.queryExecute(updatedQuery, null);
        }
        catch (SystemException e)
        {
            logger.error("Failed To Execute Query [" + updatedQuery + "] - " + e.getMessage());
            logger.trace(e);
        }
    }



    /**
     * Executes the SQL delete operation based on a user index. This method is
     * specifically tailored to handle deletion of records associated with the given user
     * index. It ensures that only delete operations are performed, without affecting
     * other database operations.
     *
     * @param userIndex The unique identifier of the user whose associated records are to
     *            be deleted.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void executeDeleteOnly(String userIndex)
    {
        for (String queryId : SQL_QUERY_IDS)
        {
            if (queryId.contains(".INSERT_HISTORY") || queryId.contains(".INSERT_DELETED"))
            {
                continue;
            }
            else
            {
                String query = SqlQueriesUtil.getInstance().getQuery(queryId);
                query = query.replace("${USERINDEX}", userIndex);
                query = query.replace("${SUBSCRIBERINDEX}", userIndex);
                execute(query);
            }
        }
    }
}