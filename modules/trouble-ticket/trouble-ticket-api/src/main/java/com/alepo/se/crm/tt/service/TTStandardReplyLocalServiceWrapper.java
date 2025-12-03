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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link TTStandardReplyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReplyLocalService
 * @generated
 */
public class TTStandardReplyLocalServiceWrapper implements ServiceWrapper<TTStandardReplyLocalService>, TTStandardReplyLocalService
{

    public TTStandardReplyLocalServiceWrapper(TTStandardReplyLocalService ttStandardReplyLocalService)
    {
        _ttStandardReplyLocalService = ttStandardReplyLocalService;
    }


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
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply addTTStandardReply(com.alepo.se.crm.tt.model.TTStandardReply ttStandardReply)
    {
        return _ttStandardReplyLocalService.addTTStandardReply(ttStandardReply);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttStandardReplyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tt standard reply with the primary key. Does not add the tt standard
     * reply to the database.
     *
     * @param ttStandardReplyIndex the primary key for the new tt standard reply
     * @return the new tt standard reply
     */
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply createTTStandardReply(long ttStandardReplyIndex)
    {
        return _ttStandardReplyLocalService.createTTStandardReply(ttStandardReplyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttStandardReplyLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply deleteTTStandardReply(long ttStandardReplyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttStandardReplyLocalService.deleteTTStandardReply(ttStandardReplyIndex);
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
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply deleteTTStandardReply(com.alepo.se.crm.tt.model.TTStandardReply ttStandardReply)
    {
        return _ttStandardReplyLocalService.deleteTTStandardReply(ttStandardReply);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ttStandardReplyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ttStandardReplyLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _ttStandardReplyLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _ttStandardReplyLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _ttStandardReplyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _ttStandardReplyLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _ttStandardReplyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply fetchTTStandardReply(long ttStandardReplyIndex)
    {
        return _ttStandardReplyLocalService.fetchTTStandardReply(ttStandardReplyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ttStandardReplyLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ttStandardReplyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ttStandardReplyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttStandardReplyLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTStandardReply> getTTStandardReplies(int start, int end)
    {
        return _ttStandardReplyLocalService.getTTStandardReplies(start, end);
    }


    /**
     * Returns the number of tt standard replies.
     *
     * @return the number of tt standard replies
     */
    @Override
    public int getTTStandardRepliesCount()
    {
        return _ttStandardReplyLocalService.getTTStandardRepliesCount();
    }


    /**
     * Returns the tt standard reply with the primary key.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws PortalException if a tt standard reply with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply getTTStandardReply(long ttStandardReplyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttStandardReplyLocalService.getTTStandardReply(ttStandardReplyIndex);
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
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply getTTStandardReplyByTitle(String title)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ttStandardReplyLocalService.getTTStandardReplyByTitle(title);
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
    @Override
    public com.alepo.se.crm.tt.model.TTStandardReply updateTTStandardReply(com.alepo.se.crm.tt.model.TTStandardReply ttStandardReply)
    {
        return _ttStandardReplyLocalService.updateTTStandardReply(ttStandardReply);
    }


    @Override
    public TTStandardReplyLocalService getWrappedService()
    {
        return _ttStandardReplyLocalService;
    }


    @Override
    public void setWrappedService(TTStandardReplyLocalService ttStandardReplyLocalService)
    {
        _ttStandardReplyLocalService = ttStandardReplyLocalService;
    }

    private TTStandardReplyLocalService _ttStandardReplyLocalService;
}