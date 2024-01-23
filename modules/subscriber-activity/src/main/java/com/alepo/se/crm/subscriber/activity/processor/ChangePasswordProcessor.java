/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryValidateUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateSubscriberProcessor is used to update the subscriber information.
 */
@Component(service = RequestProcessorAbstract.class)
public class ChangePasswordProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new updated subscriber processor.
     *
     * @throws Exception the exception
     */
    public ChangePasswordProcessor() throws Exception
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
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            PasswordHistoryValidateUtil.validateUpdatePassword(ctx, response);
            if (ctx.getStringValue("oldPassword").equals(ctx.getStringValue("password")))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PASSWORD_SAME_AS_CURRENT_ERROR);
            }
            else if (ctx.getStringValue("oldPassword").equals(subscriber.getPassword()))
            {
                subscriber.setPassword(ctx.getStringValue("password"));
                subscriber.setForceChangePassword(GetterUtil.getBoolean(ctx.getStringValue("forceChangePassword"), false));
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_OLD_PASSWORDS_DO_NOT_MATCH_ERROR);
            }
        }
        catch (SystemException | AlepoRollBackException | NumberFormatException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_PASSWORD);
        }
        return response;
    }
}
