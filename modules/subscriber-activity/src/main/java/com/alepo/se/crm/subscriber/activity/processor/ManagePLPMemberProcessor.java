package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.PLPMembers;
import com.alepo.se.crm.rc.service.PLPMembersLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ManagePLPMemberProcessor class is responsible for handling requests related to PLP
 * member management such as creating, updating, and deleting PLP members. It extends the
 * RequestProcessorAbstract to utilize common request processing functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManagePLPMemberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ManagePLPMemberProcessor. Initializes the processor and sets up any
     * necessary configurations or dependencies.
     *
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ManagePLPMemberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for managing PLP members. It determines the
     * appropriate action (e.g., create, update, delete) based on the context and executes
     * it.
     *
     * @param ctx The context containing all necessary information to process the request.
     * @return A response object representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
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


    /**
     * Merges the PLP member data with existing records. This method is used when updating
     * the details of a PLP member to ensure consistency and integrity of data.
     *
     * @param ctx The context containing the PLP member information to be merged.
     *
     * @AIGeneratedComment.
     */
    private void mergePLPMember(DelegateContext ctx)
    {
        try
        {
            PLPMembers member = (PLPMembers) UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(PLPMembers.class));
            PLPMembersLocalServiceUtil.updatePLPMembers(member);
        }
        catch (Exception ex)
        {
            logger_.error("error in adding plp member : " + ex);
        }
    }


    /**
     * Deletes a PLP member using the old subscription index. This method should be called
     * when a PLP member is no longer valid and needs to be removed from the system.
     *
     * @param oldSubscriptionIndex The index of the subscription to be deleted.
     * @param ctx The context containing additional information needed for the deletion
     *            process.
     *
     * @AIGeneratedComment.
     */
    private void deletePLPMember(long oldSubscriptionIndex, DelegateContext ctx)
    {
        try
        {
            PLPMembers member = (PLPMembers) UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(PLPMembers.class));
            PLPMembersLocalServiceUtil.deletePLPMembers(member);
        }
        catch (Exception ex)
        {
            logger_.error("error in deleting plp member : " + ex);
        }
    }
}
