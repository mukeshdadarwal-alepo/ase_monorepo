package com.alepo.se.hooks.custom;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


// TODO : Correction to be done , if every request is audited then this pre-action will
// pollute database with lot of data
/**
 * The AuditTrailPreAction class, implements the LifecycleAction interface to handle
 * pre-action audit logging for lifecycle events.
 *
 * This class is designed to be invoked before a lifecycle event is processed, to ensure
 * that all events are properly logged for auditing purposes. It can be used to track the
 * state changes of entities within the system and provide a historical record of actions
 * taken over time.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "key=servlet.service.events.pre", service = LifecycleAction.class)
public class AuditTrailPreAction implements LifecycleAction
{

    /**
     * Activates an entity within the system. This method is typically called when an
     * entity, such as a user or a service, needs to be transitioned from an inactive to
     * an active state. Activation may involve various checks, state updates, and
     * notifications to ensure that the entity is ready for use.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _log.debug("activate");
    }


    /**
     * Processes a lifecycle event and performs actions based on the event type. This
     * method is a key part of the lifecycle management system, where it reacts to
     * different lifecycle events such as creation, activation, suspension, etc., and
     * performs corresponding pre-defined actions. Actions may include logging, notifying
     * other systems, or preparing the entity for the next state.
     *
     * @param lifecycleEvent The lifecycle event that triggers the processing.
     * @throws ActionException If any error occurs during the processing of the lifecycle
     *             event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) lifecycleEvent.getRequest().getAttribute(WebKeys.THEME_DISPLAY);
        _log.trace("ThemeDisplay IsSignedIn : " + themeDisplay.isSignedIn() + " : current path " + lifecycleEvent.getRequest().getPathInfo());
        try
        {
            User user = PortalUtil.getUser(lifecycleEvent.getRequest());
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            UserObjectThreadLocal.setObject(
                    new UserThreadObject(user, serviceContext.getHeaders().getOrDefault("x-forwarded-for", serviceContext.getRemoteAddr())));
            //
            String currentURL = PortalUtil.getCurrentURL(lifecycleEvent.getRequest());
            currentURL = currentURL.startsWith("/ar") ? currentURL.replaceFirst("/ar", "") : currentURL;
            currentURL = currentURL.startsWith("/en") ? currentURL.replaceFirst("/en", "") : currentURL;
            _log.info("currentURL:" + currentURL);
            if (themeDisplay.isSignedIn()
                    && (currentURL.startsWith("/web/guest/home") || currentURL.equalsIgnoreCase("/") || currentURL.startsWith("/home"))
                    && themeDisplay.getSiteGroupName().equalsIgnoreCase(themeDisplay.getCompany().getName()))
            {
                lifecycleEvent.getResponse().sendRedirect("/group/admin");
            }
        }
        catch (Exception e)
        {
            try
            {
                String currentURL = PortalUtil.getCurrentURL(lifecycleEvent.getRequest());
                currentURL = currentURL.startsWith("/ar") ? currentURL.replaceFirst("/ar", "") : currentURL;
                currentURL = currentURL.startsWith("/en") ? currentURL.replaceFirst("/en", "") : currentURL;
                if (!themeDisplay.isSignedIn() && currentURL.startsWith("/group/admin"))
                {
                    lifecycleEvent.getResponse().sendRedirect(PortalUtil.getPortalURL(lifecycleEvent.getRequest()) + "/c/portal/logout");
                    lifecycleEvent.getRequest().setAttribute(WebKeys.LOGOUT, true);
                }
                else if (!themeDisplay.isSignedIn() && currentURL.equalsIgnoreCase("/")
                        && themeDisplay.getSiteGroupName().equalsIgnoreCase(themeDisplay.getCompany().getName()))
                {
                    lifecycleEvent.getResponse().sendRedirect("/web/guest/home");
                }
            }
            catch (Exception e2)
            {
                // TODO: handle exception
            }
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}