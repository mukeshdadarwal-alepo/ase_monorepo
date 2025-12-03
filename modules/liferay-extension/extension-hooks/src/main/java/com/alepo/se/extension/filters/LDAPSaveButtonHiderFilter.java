package com.alepo.se.extension.filters;

import com.liferay.portal.kernel.servlet.BufferCacheServletResponse;
import com.liferay.portal.kernel.servlet.ServletResponseUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

/**
 * The LDAPSaveButtonHiderFilter class is a servlet filter designed to hide the save button 
 * on specific LDAP configuration pages within the Liferay instance settings UI.
 *
 * This filter checks for the presence of buttons with IDs that match the LDAP save button pattern and
 * ensures that they are not visible in the UI. It is dynamically injected during the servlet filter lifecycle 
 * and applies JavaScript logic to hide the specified elements on the page. 
 *
 * @AIGeneratedComment.
 * @deprecated This class should be removed after upgraded to latest Liferay version
 */
@Deprecated
@Component(
        immediate = true,
        property = {"servlet-context-name=", "servlet-filter-name=LDAP Save Button Hider Filter", "url-pattern=/group/control_panel/manage"},
        service = Filter.class)
public class LDAPSaveButtonHiderFilter implements Filter
{

    private static Log log = LogFactoryUtil.getLog(LDAPSaveButtonHiderFilter.class);
    private static final String LDAP_ADD_BUTTON_ID = "_com_liferay_configuration_admin_web_portlet_InstanceSettingsPortlet_addButton";
    private static final String INSTANCE_SETTINGS_PORTLET_PREFIX = "_com_liferay_configuration_admin_web_portlet_InstanceSettingsPortlet_";

	/**
	 * @deprecated This method should be removed after upgraded to latest Liferay version
	 */
	@Deprecated
    @Activate
    public void activate(Map<String, Object> properties)
    {
        log.info("activate");
    }

	/**
	 * @deprecated This method should be removed after upgraded to latest Liferay version
	 */
	@Deprecated
    @Override
    public void init(FilterConfig filterConfig) throws ServletException
    {
    }

	/**
	 * @deprecated This method should be removed after upgraded to latest Liferay version
	 */
	@Deprecated
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException
    {
        BufferCacheServletResponse bufferCacheServletResponse = new BufferCacheServletResponse((HttpServletResponse) response);
        chain.doFilter(request, bufferCacheServletResponse);
        String content = bufferCacheServletResponse.getString();
        // Add script to hide the save button based on URL conditions
        if (content.contains(INSTANCE_SETTINGS_PORTLET_PREFIX))
        {
            content = content.replace("</body>",
                "<script>" +
                "var currentURL = window.location.href;" +
                "if (currentURL.includes('/group/control_panel/manage') &&" +
                "    currentURL.includes('p_p_id=com_liferay_configuration_admin_web_portlet_InstanceSettingsPortlet') && (" +
                "    currentURL.includes('configurationScreenKey%3Dcom.liferay.portal.security.ldap.configuration.LDAPServerConfiguration%23_LFR_FN_authentication') ||" +
                "    currentURL.includes('configurationScreenKey=com.liferay.portal.security.ldap.configuration.LDAPServerConfiguration'))) {" +
                "    var saveLDAPServers = document.querySelector('button[type=\"submit\"]');" +
                "    if (saveLDAPServers) {" +
                "        saveLDAPServers.style.display = 'none';" +
                "    }" +
                "    var cancelButton = document.getElementById('" + INSTANCE_SETTINGS_PORTLET_PREFIX + "cancel');" +
                "    if (cancelButton) {" +
                "       cancelButton.style.display = 'none';" +
                "    } " +
                "    var saveLDAP = document.getElementById('" + INSTANCE_SETTINGS_PORTLET_PREFIX + "saveButton');" +
                "    if (saveLDAP) {" +
                "       saveLDAP.style.display = 'none';" +
                "    } " +
                "}" +
                "</script></body>");
        } 

        
        // Change Add button label
        if (content.contains(LDAP_ADD_BUTTON_ID))
        {
            content = content.replace("</body>",
                "<script>" +
                "function changeLdapAddButtonLabel() {" +
                "  var addButton = document.getElementById('" + LDAP_ADD_BUTTON_ID + "');" +
                "  if (addButton) {" +
                "    addButton.textContent = 'Test LDAP';" +
                "  } " +
                "}" +
                "if (document.readyState === 'loading') {" +
                "  document.addEventListener('DOMContentLoaded', changeLdapAddButtonLabel);" +
                "} else {" +
                "  changeLdapAddButtonLabel();" +
                "}" +
                "</script></body>");
        }
        ServletResponseUtil.write((HttpServletResponse) response, content);
    }

	/**
	 * @deprecated This method should be removed after upgraded to latest Liferay version
	 */
	@Deprecated
    @Override
    public void destroy()
    {
    }
}