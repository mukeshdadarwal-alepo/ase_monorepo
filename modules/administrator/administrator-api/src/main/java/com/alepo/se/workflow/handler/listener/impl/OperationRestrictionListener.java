/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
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
 * The class OperationRestrictionListener receives operation restriction events. The class
 * that is interested in processing a operation restriction event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addOperationRestrictionListener<code> method. When the operation
 * restriction event occurs, that object's appropriate method is invoked.
 *
 * @see OperationRestrictionEvent
 */
@Component(immediate = true, service = DelegatePreOperationListener.class)
public class OperationRestrictionListener implements DelegatePreOperationListener
{

    private static Log _logger = LogFactoryUtil.getLog(OperationRestrictionListener.class);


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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.handler.listener.DelegatePreOperationListener#
     * processContext(com.alepo.delegate.handler.DelegateContext)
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
