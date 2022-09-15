/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.util;

import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.alepo.se.utils.user.UserObjectThreadLocal;


// TODO: Auto-generated Javadoc
/**
 * The class LiferayExtensionHelper provides information about the logged in user specified by the affiliate index, user id and screen name parameters.
 */
public class LiferayExtensionHelper
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(LiferayExtensionHelper.class);


    /**
     * Returns the logged in affiliate index.
     *
     * @return the logged in affiliate index
     */
    public static long getLoggedInAffiliateIndex()
    {
        try
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            SystemUserExtended sysUserExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user
                    .getUserId());
            return sysUserExtended.getAffiliateIndex();
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
            logger.trace(e);
            return -1;
        }
    }


    /**
     * Returns the logged in user id.
     *
     * @return the logged in user id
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
     * Returns the logged in user screen name.
     *
     * @return the logged in user screen name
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
