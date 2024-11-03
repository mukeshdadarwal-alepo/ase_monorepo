package com.alepo.se.taglib.util;

import com.alepo.se.administrator.utils.CustomSession;
import com.alepo.se.administrator.utils.SessionManager;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;


/**
 * The LiferayExtensionHelper class provides utility methods to interact with the Liferay
 * portal's user session. It includes methods to retrieve information about the currently
 * logged-in user, such as user ID, screen name, and affiliate index. This class is
 * intended to simplify the access to common session attributes used throughout the
 * Liferay portal.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class LiferayExtensionHelper
{

    private static Log logger = LogFactoryUtil.getLog(LiferayExtensionHelper.class);


    /**
     * Gets the index of the affiliate associated with the logged-in user. This method is
     * typically used in multi-tenant environments where users are associated with
     * different affiliates or tenants. If the user is not logged in or has no affiliate,
     * it returns a default value of -1.
     *
     * @return The affiliate index for the logged-in user, or -1 if the user is not logged
     *         in or has no affiliate.
     *
     * @AIGeneratedComment.
     */
    public static long getLoggedInAffiliateIndex()
    {
        try
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            SystemUserExtended sysUserExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            return sysUserExtended.getAffiliateIndex();
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
            return -1;
        }
    }


    /**
     * Obtains the unique identifier (ID) of the currently logged-in user. This static
     * method retrieves the user's ID from the session context. If no user is logged in,
     * it returns a default value of 0.
     *
     * @return The user ID of the logged-in user, or 0 if no user is logged in.
     *
     * @AIGeneratedComment.
     */
    public static long getLoggedInUserId()
    {
        try
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            return user.getUserId();
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
            logger.trace(e);
            return -1;
        }
    }


    /**
     * Retrieves the screen name of the currently logged-in user. This static method
     * accesses the user session to obtain the screen name. If no user is logged in, it
     * returns an empty string.
     *
     * @return The screen name of the logged-in user, or an empty string if no user is
     *         logged in.
     *
     * @AIGeneratedComment.
     */
    public static String getLoggedInUserScreenName()
    {
        try
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            return user.getScreenName();
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
            logger.trace(e);
            return null;
        }
    }


    /**
     * Restores and initializes a custom session for the current user.
     * <p>
     * This method retrieves the user object from the thread-local storage and creates a
     * new session instance for the user. It sets various session attributes based on the
     * user's roles and additional information. If the user has an "Administrator" role,
     * specific attributes are set accordingly. If the user does not have an
     * "Administrator" role, additional attributes related to the user's affiliate
     * information are set.
     * </p>
     *
     * @return a {@link CustomSession} instance initialized with the current user's
     *         information and roles.
     * @throws PortalException if an error occurs while retrieving the user's extended
     *             system information.
     */
    public static CustomSession restoreSession()
    {
        User user = UserObjectThreadLocal.getObject().getUser();
        CustomSession sessionInstance = SessionManager.getInstance().createSession(user.getScreenName());
        sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERID, String.valueOf(user.getUserId()));
        try
        {
            if (RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId()))
            {
                sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, "admin");
                sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, 0);
            }
            else
            {
                SystemUserExtended sysUserExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
                if (sysUserExtended != null)
                {
                    if (sysUserExtended.getAffiliateIndex() != 0L)
                    {
                        sessionInstance.setAttribute(RoleBasedAccessConstants.AFFILIATEUSERID, sysUserExtended.getUserId());
                        sessionInstance.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX, sysUserExtended.getAffiliateIndex());
                    }
                    sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, user.getScreenName());
                    sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, user.getUserId());
                }
            }
        }
        catch (PortalException e)
        {
            logger.error("Failed to restore session instance " + e.getMessage());
        }
        return sessionInstance;
    }
}
