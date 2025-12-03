package com.alepo.se.hooks.logout;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PrefsPropsUtil;

import java.net.URI;
import java.net.URISyntaxException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * Extends the functionality of the Liferay portal's default logout page action.
 *
 * This class provides a template for customizing the actions performed during the logout
 * process of a Liferay portal. It is intended to be subclassed to override the doRun
 * method with custom logic specific to the needs of the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DefaultLogoutPageAction extends com.liferay.portal.events.DefaultLogoutPageAction
{

    /**
     * Executes the action to be performed during the logout process. This method handles
     * the server-side logic that is required when a user logs out. It may involve
     * clearing session data, performing cleanup tasks, or redirecting to a logout page.
     * The specifics of the action are implemented in subclasses.
     *
     * @param httpServletRequest The request object containing the client's request
     *            information.
     * @param httpServletResponse The response object for sending data back to the client.
     * @throws Exception If there is an error during the execution of the logout process.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected void doRun(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception
    {
        String path = PrefsPropsUtil.getString(PortalUtil.getCompanyId(httpServletRequest), PropsKeys.DEFAULT_LOGOUT_PAGE_PATH);
        if (_log.isInfoEnabled())
        {
            _log.info(PropsKeys.DEFAULT_LOGOUT_PAGE_PATH + StringPool.EQUAL + path);
        }
        if (Validator.isNotNull(path) && isCompleteUrl(path))
        {
            httpServletRequest.setAttribute(WebKeys.REDIRECT, path);
        }
        else
        {
            httpServletRequest.setAttribute(WebKeys.REFERER, path);
        }
    }


    /**
     * Determines if the provided string value is a complete URL. This method checks if
     * the value starts with a valid protocol (e.g., http, https) to ensure that it can be
     * considered a complete URL. If the string begins with a protocol, the method returns
     * true, otherwise false.
     *
     * @param value The string to be checked for being a complete URL.
     * @return true if the value is a complete URL; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean isCompleteUrl(String value)
    {
        try
        {
            // Parse the URI
            URI uri = new URI(value);
            // Check if the scheme (protocol) part is present
            return uri.getScheme() != null && !uri.getScheme().isEmpty();
        }
        catch (URISyntaxException e)
        {
            // The value is not a valid URI, so it cannot be a complete URL with protocol
            return false;
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(DefaultLogoutPageAction.class);
}
