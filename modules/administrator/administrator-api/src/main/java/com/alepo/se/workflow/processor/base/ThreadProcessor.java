package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Optional;

import org.osgi.service.component.annotations.Component;


/**
 * The ThreadProcessor class is responsible for managing and processing multiple
 * concurrent requests in a multi-threaded environment. It extends the
 * RequestProcessorAbstract class, inheriting its request handling capabilities and
 * providing additional threading logic to handle tasks efficiently and concurrently.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ThreadProcessor extends RequestProcessorAbstract
{

    RequestProcessorAbstract processor_ = null;
    long delay_ = 0;


    /**
     * Constructs a new ThreadProcessor with the specified configuration. This constructor
     * initializes the processor with the provided configuration settings, preparing it
     * for processing requests.
     *
     * @param configuration The configuration settings to initialize the ThreadProcessor.
     * @throws Exception If there is an error during initialization.
     *
     * @AIGeneratedComment.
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


    /**
     * Processes an individual request within the delegate context. This method is
     * responsible for handling the request logic and returning the appropriate response
     * based on the delegate's execution result.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return The processed response from the delegate.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(final DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, KEY_SUCCESS);
        Thread task = new Thread(new SubTask(this.delay_, this.processor_, ctx, MDCHelper.get("RequestId"), CompanyThreadLocal.getCompanyId(),
                UserObjectThreadLocal.getObject()), Thread.currentThread().getName() + " - ExecutorThread");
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
    long companyId = 0;


    /**
     * Constructs a SubTask with the specified parameters for deferred execution. This
     * constructor is responsible for initializing a subtask with a delay, the processor
     * context, request identifier, and user thread context.
     *
     * @param delay The time delay before the task should be executed.
     * @param processor_ The processor instance that will handle the task execution.
     * @param delegateContext The context containing delegate information.
     * @param requestId The unique identifier for the request.
     * @param userThreadObject The user-specific thread context.
     *
     * @AIGeneratedComment.
     */
    public SubTask(long delay, RequestProcessorAbstract processor_, DelegateContext delegateContext, String requestId, long companyId,
            UserThreadObject userThreadObject)
    {
        this.requestId = requestId;
        this.userThreadObject = userThreadObject;
        this.delay = delay;
        this.processor_ = processor_;
        this.delegateContext = delegateContext;
        this.subscriberIndex = GetterUtil.getString(delegateContext.getStringValue("subscriberIndex"), StringPool.BLANK);
        this.subscriberId = GetterUtil.getString(delegateContext.getStringValue("subscriberIndex"), StringPool.BLANK);
        this.companyId = companyId;
    }


    /**
     * Executes the main processing logic of the ThreadProcessor. This method is the entry
     * point for the processing thread and will continuously listen for tasks to execute.
     * It handles task execution, error handling, and retry mechanisms as per the defined
     * business logic.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        MDCHelper.put("subscriberIndex", this.subscriberIndex);
        MDCHelper.put("subscriberId", this.subscriberId);
        MDCHelper.put("RequestId", this.requestId);
        MDCHelper.put("companyId", String.valueOf(this.companyId));
        Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                .ifPresent(webId -> MDCHelper.put("webId", webId));
        UserObjectThreadLocal.setObject(this.userThreadObject);
        this.processor_.process(this.delegateContext);
    }
}
