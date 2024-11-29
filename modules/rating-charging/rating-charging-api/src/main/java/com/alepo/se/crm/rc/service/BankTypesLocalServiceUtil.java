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
package com.alepo.se.crm.rc.service;

import com.alepo.se.crm.rc.model.BankTypes;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BankTypes. This utility wraps
 * <code>com.alepo.se.crm.rc.service.impl.BankTypesLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesLocalService
 * @generated
 */
public class BankTypesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.BankTypesLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * Activates a bank identified by the given index.
     *
     * @param bankIndex The index that identifies the bank to be activated.
     * @return True if the operation was successful, false otherwise.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static boolean activateBanks(String bankIndex) throws SystemException
    {
        return getService().activateBanks(bankIndex);
    }


    /**
     * Adds the bank types to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was added
     * @throws SystemException
     */
    public static BankTypes addBankTypes(BankTypes bankTypes) throws SystemException
    {
        return getService().addBankTypes(bankTypes);
    }


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    public static BankTypes createBankTypes(long bankTypeIndex)
    {
        return getService().createBankTypes(bankTypeIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deactivates a bank identified by the given index.
     *
     * @param bankIndex The index that identifies the bank to be deactivated.
     * @return True if the operation was successful, false otherwise.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static boolean deActivateBanks(String bankIndex) throws SystemException
    {
        return getService().deActivateBanks(bankIndex);
    }


    /**
     * Deletes the bank types from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was removed
     */
    public static BankTypes deleteBankTypes(BankTypes bankTypes)
    {
        return getService().deleteBankTypes(bankTypes);
    }


    /**
     * Deletes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws PortalException if a bank types with the primary key could not be found
     */
    public static BankTypes deleteBankTypes(long bankTypeIndex) throws PortalException
    {
        return getService().deleteBankTypes(bankTypeIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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


    public static BankTypes fetchBankTypes(long bankTypeIndex)
    {
        return getService().fetchBankTypes(bankTypeIndex);
    }


    /**
     * Retrieves a list of BankTypes objects that fall under the specified bank category.
     *
     * @param bankCategory The category of the bank to filter by.
     * @return A list of BankTypes objects matching the specified category.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static List<BankTypes> findByBankTypesByCategory(int bankCategory) throws PortalException, SystemException
    {
        return getService().findByBankTypesByCategory(bankCategory);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active banks.
     *
     * @return A list of BankTypes objects that are currently active.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static List<BankTypes> getActiveBanks() throws SystemException
    {
        return getService().getActiveBanks();
    }


    /**
     * Retrieves the category of a bank identified by the bank type index.
     *
     * @param bankTypeIndex The index of the bank type.
     * @return The category of the bank.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static int getBankCategory(Long bankTypeIndex) throws PortalException, SystemException
    {
        return getService().getBankCategory(bankTypeIndex);
    }


    /**
     * Retrieves the BankTypes object associated with the given bank name.
     *
     * @param bankName The name of the bank to retrieve.
     * @return The corresponding BankTypes object.
     * @throws NoSuchBankTypesException If no BankTypes object is found with the given
     *             name.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static BankTypes getBankType(String bankName) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().getBankType(bankName);
    }


    /**
     * Returns the bank types with the primary key.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws PortalException if a bank types with the primary key could not be found
     */
    public static BankTypes getBankTypes(long bankTypeIndex) throws PortalException
    {
        return getService().getBankTypes(bankTypeIndex);
    }


    /**
     * Returns a range of all the bank typeses.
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of bank typeses
     */
    public static List<BankTypes> getBankTypeses(int start, int end)
    {
        return getService().getBankTypeses(start, end);
    }


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
     */
    public static int getBankTypesesCount()
    {
        return getService().getBankTypesesCount();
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
     * Determines if a bank identified by the index has the specified category.
     *
     * @param bankIndex The index of the bank.
     * @param bankCategory The category to check against the bank.
     * @return True if the bank has the specified category, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static boolean iskBankTypeHasCategory(long bankIndex, int bankCategory) throws PortalException, SystemException
    {
        return getService().iskBankTypeHasCategory(bankIndex, bankCategory);
    }


    /**
     * Updates the bank types in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was updated
     */
    public static BankTypes updateBankTypes(BankTypes bankTypes)
    {
        return getService().updateBankTypes(bankTypes);
    }


    public static BankTypesLocalService getService()
    {
        return _service;
    }

    private static volatile BankTypesLocalService _service;
}