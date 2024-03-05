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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberAccountException;
import com.alepo.se.crm.subscriber.service.base.SubscriberAccountLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.SubscriberAccount;


/**
 * The implementation of the subscriber account local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberAccountLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccountLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberAccount", service = AopService.class)
public class SubscriberAccountLocalServiceImpl extends SubscriberAccountLocalServiceBaseImpl
{

    private final static Log logger = LogFactoryUtil.getLog(SubscriberAccountLocalServiceImpl.class);


    public SubscriberAccount getSubscriberAccountBySubscriberIndex(long subscriberIndex)
    {
        SubscriberAccount subscriberAccount = null;
        try
        {
            subscriberAccount = this.subscriberAccountPersistence.findBySubscriberAccountBySubscriberIndex(subscriberIndex);
        }
        catch (NoSuchSubscriberAccountException e)
        {
            logger.warn(" SubscriberAccount not found with the given subscriberIndex:" + subscriberIndex + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.warn(" Failed to get SubscriberAccount with the given subscriberIndex:" + subscriberIndex + e.getMessage());
        }
        return subscriberAccount;
    }
}