package com.alepo.se.crm.subscriber.activity.listener.rollback;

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
 * Listens for pre-operation events to clone user state in the system. The
 * CloneUserStateListener is designed to intercept specific events and apply custom logic
 * before the main operation is performed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePreOperationListener.class)
public class CloneUserStateListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(CloneUserStateListener.class);


    /**
     * Activates the bundle within the OSGi framework context. This method is called when
     * the OSGi framework starts the bundle. It is typically used to initialize resources
     * and register services.
     *
     * @param bundleContext The execution context of the bundle being activated.
     *
     * @AIGeneratedComment.
     */
    @Activate
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("CloneUserStateListener.activate()");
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
     * Processes the given delegate context for user state cloning. This method applies
     * the business logic to the context data, potentially altering user state based on
     * predefined rules.
     *
     * @param ctx The delegate context to process.
     * @throws AlepoCustomException if an error occurs during processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        if (operationsEvent != null && operationsEvent.isRollBackSupported())
        {
            SubscriberUtil.addSubscriberInContext(ctx);
            CloneUserStateUtil cloneUserStateUtil = new CloneUserStateUtil();
            cloneUserStateUtil.closeUserState(ctx);
        }
    }


    /**
     * Registers the necessary listeners for user state changes. This method should be
     * called to enable the CloneUserStateListener to begin monitoring and reacting to
     * specific events in the system.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPreListener(this);
    }
}
