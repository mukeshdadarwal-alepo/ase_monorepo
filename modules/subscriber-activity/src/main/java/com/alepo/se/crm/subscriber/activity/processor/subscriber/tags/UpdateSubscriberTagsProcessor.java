/*
 * Alepo Copyright
 */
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
 * The class UpdateSubscriberProcessor is used to update the subscriber information.
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriberTagsProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new updated subscriber processor.
     *
     * @throws Exception the exception
     */
    public UpdateSubscriberTagsProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
