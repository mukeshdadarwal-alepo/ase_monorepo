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


/**
 * The ChangePasswordProcessor class handles the processing of change password requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic to process requests related to changing a user's password. It handles validation,
 * updating the password in the database, and any associated notifications.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ChangePasswordProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ChangePasswordProcessor instance.
     *
     * This constructor initializes the ChangePasswordProcessor. It may throw an exception
     * if an error occurs during the initialization process such as failure to establish
     * required connections or read necessary configurations.
     *
     * @throws Exception if there is an error during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public ChangePasswordProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method takes a DelegateContext object containing request data and performs the
     * necessary processing to handle a change password request. The method returns a
     * DelegateResponse object encapsulating the result.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response object representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            String newPassword = ctx.getStringValue("password");
            // Add password length validation
            if (newPassword != null && newPassword.length() > 60)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PASSWORD_LENGTH_EXCEEDED);
                return response;
            }
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            PasswordHistoryValidateUtil.validateUpdatePassword(ctx, response);
            if (ctx.getStringValue("oldPassword").equals(newPassword))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PASSWORD_SAME_AS_CURRENT_ERROR);
            }
            else if (ctx.getStringValue("oldPassword").equals(subscriber.getPassword()))
            {
                subscriber.setPassword(newPassword);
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
