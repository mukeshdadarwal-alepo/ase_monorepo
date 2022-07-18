package com.alepo.se.utils.user;

import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.Locale;

import javax.portlet.ActionRequest;


public class UserThreadObject
{

    private User user;
    private String remoteIp;
    private String selfcareUserIp;
    private Locale userLocale;
    private ActionRequest actionRequest;


    public UserThreadObject(User user)
    {
        this.user = user;
    }


    public UserThreadObject(User user, String remoteIp)
    {
        this.user = user;
        this.remoteIp = remoteIp;
    }


    public UserThreadObject(User user, String remoteIp, String selfcareUserIp)
    {
        this.user = user;
        this.remoteIp = remoteIp;
        this.setselfcareUserIp(selfcareUserIp);
    }


    public void setUser(User user)
    {
        this.user = user;
    }


    public void setRemoteIp(String remoteIp)
    {
        this.remoteIp = remoteIp;
    }


    public String getRemoteIp()
    {
        return remoteIp;
    }


    public ActionRequest getActionRequest()
    {
        return actionRequest;
    }


    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }


    public User getUser()
    {
        if (user == null)
        {
            LogFactoryUtil.getLog(this.getClass())
                    .fatal("Not sure how User Object is Null." + " This should ideally never occur, " + "just in case returning Default User");
            try
            {
                return UserLocalServiceUtil.getUser(ServiceContextThreadLocal.getServiceContext().getGuestOrUserId());
            }
            catch (Exception e)
            {
            }
        }
        return user;
    }


    public String getselfcareUserIp()
    {
        return selfcareUserIp;
    }


    public void setselfcareUserIp(String selfcareUserIp)
    {
        this.selfcareUserIp = selfcareUserIp;
    }


    public Locale getUserLocale()
    {
        return userLocale;
    }


    public void setUserLocale(Locale userLocale)
    {
        this.userLocale = userLocale;
    }


    @Override
    public String toString()
    {
        return "{user:" + user + ", remoteIp: " + remoteIp + ", selfcareUserIp:" + selfcareUserIp + ", userLocale:" + userLocale
                + ", actionRequest:" + actionRequest + "}";
    }
}
