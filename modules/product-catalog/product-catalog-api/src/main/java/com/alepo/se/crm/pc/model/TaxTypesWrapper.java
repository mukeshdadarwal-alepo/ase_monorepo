/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TaxTypes}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypes
 * @generated
 */
public class TaxTypesWrapper extends BaseModelWrapper<TaxTypes> implements ModelWrapper<TaxTypes>, TaxTypes
{

    public TaxTypesWrapper(TaxTypes taxTypes)
    {
        super(taxTypes);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("taxTypeIndex", getTaxTypeIndex());
        attributes.put("name", getName());
        attributes.put("state", getState());
        attributes.put("taxOneDesc", getTaxOneDesc());
        attributes.put("taxOneRate", getTaxOneRate());
        attributes.put("taxOneApplyState", isTaxOneApplyState());
        attributes.put("taxTwoDesc", getTaxTwoDesc());
        attributes.put("taxTwoRate", getTaxTwoRate());
        attributes.put("taxTwoApplyState", isTaxTwoApplyState());
        attributes.put("taxThreeDesc", getTaxThreeDesc());
        attributes.put("taxThreeRate", getTaxThreeRate());
        attributes.put("taxThreeApplyState", isTaxThreeApplyState());
        attributes.put("taxOneGlCode", getTaxOneGlCode());
        attributes.put("taxTwoGlCode", getTaxTwoGlCode());
        attributes.put("taxThreeGlCode", getTaxThreeGlCode());
        attributes.put("inclusive", isInclusive());
        attributes.put("useExternalTaxService", isUseExternalTaxService());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String state = (String) attributes.get("state");
        if (state != null)
        {
            setState(state);
        }
        String taxOneDesc = (String) attributes.get("taxOneDesc");
        if (taxOneDesc != null)
        {
            setTaxOneDesc(taxOneDesc);
        }
        Float taxOneRate = (Float) attributes.get("taxOneRate");
        if (taxOneRate != null)
        {
            setTaxOneRate(taxOneRate);
        }
        Boolean taxOneApplyState = (Boolean) attributes.get("taxOneApplyState");
        if (taxOneApplyState != null)
        {
            setTaxOneApplyState(taxOneApplyState);
        }
        String taxTwoDesc = (String) attributes.get("taxTwoDesc");
        if (taxTwoDesc != null)
        {
            setTaxTwoDesc(taxTwoDesc);
        }
        Float taxTwoRate = (Float) attributes.get("taxTwoRate");
        if (taxTwoRate != null)
        {
            setTaxTwoRate(taxTwoRate);
        }
        Boolean taxTwoApplyState = (Boolean) attributes.get("taxTwoApplyState");
        if (taxTwoApplyState != null)
        {
            setTaxTwoApplyState(taxTwoApplyState);
        }
        String taxThreeDesc = (String) attributes.get("taxThreeDesc");
        if (taxThreeDesc != null)
        {
            setTaxThreeDesc(taxThreeDesc);
        }
        Float taxThreeRate = (Float) attributes.get("taxThreeRate");
        if (taxThreeRate != null)
        {
            setTaxThreeRate(taxThreeRate);
        }
        Boolean taxThreeApplyState = (Boolean) attributes.get("taxThreeApplyState");
        if (taxThreeApplyState != null)
        {
            setTaxThreeApplyState(taxThreeApplyState);
        }
        Integer taxOneGlCode = (Integer) attributes.get("taxOneGlCode");
        if (taxOneGlCode != null)
        {
            setTaxOneGlCode(taxOneGlCode);
        }
        Integer taxTwoGlCode = (Integer) attributes.get("taxTwoGlCode");
        if (taxTwoGlCode != null)
        {
            setTaxTwoGlCode(taxTwoGlCode);
        }
        Integer taxThreeGlCode = (Integer) attributes.get("taxThreeGlCode");
        if (taxThreeGlCode != null)
        {
            setTaxThreeGlCode(taxThreeGlCode);
        }
        Boolean inclusive = (Boolean) attributes.get("inclusive");
        if (inclusive != null)
        {
            setInclusive(inclusive);
        }
        Boolean useExternalTaxService = (Boolean) attributes.get("useExternalTaxService");
        if (useExternalTaxService != null)
        {
            setUseExternalTaxService(useExternalTaxService);
        }
    }


    /**
     * Returns the company ID of this tax types.
     *
     * @return the company ID of this tax types
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the inclusive of this tax types.
     *
     * @return the inclusive of this tax types
     */
    @Override
    public boolean getInclusive()
    {
        return model.getInclusive();
    }


    /**
     * Returns the name of this tax types.
     *
     * @return the name of this tax types
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this tax types.
     *
     * @return the primary key of this tax types
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the state of this tax types.
     *
     * @return the state of this tax types
     */
    @Override
    public String getState()
    {
        return model.getState();
    }


    /**
     * Returns the tax one apply state of this tax types.
     *
     * @return the tax one apply state of this tax types
     */
    @Override
    public boolean getTaxOneApplyState()
    {
        return model.getTaxOneApplyState();
    }


    /**
     * Returns the tax one desc of this tax types.
     *
     * @return the tax one desc of this tax types
     */
    @Override
    public String getTaxOneDesc()
    {
        return model.getTaxOneDesc();
    }


    /**
     * Returns the tax one gl code of this tax types.
     *
     * @return the tax one gl code of this tax types
     */
    @Override
    public int getTaxOneGlCode()
    {
        return model.getTaxOneGlCode();
    }


    /**
     * Returns the tax one rate of this tax types.
     *
     * @return the tax one rate of this tax types
     */
    @Override
    public float getTaxOneRate()
    {
        return model.getTaxOneRate();
    }


    /**
     * Returns the tax three apply state of this tax types.
     *
     * @return the tax three apply state of this tax types
     */
    @Override
    public boolean getTaxThreeApplyState()
    {
        return model.getTaxThreeApplyState();
    }


    /**
     * Returns the tax three desc of this tax types.
     *
     * @return the tax three desc of this tax types
     */
    @Override
    public String getTaxThreeDesc()
    {
        return model.getTaxThreeDesc();
    }


    /**
     * Returns the tax three gl code of this tax types.
     *
     * @return the tax three gl code of this tax types
     */
    @Override
    public int getTaxThreeGlCode()
    {
        return model.getTaxThreeGlCode();
    }


    /**
     * Returns the tax three rate of this tax types.
     *
     * @return the tax three rate of this tax types
     */
    @Override
    public float getTaxThreeRate()
    {
        return model.getTaxThreeRate();
    }


    /**
     * Returns the tax two apply state of this tax types.
     *
     * @return the tax two apply state of this tax types
     */
    @Override
    public boolean getTaxTwoApplyState()
    {
        return model.getTaxTwoApplyState();
    }


    /**
     * Returns the tax two desc of this tax types.
     *
     * @return the tax two desc of this tax types
     */
    @Override
    public String getTaxTwoDesc()
    {
        return model.getTaxTwoDesc();
    }


    /**
     * Returns the tax two gl code of this tax types.
     *
     * @return the tax two gl code of this tax types
     */
    @Override
    public int getTaxTwoGlCode()
    {
        return model.getTaxTwoGlCode();
    }


    /**
     * Returns the tax two rate of this tax types.
     *
     * @return the tax two rate of this tax types
     */
    @Override
    public float getTaxTwoRate()
    {
        return model.getTaxTwoRate();
    }


    /**
     * Returns the tax type index of this tax types.
     *
     * @return the tax type index of this tax types
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    /**
     * Returns the use external tax service of this tax types.
     *
     * @return the use external tax service of this tax types
     */
    @Override
    public boolean getUseExternalTaxService()
    {
        return model.getUseExternalTaxService();
    }


    /**
     * Returns <code>true</code> if this tax types is inclusive.
     *
     * @return <code>true</code> if this tax types is inclusive; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isInclusive()
    {
        return model.isInclusive();
    }


    /**
     * Returns <code>true</code> if this tax types is tax one apply state.
     *
     * @return <code>true</code> if this tax types is tax one apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxOneApplyState()
    {
        return model.isTaxOneApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types is tax three apply state.
     *
     * @return <code>true</code> if this tax types is tax three apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxThreeApplyState()
    {
        return model.isTaxThreeApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types is tax two apply state.
     *
     * @return <code>true</code> if this tax types is tax two apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxTwoApplyState()
    {
        return model.isTaxTwoApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types is use external tax service.
     *
     * @return <code>true</code> if this tax types is use external tax service;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isUseExternalTaxService()
    {
        return model.isUseExternalTaxService();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tax types.
     *
     * @param companyId the company ID of this tax types
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this tax types is inclusive.
     *
     * @param inclusive the inclusive of this tax types
     */
    @Override
    public void setInclusive(boolean inclusive)
    {
        model.setInclusive(inclusive);
    }


    /**
     * Sets the name of this tax types.
     *
     * @param name the name of this tax types
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this tax types.
     *
     * @param primaryKey the primary key of this tax types
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the state of this tax types.
     *
     * @param state the state of this tax types
     */
    @Override
    public void setState(String state)
    {
        model.setState(state);
    }


    /**
     * Sets whether this tax types is tax one apply state.
     *
     * @param taxOneApplyState the tax one apply state of this tax types
     */
    @Override
    public void setTaxOneApplyState(boolean taxOneApplyState)
    {
        model.setTaxOneApplyState(taxOneApplyState);
    }


    /**
     * Sets the tax one desc of this tax types.
     *
     * @param taxOneDesc the tax one desc of this tax types
     */
    @Override
    public void setTaxOneDesc(String taxOneDesc)
    {
        model.setTaxOneDesc(taxOneDesc);
    }


    /**
     * Sets the tax one gl code of this tax types.
     *
     * @param taxOneGlCode the tax one gl code of this tax types
     */
    @Override
    public void setTaxOneGlCode(int taxOneGlCode)
    {
        model.setTaxOneGlCode(taxOneGlCode);
    }


    /**
     * Sets the tax one rate of this tax types.
     *
     * @param taxOneRate the tax one rate of this tax types
     */
    @Override
    public void setTaxOneRate(float taxOneRate)
    {
        model.setTaxOneRate(taxOneRate);
    }


    /**
     * Sets whether this tax types is tax three apply state.
     *
     * @param taxThreeApplyState the tax three apply state of this tax types
     */
    @Override
    public void setTaxThreeApplyState(boolean taxThreeApplyState)
    {
        model.setTaxThreeApplyState(taxThreeApplyState);
    }


    /**
     * Sets the tax three desc of this tax types.
     *
     * @param taxThreeDesc the tax three desc of this tax types
     */
    @Override
    public void setTaxThreeDesc(String taxThreeDesc)
    {
        model.setTaxThreeDesc(taxThreeDesc);
    }


    /**
     * Sets the tax three gl code of this tax types.
     *
     * @param taxThreeGlCode the tax three gl code of this tax types
     */
    @Override
    public void setTaxThreeGlCode(int taxThreeGlCode)
    {
        model.setTaxThreeGlCode(taxThreeGlCode);
    }


    /**
     * Sets the tax three rate of this tax types.
     *
     * @param taxThreeRate the tax three rate of this tax types
     */
    @Override
    public void setTaxThreeRate(float taxThreeRate)
    {
        model.setTaxThreeRate(taxThreeRate);
    }


    /**
     * Sets whether this tax types is tax two apply state.
     *
     * @param taxTwoApplyState the tax two apply state of this tax types
     */
    @Override
    public void setTaxTwoApplyState(boolean taxTwoApplyState)
    {
        model.setTaxTwoApplyState(taxTwoApplyState);
    }


    /**
     * Sets the tax two desc of this tax types.
     *
     * @param taxTwoDesc the tax two desc of this tax types
     */
    @Override
    public void setTaxTwoDesc(String taxTwoDesc)
    {
        model.setTaxTwoDesc(taxTwoDesc);
    }


    /**
     * Sets the tax two gl code of this tax types.
     *
     * @param taxTwoGlCode the tax two gl code of this tax types
     */
    @Override
    public void setTaxTwoGlCode(int taxTwoGlCode)
    {
        model.setTaxTwoGlCode(taxTwoGlCode);
    }


    /**
     * Sets the tax two rate of this tax types.
     *
     * @param taxTwoRate the tax two rate of this tax types
     */
    @Override
    public void setTaxTwoRate(float taxTwoRate)
    {
        model.setTaxTwoRate(taxTwoRate);
    }


    /**
     * Sets the tax type index of this tax types.
     *
     * @param taxTypeIndex the tax type index of this tax types
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    /**
     * Sets whether this tax types is use external tax service.
     *
     * @param useExternalTaxService the use external tax service of this tax types
     */
    @Override
    public void setUseExternalTaxService(boolean useExternalTaxService)
    {
        model.setUseExternalTaxService(useExternalTaxService);
    }


    @Override
    protected TaxTypesWrapper wrap(TaxTypes taxTypes)
    {
        return new TaxTypesWrapper(taxTypes);
    }
}