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
 * This class is a wrapper for {@link TaxTypesExtended}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesExtended
 * @generated
 */
public class TaxTypesExtendedWrapper extends BaseModelWrapper<TaxTypesExtended> implements ModelWrapper<TaxTypesExtended>, TaxTypesExtended
{

    public TaxTypesExtendedWrapper(TaxTypesExtended taxTypesExtended)
    {
        super(taxTypesExtended);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("taxTypeExtendedIndex", getTaxTypeExtendedIndex());
        attributes.put("taxTypeIndex", getTaxTypeIndex());
        attributes.put("taxFourDesc", getTaxFourDesc());
        attributes.put("taxFourRate", getTaxFourRate());
        attributes.put("taxFourApplyState", isTaxFourApplyState());
        attributes.put("taxFourGlCode", getTaxFourGlCode());
        attributes.put("taxFiveDesc", getTaxFiveDesc());
        attributes.put("taxFiveRate", getTaxFiveRate());
        attributes.put("taxFiveApplyState", isTaxFiveApplyState());
        attributes.put("taxFiveGlCode", getTaxFiveGlCode());
        attributes.put("taxSixDesc", getTaxSixDesc());
        attributes.put("taxSixRate", getTaxSixRate());
        attributes.put("taxSixApplyState", isTaxSixApplyState());
        attributes.put("taxSixGlCode", getTaxSixGlCode());
        attributes.put("taxSevenDesc", getTaxSevenDesc());
        attributes.put("taxSevenRate", getTaxSevenRate());
        attributes.put("taxSevenApplyState", isTaxSevenApplyState());
        attributes.put("taxSevenGlCode", getTaxSevenGlCode());
        attributes.put("taxEightDesc", getTaxEightDesc());
        attributes.put("taxEightRate", getTaxEightRate());
        attributes.put("taxEightApplyState", isTaxEightApplyState());
        attributes.put("taxEightGlCode", getTaxEightGlCode());
        attributes.put("taxNineDesc", getTaxNineDesc());
        attributes.put("taxNineRate", getTaxNineRate());
        attributes.put("taxNineApplyState", isTaxNineApplyState());
        attributes.put("taxNineGlCode", getTaxNineGlCode());
        attributes.put("taxTenDesc", getTaxTenDesc());
        attributes.put("taxTenRate", getTaxTenRate());
        attributes.put("taxTenApplyState", isTaxTenApplyState());
        attributes.put("taxTenGlCode", getTaxTenGlCode());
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
        Long taxTypeExtendedIndex = (Long) attributes.get("taxTypeExtendedIndex");
        if (taxTypeExtendedIndex != null)
        {
            setTaxTypeExtendedIndex(taxTypeExtendedIndex);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
        String taxFourDesc = (String) attributes.get("taxFourDesc");
        if (taxFourDesc != null)
        {
            setTaxFourDesc(taxFourDesc);
        }
        Float taxFourRate = (Float) attributes.get("taxFourRate");
        if (taxFourRate != null)
        {
            setTaxFourRate(taxFourRate);
        }
        Boolean taxFourApplyState = (Boolean) attributes.get("taxFourApplyState");
        if (taxFourApplyState != null)
        {
            setTaxFourApplyState(taxFourApplyState);
        }
        Integer taxFourGlCode = (Integer) attributes.get("taxFourGlCode");
        if (taxFourGlCode != null)
        {
            setTaxFourGlCode(taxFourGlCode);
        }
        String taxFiveDesc = (String) attributes.get("taxFiveDesc");
        if (taxFiveDesc != null)
        {
            setTaxFiveDesc(taxFiveDesc);
        }
        Float taxFiveRate = (Float) attributes.get("taxFiveRate");
        if (taxFiveRate != null)
        {
            setTaxFiveRate(taxFiveRate);
        }
        Boolean taxFiveApplyState = (Boolean) attributes.get("taxFiveApplyState");
        if (taxFiveApplyState != null)
        {
            setTaxFiveApplyState(taxFiveApplyState);
        }
        Integer taxFiveGlCode = (Integer) attributes.get("taxFiveGlCode");
        if (taxFiveGlCode != null)
        {
            setTaxFiveGlCode(taxFiveGlCode);
        }
        String taxSixDesc = (String) attributes.get("taxSixDesc");
        if (taxSixDesc != null)
        {
            setTaxSixDesc(taxSixDesc);
        }
        Float taxSixRate = (Float) attributes.get("taxSixRate");
        if (taxSixRate != null)
        {
            setTaxSixRate(taxSixRate);
        }
        Boolean taxSixApplyState = (Boolean) attributes.get("taxSixApplyState");
        if (taxSixApplyState != null)
        {
            setTaxSixApplyState(taxSixApplyState);
        }
        Integer taxSixGlCode = (Integer) attributes.get("taxSixGlCode");
        if (taxSixGlCode != null)
        {
            setTaxSixGlCode(taxSixGlCode);
        }
        String taxSevenDesc = (String) attributes.get("taxSevenDesc");
        if (taxSevenDesc != null)
        {
            setTaxSevenDesc(taxSevenDesc);
        }
        Float taxSevenRate = (Float) attributes.get("taxSevenRate");
        if (taxSevenRate != null)
        {
            setTaxSevenRate(taxSevenRate);
        }
        Boolean taxSevenApplyState = (Boolean) attributes.get("taxSevenApplyState");
        if (taxSevenApplyState != null)
        {
            setTaxSevenApplyState(taxSevenApplyState);
        }
        Integer taxSevenGlCode = (Integer) attributes.get("taxSevenGlCode");
        if (taxSevenGlCode != null)
        {
            setTaxSevenGlCode(taxSevenGlCode);
        }
        String taxEightDesc = (String) attributes.get("taxEightDesc");
        if (taxEightDesc != null)
        {
            setTaxEightDesc(taxEightDesc);
        }
        Float taxEightRate = (Float) attributes.get("taxEightRate");
        if (taxEightRate != null)
        {
            setTaxEightRate(taxEightRate);
        }
        Boolean taxEightApplyState = (Boolean) attributes.get("taxEightApplyState");
        if (taxEightApplyState != null)
        {
            setTaxEightApplyState(taxEightApplyState);
        }
        Integer taxEightGlCode = (Integer) attributes.get("taxEightGlCode");
        if (taxEightGlCode != null)
        {
            setTaxEightGlCode(taxEightGlCode);
        }
        String taxNineDesc = (String) attributes.get("taxNineDesc");
        if (taxNineDesc != null)
        {
            setTaxNineDesc(taxNineDesc);
        }
        Float taxNineRate = (Float) attributes.get("taxNineRate");
        if (taxNineRate != null)
        {
            setTaxNineRate(taxNineRate);
        }
        Boolean taxNineApplyState = (Boolean) attributes.get("taxNineApplyState");
        if (taxNineApplyState != null)
        {
            setTaxNineApplyState(taxNineApplyState);
        }
        Integer taxNineGlCode = (Integer) attributes.get("taxNineGlCode");
        if (taxNineGlCode != null)
        {
            setTaxNineGlCode(taxNineGlCode);
        }
        String taxTenDesc = (String) attributes.get("taxTenDesc");
        if (taxTenDesc != null)
        {
            setTaxTenDesc(taxTenDesc);
        }
        Float taxTenRate = (Float) attributes.get("taxTenRate");
        if (taxTenRate != null)
        {
            setTaxTenRate(taxTenRate);
        }
        Boolean taxTenApplyState = (Boolean) attributes.get("taxTenApplyState");
        if (taxTenApplyState != null)
        {
            setTaxTenApplyState(taxTenApplyState);
        }
        Integer taxTenGlCode = (Integer) attributes.get("taxTenGlCode");
        if (taxTenGlCode != null)
        {
            setTaxTenGlCode(taxTenGlCode);
        }
    }


    /**
     * Returns the company ID of this tax types extended.
     *
     * @return the company ID of this tax types extended
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this tax types extended.
     *
     * @return the primary key of this tax types extended
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tax eight apply state of this tax types extended.
     *
     * @return the tax eight apply state of this tax types extended
     */
    @Override
    public boolean getTaxEightApplyState()
    {
        return model.getTaxEightApplyState();
    }


    /**
     * Returns the tax eight desc of this tax types extended.
     *
     * @return the tax eight desc of this tax types extended
     */
    @Override
    public String getTaxEightDesc()
    {
        return model.getTaxEightDesc();
    }


    /**
     * Returns the tax eight gl code of this tax types extended.
     *
     * @return the tax eight gl code of this tax types extended
     */
    @Override
    public int getTaxEightGlCode()
    {
        return model.getTaxEightGlCode();
    }


    /**
     * Returns the tax eight rate of this tax types extended.
     *
     * @return the tax eight rate of this tax types extended
     */
    @Override
    public float getTaxEightRate()
    {
        return model.getTaxEightRate();
    }


    /**
     * Returns the tax five apply state of this tax types extended.
     *
     * @return the tax five apply state of this tax types extended
     */
    @Override
    public boolean getTaxFiveApplyState()
    {
        return model.getTaxFiveApplyState();
    }


    /**
     * Returns the tax five desc of this tax types extended.
     *
     * @return the tax five desc of this tax types extended
     */
    @Override
    public String getTaxFiveDesc()
    {
        return model.getTaxFiveDesc();
    }


    /**
     * Returns the tax five gl code of this tax types extended.
     *
     * @return the tax five gl code of this tax types extended
     */
    @Override
    public int getTaxFiveGlCode()
    {
        return model.getTaxFiveGlCode();
    }


    /**
     * Returns the tax five rate of this tax types extended.
     *
     * @return the tax five rate of this tax types extended
     */
    @Override
    public float getTaxFiveRate()
    {
        return model.getTaxFiveRate();
    }


    /**
     * Returns the tax four apply state of this tax types extended.
     *
     * @return the tax four apply state of this tax types extended
     */
    @Override
    public boolean getTaxFourApplyState()
    {
        return model.getTaxFourApplyState();
    }


    /**
     * Returns the tax four desc of this tax types extended.
     *
     * @return the tax four desc of this tax types extended
     */
    @Override
    public String getTaxFourDesc()
    {
        return model.getTaxFourDesc();
    }


    /**
     * Returns the tax four gl code of this tax types extended.
     *
     * @return the tax four gl code of this tax types extended
     */
    @Override
    public int getTaxFourGlCode()
    {
        return model.getTaxFourGlCode();
    }


    /**
     * Returns the tax four rate of this tax types extended.
     *
     * @return the tax four rate of this tax types extended
     */
    @Override
    public float getTaxFourRate()
    {
        return model.getTaxFourRate();
    }


    /**
     * Returns the tax nine apply state of this tax types extended.
     *
     * @return the tax nine apply state of this tax types extended
     */
    @Override
    public boolean getTaxNineApplyState()
    {
        return model.getTaxNineApplyState();
    }


    /**
     * Returns the tax nine desc of this tax types extended.
     *
     * @return the tax nine desc of this tax types extended
     */
    @Override
    public String getTaxNineDesc()
    {
        return model.getTaxNineDesc();
    }


    /**
     * Returns the tax nine gl code of this tax types extended.
     *
     * @return the tax nine gl code of this tax types extended
     */
    @Override
    public int getTaxNineGlCode()
    {
        return model.getTaxNineGlCode();
    }


    /**
     * Returns the tax nine rate of this tax types extended.
     *
     * @return the tax nine rate of this tax types extended
     */
    @Override
    public float getTaxNineRate()
    {
        return model.getTaxNineRate();
    }


    /**
     * Returns the tax seven apply state of this tax types extended.
     *
     * @return the tax seven apply state of this tax types extended
     */
    @Override
    public boolean getTaxSevenApplyState()
    {
        return model.getTaxSevenApplyState();
    }


    /**
     * Returns the tax seven desc of this tax types extended.
     *
     * @return the tax seven desc of this tax types extended
     */
    @Override
    public String getTaxSevenDesc()
    {
        return model.getTaxSevenDesc();
    }


    /**
     * Returns the tax seven gl code of this tax types extended.
     *
     * @return the tax seven gl code of this tax types extended
     */
    @Override
    public int getTaxSevenGlCode()
    {
        return model.getTaxSevenGlCode();
    }


    /**
     * Returns the tax seven rate of this tax types extended.
     *
     * @return the tax seven rate of this tax types extended
     */
    @Override
    public float getTaxSevenRate()
    {
        return model.getTaxSevenRate();
    }


    /**
     * Returns the tax six apply state of this tax types extended.
     *
     * @return the tax six apply state of this tax types extended
     */
    @Override
    public boolean getTaxSixApplyState()
    {
        return model.getTaxSixApplyState();
    }


    /**
     * Returns the tax six desc of this tax types extended.
     *
     * @return the tax six desc of this tax types extended
     */
    @Override
    public String getTaxSixDesc()
    {
        return model.getTaxSixDesc();
    }


    /**
     * Returns the tax six gl code of this tax types extended.
     *
     * @return the tax six gl code of this tax types extended
     */
    @Override
    public int getTaxSixGlCode()
    {
        return model.getTaxSixGlCode();
    }


    /**
     * Returns the tax six rate of this tax types extended.
     *
     * @return the tax six rate of this tax types extended
     */
    @Override
    public float getTaxSixRate()
    {
        return model.getTaxSixRate();
    }


    /**
     * Returns the tax ten apply state of this tax types extended.
     *
     * @return the tax ten apply state of this tax types extended
     */
    @Override
    public boolean getTaxTenApplyState()
    {
        return model.getTaxTenApplyState();
    }


    /**
     * Returns the tax ten desc of this tax types extended.
     *
     * @return the tax ten desc of this tax types extended
     */
    @Override
    public String getTaxTenDesc()
    {
        return model.getTaxTenDesc();
    }


    /**
     * Returns the tax ten gl code of this tax types extended.
     *
     * @return the tax ten gl code of this tax types extended
     */
    @Override
    public int getTaxTenGlCode()
    {
        return model.getTaxTenGlCode();
    }


    /**
     * Returns the tax ten rate of this tax types extended.
     *
     * @return the tax ten rate of this tax types extended
     */
    @Override
    public float getTaxTenRate()
    {
        return model.getTaxTenRate();
    }


    /**
     * Returns the tax type extended index of this tax types extended.
     *
     * @return the tax type extended index of this tax types extended
     */
    @Override
    public long getTaxTypeExtendedIndex()
    {
        return model.getTaxTypeExtendedIndex();
    }


    /**
     * Returns the tax type index of this tax types extended.
     *
     * @return the tax type index of this tax types extended
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax eight apply state.
     *
     * @return <code>true</code> if this tax types extended is tax eight apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxEightApplyState()
    {
        return model.isTaxEightApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax five apply state.
     *
     * @return <code>true</code> if this tax types extended is tax five apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxFiveApplyState()
    {
        return model.isTaxFiveApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax four apply state.
     *
     * @return <code>true</code> if this tax types extended is tax four apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxFourApplyState()
    {
        return model.isTaxFourApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax nine apply state.
     *
     * @return <code>true</code> if this tax types extended is tax nine apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxNineApplyState()
    {
        return model.isTaxNineApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax seven apply state.
     *
     * @return <code>true</code> if this tax types extended is tax seven apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxSevenApplyState()
    {
        return model.isTaxSevenApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax six apply state.
     *
     * @return <code>true</code> if this tax types extended is tax six apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxSixApplyState()
    {
        return model.isTaxSixApplyState();
    }


    /**
     * Returns <code>true</code> if this tax types extended is tax ten apply state.
     *
     * @return <code>true</code> if this tax types extended is tax ten apply state;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTaxTenApplyState()
    {
        return model.isTaxTenApplyState();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tax types extended.
     *
     * @param companyId the company ID of this tax types extended
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this tax types extended.
     *
     * @param primaryKey the primary key of this tax types extended
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this tax types extended is tax eight apply state.
     *
     * @param taxEightApplyState the tax eight apply state of this tax types extended
     */
    @Override
    public void setTaxEightApplyState(boolean taxEightApplyState)
    {
        model.setTaxEightApplyState(taxEightApplyState);
    }


    /**
     * Sets the tax eight desc of this tax types extended.
     *
     * @param taxEightDesc the tax eight desc of this tax types extended
     */
    @Override
    public void setTaxEightDesc(String taxEightDesc)
    {
        model.setTaxEightDesc(taxEightDesc);
    }


    /**
     * Sets the tax eight gl code of this tax types extended.
     *
     * @param taxEightGlCode the tax eight gl code of this tax types extended
     */
    @Override
    public void setTaxEightGlCode(int taxEightGlCode)
    {
        model.setTaxEightGlCode(taxEightGlCode);
    }


    /**
     * Sets the tax eight rate of this tax types extended.
     *
     * @param taxEightRate the tax eight rate of this tax types extended
     */
    @Override
    public void setTaxEightRate(float taxEightRate)
    {
        model.setTaxEightRate(taxEightRate);
    }


    /**
     * Sets whether this tax types extended is tax five apply state.
     *
     * @param taxFiveApplyState the tax five apply state of this tax types extended
     */
    @Override
    public void setTaxFiveApplyState(boolean taxFiveApplyState)
    {
        model.setTaxFiveApplyState(taxFiveApplyState);
    }


    /**
     * Sets the tax five desc of this tax types extended.
     *
     * @param taxFiveDesc the tax five desc of this tax types extended
     */
    @Override
    public void setTaxFiveDesc(String taxFiveDesc)
    {
        model.setTaxFiveDesc(taxFiveDesc);
    }


    /**
     * Sets the tax five gl code of this tax types extended.
     *
     * @param taxFiveGlCode the tax five gl code of this tax types extended
     */
    @Override
    public void setTaxFiveGlCode(int taxFiveGlCode)
    {
        model.setTaxFiveGlCode(taxFiveGlCode);
    }


    /**
     * Sets the tax five rate of this tax types extended.
     *
     * @param taxFiveRate the tax five rate of this tax types extended
     */
    @Override
    public void setTaxFiveRate(float taxFiveRate)
    {
        model.setTaxFiveRate(taxFiveRate);
    }


    /**
     * Sets whether this tax types extended is tax four apply state.
     *
     * @param taxFourApplyState the tax four apply state of this tax types extended
     */
    @Override
    public void setTaxFourApplyState(boolean taxFourApplyState)
    {
        model.setTaxFourApplyState(taxFourApplyState);
    }


    /**
     * Sets the tax four desc of this tax types extended.
     *
     * @param taxFourDesc the tax four desc of this tax types extended
     */
    @Override
    public void setTaxFourDesc(String taxFourDesc)
    {
        model.setTaxFourDesc(taxFourDesc);
    }


    /**
     * Sets the tax four gl code of this tax types extended.
     *
     * @param taxFourGlCode the tax four gl code of this tax types extended
     */
    @Override
    public void setTaxFourGlCode(int taxFourGlCode)
    {
        model.setTaxFourGlCode(taxFourGlCode);
    }


    /**
     * Sets the tax four rate of this tax types extended.
     *
     * @param taxFourRate the tax four rate of this tax types extended
     */
    @Override
    public void setTaxFourRate(float taxFourRate)
    {
        model.setTaxFourRate(taxFourRate);
    }


    /**
     * Sets whether this tax types extended is tax nine apply state.
     *
     * @param taxNineApplyState the tax nine apply state of this tax types extended
     */
    @Override
    public void setTaxNineApplyState(boolean taxNineApplyState)
    {
        model.setTaxNineApplyState(taxNineApplyState);
    }


    /**
     * Sets the tax nine desc of this tax types extended.
     *
     * @param taxNineDesc the tax nine desc of this tax types extended
     */
    @Override
    public void setTaxNineDesc(String taxNineDesc)
    {
        model.setTaxNineDesc(taxNineDesc);
    }


    /**
     * Sets the tax nine gl code of this tax types extended.
     *
     * @param taxNineGlCode the tax nine gl code of this tax types extended
     */
    @Override
    public void setTaxNineGlCode(int taxNineGlCode)
    {
        model.setTaxNineGlCode(taxNineGlCode);
    }


    /**
     * Sets the tax nine rate of this tax types extended.
     *
     * @param taxNineRate the tax nine rate of this tax types extended
     */
    @Override
    public void setTaxNineRate(float taxNineRate)
    {
        model.setTaxNineRate(taxNineRate);
    }


    /**
     * Sets whether this tax types extended is tax seven apply state.
     *
     * @param taxSevenApplyState the tax seven apply state of this tax types extended
     */
    @Override
    public void setTaxSevenApplyState(boolean taxSevenApplyState)
    {
        model.setTaxSevenApplyState(taxSevenApplyState);
    }


    /**
     * Sets the tax seven desc of this tax types extended.
     *
     * @param taxSevenDesc the tax seven desc of this tax types extended
     */
    @Override
    public void setTaxSevenDesc(String taxSevenDesc)
    {
        model.setTaxSevenDesc(taxSevenDesc);
    }


    /**
     * Sets the tax seven gl code of this tax types extended.
     *
     * @param taxSevenGlCode the tax seven gl code of this tax types extended
     */
    @Override
    public void setTaxSevenGlCode(int taxSevenGlCode)
    {
        model.setTaxSevenGlCode(taxSevenGlCode);
    }


    /**
     * Sets the tax seven rate of this tax types extended.
     *
     * @param taxSevenRate the tax seven rate of this tax types extended
     */
    @Override
    public void setTaxSevenRate(float taxSevenRate)
    {
        model.setTaxSevenRate(taxSevenRate);
    }


    /**
     * Sets whether this tax types extended is tax six apply state.
     *
     * @param taxSixApplyState the tax six apply state of this tax types extended
     */
    @Override
    public void setTaxSixApplyState(boolean taxSixApplyState)
    {
        model.setTaxSixApplyState(taxSixApplyState);
    }


    /**
     * Sets the tax six desc of this tax types extended.
     *
     * @param taxSixDesc the tax six desc of this tax types extended
     */
    @Override
    public void setTaxSixDesc(String taxSixDesc)
    {
        model.setTaxSixDesc(taxSixDesc);
    }


    /**
     * Sets the tax six gl code of this tax types extended.
     *
     * @param taxSixGlCode the tax six gl code of this tax types extended
     */
    @Override
    public void setTaxSixGlCode(int taxSixGlCode)
    {
        model.setTaxSixGlCode(taxSixGlCode);
    }


    /**
     * Sets the tax six rate of this tax types extended.
     *
     * @param taxSixRate the tax six rate of this tax types extended
     */
    @Override
    public void setTaxSixRate(float taxSixRate)
    {
        model.setTaxSixRate(taxSixRate);
    }


    /**
     * Sets whether this tax types extended is tax ten apply state.
     *
     * @param taxTenApplyState the tax ten apply state of this tax types extended
     */
    @Override
    public void setTaxTenApplyState(boolean taxTenApplyState)
    {
        model.setTaxTenApplyState(taxTenApplyState);
    }


    /**
     * Sets the tax ten desc of this tax types extended.
     *
     * @param taxTenDesc the tax ten desc of this tax types extended
     */
    @Override
    public void setTaxTenDesc(String taxTenDesc)
    {
        model.setTaxTenDesc(taxTenDesc);
    }


    /**
     * Sets the tax ten gl code of this tax types extended.
     *
     * @param taxTenGlCode the tax ten gl code of this tax types extended
     */
    @Override
    public void setTaxTenGlCode(int taxTenGlCode)
    {
        model.setTaxTenGlCode(taxTenGlCode);
    }


    /**
     * Sets the tax ten rate of this tax types extended.
     *
     * @param taxTenRate the tax ten rate of this tax types extended
     */
    @Override
    public void setTaxTenRate(float taxTenRate)
    {
        model.setTaxTenRate(taxTenRate);
    }


    /**
     * Sets the tax type extended index of this tax types extended.
     *
     * @param taxTypeExtendedIndex the tax type extended index of this tax types extended
     */
    @Override
    public void setTaxTypeExtendedIndex(long taxTypeExtendedIndex)
    {
        model.setTaxTypeExtendedIndex(taxTypeExtendedIndex);
    }


    /**
     * Sets the tax type index of this tax types extended.
     *
     * @param taxTypeIndex the tax type index of this tax types extended
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    @Override
    protected TaxTypesExtendedWrapper wrap(TaxTypesExtended taxTypesExtended)
    {
        return new TaxTypesExtendedWrapper(taxTypesExtended);
    }
}