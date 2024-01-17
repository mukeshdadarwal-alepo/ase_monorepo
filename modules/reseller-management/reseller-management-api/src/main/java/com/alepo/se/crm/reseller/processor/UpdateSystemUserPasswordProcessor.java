package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.model.CompanyConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

@Component(service = RequestProcessorAbstract.class)
public class UpdateSystemUserPasswordProcessor extends RequestProcessorAbstract {

	public UpdateSystemUserPasswordProcessor()
			throws AlepoCustomException {
		super(null, false);
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {
		User user;
		DelegateResponse response = new DelegateResponse();
		try {
			user = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
			user = UserLocalServiceUtil.getUserByScreenName(PortalUtil.getDefaultCompanyId(),ctx.getStringValue("screenName"));
			logger_.info("user:"+user);
			processChangePassword(ctx,user,response);
		} catch (Exception e) {
			logger_.error(e.getStackTrace());
		}
		return response;
	}
	
	private DelegateResponse processChangePassword(DelegateContext ctx, User user,DelegateResponse response) throws Exception
    {
    	boolean passwordReset = false;
    	
        String password = ctx.getValue("password", "").toString();
        String confirmPassword = password;
        long authticatedUserId = 0L;
	
	   String oldPassword = ctx.getValue("oldPassword", "").toString();
       if (!StringUtils.isEmpty(oldPassword))
       {
		authticatedUserId = UserLocalServiceUtil.authenticateForBasic(PortalUtil.getDefaultCompanyId(), CompanyConstants.AUTH_TYPE_SN, user.getScreenName(),oldPassword);
		logger_.info("authticatedUserId:"+authticatedUserId);
		if(authticatedUserId == 0) {
			response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_OLD_PASSWORD_DOESNT_MATCH_ERROR);
			return response;
		}
		
       }
       //TODO: resolve after liferay module migration 
       JSONObject resp = null; //KeycloakUtil.changePassword(user, password, passwordReset,SystemUserExtendedLocalServiceUtil.getSystemUserExtended(authticatedUserId));
       if (null != resp)
       {   
    	  response.setStatusKey("agentChangePassword", resp.getString("error_description"));
    	  return response;
       }
       UserLocalServiceUtil.updatePassword(authticatedUserId, password, confirmPassword, passwordReset);
       response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_SUCCESS);
       return response;
    }
}
