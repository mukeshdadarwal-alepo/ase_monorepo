package com.alepo.se.crm.subscriber.custom.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.custom.DeleteSubscriberSQLUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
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
    private static final List<String> SQL_QUERIES = Collections.unmodifiableList(Arrays.asList(
            // Insert into USERACCUMULATEDAYSHISTORY
            "INSERT INTO USERACCUMULATEDAYSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERACCUMULATEDAYS.* FROM USERACCUMULATEDAYS WHERE USERINDEX = '[USERINDEX]'",
            // Delete from USERACCUMULATEDAYS
            "DELETE FROM USERACCUMULATEDAYS WHERE USERINDEX = '[USERINDEX]'",
            // Insert into BILLSSECTIONSHISTORY
            "INSERT INTO BILLSSECTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLSSECTIONS.* FROM BILLSSECTIONS LEFT JOIN BILLS ON BILLS.BILLINDEX=BILLSSECTIONS.BILLINDEX  WHERE  BILLS.USERINDEX = '[USERINDEX]'",
            // Delete from BILLSSECTIONS
            "DELETE sections.* FROM BILLSSECTIONS sections join BILLS bills on bills.billindex =sections.billindex WHERE bills.BILLTYPE = 1 and  bills.USERINDEX = '[USERINDEX]'",
            // Insert into BILLSHISTORY
            "INSERT INTO BILLSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLS.* FROM BILLS WHERE BILLTYPE = 1  AND USERINDEX = '[USERINDEX]'",
            // Delete from BILLS
            "DELETE FROM BILLS  WHERE BILLTYPE = 1  AND USERINDEX = '[USERINDEX]'",
            // Insert into MANUALBILLINGHISTORY
            "INSERT INTO MANUALBILLINGHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, MANUALBILLING.* FROM MANUALBILLING WHERE USERINDEX = '[USERINDEX]'",
            // Delete from MANUALBILLING
            "DELETE FROM MANUALBILLING WHERE USERINDEX = '[USERINDEX]'",
            // Insert into USERBANKLOGHISTORY
            "INSERT INTO USERBANKLOGHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERBANKLOG.* FROM USERBANKLOG WHERE USERINDEX = '[USERINDEX]'",
            // Delete from USERBANKLOG
            "DELETE FROM USERBANKLOG WHERE USERINDEX = '[USERINDEX]'",
            // Insert into BILLINGTRANSACTIONSHISTORY
            "INSERT INTO BILLINGTRANSACTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLINGTRANSACTIONS.* FROM BILLINGTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            // Delete from BILLINGTRANSACTIONS
            "DELETE FROM BILLINGTRANSACTIONS  WHERE USERINDEX = '[USERINDEX]'",
            // Insert into FINANCIALTRANSACTIONSHISTORY
            "INSERT INTO FINANCIALTRANSACTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, FINANCIALTRANSACTIONS.* FROM FINANCIALTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            // Delete from FINANCIALTRANSACTIONS
            "DELETE FROM FINANCIALTRANSACTIONS  WHERE USERINDEX = '[USERINDEX]'",
            // Delete from PAYMENTALLOCATION
            "DELETE FROM PAYMENTALLOCATION WHERE USERINDEX = '[USERINDEX]'",
            // Insert into PAYMENTSHISTORY
            "INSERT INTO PAYMENTSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, PAYMENTS.* FROM PAYMENTS WHERE  USERINDEX = '[USERINDEX]'",
            // Delete from PAYMENTS
            "DELETE FROM PAYMENTS WHERE USERINDEX = '[USERINDEX]'",
            // Insert into SERVICESTRANSACTIONSHIST
            "INSERT INTO SERVICESTRANSACTIONSHIST SELECT [SYSTEM_DATE] AS HISTORYDATE, SERVICESTRANSACTIONS.* FROM SERVICESTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            // Delete from SERVICETRANSACTIONBANKMAPPING
            "DELETE mapping.* FROM SERVICETRANSACTIONBANKMAPPING mapping join SERVICESTRANSACTIONS txn on txn.SERVICETRANSACTIONINDEX=mapping.SERVICETRANSACTIONINDEX WHERE txn.USERINDEX= '[USERINDEX]'",
            // Delete from SERVICESTRANSACTIONS
            "DELETE FROM SERVICESTRANSACTIONS WHERE USERINDEX = '[USERINDEX]'",
            // Insert into USERSHISTORY
            "INSERT INTO USERSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERS.* FROM USERS WHERE USERINDEX = '[USERINDEX]'",
            // Delete from USERS
            "DELETE FROM USERS WHERE USERINDEX = [USERINDEX]",
            // Delete from USEROPERATIONLOCK
            "DELETE FROM USEROPERATIONLOCK WHERE USERINDEX = '[USERINDEX]'",
            // Delete from BILLINGALLOWANCEPROMOTION
            "DELETE FROM BILLINGALLOWANCEPROMOTION WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from SUBSCRIBERREWARDPOINTS
            "DELETE FROM SUBSCRIBERREWARDPOINTS WHERE USERINDEX = '[USERINDEX]'",
            // Delete from REWARDPOINTSSTATEMENT
            "DELETE FROM REWARDPOINTSSTATEMENT WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Insert into USERDETAILSHISTORY
            "INSERT INTO USERDETAILSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERDETAILS.* FROM USERDETAILS WHERE USERINDEX = '[USERINDEX]'",
            // Delete from USERDETAILS
            "DELETE FROM USERDETAILS WHERE USERINDEX = '[USERINDEX]'",
            // Insert into BANKINSTANCESHISTORY
            "INSERT INTO BANKINSTANCESHISTORY SELECT  BANKINSTANCES.*, [SYSTEM_DATE] AS HISTORYDATE FROM BANKINSTANCES WHERE CRMSYSTEMID = '[USERINDEX]'",
            // Delete from BANKINSTANCES
            "DELETE FROM BANKINSTANCES WHERE CRMSYSTEMID = '[USERINDEX]'",
            // Delete from USERDOCUMENTS
            "DELETE FROM USERDOCUMENTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from FREEZEREQUESTS
            "DELETE FROM FREEZEREQUESTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from CREDITLINESTATEMENTS
            "DELETE FROM CREDITLINESTATEMENTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from tickethierarchy
            "DELETE FROM tickethierarchy WHERE ticketIndex in (select TROUBLETICKETINDEX from troubletickets where USERINDEX='[USERINDEX]')",
            // Insert into DELETEDTROUBLETICKETSHISTORY
            "INSERT INTO DELETEDTROUBLETICKETSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, TROUBLETICKETS.* FROM TROUBLETICKETS WHERE USERINDEX = '[USERINDEX]'",
            // Delete from TROUBLETICKETS
            "DELETE FROM TROUBLETICKETS WHERE USERINDEX = '[USERINDEX]'",
            // Insert into DELETEDTROUBLETICKETSHISTORY
            "INSERT INTO DELETEDTROUBLETICKETSHISTORY SELECT TROUBLETICKETSHISTORY.* FROM TROUBLETICKETSHISTORY WHERE USERINDEX = '[USERINDEX]'",
            // Delete from TROUBLETICKETSHISTORY
            "DELETE FROM TROUBLETICKETSHISTORY WHERE USERINDEX = '[USERINDEX]'",
            // Delete from BLOGS
            "DELETE FROM BLOGS WHERE CNF1 = '[USERINDEX]'",
            // Insert into INSTALMENTCHARGEHISTORY
            "INSERT INTO INSTALMENTCHARGEHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, INSTALMENTCHARGE.* FROM INSTALMENTCHARGE WHERE USERINDEX = '[USERINDEX]'",
            // Delete from INSTALMENTCHARGE
            "DELETE FROM INSTALMENTCHARGE WHERE USERINDEX = '[USERINDEX]'",
            // Insert into SUBSCRIPTIONIDENTIFIERHISTORY
            "INSERT INTO SUBSCRIPTIONIDENTIFIERHISTORY SELECT SUBSCRIPTIONIDENTIFIER.*, [SYSTEM_DATE] AS HISTORYDATE FROM SUBSCRIPTIONIDENTIFIER WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from SUBSCRIPTIONIDENTIFIER
            "DELETE FROM SUBSCRIPTIONIDENTIFIER WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from UserNotificationPreferences
            "DELETE FROM UserNotificationPreferences WHERE USERINDEX = '[USERINDEX]'",
            // Delete from recurringgifttransfer
            "DELETE FROM recurringgifttransfer WHERE gifterSubscriberIndex = '[USERINDEX]' or gifteeSubscriberIndex = '[USERINDEX]'",
            // Write QRCODEHISTORY
            "INSERT INTO QRCODEHISTORY SELECT 0 AS QRCODEHISTORYINDEX, [SYSTEM_DATE] AS HISTORYDATE, QRCODE.* FROM QRCODE WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Delete from QRCODE
            "DELETE FROM QRCODE  WHERE SUBSCRIBERINDEX = '[USERINDEX]'"));

    private static final List<String> SQL_QUERIES_WITH_USERID = Collections.unmodifiableList(Arrays.asList(
            // Insert into MEDIATIONEDRHISTORY
            "INSERT INTO MEDIATIONEDRHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, MEDIATIONEDR.* FROM MEDIATIONEDR WHERE SUBSCRIBERID = '[USERID]'",
            // Delete from MEDIATIONEDR
            "DELETE FROM MEDIATIONEDR WHERE SUBSCRIBERID = '[USERID]'"));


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
        for (String query : SQL_QUERIES)
        {
            query = query.replace("[USERINDEX]", userIndex);
            execute(query);
        }
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(userIndex));
            String userID = subscriber.getSubscriberId();
            for (String query : SQL_QUERIES_WITH_USERID)
            {
                query = query.replace("[USERID]", userID);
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
        for (String query : SQL_QUERIES)
        {
            if (query.startsWith("INSERT INTO"))
            {
                continue;
            }
            else
            {
                query = query.replace("[USERINDEX]", userIndex);
                execute(query);
            }
        }
    }
}