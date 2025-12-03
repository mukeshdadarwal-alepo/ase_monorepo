package com.alepo.se.crm.subscriber.activity.listener.subscriberlock;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens for pre-operation events related to subscriber lock states.
 *
 * This class implements the DelegatePreOperationListener interface to react to specific
 * events that occur before operations on subscriber lock states. It is responsible for
 * enforcing business rules and maintaining the integrity of the subscriber lock state
 * across operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePreOperationListener.class)
public class SubscriberLockStateListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberLockStateListener.class);


    /**
     * Activates the bundle within the OSGi framework context. This protected method is
     * typically called by the OSGi container to start the module's operations when the
     * bundle is started.
     *
     * @param bundleContext The execution context of the OSGi environment provided by the
     *            framework.
     *
     * @AIGeneratedComment.
     */
    @Activate
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("SubscriberLockStateListener.activate()");
        try
        {
            _delegateHandlerService.registerPreListener(this);
        }
        catch (Exception e)
        {
            logger.error("AdministratorBundleActivator.activate()" + e.getMessage());
        }
    }

    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Processes the given DelegateContext by performing the necessary business logic.
     * This method may involve updating subscriber states, validating conditions, or
     * triggering further events based on the context data.
     *
     * @param ctx The DelegateContext containing information for processing.
     * @throws AlepoCustomException If processing the context fails due to custom business
     *             rules.
     *
     * @AIGeneratedComment.
     */
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        if ((operationsEvent != null) && (operationsEvent.isOperationHistorySupported())
                && !("addSubscriber".equalsIgnoreCase(ctx.getOperationCode()) || "addSubscriberMigration".equalsIgnoreCase(ctx.getOperationCode())))
        {
            try
            {
                SubscriberUtil.addSubscriberInContext(ctx);
            }
            catch (NullPointerException e)
            {
                logger.trace("Error occurred : " + e.getMessage());
            }
            logger.debug("Subscriber Context : " + ctx);
        }
    }


    /**
     * Registers the necessary event listeners for the subscriber lock state. This method
     * is typically called to initialize the event handling mechanism which ensures that
     * the appropriate actions are taken when subscriber lock state events occur.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("SubscriberLockStateListener registered");
        DelegateHandler.getInstance().registerPreListener(this);
    }
}