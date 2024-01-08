/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;


/**
 * @author alepo
 *
 */
public class SubscriberReIndexProcessor extends RequestProcessor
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
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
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
            SubscriberLocalServiceUtil.reIndex(recIds);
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
