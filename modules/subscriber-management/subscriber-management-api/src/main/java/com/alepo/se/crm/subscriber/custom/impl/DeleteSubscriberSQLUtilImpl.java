/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.custom.impl;

import com.alepo.se.administrator.conf.ConfUtil;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class DeleteSubscriberSQLUtilImpl contains the utility methods to delete the stored
 * subscriber and represent the result.
 */
@Component(immediate = true, service = DeleteSubscriberSQLUtil.class)
public class DeleteSubscriberSQLUtilImpl implements DeleteSubscriberSQLUtil
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(DeleteSubscriberSQLUtilImpl.class);
    /** The Constant SQL_QUERIES. */
    private static final List<String> SQL_QUERIES = Collections.unmodifiableList(Arrays.asList(
            // USERACCUMULATEDAYSHISTORY
            "INSERT INTO USERACCUMULATEDAYSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERACCUMULATEDAYS.* FROM USERACCUMULATEDAYS WHERE USERINDEX = '[USERINDEX]'",
            // USERACCUMULATEDAYS
            "DELETE FROM USERACCUMULATEDAYS WHERE USERINDEX = '[USERINDEX]'",
            // BILLSSECTIONSHISTORY
            "INSERT INTO BILLSSECTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLSSECTIONS.* FROM BILLSSECTIONS LEFT JOIN BILLS ON BILLS.BILLINDEX=BILLSSECTIONS.BILLINDEX  WHERE  BILLS.USERINDEX = '[USERINDEX]'",
            // BILLSSECTIONS
            "DELETE sections.* FROM BILLSSECTIONS sections join BILLS bills on bills.billindex =sections.billindex WHERE bills.BILLTYPE = 1 and  bills.USERINDEX = '[USERINDEX]' ",
            "INSERT INTO BILLSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLS.* FROM BILLS WHERE BILLTYPE = 1  AND USERINDEX = '[USERINDEX]'",
            "DELETE FROM BILLS  WHERE BILLTYPE = 1  AND USERINDEX = '[USERINDEX]'",
            "INSERT INTO MANUALBILLINGHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, MANUALBILLING.* FROM MANUALBILLING WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM MANUALBILLING WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO USERBANKLOGHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERBANKLOG.* FROM USERBANKLOG WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM USERBANKLOG WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO BILLINGTRANSACTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, BILLINGTRANSACTIONS.* FROM BILLINGTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            "DELETE FROM BILLINGTRANSACTIONS  WHERE USERINDEX = '[USERINDEX]'",
            // Write FINANCIALTRANSACTIONSHISTORY
            "INSERT INTO FINANCIALTRANSACTIONSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, FINANCIALTRANSACTIONS.* FROM FINANCIALTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            "DELETE FROM FINANCIALTRANSACTIONS  WHERE USERINDEX = '[USERINDEX]'", "DELETE FROM PAYMENTALLOCATION WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO PAYMENTSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, PAYMENTS.* FROM PAYMENTS WHERE  USERINDEX = '[USERINDEX]'",
            "DELETE FROM PAYMENTS WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO SERVICESTRANSACTIONSHIST SELECT [SYSTEM_DATE] AS HISTORYDATE, SERVICESTRANSACTIONS.* FROM SERVICESTRANSACTIONS WHERE  USERINDEX = '[USERINDEX]'",
            "DELETE mapping.* FROM SERVICETRANSACTIONBANKMAPPING mapping join SERVICESTRANSACTIONS txn on txn.SERVICETRANSACTIONINDEX=mapping.SERVICETRANSACTIONINDEX WHERE txn.USERINDEX= '[USERINDEX]'",
            "DELETE FROM SERVICESTRANSACTIONS WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO USERSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERS.* FROM USERS WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM USERS WHERE USERINDEX = '[USERINDEX]'", "DELETE FROM USEROPERATIONLOCK WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM BILLINGALLOWANCEPROMOTION WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            "DELETE FROM SUBSCRIBERREWARDPOINTS WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO USERDETAILSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, USERDETAILS.* FROM USERDETAILS WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM USERDETAILS WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO BANKINSTANCESHISTORY SELECT  BANKINSTANCES.*, [SYSTEM_DATE] AS HISTORYDATE FROM BANKINSTANCES WHERE CRMSYSTEMID = '[USERINDEX]'",
            "DELETE FROM BANKINSTANCES WHERE CRMSYSTEMID = '[USERINDEX]'", "DELETE FROM USERDOCUMENTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // FreezeRequests
            "DELETE FROM FREEZEREQUESTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // Creditlinestatements
            "DELETE FROM CREDITLINESTATEMENTS WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            // tickethierarchy
            "DELETE FROM tickethierarchy WHERE ticketIndex in (select TROUBLETICKETINDEX from troubletickets where USERINDEX='[USERINDEX]')",
            // TroubleTickets
            "INSERT INTO DELETEDTROUBLETICKETSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, TROUBLETICKETS.* FROM TROUBLETICKETS WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM TROUBLETICKETS WHERE USERINDEX = '[USERINDEX]'",
            // TroubleTicketHistory
            "INSERT INTO DELETEDTROUBLETICKETSHISTORY SELECT TROUBLETICKETSHISTORY.* FROM TROUBLETICKETSHISTORY WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM TROUBLETICKETSHISTORY WHERE USERINDEX = '[USERINDEX]'", "DELETE FROM BLOGS WHERE CNF1 = '[USERINDEX]'",
            // InstalmentChargeHistory
            "INSERT INTO INSTALMENTCHARGEHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, INSTALMENTCHARGE.* FROM INSTALMENTCHARGE WHERE USERINDEX = '[USERINDEX]'",
            // InstalmentCharge
            "DELETE FROM INSTALMENTCHARGE WHERE USERINDEX = '[USERINDEX]'",
            "INSERT INTO SUBSCRIPTIONIDENTIFIERHISTORY SELECT SUBSCRIPTIONIDENTIFIER.*, [SYSTEM_DATE] AS HISTORYDATE FROM SUBSCRIPTIONIDENTIFIER WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            "DELETE FROM SUBSCRIPTIONIDENTIFIER WHERE SUBSCRIBERINDEX = '[USERINDEX]'",
            "DELETE FROM UserNotificationPreferences WHERE USERINDEX = '[USERINDEX]'",
            "DELETE FROM recurringgifttransfer WHERE gifterSubscriberIndex = '[USERINDEX]' or gifteeSubscriberIndex = '[USERINDEX]'"));
    private static final List<String> PCRF_SQL_QUERIES = Collections.unmodifiableList(Arrays.asList(
            "INSERT INTO PCRFACCOUNTINGLOGSHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, PCRFACCOUNTINGLOGS.* FROM PCRFACCOUNTINGLOGS WHERE SUBSCRIBERID = '[USERID]'",
            "DELETE FROM PCRFACCOUNTINGLOGS WHERE SUBSCRIBERID = '[USERID]'"));
    /** The Constant SQL_QUERIES_WITH_USERID. */
    private static final List<String> SQL_QUERIES_WITH_USERID = Collections.unmodifiableList(Arrays.asList(
            // Write MEDIATIONEDR
            "INSERT INTO MEDIATIONEDRHISTORY SELECT [SYSTEM_DATE] AS HISTORYDATE, MEDIATIONEDR.* FROM MEDIATIONEDR WHERE SUBSCRIBERID = '[USERID]'",
            "DELETE FROM MEDIATIONEDR WHERE SUBSCRIBERID = '[USERID]'"));


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.custom.DeleteSubscriberSQLUtil#executeAll(java.lang.String)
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
            List<Object> pcrfLogs = CustomQueryLocalServiceUtil
                    .queryResultSet("SELECT count(alepoedrid) FROM PCRFACCOUNTINGLOGS WHERE SUBSCRIBERID=\'" + userID + "\'", 1);
            if (pcrfLogs != null && !(pcrfLogs.get(0).toString()).equals("0"))
            {
                Map<String, String> alepoDeployedSystemsMap = ConfUtil.getInstance().getKeyValues("[AlepoDeployedSystems]", "admin.conf");
                if (alepoDeployedSystemsMap != null && alepoDeployedSystemsMap.containsKey("PCRF"))
                {
                    String isPCRF = alepoDeployedSystemsMap.get("PCRF");
                    if (isPCRF.equalsIgnoreCase("true"))
                    {
                        for (String query : PCRF_SQL_QUERIES)
                        {
                            query = query.replace("[USERID]", userID);
                            execute(query);
                        }
                    }
                }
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.custom.DeleteSubscriberSQLUtil#execute(java.lang.String)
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.custom.DeleteSubscriberSQLUtil#executeDeleteOnly(java.lang.
     * String)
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