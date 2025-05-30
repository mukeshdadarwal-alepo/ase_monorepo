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
package com.alepo.se.crm.tt.service;

import com.alepo.se.crm.tt.model.TTStandardReply;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TTStandardReply. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TTStandardReplyLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReplyLocalService
 * @generated
 */
public class TTStandardReplyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TTStandardReplyLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the tt standard reply to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTStandardReplyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttStandardReply the tt standard reply
     * @return the tt standard reply that was added
     */
    public static TTStandardReply addTTStandardReply(TTStandardReply ttStandardReply)
    {
        return getService().addTTStandardReply(ttStandardReply);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tt standard reply with the primary key. Does not add the tt standard
     * reply to the database.
     *
     * @param ttStandardReplyIndex the primary key for the new tt standard reply
     * @return the new tt standard reply
     */
    public static TTStandardReply createTTStandardReply(long ttStandardReplyIndex)
    {
        return getService().createTTStandardReply(ttStandardReplyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tt standard reply with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTStandardReplyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply that was removed
     * @throws PortalException if a tt standard reply with the primary key could not be
     *             found
     */
    public static TTStandardReply deleteTTStandardReply(long ttStandardReplyIndex) throws PortalException
    {
        return getService().deleteTTStandardReply(ttStandardReplyIndex);
    }


    /**
     * Deletes the tt standard reply from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTStandardReplyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttStandardReply the tt standard reply
     * @return the tt standard reply that was removed
     */
    public static TTStandardReply deleteTTStandardReply(TTStandardReply ttStandardReply)
    {
        return getService().deleteTTStandardReply(ttStandardReply);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTStandardReplyModelImpl</code>.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTStandardReplyModelImpl</code>.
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


    public static TTStandardReply fetchTTStandardReply(long ttStandardReplyIndex)
    {
        return getService().fetchTTStandardReply(ttStandardReplyIndex);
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
     * Returns a range of all the tt standard replies.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @return the range of tt standard replies
     */
    public static List<TTStandardReply> getTTStandardReplies(int start, int end)
    {
        return getService().getTTStandardReplies(start, end);
    }


    /**
     * Returns the number of tt standard replies.
     *
     * @return the number of tt standard replies
     */
    public static int getTTStandardRepliesCount()
    {
        return getService().getTTStandardRepliesCount();
    }


    /**
     * Returns the tt standard reply with the primary key.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws PortalException if a tt standard reply with the primary key could not be
     *             found
     */
    public static TTStandardReply getTTStandardReply(long ttStandardReplyIndex) throws PortalException
    {
        return getService().getTTStandardReply(ttStandardReplyIndex);
    }


    /**
     * Retrieves the TTStandardReply object based on the provided title.
     *
     * @param title The title of the TTStandardReply to retrieve.
     * @return The TTStandardReply object corresponding to the given title, or null if not
     *         found.
     * @throws SystemException if a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static TTStandardReply getTTStandardReplyByTitle(String title) throws SystemException
    {
        return getService().getTTStandardReplyByTitle(title);
    }


    /**
     * Updates the tt standard reply in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTStandardReplyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttStandardReply the tt standard reply
     * @return the tt standard reply that was updated
     */
    public static TTStandardReply updateTTStandardReply(TTStandardReply ttStandardReply)
    {
        return getService().updateTTStandardReply(ttStandardReply);
    }


    public static TTStandardReplyLocalService getService()
    {
        return _service;
    }

    private static volatile TTStandardReplyLocalService _service;
}