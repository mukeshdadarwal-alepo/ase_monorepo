package com.alepo.se.crm.reseller.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.LiferayExtensionErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.keycloak.authentication.KeyCloakUtil;
import com.alepo.product.ase.service.SystemUserExtendedLocalServiceUtil;
import com.liferay.portal.model.CompanyConstants;
import com.liferay.portal.model.User;
import com.liferay.portal.service.UserLocalServiceUtil;
import com.liferay.portal.util.PortalUtil;

import org.apache.axis.utils.StringUtils;
import org.json.JSONObject;

public class UpdateSystemUserPasswordProcessor extends RequestProcessor {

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
       JSONObject resp = KeyCloakUtil.changePassword(user, password, passwordReset,SystemUserExtendedLocalServiceUtil.getSystemUserExtended(authticatedUserId));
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
