/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.PLPMembers;
import com.alepo.product.ase.model.impl.PLPMembersImpl;
import com.alepo.product.ase.service.PLPMembersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.alepo.utils.UIHelper;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class ManagePLPMemberProcessor maintains all details associated with the members of a PLP.
 */
public class ManagePLPMemberProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates and manages a new PLP member processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public ManagePLPMemberProcessor() throws AlepoCustomException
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
        try
        {
            long oldSubscriptionIndex = 0L;
            if (ctx.containsKey("subscriptionIndex") && StringUtils.isNotBlank((String) ctx.getValue("subscriptionIndex")))
            {
                oldSubscriptionIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIndex"));
            }
            FetchSubscriptionWithRequestParamProcessor.setSubscriptionIndexWithParams(ctx);
            long newSubscriptionIndex = 0L;
            if (ctx.containsKey("subscriptionIndex") && StringUtils.isNotBlank((String) ctx.getValue("subscriptionIndex")))
            {
                newSubscriptionIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIndex"));
            }
            if (oldSubscriptionIndex != 0)
            {
                if (oldSubscriptionIndex == newSubscriptionIndex)
                {
                    // update
                    mergePLPMember(ctx);
                }
                else
                {
                    // delete and add
                    deletePLPMember(oldSubscriptionIndex, ctx);
                    mergePLPMember(ctx);
                }
            }
            else
            {
                // add
                mergePLPMember(ctx);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException alepoException)
        {
            response.setStatus(alepoException);
        }
        return response;
    }


    private void mergePLPMember(DelegateContext ctx)
    {
        try
        {
            PLPMembers member = (PLPMembers) UIHelper.getObjectByType(ctx.getKeyparamMap(), PLPMembersImpl.class);
            PLPMembersLocalServiceUtil.updatePLPMembers(member, true);
        }
        catch (Exception ex)
        {
            logger_.error("error in adding plp member : " + ex);
        }
    }


    private void deletePLPMember(long oldSubscriptionIndex, DelegateContext ctx)
    {
        try
        {
            PLPMembers member = (PLPMembers) UIHelper.getObjectByType(ctx.getKeyparamMap(), PLPMembersImpl.class);
            PLPMembersLocalServiceUtil.deletePLPMembers(member);
        }
        catch (Exception ex)
        {
            logger_.error("error in deleting plp member : " + ex);
        }
    }
}
