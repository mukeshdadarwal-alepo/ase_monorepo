/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberReIndexProcessor extends RequestProcessorAbstract
{

    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public SubscriberReIndexProcessor() throws AlepoCustomException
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
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if ((!ctx.containsKey("primaryKeyIndexes")) && StringUtils.isBlank(ctx.getValue("primaryKeyIndexes").toString()))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "primaryKeyIndexes");
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        String primaryKeyIndexes = (String) ctx.getValue("primaryKeyIndexes");
        try
        {
            String[] recIds = primaryKeyIndexes.split(",");
            // SubscriberLocalServiceUtil.reIndex(recIds);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            logger_.debug(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_UNKNOWN_ERROR, e.getMessage());
        }
        return response;
    }
}
