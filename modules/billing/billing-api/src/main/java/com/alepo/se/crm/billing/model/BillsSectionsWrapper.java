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

package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link BillsSections}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsSections
 * @generated
 */
public class BillsSectionsWrapper
	extends BaseModelWrapper<BillsSections>
	implements BillsSections, ModelWrapper<BillsSections> {

	public BillsSectionsWrapper(BillsSections billsSections) {
		super(billsSections);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("billSectionIndex", getBillSectionIndex());
		attributes.put("billIndex", getBillIndex());
		attributes.put("type", getType());
		attributes.put("charge", getCharge());
		attributes.put("infoOne", getInfoOne());
		attributes.put("infoTwo", getInfoTwo());
		attributes.put("infoThree", getInfoThree());
		attributes.put("remark", getRemark());
		attributes.put("glCode", getGlCode());
		attributes.put("foreignCurrencyCharge", getForeignCurrencyCharge());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long billSectionIndex = (Long)attributes.get("billSectionIndex");

		if (billSectionIndex != null) {
			setBillSectionIndex(billSectionIndex);
		}

		Integer billIndex = (Integer)attributes.get("billIndex");

		if (billIndex != null) {
			setBillIndex(billIndex);
		}

		Integer type = (Integer)attributes.get("type");

		if (type != null) {
			setType(type);
		}

		Float charge = (Float)attributes.get("charge");

		if (charge != null) {
			setCharge(charge);
		}

		Integer infoOne = (Integer)attributes.get("infoOne");

		if (infoOne != null) {
			setInfoOne(infoOne);
		}

		Integer infoTwo = (Integer)attributes.get("infoTwo");

		if (infoTwo != null) {
			setInfoTwo(infoTwo);
		}

		Integer infoThree = (Integer)attributes.get("infoThree");

		if (infoThree != null) {
			setInfoThree(infoThree);
		}

		String remark = (String)attributes.get("remark");

		if (remark != null) {
			setRemark(remark);
		}

		Integer glCode = (Integer)attributes.get("glCode");

		if (glCode != null) {
			setGlCode(glCode);
		}

		Float foreignCurrencyCharge = (Float)attributes.get(
			"foreignCurrencyCharge");

		if (foreignCurrencyCharge != null) {
			setForeignCurrencyCharge(foreignCurrencyCharge);
		}
	}

	/**
	 * Returns the bill index of this bills sections.
	 *
	 * @return the bill index of this bills sections
	 */
	@Override
	public int getBillIndex() {
		return model.getBillIndex();
	}

	/**
	 * Returns the bill section index of this bills sections.
	 *
	 * @return the bill section index of this bills sections
	 */
	@Override
	public long getBillSectionIndex() {
		return model.getBillSectionIndex();
	}

	/**
	 * Returns the charge of this bills sections.
	 *
	 * @return the charge of this bills sections
	 */
	@Override
	public float getCharge() {
		return model.getCharge();
	}

	/**
	 * Returns the foreign currency charge of this bills sections.
	 *
	 * @return the foreign currency charge of this bills sections
	 */
	@Override
	public float getForeignCurrencyCharge() {
		return model.getForeignCurrencyCharge();
	}

	/**
	 * Returns the gl code of this bills sections.
	 *
	 * @return the gl code of this bills sections
	 */
	@Override
	public int getGlCode() {
		return model.getGlCode();
	}

	/**
	 * Returns the info one of this bills sections.
	 *
	 * @return the info one of this bills sections
	 */
	@Override
	public int getInfoOne() {
		return model.getInfoOne();
	}

	/**
	 * Returns the info three of this bills sections.
	 *
	 * @return the info three of this bills sections
	 */
	@Override
	public int getInfoThree() {
		return model.getInfoThree();
	}

	/**
	 * Returns the info two of this bills sections.
	 *
	 * @return the info two of this bills sections
	 */
	@Override
	public int getInfoTwo() {
		return model.getInfoTwo();
	}

	/**
	 * Returns the primary key of this bills sections.
	 *
	 * @return the primary key of this bills sections
	 */
	@Override
	public com.alepo.se.crm.billing.service.persistence.BillsSectionsPK
		getPrimaryKey() {

		return model.getPrimaryKey();
	}

	/**
	 * Returns the remark of this bills sections.
	 *
	 * @return the remark of this bills sections
	 */
	@Override
	public String getRemark() {
		return model.getRemark();
	}

	/**
	 * Returns the type of this bills sections.
	 *
	 * @return the type of this bills sections
	 */
	@Override
	public int getType() {
		return model.getType();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the bill index of this bills sections.
	 *
	 * @param billIndex the bill index of this bills sections
	 */
	@Override
	public void setBillIndex(int billIndex) {
		model.setBillIndex(billIndex);
	}

	/**
	 * Sets the bill section index of this bills sections.
	 *
	 * @param billSectionIndex the bill section index of this bills sections
	 */
	@Override
	public void setBillSectionIndex(long billSectionIndex) {
		model.setBillSectionIndex(billSectionIndex);
	}

	/**
	 * Sets the charge of this bills sections.
	 *
	 * @param charge the charge of this bills sections
	 */
	@Override
	public void setCharge(float charge) {
		model.setCharge(charge);
	}

	/**
	 * Sets the foreign currency charge of this bills sections.
	 *
	 * @param foreignCurrencyCharge the foreign currency charge of this bills sections
	 */
	@Override
	public void setForeignCurrencyCharge(float foreignCurrencyCharge) {
		model.setForeignCurrencyCharge(foreignCurrencyCharge);
	}

	/**
	 * Sets the gl code of this bills sections.
	 *
	 * @param glCode the gl code of this bills sections
	 */
	@Override
	public void setGlCode(int glCode) {
		model.setGlCode(glCode);
	}

	/**
	 * Sets the info one of this bills sections.
	 *
	 * @param infoOne the info one of this bills sections
	 */
	@Override
	public void setInfoOne(int infoOne) {
		model.setInfoOne(infoOne);
	}

	/**
	 * Sets the info three of this bills sections.
	 *
	 * @param infoThree the info three of this bills sections
	 */
	@Override
	public void setInfoThree(int infoThree) {
		model.setInfoThree(infoThree);
	}

	/**
	 * Sets the info two of this bills sections.
	 *
	 * @param infoTwo the info two of this bills sections
	 */
	@Override
	public void setInfoTwo(int infoTwo) {
		model.setInfoTwo(infoTwo);
	}

	/**
	 * Sets the primary key of this bills sections.
	 *
	 * @param primaryKey the primary key of this bills sections
	 */
	@Override
	public void setPrimaryKey(
		com.alepo.se.crm.billing.service.persistence.BillsSectionsPK
			primaryKey) {

		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the remark of this bills sections.
	 *
	 * @param remark the remark of this bills sections
	 */
	@Override
	public void setRemark(String remark) {
		model.setRemark(remark);
	}

	/**
	 * Sets the type of this bills sections.
	 *
	 * @param type the type of this bills sections
	 */
	@Override
	public void setType(int type) {
		model.setType(type);
	}

	@Override
	protected BillsSectionsWrapper wrap(BillsSections billsSections) {
		return new BillsSectionsWrapper(billsSections);
	}

}