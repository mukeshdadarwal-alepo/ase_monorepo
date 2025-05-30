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

import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for SubscriberOTPLog. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberOTPLogLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLogLocalService
 * @generated
 */
public class SubscriberOTPLogLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberOTPLogLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the subscriber otp log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was added
     */
    public static SubscriberOTPLog addSubscriberOTPLog(SubscriberOTPLog subscriberOTPLog)
    {
        return getService().addSubscriberOTPLog(subscriberOTPLog);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber otp log with the primary key. Does not add the subscriber
     * otp log to the database.
     *
     * @param logIndex the primary key for the new subscriber otp log
     * @return the new subscriber otp log
     */
    public static SubscriberOTPLog createSubscriberOTPLog(long logIndex)
    {
        return getService().createSubscriberOTPLog(logIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws PortalException if a subscriber otp log with the primary key could not be
     *             found
     */
    public static SubscriberOTPLog deleteSubscriberOTPLog(long logIndex) throws PortalException
    {
        return getService().deleteSubscriberOTPLog(logIndex);
    }


    /**
     * Deletes the subscriber otp log from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was removed
     */
    public static SubscriberOTPLog deleteSubscriberOTPLog(SubscriberOTPLog subscriberOTPLog)
    {
        return getService().deleteSubscriberOTPLog(subscriberOTPLog);
    }


    /**
     * Deletes the OTP log for a subscriber based on the provided email or mobile number.
     * This method is used to remove OTP entries from the database once they are no longer
     * needed, for instance, after the user has successfully verified their identity.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to be
     *            deleted. @AIGeneratedComment.
     */
    public static void deleteSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        getService().deleteSubscriberOTPLogByEmailOrMobile(emailOrMobile);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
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


    public static SubscriberOTPLog fetchSubscriberOTPLog(long logIndex)
    {
        return getService().fetchSubscriberOTPLog(logIndex);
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
     * Returns the subscriber otp log with the primary key.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws PortalException if a subscriber otp log with the primary key could not be
     *             found
     */
    public static SubscriberOTPLog getSubscriberOTPLog(long logIndex) throws PortalException
    {
        return getService().getSubscriberOTPLog(logIndex);
    }


    /**
     * Retrieves the OTP log for a subscriber using the given email or mobile number. This
     * method is typically used to fetch the OTP details for verification purposes,
     * ensuring that the user attempting to verify has the correct code.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to
     *            retrieve.
     * @return The SubscriberOTPLog object containing the OTP details, or null if no log
     *         is found. @AIGeneratedComment.
     */
    public static SubscriberOTPLog getSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        return getService().getSubscriberOTPLogByEmailOrMobile(emailOrMobile);
    }


    /**
     * Returns a range of all the subscriber otp logs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of subscriber otp logs
     */
    public static List<SubscriberOTPLog> getSubscriberOTPLogs(int start, int end)
    {
        return getService().getSubscriberOTPLogs(start, end);
    }


    /**
     * Returns the number of subscriber otp logs.
     *
     * @return the number of subscriber otp logs
     */
    public static int getSubscriberOTPLogsCount()
    {
        return getService().getSubscriberOTPLogsCount();
    }


    /**
     * Updates the subscriber otp log in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was updated
     */
    public static SubscriberOTPLog updateSubscriberOTPLog(SubscriberOTPLog subscriberOTPLog)
    {
        return getService().updateSubscriberOTPLog(subscriberOTPLog);
    }


    public static SubscriberOTPLogLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberOTPLogLocalService _service;
}