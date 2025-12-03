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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServerNodeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServerNodeLocalService
 * @generated
 */
public class ServerNodeLocalServiceWrapper implements ServerNodeLocalService, ServiceWrapper<ServerNodeLocalService>
{

    public ServerNodeLocalServiceWrapper(ServerNodeLocalService serverNodeLocalService)
    {
        _serverNodeLocalService = serverNodeLocalService;
    }


    /**
     * Adds the server node to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServerNodeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serverNode the server node
     * @return the server node that was added
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode addServerNode(com.alepo.se.administrator.model.ServerNode serverNode)
    {
        return _serverNodeLocalService.addServerNode(serverNode);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serverNodeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new server node with the primary key. Does not add the server node to the
     * database.
     *
     * @param serverIp the primary key for the new server node
     * @return the new server node
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode createServerNode(long serverIp)
    {
        return _serverNodeLocalService.createServerNode(serverIp);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serverNodeLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the server node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServerNodeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serverIp the primary key of the server node
     * @return the server node that was removed
     * @throws PortalException if a server node with the primary key could not be found
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode deleteServerNode(long serverIp) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serverNodeLocalService.deleteServerNode(serverIp);
    }


    /**
     * Deletes the server node from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServerNodeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serverNode the server node
     * @return the server node that was removed
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode deleteServerNode(com.alepo.se.administrator.model.ServerNode serverNode)
    {
        return _serverNodeLocalService.deleteServerNode(serverNode);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serverNodeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serverNodeLocalService.dynamicQuery();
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
        return _serverNodeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.ServerNodeModelImpl</code>.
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
        return _serverNodeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.ServerNodeModelImpl</code>.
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
        return _serverNodeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serverNodeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serverNodeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.ServerNode fetchServerNode(long serverIp)
    {
        return _serverNodeLocalService.fetchServerNode(serverIp);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serverNodeLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serverNodeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serverNodeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serverNodeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the server node with the primary key.
     *
     * @param serverIp the primary key of the server node
     * @return the server node
     * @throws PortalException if a server node with the primary key could not be found
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode getServerNode(long serverIp) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serverNodeLocalService.getServerNode(serverIp);
    }


    /**
     * Returns a range of all the server nodes.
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
     * <code>com.alepo.se.administrator.model.impl.ServerNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @return the range of server nodes
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.ServerNode> getServerNodes(int start, int end)
    {
        return _serverNodeLocalService.getServerNodes(start, end);
    }


    /**
     * Returns the number of server nodes.
     *
     * @return the number of server nodes
     */
    @Override
    public int getServerNodesCount()
    {
        return _serverNodeLocalService.getServerNodesCount();
    }


    /**
     * Updates the server node in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServerNodeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serverNode the server node
     * @return the server node that was updated
     */
    @Override
    public com.alepo.se.administrator.model.ServerNode updateServerNode(com.alepo.se.administrator.model.ServerNode serverNode)
    {
        return _serverNodeLocalService.updateServerNode(serverNode);
    }


    @Override
    public ServerNodeLocalService getWrappedService()
    {
        return _serverNodeLocalService;
    }


    @Override
    public void setWrappedService(ServerNodeLocalService serverNodeLocalService)
    {
        _serverNodeLocalService = serverNodeLocalService;
    }

    private ServerNodeLocalService _serverNodeLocalService;
}