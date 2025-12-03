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
package com.alepo.se.crm.pg.service;

import com.alepo.se.crm.pg.model.WebPaymentResponseParams;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for WebPaymentResponseParams. This utility wraps
 * <code>com.alepo.se.crm.pg.service.impl.WebPaymentResponseParamsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParamsLocalService
 * @generated
 */
public class WebPaymentResponseParamsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pg.service.impl.WebPaymentResponseParamsLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the web payment response params to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was added
     */
    public static WebPaymentResponseParams addWebPaymentResponseParams(WebPaymentResponseParams webPaymentResponseParams)
    {
        return getService().addWebPaymentResponseParams(webPaymentResponseParams);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new web payment response params with the primary key. Does not add the
     * web payment response params to the database.
     *
     * @param parameterIndex the primary key for the new web payment response params
     * @return the new web payment response params
     */
    public static WebPaymentResponseParams createWebPaymentResponseParams(long parameterIndex)
    {
        return getService().createWebPaymentResponseParams(parameterIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws PortalException if a web payment response params with the primary key could
     *             not be found
     */
    public static WebPaymentResponseParams deleteWebPaymentResponseParams(long parameterIndex) throws PortalException
    {
        return getService().deleteWebPaymentResponseParams(parameterIndex);
    }


    /**
     * Deletes the web payment response params from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was removed
     */
    public static WebPaymentResponseParams deleteWebPaymentResponseParams(WebPaymentResponseParams webPaymentResponseParams)
    {
        return getService().deleteWebPaymentResponseParams(webPaymentResponseParams);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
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


    public static WebPaymentResponseParams fetchWebPaymentResponseParams(long parameterIndex)
    {
        return getService().fetchWebPaymentResponseParams(parameterIndex);
    }


    public static List<WebPaymentResponseParams> findByPaymentLogIndex(long paymentLogIndex)
    {
        return getService().findByPaymentLogIndex(paymentLogIndex);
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
     * Returns the web payment response params with the primary key.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params
     * @throws PortalException if a web payment response params with the primary key could
     *             not be found
     */
    public static WebPaymentResponseParams getWebPaymentResponseParams(long parameterIndex) throws PortalException
    {
        return getService().getWebPaymentResponseParams(parameterIndex);
    }


    /**
     * Returns a range of all the web payment response paramses.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of web payment response paramses
     */
    public static List<WebPaymentResponseParams> getWebPaymentResponseParamses(int start, int end)
    {
        return getService().getWebPaymentResponseParamses(start, end);
    }


    /**
     * Returns the number of web payment response paramses.
     *
     * @return the number of web payment response paramses
     */
    public static int getWebPaymentResponseParamsesCount()
    {
        return getService().getWebPaymentResponseParamsesCount();
    }


    /**
     * Updates the web payment response params in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was updated
     */
    public static WebPaymentResponseParams updateWebPaymentResponseParams(WebPaymentResponseParams webPaymentResponseParams)
    {
        return getService().updateWebPaymentResponseParams(webPaymentResponseParams);
    }


    public static WebPaymentResponseParamsLocalService getService()
    {
        return _service;
    }

    private static volatile WebPaymentResponseParamsLocalService _service;
}