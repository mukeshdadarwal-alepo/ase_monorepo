package com.alepo.se.rest.api.service;

import com.alepo.se.rest.api.application.RestApplication;

public class RestResource {

	private RestApplication _restApplication = null;

	protected RestResource() {
	}

	protected RestResource(RestApplication restApplication) {
		this._restApplication = restApplication;
	}

	private RestApplication getRestApplication() {
		return _restApplication;
	}

	public RestService getRestLocalService() {
		return this.getRestApplication().getRestLocalService();
	}
}
