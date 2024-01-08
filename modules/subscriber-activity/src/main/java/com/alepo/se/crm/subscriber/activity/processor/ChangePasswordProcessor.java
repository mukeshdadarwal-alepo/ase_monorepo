/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryValidateUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateSubscriberProcessor is used to update the subscriber information.
 */
public class ChangePasswordProcessor extends RequestProcessor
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
        response.setStatusKey(operation, KEY_SUCCESS);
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
        catch (SystemException | PortalException | AlepoRollBackException | NumberFormatException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_PASSWORD);
        }
        return response;
    }
}
