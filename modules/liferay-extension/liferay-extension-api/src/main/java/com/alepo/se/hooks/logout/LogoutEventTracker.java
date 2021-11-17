/*
 * Alepo Copyright
 */
package com.alepo.se.hooks.logout;

import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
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

// TODO: Auto-generated Javadoc
/**
 * The class LogoutEventTracker is used to track the logout events of system
 * users.
 */
public class LogoutEventTracker extends Action {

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
			logger_.info("In LogoutEventTracker");
			User user = PortalUtil.getUser(request);
			if (user != null) {
				LoginTracker loginTracker = LoginTrackerLocalServiceUtil
						.createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
				loginTracker.setHost(request.getRemoteAddr());
				loginTracker.setUserId(user.getScreenName());
				loginTracker.setEventDate(new Date());
				loginTracker.setStatus(Integer.parseInt("2"));
				final Enumeration headerNames = request.getHeaderNames();
				Map<String, String> headerMap = new LinkedHashMap<String, String>();
				while (headerNames.hasMoreElements()) {
					String headerName = (String) headerNames.nextElement();
					headerMap.put(headerName, request.getHeader(headerName));
				}
				loginTracker.setComments(headerMap.toString());
				logger_.debug("User Info to log in LoginEventTracker:" + loginTracker);
				LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
			} else {
				logger_.warn("User retrieved is null");
			}
		} catch (Exception ex) {
			logger_.fatal(ex);
		}
		try {
			String className = "net.sourceforge.cobertura.coveragedata.ProjectData";
			String methodName = "saveGlobalProjectData";
			Class saveClass = Class.forName(className);
			java.lang.reflect.Method saveMethod = saveClass.getDeclaredMethod(methodName, new Class[0]);
			saveMethod.invoke(null, new Object[0]);
		} catch (Throwable t) {
			logger_.debug("Failed to generated instrumented report because of " + t);
			logger_.trace(t);
		}
	}
}
