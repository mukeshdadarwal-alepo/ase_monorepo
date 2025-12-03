package com.alepo.se.utils.user;

import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.Locale;

import javax.portlet.ActionRequest;


/**
 * Represents the context of a user within a thread of execution in the application. This
 * class holds information about the user, such as their details, locale, and IP
 * addresses. It is used throughout the application to maintain user-specific state and
 * facilitate actions such as logging, security checks, and localization.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class UserThreadObject
{

    private User user;
    private String remoteIp;
    private String selfcareUserIp;
    private Locale userLocale;
    private ActionRequest actionRequest;


    /**
     * Constructs a new UserThreadObject with the specified user. This constructor is used
     * to create a thread-specific context for the user without specifying IP addresses.
     *
     * @param user The User object to associate with this thread.
     *
     * @AIGeneratedComment.
     */
    public UserThreadObject(User user)
    {
        this.user = user;
    }


    /**
     * Constructs a new UserThreadObject with the specified user and remote IP. This
     * constructor is used to create a thread-specific context that includes user
     * information and the user's remote IP address.
     *
     * @param user The User object to associate with this thread.
     * @param remoteIp The remote IP address of the user.
     *
     * @AIGeneratedComment.
     */
    public UserThreadObject(User user, String remoteIp)
    {
        this.user = user;
        this.remoteIp = remoteIp;
    }


    /**
     * Constructs a new UserThreadObject with the specified user, remote IP, and self-care
     * user IP. This constructor is used to create a thread-specific context that includes
     * user information and IP addresses used for various purposes such as logging and
     * security.
     *
     * @param user The User object to associate with this thread.
     * @param remoteIp The remote IP address of the user.
     * @param selfcareUserIp The self-care IP address of the user.
     *
     * @AIGeneratedComment.
     */
    public UserThreadObject(User user, String remoteIp, String selfcareUserIp)
    {
        this.user = user;
        this.remoteIp = remoteIp;
        this.setselfcareUserIp(selfcareUserIp);
    }


    /**
     * Sets the User object for this thread. This object contains all the user-specific
     * information required for processing user actions and managing user state within the
     * application.
     *
     * @param user The User object to associate with this thread.
     *
     * @AIGeneratedComment.
     */
    public void setUser(User user)
    {
        this.user = user;
    }


    /**
     * Sets the remote IP address of the user. This IP address is used to identify the
     * user's location of access and can be important for security and auditing purposes.
     *
     * @param remoteIp The remote IP address to set for the user.
     *
     * @AIGeneratedComment.
     */
    public void setRemoteIp(String remoteIp)
    {
        this.remoteIp = remoteIp;
    }


    /**
     * Gets the remote IP address of the user. This is typically the IP address from which
     * the user is accessing the application and can be used for security logging or
     * analysis.
     *
     * @return The remote IP address of the user.
     *
     * @AIGeneratedComment.
     */
    public String getRemoteIp()
    {
        return remoteIp;
    }


    /**
     * Retrieves the ActionRequest associated with this thread, which represents a user's
     * action or request. This information can be used for auditing, permission checks, or
     * processing the user's action.
     *
     * @return The ActionRequest associated with this thread.
     *
     * @AIGeneratedComment.
     */
    public ActionRequest getActionRequest()
    {
        return actionRequest;
    }


    /**
     * Assigns an ActionRequest to this thread, representing a user's action or request in
     * the application. This can be used to track user actions, manage permissions, or log
     * activity.
     *
     * @param actionRequest The ActionRequest object representing the user's request or
     *            action.
     *
     * @AIGeneratedComment.
     */
    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }


    /**
     * Retrieves the User object associated with this thread. This object typically
     * contains user-specific information like user ID, name, permissions, and other
     * relevant user details.
     *
     * @return The User object associated with this thread.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the IP address of the user in the context of self-care access. This IP
     * address can be used to track user activity or for security purposes within
     * self-care portals.
     *
     * @return The IP address of the user in the self-care context.
     *
     * @AIGeneratedComment.
     */
    public String getselfcareUserIp()
    {
        return selfcareUserIp;
    }


    /**
     * Sets the IP address of the user when accessing self-care interfaces. This can be
     * used for logging, security checks, or to track user activity within self-care
     * portals.
     *
     * @param selfcareUserIp The IP address of the user in the self-care context.
     *
     * @AIGeneratedComment.
     */
    public void setselfcareUserIp(String selfcareUserIp)
    {
        this.selfcareUserIp = selfcareUserIp;
    }


    /**
     * Retrieves the locale of the user associated with this thread. The locale is used
     * for adapting the user interface and messages to the user's preferred language and
     * region.
     *
     * @return The Locale object representing the user's locale.
     *
     * @AIGeneratedComment.
     */
    public Locale getUserLocale()
    {
        return userLocale;
    }


    /**
     * Sets the locale for the user associated with this thread. This locale is used for
     * internationalization purposes, such as formatting messages or dates in the user's
     * preferred language and region format.
     *
     * @param userLocale The locale to set for the user.
     *
     * @AIGeneratedComment.
     */
    public void setUserLocale(Locale userLocale)
    {
        this.userLocale = userLocale;
    }


    /**
     * Returns a string representation of the UserThreadObject instance for debugging and
     * logging purposes. This typically includes the user's details, the remote IP
     * address, and other relevant information.
     *
     * @return A string representation of the UserThreadObject.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{user:" + user + ", remoteIp: " + remoteIp + ", selfcareUserIp:" + selfcareUserIp + ", userLocale:" + userLocale + ", actionRequest:"
                + actionRequest + "}";
    }
}
