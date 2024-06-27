package com.alepo.se.crm.subscriber.activity.processor.subscriber.tags;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of updating subscriber tags. This class extends
 * RequestProcessorAbstract and provides specific implementations for tag update requests.
 * It manages the request lifecycle from validation to application of tag updates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriberTagsProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UpdateSubscriberTagsProcessor. Initializes the processor and
     * ensures that any required setup is performed.
     *
     * @throws Exception If the initialization fails due to configuration errors or other
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public UpdateSubscriberTagsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and updates subscriber tags accordingly. It
     * orchestrates the validation of tags and applies updates if the validation is
     * successful.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            String subscriberTags = "";
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            subscriberTags = subscriberDetail.getTags();
            if ("add".equalsIgnoreCase(ctx.getStringValue("tagaction")))
            {
                if (StringUtils.isBlank(subscriberTags))
                {
                    subscriberTags += ctx.getStringValue("tags");
                }
                else
                {
                    subscriberTags += "," + ctx.getStringValue("tags");
                }
            }
            else
            {
                subscriberTags = ctx.getStringValue("tags");
            }
            subscriberTags = subscriberTags.replaceAll("[^,a-zA-Z0-9]", "");
            // Validate if same tag is set multiple times
            validateTags(subscriberTags, response);
            subscriberDetail.setTags(subscriberTags);
            SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED, "Failed to update subscriber");
        }
        return response;
    }


    /**
     * Validates the format and content of the tag string provided. If the tags do not
     * meet the required criteria, an appropriate message is set in the response object.
     *
     * @param tags The string of tags to validate.
     * @param response The DelegateResponse object to store validation results and
     *            messages.
     *
     * @AIGeneratedComment.
     */
    private void validateTags(String tags, DelegateResponse response)
    {
        logger_.info("Validating tags:" + tags);
        Stream<String> stream = Stream.of(tags.split(","));
        Set<String> items = new HashSet<>();
        if (stream.filter(n -> !items.add(n)).collect(Collectors.toSet()).size() > 0)
        {
            logger_.error("Same tag is set multiple times to the subscriber.");
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DUPLICATE_SUBSCRIBER_TAGS);
        }
    }
}
