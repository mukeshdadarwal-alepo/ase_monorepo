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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link UserDocumentsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsLocalService
 * @generated
 */
public class UserDocumentsLocalServiceWrapper implements ServiceWrapper<UserDocumentsLocalService>, UserDocumentsLocalService
{

    public UserDocumentsLocalServiceWrapper(UserDocumentsLocalService userDocumentsLocalService)
    {
        _userDocumentsLocalService = userDocumentsLocalService;
    }


    /**
     * Adds the user documents to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserDocumentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userDocuments the user documents
     * @return the user documents that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments addUserDocuments(com.alepo.se.crm.subscriber.model.UserDocuments userDocuments)
    {
        return _userDocumentsLocalService.addUserDocuments(userDocuments);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userDocumentsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user documents with the primary key. Does not add the user documents
     * to the database.
     *
     * @param documentIndex the primary key for the new user documents
     * @return the new user documents
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments createUserDocuments(long documentIndex)
    {
        return _userDocumentsLocalService.createUserDocuments(documentIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userDocumentsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the photo of a subscriber identified by the subscriber index. This method
     * removes the associated UserDocuments entity that contains the subscriber's photo,
     * effectively deleting the photo from the system.
     *
     * @param subscriberIndex The unique index of the subscriber whose photo is to be
     *            deleted. @AIGeneratedComment.
     */
    @Override
    public void deletePhotoOfSubscriber(long subscriberIndex)
    {
        _userDocumentsLocalService.deletePhotoOfSubscriber(subscriberIndex);
    }


    /**
     * Deletes the user documents with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserDocumentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents that was removed
     * @throws PortalException if a user documents with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments deleteUserDocuments(long documentIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userDocumentsLocalService.deleteUserDocuments(documentIndex);
    }


    /**
     * Deletes the user documents from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserDocumentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userDocuments the user documents
     * @return the user documents that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments deleteUserDocuments(com.alepo.se.crm.subscriber.model.UserDocuments userDocuments)
    {
        return _userDocumentsLocalService.deleteUserDocuments(userDocuments);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userDocumentsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userDocumentsLocalService.dynamicQuery();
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
        return _userDocumentsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserDocumentsModelImpl</code>.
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
        return _userDocumentsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserDocumentsModelImpl</code>.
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
        return _userDocumentsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userDocumentsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userDocumentsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments fetchUserDocuments(long documentIndex)
    {
        return _userDocumentsLocalService.fetchUserDocuments(documentIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userDocumentsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userDocumentsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userDocumentsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userDocumentsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves the profile picture associated with a given subscriber. The method
     * fetches the UserDocuments entity where the subscriber's picture is stored.
     *
     * @param subscriberIndex The unique index of the subscriber whose picture is to be
     *            retrieved.
     * @return The UserDocuments entity containing the subscriber's picture, or null if
     *         not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments getSubscriberPic(long subscriberIndex)
    {
        return _userDocumentsLocalService.getSubscriberPic(subscriberIndex);
    }


    /**
     * Returns the user documents with the primary key.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents
     * @throws PortalException if a user documents with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments getUserDocuments(long documentIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userDocumentsLocalService.getUserDocuments(documentIndex);
    }


    /**
     * Returns a range of all the user documentses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @return the range of user documentses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.UserDocuments> getUserDocumentses(int start, int end)
    {
        return _userDocumentsLocalService.getUserDocumentses(start, end);
    }


    /**
     * Returns the number of user documentses.
     *
     * @return the number of user documentses
     */
    @Override
    public int getUserDocumentsesCount()
    {
        return _userDocumentsLocalService.getUserDocumentsesCount();
    }


    /**
     * Checks if a photo is associated with the given subscriber index. This method
     * determines whether a subscriber's photo exists in the system by checking the
     * corresponding UserDocuments entity.
     *
     * @param subscriberIndex The unique index of the subscriber to check for a photo.
     * @return true if a photo is present, false otherwise.
     * @throws SystemException If there is a system-level failure during the
     *             operation. @AIGeneratedComment.
     */
    @Override
    public boolean isPhotoPresent(long subscriberIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _userDocumentsLocalService.isPhotoPresent(subscriberIndex);
    }


    /**
     * Updates the user documents in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserDocumentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userDocuments the user documents
     * @return the user documents that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments updateUserDocuments(com.alepo.se.crm.subscriber.model.UserDocuments userDocuments)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _userDocumentsLocalService.updateUserDocuments(userDocuments);
    }


    /**
     * Handles the upload of a document and creates a new UserDocuments entity. This
     * method takes a map of parameters which includes the necessary information to upload
     * a document and creates a UserDocuments entity to represent this document in the
     * system.
     *
     * @param keyparamMap A map containing the parameters required for the document
     *            upload.
     * @return The newly created UserDocuments entity representing the uploaded document.
     * @throws SystemException If there is a system-level failure during the upload
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserDocuments uploadDocument(java.util.Map<String, Object> keyparamMap)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _userDocumentsLocalService.uploadDocument(keyparamMap);
    }


    @Override
    public UserDocumentsLocalService getWrappedService()
    {
        return _userDocumentsLocalService;
    }


    @Override
    public void setWrappedService(UserDocumentsLocalService userDocumentsLocalService)
    {
        _userDocumentsLocalService = userDocumentsLocalService;
    }

    private UserDocumentsLocalService _userDocumentsLocalService;
}