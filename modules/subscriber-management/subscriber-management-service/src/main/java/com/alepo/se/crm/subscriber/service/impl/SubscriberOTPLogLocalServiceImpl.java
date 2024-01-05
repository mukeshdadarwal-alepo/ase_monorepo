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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;
import com.alepo.se.crm.subscriber.service.base.SubscriberOTPLogLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber otp log local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLogLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberOTPLog", service = AopService.class)
public class SubscriberOTPLogLocalServiceImpl extends SubscriberOTPLogLocalServiceBaseImpl
{

    static Log logger = LogFactoryUtil.getLog(SubscriberOTPLogLocalServiceImpl.class);


    public SubscriberOTPLog getSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            return subscriberOTPLogPersistence.fetchByEmailOrMobile(emailOrMobile);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    public void deleteSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            deleteSubscriberOTPLog(subscriberOTPLogPersistence.findByEmailOrMobile(emailOrMobile));
        }
        catch (SystemException | NoSuchSubscriberOTPLogException e)
        {
            logger.warn(" No records found with given combination!");
        }
    }
}