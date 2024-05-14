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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.base.SubscriberHierarchyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber hierarchy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberHierarchy", service = AopService.class)
public class SubscriberHierarchyLocalServiceImpl extends SubscriberHierarchyLocalServiceBaseImpl
{

    private final static Log logger = LogFactoryUtil.getLog(SubscriberHierarchyLocalServiceImpl.class);


    public SubscriberHierarchy findBySubscriberIndex(long SubscriberIndex)
    {
        try
        {
            return this.subscriberHierarchyPersistence.findBySubscriberIndex(SubscriberIndex);
        }
        catch (SystemException | NoSuchSubscriberHierarchyException e)
        {
            return null;
        }
    }


    public SubscriberHierarchy findBySubscriberId(String subscriberId)
    {
        try
        {
            return this.subscriberHierarchyPersistence.findBySubscriberId(subscriberId);
        }
        catch (SystemException | NoSuchSubscriberHierarchyException e)
        {
            return null;
        }
    }


    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex) throws SystemException
    {
        try
        {
            return this.subscriberHierarchyPersistence.findByParentSubscriberIndex(parentSubscriberIndex);
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Method to get the subscriber hierarchy.
     *
     * @param subscriberIndex the subscriber index.
     * @return the map of level and {@link SubscriberHierarchy} object
     */
    public Map<Integer, SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex)
    {
        Map<Integer, SubscriberHierarchy> levelMap = new TreeMap<>();
        logger.info("Getting Hierarchy for Subscriber " + subscriberIndex);
        try
        {
            SubscriberHierarchy hierarchy = getSubscriberHierarchy(subscriberIndex);
            if (hierarchy == null)
            {
                logger.info("Subscriber Hierarchy not found for user.");
                return levelMap;
            }
            int level = hierarchy.getLevel();
            levelMap.put(level, hierarchy);
            Long parentIndex = hierarchy.getParentSubscriberIndex();
            while (parentIndex != 0)
            {
                SubscriberHierarchy subHierarchy = getSubscriberHierarchy(parentIndex);
                if (subHierarchy != null)
                {
                    parentIndex = subHierarchy.getParentSubscriberIndex();
                    levelMap.put(subHierarchy.getLevel(), subHierarchy);
                }
            }
            return levelMap;
        }
        catch (Exception ex)
        {
            logger.error("Error while fetching subscriber hierarchy for index " + subscriberIndex, ex);
            return null;
        }
    }
}