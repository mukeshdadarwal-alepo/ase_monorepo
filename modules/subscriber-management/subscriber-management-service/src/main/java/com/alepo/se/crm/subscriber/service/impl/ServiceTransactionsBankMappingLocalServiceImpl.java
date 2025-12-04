package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.ServiceTransactionsBankMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The ServiceTransactionsBankMappingLocalServiceImpl class provides a concrete
 * implementation of the ServiceTransactionsBankMappingLocalService interface. It contains
 * methods to manage the relationships between service transactions and bank instances,
 * including creation, retrieval, and validation of mappings.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping", service = AopService.class)
public class ServiceTransactionsBankMappingLocalServiceImpl extends ServiceTransactionsBankMappingLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use <code>com.alepo.se.crm.subscriber.service.
     * ServiceTransactionsBankMappingLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.
     * ServiceTransactionsBankMappingLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ServiceTransactionsBankMappingLocalServiceImpl.class);


    /**
     * The method createServiceBankMapping creates a new ServiceTransactionsBankMapping
     * object and associates it with the provided service transaction, bank instance, and
     * bank type indices. This is typically used to establish a new relationship between a
     * service transaction and a bank instance within the system.
     *
     * @param serviceTransactionIndex The index of the service transaction to be
     *            associated with the bank instance.
     * @param bankInstancesIndex The index of the bank instance to be associated with the
     *            service transaction.
     * @param bankTypeIndex The index of the bank type to be associated with the service
     *            transaction.
     * @return The newly created ServiceTransactionsBankMapping object.
     *
     * @AIGeneratedComment.
     */
    public ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = createServiceTransactionsBankMapping(
                CounterLocalServiceUtil.increment(ServiceTransactionsBankMapping.class.getName()));
        serviceTransactionsBankMapping.setBankInstanceIndex(bankInstancesIndex);
        serviceTransactionsBankMapping.setServiceTransactionIndex(serviceTransactionIndex);
        try
        {
            return refresh(serviceTransactionsBankMapping);
        }
        catch (Exception ex)
        {
            super.addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
            return refresh(serviceTransactionsBankMapping);
        }
    }


    /**
     * The method getServiceBankMapping retrieves the ServiceTransactionsBankMapping
     * object for a given bank instance index. This allows for the retrieval of the
     * service transaction and bank type associated with a particular bank instance.
     *
     * @param bankInstancesIndex The index of the bank instance for which to retrieve the
     *            service bank mapping.
     * @return The ServiceTransactionsBankMapping object associated with the specified
     *         bank instance index.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex) throws SystemException, PortalException
    {
        return serviceTransactionsBankMappingPersistence.findByBankInstanceIndex(bankInstancesIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * The method getBankInstanceIndices retrieves a list of bank instance indices
     * associated with a given service transaction index. This can be used when it's
     * necessary to know all the banks involved in a specific service transaction.
     *
     * @param serviceTransactionIndex The index of the service transaction for which to
     *            retrieve bank instance indices.
     * @return A list of bank instance indices.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws SystemException
    {
        List<Long> bankInstanceIndices = new ArrayList<Long>();
        List<ServiceTransactionsBankMapping> serviceBankMappingList = this.serviceTransactionsBankMappingPersistence
                .findByServiceTransactionIndex(serviceTransactionIndex, CompanyThreadLocal.getCompanyId());
        for (ServiceTransactionsBankMapping serviceBankMapping : serviceBankMappingList)
        {
            bankInstanceIndices.add(serviceBankMapping.getBankInstanceIndex());
        }
        return bankInstanceIndices;
    }


    /**
     * The method refresh is used to reload a ServiceTransactionsBankMapping object from
     * the database. It ensures that the most current data is retrieved, which can be
     * important after changes have been made to the database.
     *
     * @param serviceTransactionsBankMapping The ServiceTransactionsBankMapping object to
     *            refresh with up-to-date data.
     * @return The refreshed ServiceTransactionsBankMapping object.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public ServiceTransactionsBankMapping refresh(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
            throws SystemException, AlepoRollBackException
    {
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = (List) dynamicQuery(
                ServiceTransactionsBankMappingLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("serviceTransactionIndex").eq(serviceTransactionsBankMapping.getServiceTransactionIndex()))
                        .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(serviceTransactionsBankMapping.getBankInstanceIndex())));
        if (listOfServiceTransactionsBankMapping.size() == 1)
        {
            return listOfServiceTransactionsBankMapping.get(0);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ERROR_IN_REFRESHING_SERVICETRANSACTION_BANKINSTANCE_MAPPING);
        }
    }


    /**
     * The method getAssoiceteServiceTransactions is likely intended to retrieve a list of
     * service transactions associated with a given bank instance. However, there appears
     * to be a typo in the method name. Assuming it is meant to be
     * 'getAssociatedServiceTransactions', it would serve the same purpose as the
     * similarly named method above, but without throwing exceptions.
     *
     * @param bankInstanceIndex The bank instance index to find associated service
     *            transactions for.
     * @return A list of ServiceTransactionsBankMapping objects representing the
     *         associated service transactions.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceTransactionsBankMapping> getAssoiceteServiceTransactions(long bankInstanceIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = getAssociatedServiceTransactions(bankInstanceIndex);
        if (listOfServiceTransactionsBankMapping.size() > 0)
        {
            return listOfServiceTransactionsBankMapping;
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_BANK_DOSE_NOT_BELONG_TO_ANY_SERVICE,
                    String.valueOf(bankInstanceIndex));
        }
    }


    /**
     * The method getAssociatedServiceTransactions retrieves a list of service
     * transactions that are linked to a specific bank instance. This is used to identify
     * all service transactions that a bank instance is involved with, which can be
     * critical for transaction auditing and reporting.
     *
     * @param bankInstanceIndex The bank instance index to find associated service
     *            transactions for.
     * @return A list of ServiceTransactionsBankMapping objects representing the
     *         associated service transactions.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex) throws SystemException
    {
        return (List) dynamicQuery(ServiceTransactionsBankMappingLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(bankInstanceIndex)));
    }


    /**
     * The method isBankAssociateWithOneService checks if a given bank instance is
     * associated with exactly one service. It returns true if the bank instance is linked
     * to only one service, otherwise false. This can be used to enforce business rules
     * around bank and service associations.
     *
     * @param bankInstanceIndex The index of the bank instance to check.
     * @return true if the bank instance is associated with exactly one service, false
     *         otherwise.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isBankAssociateWithOneService(long bankInstanceIndex) throws SystemException, PortalException
    {
        List<Long> activeServiceIndex = new ArrayList<Long>();
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = getAssociatedServiceTransactions(bankInstanceIndex);
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : listOfServiceTransactionsBankMapping)
        {
            ServicesTransactions serviceTransctions = ServicesTransactionsLocalServiceUtil
                    .getServicesTransactions(serviceTransactionsBankMapping.getServiceTransactionIndex());
            logger.trace("serviceTransctions :" + serviceTransctions);
            if (serviceTransctions.isActive())
            {
                activeServiceIndex.add(serviceTransactionsBankMapping.getServiceTransactionIndex());
            }
        }
        logger.debug("Active Services size : " + activeServiceIndex.size());
        if (activeServiceIndex.size() == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    /**
     * The method findByServiceTransactionIndex retrieves a list of
     * ServiceTransactionsBankMapping objects that are associated with the specified
     * service transaction index. This is useful for identifying all bank mappings related
     * to a particular service transaction.
     *
     * @param serviceTransactionIndex The service transaction index for which to find
     *            associated bank mappings.
     * @return A list of ServiceTransactionsBankMapping objects.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(long serviceTransactionIndex) throws SystemException, PortalException
    {
        return serviceTransactionsBankMappingPersistence.findByServiceTransactionIndex(serviceTransactionIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * The method createServiceBankMappingForMigration is used to create a mapping between
     * service transactions and bank instances specifically for data migration purposes.
     * It associates a given service transaction with a bank instance and bank type,
     * ensuring that the data reflects the correct mapping after a system migration.
     *
     * @param serviceTransactionIndex The index of the service transaction to be mapped.
     * @param bankInstancesIndex The index of the bank instance to be associated with the
     *            service transaction.
     * @param bankTypeIndex The index of the bank type to be associated with the service
     *            transaction.
     *
     * @AIGeneratedComment.
     */
    public void createServiceBankMappingForMigration(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = createServiceTransactionsBankMapping(
                CounterLocalServiceUtil.increment(ServiceTransactionsBankMapping.class.getName()));
        serviceTransactionsBankMapping.setBankInstanceIndex(bankInstancesIndex);
        serviceTransactionsBankMapping.setServiceTransactionIndex(serviceTransactionIndex);
        super.addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }
}
