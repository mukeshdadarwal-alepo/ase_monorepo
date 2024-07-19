package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The GenerateSubscriberIDProcessor class handles the generation of unique subscriber
 * IDs.
 *
 * This class extends RequestProcessorAbstract and provides the functionality to process
 * requests that require the creation of new subscriber IDs. It includes methods for
 * validating the uniqueness of IDs and encapsulates the business logic associated with
 * subscriber ID generation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateSubscriberIDProcessor extends RequestProcessorAbstract
{

    private boolean checkForDuplicate;


    /**
     * Constructs a new GenerateSubscriberIDProcessor with the specified duplication check
     * parameter. This constructor initializes the processor and sets up any necessary
     * checks for duplicate subscriber IDs. It throws an exception if the initialization
     * fails due to invalid parameters or other issues.
     *
     * @param checkForDuplicate The parameter indicating whether to check for duplicate
     *            subscriber IDs.
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public GenerateSubscriberIDProcessor(String checkForDuplicate) throws Exception
    {
        super(checkForDuplicate, false);
        this.checkForDuplicate = GetterUtil.getBoolean(checkForDuplicate, true);
    }


    /**
     * Processes the incoming request to generate a new subscriber ID. This method serves
     * as the primary entry point for handling requests within the
     * GenerateSubscriberIDProcessor. It delegates the task of subscriber ID generation to
     * the private generateSubscriberId method.
     *
     * @param ctx The context of the delegate containing the request details.
     * @return A DelegateResponse with the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateSubscriberId(ctx);
    }


    /**
     * Generates a unique subscriber ID based on the given DelegateContext. This method
     * uses the context information to create a subscriber ID that is unique within the
     * system. It is a private helper method used within the class to encapsulate the ID
     * generation logic.
     *
     * @param ctx The context of the delegate containing necessary information.
     * @return A DelegateResponse containing the generated subscriber ID.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse generateSubscriberId(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String generateAutoSubscriberId = SubscriberLocalServiceUtil.generateAutoSubscriberId(ConfUtil.get("AutoSubscriberID"), checkForDuplicate);
        if (StringUtils.isNotEmpty(generateAutoSubscriberId))
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            response.setValue("AUTO_SUBSCRIBER_ID", generateAutoSubscriberId);
        }
        else
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GENERATE_SUBSCRIBERID);
        }
        return response;
    }
}
