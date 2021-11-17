/*
 * Alepo Copyright
 */
package com.alepo.se.hooks.login;

import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.events.Action;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Date;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

// TODO: Auto-generated Javadoc
/**
 * The class LoginEventTracker is used to track the login events of system
 * users.
 */
public class LoginEventTracker extends Action {

	/** The logger_. */
	private final Log logger_ = LogFactoryUtil.getLog(this.getClass());

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.liferay.portal.kernel.events.Action#run(javax.servlet.http.
	 * HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException {
		try {
			logger_.info("In LoginEventTracker");
			User user = PortalUtil.getUser(request);
			SystemUserExtended sysUserExtended = null;
			HttpSession session = request.getSession();
			if (user != null) {
				LoginTracker loginTracker = LoginTrackerLocalServiceUtil
						.createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
				loginTracker.setHost(request.getRemoteAddr());
				loginTracker.setUserId(user.getScreenName());
				loginTracker.setEventDate(new Date());
				loginTracker.setStatus(1);
				final Enumeration headerNames = request.getHeaderNames();
				Map<String, String> headerMap = new LinkedHashMap<String, String>();
				while (headerNames.hasMoreElements()) {
					String headerName = (String) headerNames.nextElement();
					if (!headerName.equalsIgnoreCase("PASSWORD")) {
						headerMap.put(headerName, request.getHeader(headerName));
					}
				}
				loginTracker.setComments(headerMap.toString());
				logger_.trace("User Info to log in LoginEventTracker:" + loginTracker);
				LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
			} else {
				logger_.warn("User retrieved is null");
			}
			if (user != null) {
				session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERID, String.valueOf(user.getUserId()));
				if (RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId())) {
					session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, "admin");
					session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, 0);
				} else {
					try {
						sysUserExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
					} catch (Exception e) {
						logger_.warn("System Extended User retrieved is null");
					}
					if (sysUserExtended != null) {
						if (sysUserExtended.getAffiliateIndex() != 0L) {
							session.setAttribute(RoleBasedAccessConstants.AFFILIATEUSERID, sysUserExtended.getUserId());
							session.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX,
									sysUserExtended.getAffiliateIndex());
						}
						session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, user.getScreenName());
						session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, user.getUserId());
					}
				}
			}
		} catch (Exception ex) {
			logger_.fatal(ex);
		}
	}
}
