package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.SubscriptionsLocalServiceBaseImpl;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service for managing subscriptions. This class provides the local
 * service implementation for handling CRUD operations on subscriptions. It extends the
 * base implementation to provide additional business logic and data access.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.Subscriptions", service = AopService.class)
public class SubscriptionsLocalServiceImpl extends SubscriptionsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.SubscriptionsLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil</code>.
     */

    private static final Log _logger = LogFactoryUtil.getLog(SubscriptionsLocalServiceImpl.class);
    private static final List<String> SQL_QUERIES = Collections
            .unmodifiableList(Arrays.asList("INSERT INTO SUBSCRIPTIONSHISTORY SELECT SUBSCRIPTIONS.*,[SYSTEM_DATE] AS HISTORYDATE FROM SUBSCRIPTIONS"
                    + " WHERE companyId=${CompanyId} and SUBSCRIPTIONINDEX = '[SUBSCRIPTIONINDEX]'"));


    /**
     * Retrieves a subscription by the subscriber index. This method queries the database
     * for a subscription associated with the provided subscriber index. The subscriber
     * index is a unique identifier for the subscriber within the system.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return The Subscriptions object associated with the specified subscriber index, or
     *         null if not found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex)
    {
        try
        {
            DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberId").eq(subscriberIndex + ""));
            List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && list.size() > 0)
            {
                return list.get(0);
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return null;
    }


    /**
     * Adds a new subscription to the system. This method is responsible for creating a
     * new subscription record in the database. It ensures that all necessary validations
     * are performed before the subscription is added.
     *
     * @param subscriptions The Subscriptions object to be added to the database.
     * @return The Subscriptions object that was added, including any generated
     *         identifiers.
     * @throws SystemException If there is a system-level error during the addition
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Subscriptions addSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        if (StringUtils.isEmpty(subscriptions.getMsisdn()) && StringUtils.isEmpty(subscriptions.getImsi())
                && StringUtils.isEmpty(subscriptions.getUser_nai()) && StringUtils.isEmpty(subscriptions.getSip_uri()))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "MSISDN/IMSI/User_nai/Sip_uri");
        }
        Subscriptions addSubscriptions = super.addSubscriptions(subscriptions);
        return fetchFromDatabase(addSubscriptions);
    }


    /**
     * Updates the subscription details in the system. This method updates the record of a
     * subscription in the database. The merge parameter determines whether the update
     * should be a full replacement or a merge with existing data.
     *
     * @param subscriptions The Subscriptions object containing the updated details.
     * @param merge A boolean flag indicating if the update should be merged with the
     *            existing record.
     * @return The updated Subscriptions object.
     * @throws SystemException If there is a system-level error during the update process.
     * @throws AlepoRollBackException If the update cannot be completed and requires a
     *             transaction rollback.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Subscriptions updateSubscriptions(Subscriptions subscriptions, boolean merge) throws SystemException, AlepoRollBackException
    {
        if (StringUtils.isEmpty(subscriptions.getMsisdn()) && StringUtils.isEmpty(subscriptions.getImsi())
                && StringUtils.isEmpty(subscriptions.getUser_nai()) && StringUtils.isEmpty(subscriptions.getSip_uri()))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "MSISDN/IMSI/User_nai/Sip_uri");
        }
        // TODO : FEATURE CHECK
        Subscriptions updateSubscriptions = super.updateSubscriptions(subscriptions);
        return fetchFromDatabase(updateSubscriptions);
    }


    /**
     * Deletes the specified subscription from the system. This method removes a
     * subscription from the database. It is responsible for ensuring that all related
     * records and resources are also cleaned up accordingly.
     *
     * @param subscriptions The Subscriptions object to be deleted.
     * @return The Subscriptions object that was deleted, or null if the deletion was
     *         unsuccessful.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Subscriptions deleteSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        writeHistory(subscriptions);
        return super.deleteSubscriptions(subscriptions);
    }


    /**
     * Records the history of the given Subscriptions object. This private method is used
     * to log or record the changes made to a subscription for auditing or tracking
     * purposes.
     *
     * @param subscriptions The Subscriptions object whose history is to be recorded.
     *
     * @AIGeneratedComment.
     */
    private void writeHistory(Subscriptions subscriptions)
    {
        for (String query : SQL_QUERIES)
        {
            query = query.replace("[SUBSCRIPTIONINDEX]", subscriptions.getSubscriptionIndex() + "");
            execute(query);
        }
    }


    /**
     * Executes the given SQL query. This private method is used to execute a database
     * query provided as a string. It is a utility method for internal operations and is
     * not exposed publicly.
     *
     * @param query The SQL query string to be executed.
     *
     * @AIGeneratedComment.
     */
    private void execute(String query)
    {
        String updatedQuery = query;
        String dateSQL = "sysdate";
        if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB || DBManagerUtil.getDB().getDBType() == DBType.MYSQL)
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
            _logger.error("Failed To Execute Query [" + updatedQuery + "] - " + e.getMessage());
            _logger.trace(e);
        }
    }


    /**
     * Fetches a subscription from the database using the provided Subscriptions object.
     * This method uses the details in the provided subscriptions object to query the
     * database and populate the object with additional details as retrieved.
     *
     * @param subscriptions The Subscriptions object to use for the database query.
     * @return The Subscriptions object populated with data from the database.
     * @throws SystemException If there is a system-level error during the database
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public Subscriptions fetchFromDatabase(Subscriptions subscriptions) throws SystemException
    {
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : " + subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : " + subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : " + subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : " + subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
        }
        dynamicQuery.add(PropertyFactoryUtil.forName("subscriberId").eq(subscriptions.getSubscriberId()));
        List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        _logger.debug("Subscriptions .....: " + list.size() + " list:" + list);
        if (list != null && list.size() > 0)
        {
            return list.get(0);
        }
        throw new SystemException("Subscription record not found with given identifier.");
    }


    /**
     * Fetches a subscription using its unique identifier encapsulated within the provided
     * Subscriptions object. This method is used to retrieve a subscription record from
     * the system using the identifier that is already a part of the subscriptions object
     * passed to it.
     *
     * @param subscriptions The Subscriptions object containing the unique identifier.
     * @return The retrieved Subscriptions object with full details from the database.
     * @throws SystemException If there is a system-level failure.
     * @throws AlepoRollBackException If there is a failure that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public Subscriptions fetchSubscriptionByIdentifier(Subscriptions subscriptions) throws SystemException, AlepoRollBackException
    {
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        boolean hasIdentifier = false;
        if (StringUtils.isNotBlank(subscriptions.getMsisdn()))
        {
            _logger.debug("Finding subscription with MSISDN : " + subscriptions.getMsisdn());
            dynamicQuery.add(PropertyFactoryUtil.forName("msisdn").eq(subscriptions.getMsisdn()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getImsi()))
        {
            _logger.debug("Finding subscription with IMSI : " + subscriptions.getImsi());
            dynamicQuery.add(PropertyFactoryUtil.forName("imsi").eq(subscriptions.getImsi()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getSip_uri()))
        {
            _logger.debug("Finding subscription with SIP_URI : " + subscriptions.getSip_uri());
            dynamicQuery.add(PropertyFactoryUtil.forName("sip_uri").eq(subscriptions.getSip_uri()));
            hasIdentifier = true;
        }
        if (StringUtils.isNotBlank(subscriptions.getUser_nai()))
        {
            _logger.debug("Finding subscription with USER_NAI : " + subscriptions.getUser_nai());
            dynamicQuery.add(PropertyFactoryUtil.forName("user_nai").eq(subscriptions.getUser_nai()));
            hasIdentifier = true;
        }
        if (hasIdentifier)
        {
            List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
            if (list != null && list.size() > 0)
            {
                return list.get(0);
            }
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_MISSING_SUBSCRIPTION_IDENTIFIER);
        }
        return null;
    }


    /**
     * Retrieves a subscription based on the service identifier name and value. This
     * method searches for a subscription that matches the given service identifier name
     * and value pair.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @return The matching Subscriptions object, or null if no match is found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException, AlepoRollBackException
    {
        String tableIdentifier = serviceIdentifierName;
        if (tableIdentifier.equalsIgnoreCase("usernai"))
        {
            tableIdentifier = "user_nai";
        }
        else if (tableIdentifier.equalsIgnoreCase("sipuri"))
        {
            tableIdentifier = "sip_uri";
        }
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName(tableIdentifier.toLowerCase()).eq(serviceIdentifierValue));
        List<Subscriptions> list = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        if (list.size() == 1)
        {
            return list.get(0);
        }
        else
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_NO_SUBSCRIPTION_FOUND);
        }
    }
}
