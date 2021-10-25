/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link HelpDocConfiguration}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocConfiguration
 * @generated
 */
public class HelpDocConfigurationWrapper
	extends BaseModelWrapper<HelpDocConfiguration>
	implements HelpDocConfiguration, ModelWrapper<HelpDocConfiguration> {

	public HelpDocConfigurationWrapper(
		HelpDocConfiguration helpDocConfiguration) {

		super(helpDocConfiguration);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("helpDocConfigurationId", getHelpDocConfigurationId());
		attributes.put("pagename", getPagename());
		attributes.put("url", getUrl());
		attributes.put("suffix", getSuffix());
		attributes.put("urlparameters", getUrlparameters());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long helpDocConfigurationId = (Long)attributes.get(
			"helpDocConfigurationId");

		if (helpDocConfigurationId != null) {
			setHelpDocConfigurationId(helpDocConfigurationId);
		}

		String pagename = (String)attributes.get("pagename");

		if (pagename != null) {
			setPagename(pagename);
		}

		String url = (String)attributes.get("url");

		if (url != null) {
			setUrl(url);
		}

		String suffix = (String)attributes.get("suffix");

		if (suffix != null) {
			setSuffix(suffix);
		}

		String urlparameters = (String)attributes.get("urlparameters");

		if (urlparameters != null) {
			setUrlparameters(urlparameters);
		}
	}

	/**
	 * Returns the help doc configuration ID of this help doc configuration.
	 *
	 * @return the help doc configuration ID of this help doc configuration
	 */
	@Override
	public long getHelpDocConfigurationId() {
		return model.getHelpDocConfigurationId();
	}

	/**
	 * Returns the pagename of this help doc configuration.
	 *
	 * @return the pagename of this help doc configuration
	 */
	@Override
	public String getPagename() {
		return model.getPagename();
	}

	/**
	 * Returns the primary key of this help doc configuration.
	 *
	 * @return the primary key of this help doc configuration
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the suffix of this help doc configuration.
	 *
	 * @return the suffix of this help doc configuration
	 */
	@Override
	public String getSuffix() {
		return model.getSuffix();
	}

	/**
	 * Returns the url of this help doc configuration.
	 *
	 * @return the url of this help doc configuration
	 */
	@Override
	public String getUrl() {
		return model.getUrl();
	}

	/**
	 * Returns the urlparameters of this help doc configuration.
	 *
	 * @return the urlparameters of this help doc configuration
	 */
	@Override
	public String getUrlparameters() {
		return model.getUrlparameters();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the help doc configuration ID of this help doc configuration.
	 *
	 * @param helpDocConfigurationId the help doc configuration ID of this help doc configuration
	 */
	@Override
	public void setHelpDocConfigurationId(long helpDocConfigurationId) {
		model.setHelpDocConfigurationId(helpDocConfigurationId);
	}

	/**
	 * Sets the pagename of this help doc configuration.
	 *
	 * @param pagename the pagename of this help doc configuration
	 */
	@Override
	public void setPagename(String pagename) {
		model.setPagename(pagename);
	}

	/**
	 * Sets the primary key of this help doc configuration.
	 *
	 * @param primaryKey the primary key of this help doc configuration
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the suffix of this help doc configuration.
	 *
	 * @param suffix the suffix of this help doc configuration
	 */
	@Override
	public void setSuffix(String suffix) {
		model.setSuffix(suffix);
	}

	/**
	 * Sets the url of this help doc configuration.
	 *
	 * @param url the url of this help doc configuration
	 */
	@Override
	public void setUrl(String url) {
		model.setUrl(url);
	}

	/**
	 * Sets the urlparameters of this help doc configuration.
	 *
	 * @param urlparameters the urlparameters of this help doc configuration
	 */
	@Override
	public void setUrlparameters(String urlparameters) {
		model.setUrlparameters(urlparameters);
	}

	@Override
	protected HelpDocConfigurationWrapper wrap(
		HelpDocConfiguration helpDocConfiguration) {

		return new HelpDocConfigurationWrapper(helpDocConfiguration);
	}

}