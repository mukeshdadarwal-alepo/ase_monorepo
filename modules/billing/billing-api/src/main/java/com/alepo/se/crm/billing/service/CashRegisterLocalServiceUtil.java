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
package com.alepo.se.crm.billing.service;

import com.alepo.se.crm.billing.model.CashRegister;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CashRegister. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.CashRegisterLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLocalService
 * @generated
 */
public class CashRegisterLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.CashRegisterLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the cash register to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was added
     */
    public static CashRegister addCashRegister(CashRegister cashRegister)
    {
        return getService().addCashRegister(cashRegister);
    }


    /**
     * Creates a new cash register with the primary key. Does not add the cash register to
     * the database.
     *
     * @param cashRegisterIndex the primary key for the new cash register
     * @return the new cash register
     */
    public static CashRegister createCashRegister(long cashRegisterIndex)
    {
        return getService().createCashRegister(cashRegisterIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cash register from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static CashRegister deleteCashRegister(CashRegister cashRegister)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().deleteCashRegister(cashRegister);
    }


    /**
     * Deletes the cash register with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register that was removed
     * @throws PortalException if a cash register with the primary key could not be found
     */
    public static CashRegister deleteCashRegister(long cashRegisterIndex) throws PortalException
    {
        return getService().deleteCashRegister(cashRegisterIndex);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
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


    public static CashRegister fetchCashRegister(long cashRegisterIndex)
    {
        return getService().fetchCashRegister(cashRegisterIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the cash register with the primary key.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register
     * @throws PortalException if a cash register with the primary key could not be found
     */
    public static CashRegister getCashRegister(long cashRegisterIndex) throws PortalException
    {
        return getService().getCashRegister(cashRegisterIndex);
    }


    /**
     * Retrieves the CashRegister assigned to the user with the given screen name.
     *
     * @param screenName The screen name of the user whose assigned CashRegister is to be
     *            retrieved.
     * @return The CashRegister assigned to the user, or null if no assignment is found.
     * @throws PortalException if the user cannot be found or if there's a portal-level
     *             issue.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static CashRegister getCashRegisterAsignee(String screenName) throws PortalException, SystemException
    {
        return getService().getCashRegisterAsignee(screenName);
    }


    /**
     * Returns a range of all the cash registers.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of cash registers
     */
    public static List<CashRegister> getCashRegisters(int start, int end)
    {
        return getService().getCashRegisters(start, end);
    }


    /**
     * Returns the number of cash registers.
     *
     * @return the number of cash registers
     */
    public static int getCashRegistersCount()
    {
        return getService().getCashRegistersCount();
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
     * Updates the cash register in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was updated
     */
    public static CashRegister updateCashRegister(CashRegister cashRegister)
    {
        return getService().updateCashRegister(cashRegister);
    }


    public static CashRegisterLocalService getService()
    {
        return _service;
    }

    private static volatile CashRegisterLocalService _service;
}