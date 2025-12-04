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
package com.alepo.se.crm.pc.service;

import com.alepo.se.crm.pc.model.AccountsSwitchFees;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for AccountsSwitchFees. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.AccountsSwitchFeesLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesLocalService
 * @generated
 */
public class AccountsSwitchFeesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.AccountsSwitchFeesLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the accounts switch fees to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was added
     */
    public static AccountsSwitchFees addAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees)
    {
        return getService().addAccountsSwitchFees(accountsSwitchFees);
    }


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    public static AccountsSwitchFees createAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        return getService().createAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the accounts switch fees from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was removed
     */
    public static AccountsSwitchFees deleteAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees)
    {
        return getService().deleteAccountsSwitchFees(accountsSwitchFees);
    }


    /**
     * Deletes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    public static AccountsSwitchFees deleteAccountsSwitchFees(long accountsSwitchFeesIndex) throws PortalException
    {
        return getService().deleteAccountsSwitchFees(accountsSwitchFeesIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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


    public static AccountsSwitchFees fetchAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        return getService().fetchAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * Returns the accounts switch fees with the primary key.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    public static AccountsSwitchFees getAccountsSwitchFees(long accountsSwitchFeesIndex) throws PortalException
    {
        return getService().getAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * Returns a range of all the accounts switch feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    public static List<AccountsSwitchFees> getAccountsSwitchFeeses(int start, int end)
    {
        return getService().getAccountsSwitchFeeses(start, end);
    }


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
     */
    public static int getAccountsSwitchFeesesCount()
    {
        return getService().getAccountsSwitchFeesesCount();
    }


    /**
     * Retrieves a list of fees associated with account switching for multiple scenarios.
     * This method compiles fees for different operation codes or conditions based on the
     * provided context, source and destination product indices.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param operationCode The operation code that may affect the fee calculation.
     * @return A list of AccountsSwitchFees objects, each representing fees for a
     *         potential account switch scenario. @AIGeneratedComment.
     */
    public static List<AccountsSwitchFees> getAccountsSwitchFeess(Map<String, Object> ctxMap, int productIndex, int destProductIndex,
            String operationCode) throws SystemException
    {
        return getService().getAccountsSwitchFeess(ctxMap, productIndex, destProductIndex, operationCode);
    }


    /**
     * Retrieves the fee associated with switching accounts from one product to another.
     * The method uses context information, source and destination product indices, and an
     * operation code to determine the appropriate switching fee.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param OperationCode The operation code representing the type of account switch.
     * @return AccountsSwitchFees object representing the calculated fee for the account
     *         switch. @AIGeneratedComment.
     */
    public static AccountsSwitchFees getAccountSwithingFee(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String OperationCode)
            throws PortalException, SystemException
    {
        return getService().getAccountSwithingFee(ctxMap, productIndex, destProductIndex, OperationCode);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * Updates the accounts switch fees in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was updated
     */
    public static AccountsSwitchFees updateAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees)
    {
        return getService().updateAccountsSwitchFees(accountsSwitchFees);
    }


    public static AccountsSwitchFeesLocalService getService()
    {
        return _service;
    }

    private static volatile AccountsSwitchFeesLocalService _service;
}