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
package com.alepo.product.ase.service.impl;

import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.product.ase.service.base.NotificationServiceBaseImpl;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.transaction.Transactional;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the notification remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.NotificationService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationServiceBaseImpl
 */
@Component(property = {"json.web.service.context.name=ase", "json.web.service.context.path=Notification"}, service = AopService.class)
public class NotificationServiceImpl extends NotificationServiceBaseImpl
{

    @Transactional(enabled = false)
    public TriggerResponse[] trigger(TriggerRequest[] events)
    {
        return NotificationServiceUtil.trigger(events);
    }
}