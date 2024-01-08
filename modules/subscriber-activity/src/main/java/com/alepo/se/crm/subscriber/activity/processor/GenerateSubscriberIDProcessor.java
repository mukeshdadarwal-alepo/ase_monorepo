/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_FAILED_TO_GENERATE_SUBSCRIBERID;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class GenerateSubscriberIDProcessor is used to generate the subscriber id.
 */
public class GenerateSubscriberIDProcessor extends RequestProcessor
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


    /* (non-Javadoc)
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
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
            response.setStatusKey(operation, KEY_SUCCESS);
            response.setValue("AUTO_SUBSCRIBER_ID", generateAutoSubscriberId);
        }
        else
        {
            response.setStatusKey(operation, KEY_FAILED_TO_GENERATE_SUBSCRIBERID);
        }
        return response;
    }
}
