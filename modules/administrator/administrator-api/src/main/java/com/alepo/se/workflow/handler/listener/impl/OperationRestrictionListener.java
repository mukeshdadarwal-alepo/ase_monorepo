package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.alepo.se.workflow.helper.RestrictionUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens for pre-operation events and applies operation restrictions as needed.
 *
 * This class implements the DelegatePreOperationListener interface and is responsible for
 * intercepting operations before they are executed. It is designed to enforce business
 * rules and restrictions, potentially aborting operations that do not comply with certain
 * criteria. It is typically used in scenarios where pre-validation or conditional checks
 * are required before allowing an operation to proceed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePreOperationListener.class)
public class OperationRestrictionListener implements DelegatePreOperationListener
{

    private static Log _logger = LogFactoryUtil.getLog(OperationRestrictionListener.class);


    /**
     * Activates the component within the OSGi framework using the provided BundleContext.
     * This method is called when the OSGi environment is starting the component. It
     * typically includes initialization logic, resource allocation, and registration of
     * services or listeners.
     *
     * @param bundleContext The BundleContext provided by the OSGi framework for
     *            interacting with other components.
     *
     * @AIGeneratedComment.
     */
    @Activate
    protected void activate(BundleContext bundleContext)
    {
        _logger.debug("OperationRestrictionListener.activate()");
        try
        {
            _delegateHandlerService.registerPreListener(this);
        }
        catch (Exception e)
        {
            _logger.error("AdministratorBundleActivator.activate()" + e.getMessage());
        }
    }

    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Processes the provided DelegateContext by applying business rules and updating the
     * context state. This method is typically called to handle specific events in the
     * system that require context-aware operations. It may modify the context, trigger
     * other processes, or throw an AlepoCustomException if an error occurs during
     * processing.
     *
     * @param ctx The DelegateContext object containing relevant data for processing.
     * @throws AlepoCustomException If any business rule fails or an error occurs during
     *             context processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        if (GetterUtil.getBoolean(PropsUtil.get("operation.restriction.enabled"), false))
        {
            RestrictionUtil.getInstance().isAllowed(ctx);
        }
    }
}
