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

import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;


/**
 * Provides the local service utility for TagsAndTokens. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.TagsAndTokensLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokensLocalService
 * @generated
 */
public class TagsAndTokensLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.TagsAndTokensLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds tags and tokens to the entity specified by the entityIndex. This method may
     * throw a SystemException if there is a problem adding the tags and tokens.
     *
     * @param entityIndex The index identifying the entity to which tags and tokens will
     *            be added.
     * @param entity The class of the entity that will receive the tags and tokens.
     * @param tags The string containing the tags and tokens to be added.
     * @throws SystemException If a system-level error occurs during the addition
     *             process. @AIGeneratedComment.
     */
    public static void addTagsAndTokens(long entityIndex, Class<?> entity, String tags) throws SystemException
    {
        getService().addTagsAndTokens(entityIndex, entity, tags);
    }


    /**
     * Adds the tags and tokens to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TagsAndTokensLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tagsAndTokens the tags and tokens
     * @return the tags and tokens that was added
     */
    public static TagsAndTokens addTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        return getService().addTagsAndTokens(tagsAndTokens);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tags and tokens with the primary key. Does not add the tags and
     * tokens to the database.
     *
     * @param tagsAndTokensPK the primary key for the new tags and tokens
     * @return the new tags and tokens
     */
    public static TagsAndTokens createTagsAndTokens(com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK tagsAndTokensPK)
    {
        return getService().createTagsAndTokens(tagsAndTokensPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes tags associated with a given entity and entityIndex. This method can throw
     * a SystemException if there is an error during the deletion process.
     *
     * @param enitity The class of the entity from which tags will be deleted.
     * @param entityIndex The index of the entity whose tags are to be deleted.
     * @throws SystemException If a system-level error occurs during tag
     *             deletion. @AIGeneratedComment.
     */
    public static void deleteTags(Class<?> enitity, long entityIndex) throws SystemException
    {
        getService().deleteTags(enitity, entityIndex);
    }


    /**
     * Deletes the tags and tokens from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TagsAndTokensLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tagsAndTokens the tags and tokens
     * @return the tags and tokens that was removed
     */
    public static TagsAndTokens deleteTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        return getService().deleteTagsAndTokens(tagsAndTokens);
    }


    /**
     * Deletes the tags and tokens with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TagsAndTokensLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens that was removed
     * @throws PortalException if a tags and tokens with the primary key could not be
     *             found
     */
    public static TagsAndTokens deleteTagsAndTokens(com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK tagsAndTokensPK) throws PortalException
    {
        return getService().deleteTagsAndTokens(tagsAndTokensPK);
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
     * <code>com.alepo.se.crm.pc.model.impl.TagsAndTokensModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.TagsAndTokensModelImpl</code>.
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


    public static TagsAndTokens fetchTagsAndTokens(com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK tagsAndTokensPK)
    {
        return getService().fetchTagsAndTokens(tagsAndTokensPK);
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
     * Retrieves a list of service tags and tokens associated with the specified plan
     * name. This method may throw a SystemException if there is an issue during the
     * retrieval process.
     *
     * @param planName The name of the plan for which to retrieve tags and tokens.
     * @return A list of strings representing the service tags and tokens.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static List<String> getServiceTagsAndTokensListByPlan(String planName) throws SystemException
    {
        return getService().getServiceTagsAndTokensListByPlan(planName);
    }


    /**
     * Retrieves the tag associated with a specific entity and entityIndex. This method
     * can throw a SystemException if an error occurs during the retrieval.
     *
     * @param entityIndex The index of the entity whose tag is to be retrieved.
     * @param entity The class of the entity for which the tag is to be retrieved.
     * @return The tag as a String, or null if not found.
     * @throws SystemException If a system-level error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    public static String getTag(long entityIndex, Class<?> entity) throws SystemException
    {
        return getService().getTag(entityIndex, entity);
    }


    /**
     * Retrieves a list of TagsAndTokens for a given entity identified by entityIndex.
     * This method may throw a SystemException if there is an error during the retrieval
     * process.
     *
     * @param entityIndex The index that identifies the entity.
     * @param entity The class of the entity for which to retrieve TagsAndTokens.
     * @return A list of TagsAndTokens associated with the specified entity.
     * @throws SystemException If a system-level error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    public static List<TagsAndTokens> getTagsAndTokens(long entityIndex, Class<?> entity) throws SystemException
    {
        return getService().getTagsAndTokens(entityIndex, entity);
    }


    /**
     * Returns the tags and tokens with the primary key.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens
     * @throws PortalException if a tags and tokens with the primary key could not be
     *             found
     */
    public static TagsAndTokens getTagsAndTokens(com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK tagsAndTokensPK) throws PortalException
    {
        return getService().getTagsAndTokens(tagsAndTokensPK);
    }


    /**
     * Returns a range of all the tags and tokenses.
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
     * <code>com.alepo.se.crm.pc.model.impl.TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of tags and tokenses
     */
    public static List<TagsAndTokens> getTagsAndTokenses(int start, int end)
    {
        return getService().getTagsAndTokenses(start, end);
    }


    /**
     * Returns the number of tags and tokenses.
     *
     * @return the number of tags and tokenses
     */
    public static int getTagsAndTokensesCount()
    {
        return getService().getTagsAndTokensesCount();
    }


    /**
     * Fetches a list of TagsAndTokens objects associated with the plan specified by
     * planIndex. This method may throw a SystemException or NoSuchTagsAndTokensException
     * if the plan is not found or another issue occurs.
     *
     * @param planIndex The index of the plan for which to retrieve the TagsAndTokens
     *            objects.
     * @return A list of TagsAndTokens objects related to the specified plan.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchTagsAndTokensException If no TagsAndTokens are found for the
     *             specified plan index. @AIGeneratedComment.
     */
    public static List<TagsAndTokens> getTagsAndTokensListByPlan(long planIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException, SystemException
    {
        return getService().getTagsAndTokensListByPlan(planIndex);
    }


    public static boolean isTagAndTokenExists(String entity, long entityIndex, String tagToken)
    {
        return getService().isTagAndTokenExists(entity, entityIndex, tagToken);
    }


    /**
     * Updates the tags and tokens in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TagsAndTokensLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tagsAndTokens the tags and tokens
     * @return the tags and tokens that was updated
     */
    public static TagsAndTokens updateTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        return getService().updateTagsAndTokens(tagsAndTokens);
    }


    public static TagsAndTokensLocalService getService()
    {
        return _service;
    }

    private static volatile TagsAndTokensLocalService _service;
}