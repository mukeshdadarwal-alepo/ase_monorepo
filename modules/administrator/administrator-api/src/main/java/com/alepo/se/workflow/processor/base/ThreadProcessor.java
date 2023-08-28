/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The class ThreadProcessor instantiates and processes the thread object.
 */
@Component(service = RequestProcessorAbstract.class)
public class ThreadProcessor extends RequestProcessorAbstract
{

    /** The processor_. */
    RequestProcessorAbstract processor_ = null;
    /** The delay_. */
    long delay_ = 0;


    /**
     * Instantiates a new thread processor.
     *
     * @param configuration the configuration
     * @throws Exception the exception
     */
    public ThreadProcessor(String configuration) throws Exception
    {
        super(configuration, false);
        String configurations[] = configuration.split("\\|", -1);
        processor_ = DelegateFactory.getInstance().getNoArgumentRequestProcessor(configurations[0], "");
        if (configurations.length > 1)
        {
            delay_ = GetterUtil.getLong(configurations[1], 0);
        }
    }


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(final DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, KEY_SUCCESS);
        Thread task = new Thread(new SubTask(this.delay_, this.processor_, ctx, MDCHelper.get("RequestId"), UserObjectThreadLocal.getObject()),
                Thread.currentThread().getName() + " - ExecutorThread");
        task.start();
        return response;
    }
}


class SubTask implements Runnable
{

    String requestId;
    UserThreadObject userThreadObject;
    long delay;
    RequestProcessorAbstract processor_;
    DelegateContext delegateContext;
    String subscriberIndex = null;
    String subscriberId = null;


    public SubTask(long delay, RequestProcessorAbstract processor_, DelegateContext delegateContext, String requestId,
            UserThreadObject userThreadObject)
    {
        this.requestId = requestId;
        this.userThreadObject = userThreadObject;
        this.delay = delay;
        this.processor_ = processor_;
        this.delegateContext = delegateContext;
        this.subscriberIndex = GetterUtil.getString(delegateContext.getStringValue("subscriberIndex"), StringPool.BLANK);
        this.subscriberId = GetterUtil.getString(delegateContext.getStringValue("subscriberIndex"), StringPool.BLANK);
    }


    @Override
    public void run()
    {
        MDCHelper.put("subscriberIndex", this.subscriberIndex);
        MDCHelper.put("subscriberId", this.subscriberId);
        MDCHelper.put("RequestId", this.requestId);
        UserObjectThreadLocal.setObject(this.userThreadObject);
        this.processor_.process(this.delegateContext);
    }
}
