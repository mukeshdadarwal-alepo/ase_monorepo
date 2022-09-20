/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.handler.DelegateResponse;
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
        (new Thread(Thread.currentThread().getName() + " - ExecutorThread")
        {

            public void run()
            {
                try
                {
                    if (delay_ > 0)
                    {
                        Thread.sleep(delay_);
                    }
                }
                catch (Exception e)
                {
                }
                processor_.process(ctx);
            }
        }).start();
        return response;
    }
}
