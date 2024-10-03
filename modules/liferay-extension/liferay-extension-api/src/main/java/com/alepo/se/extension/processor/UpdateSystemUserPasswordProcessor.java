package com.alepo.se.extension.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.model.CompanyConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The UpdateSystemUserPasswordProcessor class is responsible for processing requests
 * related to updating system user passwords. It extends the RequestProcessorAbstract
 * class, leveraging its functionalities for request handling and delegating specific
 * tasks to specialized methods.
 *
 * This class ensures that password update operations are executed securely and in
 * accordance with the system's policies, providing a robust mechanism for user password
 * management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSystemUserPasswordProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for the UpdateSystemUserPasswordProcessor class. Initializes a new
     * instance of the processor which is responsible for handling system user password
     * updates. It ensures that all necessary resources and configurations are properly
     * set up.
     *
     * @throws AlepoCustomException if there is a failure during initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public UpdateSystemUserPasswordProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Handles the incoming request for password update operations. This method acts as an
     * entry point for password change requests and delegates the processing to the
     * appropriate method.
     *
     * @param ctx The delegate context containing environmental data and the details of
     *            the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        User user;
        DelegateResponse response = new DelegateResponse();
        try
        {
            user = UserLocalServiceUtil.getUserByScreenName(CompanyThreadLocal.getCompanyId(), ctx.getStringValue("screenName"));
            logger_.info("user:" + user);
            processChangePassword(ctx, user, response);
        }
        catch (Exception e)
        {
            logger_.error(e.getStackTrace());
        }
        return response;
    }


    /**
     * Processes a change password request for a given user. This method updates the
     * user's password in the system and ensures that the new password adheres to the
     * defined security policies. It also handles any exceptions that may arise during the
     * update process and encapsulates the result in a DelegateResponse object.
     *
     * @param ctx The delegate context containing environmental data for the request.
     * @param user The user object whose password is to be changed.
     * @param response The initial delegate response object which may be updated with the
     *            result of the operation.
     * @throws Exception if there are issues processing the change password request.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processChangePassword(DelegateContext ctx, User user, DelegateResponse response) throws Exception
    {
        boolean passwordReset = false;
        String password = ctx.getValue("password", "").toString();
        String confirmPassword = password;
        long authticatedUserId = 0L;
        String oldPassword = ctx.getValue("oldPassword", "").toString();
        if (!StringUtils.isEmpty(oldPassword))
        {
            authticatedUserId = UserLocalServiceUtil.authenticateForBasic(CompanyThreadLocal.getCompanyId(), CompanyConstants.AUTH_TYPE_SN,
                    user.getScreenName(), oldPassword);
            logger_.info("authticatedUserId:" + authticatedUserId);
            if (authticatedUserId == 0)
            {
                response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_OLD_PASSWORD_DOESNT_MATCH_ERROR);
                return response;
            }
        }
        UserLocalServiceUtil.updatePassword(authticatedUserId, password, confirmPassword, passwordReset);
        response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_SUCCESS);
        return response;
    }
}
