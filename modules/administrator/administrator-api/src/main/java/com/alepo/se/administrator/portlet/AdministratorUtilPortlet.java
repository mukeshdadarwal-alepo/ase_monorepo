package com.alepo.se.administrator.portlet;

import javax.portlet.Portlet;
import java.io.IOException;
import java.io.PrintWriter;
import javax.portlet.GenericPortlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The AdministratorUtilPortlet class provides administrative utilities within a portlet
 * context.
 *
 * It extends the GenericPortlet class, allowing it to interact with the portlet container
 * and handle requests for rendering, action, and resource serving phases. This class may
 * include methods for managing users, content, and system settings specific to the
 * portlet's purpose.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(
        immediate = true, property = {"com.liferay.portlet.display-category=category.sample", "com.liferay.portlet.instanceable=true",
                "javax.portlet.security-role-ref=power-user,user", "javax.portlet.display-name=AdministratorUtil Portlet"},
        service = Portlet.class)
public class AdministratorUtilPortlet extends GenericPortlet
{

    static BundleContext bundleContext;


    /**
     * Activates this component by registering it with the provided bundle context. This
     * method is called when the OSGi framework starts the component. It's typically used
     * to perform initialization tasks.
     * 
     * @param bundleContext The execution context of the bundle being activated.
     *
     * @AIGeneratedComment.
     */
    @Activate
    protected void activate(BundleContext bundleContext)
    {
        AdministratorUtilPortlet.bundleContext = bundleContext;
    }


    /**
     * Retrieves an array of all active bundles in the system. This static method is
     * typically used for administrative purposes to get a snapshot of the bundle states
     * within the OSGi environment.
     * 
     * @return An array of Bundle objects representing all the currently active bundles.
     *
     * @AIGeneratedComment.
     */
    public static Bundle[] getBundles()
    {
        return AdministratorUtilPortlet.bundleContext.getBundles();
    }


    /**
     * Renders the portlet's view mode by generating the appropriate HTML output for the
     * user interface. This method is called by the portlet container to allow the portlet
     * to respond to a render request in view mode.
     * 
     * @param request The render request object representing the client's request.
     * @param response The render response object used to define the output sent to the
     *            client.
     * @throws IOException if an input or output exception occurs.
     * @throws PortletException if the portlet has trouble fulfilling the rendering
     *             request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected void doView(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        PrintWriter printWriter = response.getWriter();
        printWriter.print("DS Portlet - Hello World!");
    }
}