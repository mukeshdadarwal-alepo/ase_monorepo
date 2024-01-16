/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class GenerateSubscriberIDProcessor is used to generate the subscriber id.
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateSubscriberIDProcessor extends RequestProcessorAbstract
{

    /** The check for duplicate. */
    private boolean checkForDuplicate;


    /**
     * Instantiates and generates a new subscriber id processor.
     *
     * @param checkForDuplicate the check for duplicate
     * @throws Exception the exception
     */
    public GenerateSubscriberIDProcessor(String checkForDuplicate) throws Exception
    {
        super(checkForDuplicate, false);
        this.checkForDuplicate = GetterUtil.getBoolean(checkForDuplicate, true);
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
        return generateSubscriberId(ctx);
    }


    /**
     * Generates the subscriber id.
     *
     * @param ctx the ctx
     * @return the delegate response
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
