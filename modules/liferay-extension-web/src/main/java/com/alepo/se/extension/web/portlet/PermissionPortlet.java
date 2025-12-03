package com.alepo.se.extension.web.portlet;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Portlet;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.PortletLocalServiceUtil;
import com.liferay.portal.kernel.util.KeyValuePair;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;


/**
 * The FieldPermissionPortlet class, a specialized portlet for managing field permissions.
 *
 * This class extends the GenericCRUDPortlet and is designed to handle CRUD (Create, Read,
 * Update, Delete) operations specifically for field permissions within a portlet. It
 * provides additional functionality to manage access control at the field level in a user
 * interface.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PermissionPortlet extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(PermissionPortlet.class);
    private static final String PORTLET_NAME = "portletName";
    private static final String ROLE_NAME = "roleName";


    /**
     * Renders the specific view for a portlet request. This method handles the rendering
     * logic for a particular portlet based on the RenderRequest and RenderResponse
     * provided. It is responsible for generating the correct output to the user's browser
     * or portlet window.
     *
     * @param request The render request object containing the client's request
     *            information.
     * @param response The render response object used to send data to the client.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet processing error occurs. @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        try
        {
            List<KeyValuePair> portletList = new ArrayList<>();
            Map<String, Portlet> portletMap = new HashMap<>();
            List<Portlet> portlets = PortletLocalServiceUtil.getPortlets(CompanyThreadLocal.getCompanyId());
            List<Portlet> alepoPortlet = portlets.stream().filter(portlet -> portlet.getConfigurationActionClass().startsWith("com.alepo"))
                    .collect(Collectors.toList());
            alepoPortlet.forEach(portlet -> {
                KeyValuePair keyValuePair = new KeyValuePair(portlet.getPortletId(), portlet.getDisplayName());
                portletList.add(keyValuePair);
                portletMap.put(portlet.getPortletId(), portlet);
            });
            request.setAttribute("portletList", portletList);
            request.setAttribute("portletMap", portletMap);
        }
        catch (Exception e)
        {
            logger.warn("Error occurred while rendering the JSP" + e.getMessage());
        }
        super.renderSpecific(request, response);
    }
}
