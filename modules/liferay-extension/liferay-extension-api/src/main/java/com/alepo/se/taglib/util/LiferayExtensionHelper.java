package com.alepo.se.taglib.util;

import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.alepo.se.utils.user.UserObjectThreadLocal;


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
}
