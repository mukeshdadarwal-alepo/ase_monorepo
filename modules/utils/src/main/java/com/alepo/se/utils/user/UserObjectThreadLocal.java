/**
 * Copyright (c) 2000-2009 Liferay, Inc. All rights reserved.
 * 
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this
 * software and associated documentation files (the "Software"), to deal in the Software
 * without restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to the following
 * conditions:
 * 
 * The above copyright notice and this permission notice shall be included in all copies
 * or substantial portions of the Software.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF
 * CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR
 * THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package com.alepo.se.utils.user;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;


/**
 * <a href="CompanyThreadLocal.java.html"><b><i>View Source</i></b></a>
 * 
 * @author Brian Wing Shun Chan
 * 
 */
public class UserObjectThreadLocal
{

    public static UserThreadObject getObject()
    {
        UserThreadObject threadObject = _threadLocal.get();
        try
        {
            if (threadObject == null)
            {
                ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
                User u = UserLocalServiceUtil.getUser(serviceContext.getGuestOrUserId());
                UserThreadObject thObj = new UserThreadObject(u);
                thObj.setRemoteIp(serviceContext.getHeaders().getOrDefault("x-forwarded-for",
                        serviceContext.getHeaders().getOrDefault("X-Forwarded-Host", serviceContext.getRemoteAddr())));
                setObject(thObj);
                return thObj;
            }
        }
        catch (Exception e)
        {
        }
        return threadObject;
    }


    public static void remove()
    {
        _threadLocal.remove();
    }


    public static void setObject(UserThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }

    private static Log _log = LogFactoryUtil.getLog(UserObjectThreadLocal.class);
    private static ThreadLocal<UserThreadObject> _threadLocal = new ThreadLocal<UserThreadObject>();
}