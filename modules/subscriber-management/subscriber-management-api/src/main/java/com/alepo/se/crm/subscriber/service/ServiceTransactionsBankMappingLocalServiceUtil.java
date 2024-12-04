/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ServiceTransactionsBankMapping. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.ServiceTransactionsBankMappingLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingLocalService
 * @generated
 */
public class ServiceTransactionsBankMappingLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * ServiceTransactionsBankMappingLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    /**
     * Adds the service transactions bank mapping to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was added
     */
    public static ServiceTransactionsBankMapping addServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return getService().addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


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
     * @return The newly created ServiceTransactionsBankMapping
     *         object. @AIGeneratedComment.
     */
    public static ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().createServiceBankMapping(serviceTransactionIndex, bankInstancesIndex, bankTypeIndex);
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
     *            transaction. @AIGeneratedComment.
     */
    public static void createServiceBankMappingForMigration(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().createServiceBankMappingForMigration(serviceTransactionIndex, bankInstancesIndex, bankTypeIndex);
    }


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    public static ServiceTransactionsBankMapping createServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        return getService().createServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    public static ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(long serviceTransactionBankIndex) throws PortalException
    {
        return getService().deleteServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * Deletes the service transactions bank mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was removed
     */
    public static ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return getService().deleteServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static ServiceTransactionsBankMapping fetchServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        return getService().fetchServiceTransactionsBankMapping(serviceTransactionBankIndex);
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
     * @throws PortalException If a portal-specific error occurs. @AIGeneratedComment.
     */
    public static List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(long serviceTransactionIndex)
            throws PortalException, SystemException
    {
        return getService().findByServiceTransactionIndex(serviceTransactionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static List<ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex) throws SystemException
    {
        return getService().getAssociatedServiceTransactions(bankInstanceIndex);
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
     *         associated service transactions. @AIGeneratedComment.
     */
    public static List<ServiceTransactionsBankMapping> getAssoiceteServiceTransactions(long bankInstanceIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getAssoiceteServiceTransactions(bankInstanceIndex);
    }


    /**
     * The method getBankInstanceIndices retrieves a list of bank instance indices
     * associated with a given service transaction index. This can be used when it's
     * necessary to know all the banks involved in a specific service transaction.
     *
     * @param serviceTransactionIndex The index of the service transaction for which to
     *            retrieve bank instance indices.
     * @return A list of bank instance indices.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws SystemException
    {
        return getService().getBankInstanceIndices(serviceTransactionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
     * @throws PortalException If a portal-specific error occurs. @AIGeneratedComment.
     */
    public static ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex) throws PortalException, SystemException
    {
        return getService().getServiceBankMapping(bankInstancesIndex);
    }


    /**
     * Returns the service transactions bank mapping with the primary key.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    public static ServiceTransactionsBankMapping getServiceTransactionsBankMapping(long serviceTransactionBankIndex) throws PortalException
    {
        return getService().getServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * Returns a range of all the service transactions bank mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> getServiceTransactionsBankMappings(int start, int end)
    {
        return getService().getServiceTransactionsBankMappings(start, end);
    }


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
     */
    public static int getServiceTransactionsBankMappingsCount()
    {
        return getService().getServiceTransactionsBankMappingsCount();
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
     * @throws PortalException If a portal-specific error occurs. @AIGeneratedComment.
     */
    public static boolean isBankAssociateWithOneService(long bankInstanceIndex) throws PortalException, SystemException
    {
        return getService().isBankAssociateWithOneService(bankInstanceIndex);
    }


    /**
     * The method refresh is used to reload a ServiceTransactionsBankMapping object from
     * the database. It ensures that the most current data is retrieved, which can be
     * important after changes have been made to the database.
     *
     * @param serviceTransactionsBankMapping The ServiceTransactionsBankMapping object to
     *            refresh with up-to-date data.
     * @return The refreshed ServiceTransactionsBankMapping object. @AIGeneratedComment.
     */
    public static ServiceTransactionsBankMapping refresh(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().refresh(serviceTransactionsBankMapping);
    }


    /**
     * Updates the service transactions bank mapping in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was updated
     */
    public static ServiceTransactionsBankMapping updateServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return getService().updateServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    public static ServiceTransactionsBankMappingLocalService getService()
    {
        return _service;
    }

    private static volatile ServiceTransactionsBankMappingLocalService _service;
}