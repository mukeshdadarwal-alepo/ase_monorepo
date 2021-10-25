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
 * This class is a wrapper for {@link HelpDoc}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDoc
 * @generated
 */
public class HelpDocWrapper
	extends BaseModelWrapper<HelpDoc>
	implements HelpDoc, ModelWrapper<HelpDoc> {

	public HelpDocWrapper(HelpDoc helpDoc) {
		super(helpDoc);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("helpDocId", getHelpDocId());
		attributes.put("pointer", getPointer());
		attributes.put("link", getLink());
		attributes.put("description", getDescription());
		attributes.put("helpDocConfigurationId", getHelpDocConfigurationId());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long helpDocId = (Long)attributes.get("helpDocId");

		if (helpDocId != null) {
			setHelpDocId(helpDocId);
		}

		String pointer = (String)attributes.get("pointer");

		if (pointer != null) {
			setPointer(pointer);
		}

		String link = (String)attributes.get("link");

		if (link != null) {
			setLink(link);
		}

		String description = (String)attributes.get("description");

		if (description != null) {
			setDescription(description);
		}

		Long helpDocConfigurationId = (Long)attributes.get(
			"helpDocConfigurationId");

		if (helpDocConfigurationId != null) {
			setHelpDocConfigurationId(helpDocConfigurationId);
		}
	}

	/**
	 * Returns the description of this help doc.
	 *
	 * @return the description of this help doc
	 */
	@Override
	public String getDescription() {
		return model.getDescription();
	}

	/**
	 * Returns the help doc configuration ID of this help doc.
	 *
	 * @return the help doc configuration ID of this help doc
	 */
	@Override
	public long getHelpDocConfigurationId() {
		return model.getHelpDocConfigurationId();
	}

	/**
	 * Returns the help doc ID of this help doc.
	 *
	 * @return the help doc ID of this help doc
	 */
	@Override
	public long getHelpDocId() {
		return model.getHelpDocId();
	}

	/**
	 * Returns the link of this help doc.
	 *
	 * @return the link of this help doc
	 */
	@Override
	public String getLink() {
		return model.getLink();
	}

	/**
	 * Returns the pointer of this help doc.
	 *
	 * @return the pointer of this help doc
	 */
	@Override
	public String getPointer() {
		return model.getPointer();
	}

	/**
	 * Returns the primary key of this help doc.
	 *
	 * @return the primary key of this help doc
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the description of this help doc.
	 *
	 * @param description the description of this help doc
	 */
	@Override
	public void setDescription(String description) {
		model.setDescription(description);
	}

	/**
	 * Sets the help doc configuration ID of this help doc.
	 *
	 * @param helpDocConfigurationId the help doc configuration ID of this help doc
	 */
	@Override
	public void setHelpDocConfigurationId(long helpDocConfigurationId) {
		model.setHelpDocConfigurationId(helpDocConfigurationId);
	}

	/**
	 * Sets the help doc ID of this help doc.
	 *
	 * @param helpDocId the help doc ID of this help doc
	 */
	@Override
	public void setHelpDocId(long helpDocId) {
		model.setHelpDocId(helpDocId);
	}

	/**
	 * Sets the link of this help doc.
	 *
	 * @param link the link of this help doc
	 */
	@Override
	public void setLink(String link) {
		model.setLink(link);
	}

	/**
	 * Sets the pointer of this help doc.
	 *
	 * @param pointer the pointer of this help doc
	 */
	@Override
	public void setPointer(String pointer) {
		model.setPointer(pointer);
	}

	/**
	 * Sets the primary key of this help doc.
	 *
	 * @param primaryKey the primary key of this help doc
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	@Override
	protected HelpDocWrapper wrap(HelpDoc helpDoc) {
		return new HelpDocWrapper(helpDoc);
	}

}