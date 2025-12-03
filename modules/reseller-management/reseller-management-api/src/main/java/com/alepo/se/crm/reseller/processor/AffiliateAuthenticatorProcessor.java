package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import org.osgi.service.component.annotations.Component;


/**
 * Processor component responsible for authenticating affiliates using Keycloak
 * authentication. This processor handles the authentication workflow and retrieves
 * affiliate information upon successful authentication.
 *
 * <p>
 * The processor performs the following operations:
 * <ul>
 * <li>Authenticates users against Keycloak using provided credentials</li>
 * <li>Retrieves user information from Liferay portal</li>
 * <li>Fetches associated affiliate details</li>
 * <li>Returns authentication tokens and affiliate information</li>
 * </ul>
 * 
 * @since 1.0
 * @see RequestProcessorAbstract
 * @see DelegateContext
 * @see DelegateResponse
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateAuthenticatorProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new AffiliateAuthenticatorProcessor instance. Initializes the
     * processor with no configuration and disabled validation.
     *
     * @throws AlepoCustomException if initialization fails
     */
    public AffiliateAuthenticatorProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the authentication request for affiliates. Authenticates the user via
     * Keycloak and retrieves associated affiliate information.
     *
     * @param ctx DelegateContext containing the request parameters: - username: The
     *            affiliate's username - password: The affiliate's password
     * @return DelegateResponse containing: - token: Access token for authenticated
     *         session - expiresIn: Token expiration time - refreshToken: Token for
     *         refreshing the session - idToken: Identity token - refreshExpiresIn:
     *         Refresh token expiration time - affiliateName: Name of the authenticated
     *         affiliate - affiliateIndex: Unique identifier of the affiliate
     * 
     * @throws PortalException if user information cannot be retrieved from the portal
     * @throws AlepoCustomException if authentication fails or affiliate information is
     *             invalid
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        String username = ctx.getStringValue("username");
        String password = ctx.getStringValue("password");
        try
        {
            // Authenticate with Keycloak and get tokens
            JSONObject accessTokenResponse = KeycloakUtil.getInstance().getAuthTokenObject(username, password);
            // Retrieve user information from Liferay
            User user = UserLocalServiceUtil.getUserByScreenName(PortalUtil.getDefaultCompanyId(), username);
            SystemUserExtended userExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            // Get affiliate details
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(userExtended.getAffiliateIndex());
            // Set response values
            response.setValue("token", accessTokenResponse.get("access_token"));
            response.setValue("expiresIn", accessTokenResponse.get("expires_in"));
            response.setValue("refreshToken", accessTokenResponse.get("refresh_token"));
            response.setValue("idToken", accessTokenResponse.get("id_token"));
            response.setValue("refreshExpiresIn", accessTokenResponse.get("refresh_expires_in"));
            response.setValue("affiliateName", affiliate.getAffiliateName());
            response.setValue("affiliateIndex", affiliate.getAffiliateIndex());
        }
        catch (PortalException | AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
        }
        return response;
    }
}