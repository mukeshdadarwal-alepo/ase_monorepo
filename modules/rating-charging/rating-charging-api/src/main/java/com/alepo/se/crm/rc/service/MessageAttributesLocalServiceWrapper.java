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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link MessageAttributesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributesLocalService
 * @generated
 */
public class MessageAttributesLocalServiceWrapper implements MessageAttributesLocalService, ServiceWrapper<MessageAttributesLocalService>
{

    public MessageAttributesLocalServiceWrapper(MessageAttributesLocalService messageAttributesLocalService)
    {
        _messageAttributesLocalService = messageAttributesLocalService;
    }


    /**
     * Adds the message attributes to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect MessageAttributesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param messageAttributes the message attributes
     * @return the message attributes that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes addMessageAttributes(com.alepo.se.crm.rc.model.MessageAttributes messageAttributes)
    {
        return _messageAttributesLocalService.addMessageAttributes(messageAttributes);
    }


    /**
     * Creates a new message attributes with the primary key. Does not add the message
     * attributes to the database.
     *
     * @param messageAttributeIndex the primary key for the new message attributes
     * @return the new message attributes
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes createMessageAttributes(long messageAttributeIndex)
    {
        return _messageAttributesLocalService.createMessageAttributes(messageAttributeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _messageAttributesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the message attributes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect MessageAttributesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes that was removed
     * @throws PortalException if a message attributes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes deleteMessageAttributes(long messageAttributeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _messageAttributesLocalService.deleteMessageAttributes(messageAttributeIndex);
    }


    /**
     * Deletes the message attributes from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect MessageAttributesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param messageAttributes the message attributes
     * @return the message attributes that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes deleteMessageAttributes(com.alepo.se.crm.rc.model.MessageAttributes messageAttributes)
    {
        return _messageAttributesLocalService.deleteMessageAttributes(messageAttributes);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _messageAttributesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _messageAttributesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _messageAttributesLocalService.dynamicQuery();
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
        return _messageAttributesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.MessageAttributesModelImpl</code>.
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
        return _messageAttributesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.MessageAttributesModelImpl</code>.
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
        return _messageAttributesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _messageAttributesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _messageAttributesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes fetchMessageAttributes(long messageAttributeIndex)
    {
        return _messageAttributesLocalService.fetchMessageAttributes(messageAttributeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _messageAttributesLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of distinct vendors from all forms. This method queries the
     * database to compile a list of all unique vendors without filtering by form. It is
     * useful when a complete list of vendors is required for analysis or reporting
     * purposes.
     *
     * @return A list of distinct vendor objects from all forms.
     * @throws SystemException if there is an error accessing the
     *             database. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> getDistinctVendorList() throws com.liferay.portal.kernel.exception.SystemException
    {
        return _messageAttributesLocalService.getDistinctVendorList();
    }


    /**
     * Retrieves a list of distinct vendors based on the provided form ID. This method
     * queries the database to find all unique vendor entries associated with the
     * specified form. It is useful for generating reports or lists where vendors are
     * categorized by forms.
     *
     * @param formId The ID of the form to filter the vendor list.
     * @return A list of distinct vendor objects associated with the given form ID.
     * @throws SystemException if there is an error accessing the
     *             database. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> getDistinctVendorListByFormId(int formId) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _messageAttributesLocalService.getDistinctVendorListByFormId(formId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _messageAttributesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the message attributes with the primary key.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes
     * @throws PortalException if a message attributes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes getMessageAttributes(long messageAttributeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _messageAttributesLocalService.getMessageAttributes(messageAttributeIndex);
    }


    /**
     * Returns a range of all the message attributeses.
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
     * <code>com.alepo.se.crm.rc.model.impl.MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @return the range of message attributeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.MessageAttributes> getMessageAttributeses(int start, int end)
    {
        return _messageAttributesLocalService.getMessageAttributeses(start, end);
    }


    /**
     * Returns the number of message attributeses.
     *
     * @return the number of message attributeses
     */
    @Override
    public int getMessageAttributesesCount()
    {
        return _messageAttributesLocalService.getMessageAttributesesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _messageAttributesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _messageAttributesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the message attributes in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect MessageAttributesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param messageAttributes the message attributes
     * @return the message attributes that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.MessageAttributes updateMessageAttributes(com.alepo.se.crm.rc.model.MessageAttributes messageAttributes)
    {
        return _messageAttributesLocalService.updateMessageAttributes(messageAttributes);
    }


    @Override
    public MessageAttributesLocalService getWrappedService()
    {
        return _messageAttributesLocalService;
    }


    @Override
    public void setWrappedService(MessageAttributesLocalService messageAttributesLocalService)
    {
        _messageAttributesLocalService = messageAttributesLocalService;
    }

    private MessageAttributesLocalService _messageAttributesLocalService;
}