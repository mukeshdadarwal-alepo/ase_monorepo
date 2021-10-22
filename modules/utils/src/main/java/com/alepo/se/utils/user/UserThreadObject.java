package com.alepo.se.utils.user;

import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.Locale;

import javax.portlet.ActionRequest;

public class UserThreadObject {

	private User user_;
	private String remoteIp_;
	private String selfcareUserIp_;
	private Locale userLocale;
	private ActionRequest actionRequest;

	public UserThreadObject(User user) {
		this.user_ = user;
	}

	public UserThreadObject(User user, String remoteIp) {
		this.user_ = user;
		this.remoteIp_ = remoteIp;
	}

	public UserThreadObject(User user, String remoteIp, String selfcareUserIp) {
		this.user_ = user;
		this.remoteIp_ = remoteIp;
		this.setSelfcareUserIp_(selfcareUserIp);
	}

	public void setUser(User user) {
		this.user_ = user;
	}

	public void setRemoteIp(String remoteIp) {
		this.remoteIp_ = remoteIp;
	}

	public String getRemoteIp() {
		return remoteIp_;
	}

	public ActionRequest getActionRequest() {
		return actionRequest;
	}

	public void setActionRequest(ActionRequest actionRequest) {
		this.actionRequest = actionRequest;
	}

	public User getUser() {
		if (user_ == null) {
			LogFactoryUtil.getLog(this.getClass()).fatal("Not sure how User Object is Null."
					+ " This should ideally never occur, " + "just in case returning Default User");
			try {

				return UserLocalServiceUtil.getUser(ServiceContextThreadLocal.getServiceContext().getGuestOrUserId());

			} catch (Exception e) {
			}
		}
		return user_;
	}

	public String getSelfcareUserIp_() {
		return selfcareUserIp_;
	}

	public void setSelfcareUserIp_(String selfcareUserIp_) {
		this.selfcareUserIp_ = selfcareUserIp_;
	}

	public Locale getUserLocale() {
		return userLocale;
	}

	public void setUserLocale(Locale userLocale) {
		this.userLocale = userLocale;
	}
}
