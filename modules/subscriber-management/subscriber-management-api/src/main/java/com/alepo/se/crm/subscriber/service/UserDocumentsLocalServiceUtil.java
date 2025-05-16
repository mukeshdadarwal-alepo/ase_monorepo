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

import com.alepo.se.crm.subscriber.model.UserDocuments;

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
 * Provides the local service utility for UserDocuments. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.UserDocumentsLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsLocalService
 * @generated
 */
public class UserDocumentsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.UserDocumentsLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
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
    public static UserDocuments addUserDocuments(UserDocuments userDocuments)
    {
        return getService().addUserDocuments(userDocuments);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user documents with the primary key. Does not add the user documents
     * to the database.
     *
     * @param documentIndex the primary key for the new user documents
     * @return the new user documents
     */
    public static UserDocuments createUserDocuments(long documentIndex)
    {
        return getService().createUserDocuments(documentIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the photo of a subscriber identified by the subscriber index. This method
     * removes the associated UserDocuments entity that contains the subscriber's photo,
     * effectively deleting the photo from the system.
     *
     * @param subscriberIndex The unique index of the subscriber whose photo is to be
     *            deleted. @AIGeneratedComment.
     */
    public static void deletePhotoOfSubscriber(long subscriberIndex)
    {
        getService().deletePhotoOfSubscriber(subscriberIndex);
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
    public static UserDocuments deleteUserDocuments(long documentIndex) throws PortalException
    {
        return getService().deleteUserDocuments(documentIndex);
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
    public static UserDocuments deleteUserDocuments(UserDocuments userDocuments)
    {
        return getService().deleteUserDocuments(userDocuments);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserDocumentsModelImpl</code>.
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


    public static UserDocuments fetchUserDocuments(long documentIndex)
    {
        return getService().fetchUserDocuments(documentIndex);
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
     * Retrieves the profile picture associated with a given subscriber. The method
     * fetches the UserDocuments entity where the subscriber's picture is stored.
     *
     * @param subscriberIndex The unique index of the subscriber whose picture is to be
     *            retrieved.
     * @return The UserDocuments entity containing the subscriber's picture, or null if
     *         not found. @AIGeneratedComment.
     */
    public static UserDocuments getSubscriberPic(long subscriberIndex)
    {
        return getService().getSubscriberPic(subscriberIndex);
    }


    /**
     * Returns the user documents with the primary key.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents
     * @throws PortalException if a user documents with the primary key could not be found
     */
    public static UserDocuments getUserDocuments(long documentIndex) throws PortalException
    {
        return getService().getUserDocuments(documentIndex);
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
    public static List<UserDocuments> getUserDocumentses(int start, int end)
    {
        return getService().getUserDocumentses(start, end);
    }


    /**
     * Returns the number of user documentses.
     *
     * @return the number of user documentses
     */
    public static int getUserDocumentsesCount()
    {
        return getService().getUserDocumentsesCount();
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
    public static boolean isPhotoPresent(long subscriberIndex) throws SystemException
    {
        return getService().isPhotoPresent(subscriberIndex);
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
    public static UserDocuments updateUserDocuments(UserDocuments userDocuments) throws SystemException
    {
        return getService().updateUserDocuments(userDocuments);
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
    public static UserDocuments uploadDocument(Map<String, Object> keyparamMap) throws SystemException
    {
        return getService().uploadDocument(keyparamMap);
    }


    public static UserDocumentsLocalService getService()
    {
        return _service;
    }

    private static volatile UserDocumentsLocalService _service;
}