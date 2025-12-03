package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.ServicesTransactionsUpdateHistoryLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The ServicesTransactionsUpdateHistoryLocalServiceImpl class provides a concrete
 * implementation for managing service transaction update histories.
 *
 * This class offers methods to create, retrieve, and persist records of service
 * transaction updates, thereby serving as a local service layer that interacts with the
 * underlying database.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory", service = AopService.class)
public class ServicesTransactionsUpdateHistoryLocalServiceImpl extends ServicesTransactionsUpdateHistoryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use <code>com.alepo.se.crm.subscriber.service.
     * ServicesTransactionsUpdateHistoryLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.
     * ServicesTransactionsUpdateHistoryLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsUpdateHistoryLocalServiceImpl.class);


    /**
     * Adds a new ServicesTransactionsUpdateHistory record to the database. This method
     * persists a new transaction history record to the database, capturing the details of
     * a transaction update.
     *
     * @param servicesTransactionsUpdateHistory The ServicesTransactionsUpdateHistory
     *            object to be added to the database.
     * @return The ServicesTransactionsUpdateHistory object that was added to the
     *         database, including its generated ID and any other changes made during the
     *         save operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
            throws SystemException
    {
        ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory = super.addServicesTransactionsUpdateHistory(
                servicesTransactionsUpdateHistory);
        return getTransactionHistoryFromDB(addServicesTransactionsUpdateHistory);
    }


    /**
     * Retrieves a ServicesTransactionsUpdateHistory record from the database. This method
     * fetches the transaction history associated with a given
     * ServicesTransactionsUpdateHistory object.
     *
     * @param addServicesTransactionsUpdateHistory The ServicesTransactionsUpdateHistory
     *            object used to query the database.
     * @return The corresponding ServicesTransactionsUpdateHistory object from the
     *         database if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory)
            throws SystemException
    {
        DynamicQuery query = ServicesTransactionsUpdateHistoryLocalServiceUtil.dynamicQuery();
        query.add(RestrictionsFactoryUtil.eq("serviceTransactionIndex", addServicesTransactionsUpdateHistory.getServiceTransactionIndex()));
        query.addOrder(OrderFactoryUtil.desc("historyIndex"));
        List results = dynamicQuery(query, 0, 1);
        return ((List<ServicesTransactionsUpdateHistory>) results).get(0);
    }


    /**
     * Creates a new ServicesTransactions entry that represents an update history for a
     * service transaction. This method takes an existing transaction object, records its
     * update history, and saves it to the database.
     *
     * @param transaction The ServicesTransactions object to record the update history
     *            for.
     * @return The newly created ServicesTransactions object that contains the update
     *         history.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions createServicesTransactionsUpdateHistory(ServicesTransactions transaction)
    {
        try
        {
            logger.info("Creating history for servicesTransaction index before updating " + transaction.getServiceTransactionIndex());
            long historyIndex = CounterLocalServiceUtil.increment(ServicesTransactionsUpdateHistory.class.getName());
            ServicesTransactionsUpdateHistory historyObj = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .createServicesTransactionsUpdateHistory(historyIndex);
            historyObj.setServiceOptionIndex(transaction.getServiceOptionIndex());
            historyObj.setServiceIndex(transaction.getServiceIndex());
            UIHelper.copyBean(historyObj, transaction, new String[]{});
            historyObj.setPrimaryKey(historyIndex);
            ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .addServicesTransactionsUpdateHistory(historyObj);
            transaction.setLastHistoryIndex(addServicesTransactionsUpdateHistory.getHistoryIndex());
            return transaction;
        }
        catch (SystemException sception)
        {
            LogFactoryUtil.getLog(ServicesTransactionsUpdateHistory.class).debug(sception);
        }
        return transaction;
    }
}
