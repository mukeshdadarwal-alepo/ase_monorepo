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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AffiliateHierarchy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchy
 * @generated
 */
public class AffiliateHierarchyWrapper extends BaseModelWrapper<AffiliateHierarchy> implements AffiliateHierarchy, ModelWrapper<AffiliateHierarchy>
{

    public AffiliateHierarchyWrapper(AffiliateHierarchy affiliateHierarchy)
    {
        super(affiliateHierarchy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("affiliateName", getAffiliateName());
        attributes.put("parentAffiliateIndex", getParentAffiliateIndex());
        attributes.put("rootParent", getRootParent());
        attributes.put("isRoot", getIsRoot());
        attributes.put("noOfChildAllowed", getNoOfChildAllowed());
        attributes.put("level", getLevel());
        attributes.put("childHierarchyData", getChildHierarchyData());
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
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String affiliateName = (String) attributes.get("affiliateName");
        if (affiliateName != null)
        {
            setAffiliateName(affiliateName);
        }
        Long parentAffiliateIndex = (Long) attributes.get("parentAffiliateIndex");
        if (parentAffiliateIndex != null)
        {
            setParentAffiliateIndex(parentAffiliateIndex);
        }
        Long rootParent = (Long) attributes.get("rootParent");
        if (rootParent != null)
        {
            setRootParent(rootParent);
        }
        Boolean isRoot = (Boolean) attributes.get("isRoot");
        if (isRoot != null)
        {
            setIsRoot(isRoot);
        }
        Integer noOfChildAllowed = (Integer) attributes.get("noOfChildAllowed");
        if (noOfChildAllowed != null)
        {
            setNoOfChildAllowed(noOfChildAllowed);
        }
        Integer level = (Integer) attributes.get("level");
        if (level != null)
        {
            setLevel(level);
        }
        String childHierarchyData = (String) attributes.get("childHierarchyData");
        if (childHierarchyData != null)
        {
            setChildHierarchyData(childHierarchyData);
        }
    }


    /**
     * Returns the affiliate index of this affiliate hierarchy.
     *
     * @return the affiliate index of this affiliate hierarchy
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the affiliate name of this affiliate hierarchy.
     *
     * @return the affiliate name of this affiliate hierarchy
     */
    @Override
    public String getAffiliateName()
    {
        return model.getAffiliateName();
    }


    /**
     * Returns the child hierarchy data of this affiliate hierarchy.
     *
     * @return the child hierarchy data of this affiliate hierarchy
     */
    @Override
    public String getChildHierarchyData()
    {
        return model.getChildHierarchyData();
    }


    /**
     * Returns the company ID of this affiliate hierarchy.
     *
     * @return the company ID of this affiliate hierarchy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is root of this affiliate hierarchy.
     *
     * @return the is root of this affiliate hierarchy
     */
    @Override
    public Boolean getIsRoot()
    {
        return model.getIsRoot();
    }


    /**
     * Returns the level of this affiliate hierarchy.
     *
     * @return the level of this affiliate hierarchy
     */
    @Override
    public int getLevel()
    {
        return model.getLevel();
    }


    /**
     * Returns the no of child allowed of this affiliate hierarchy.
     *
     * @return the no of child allowed of this affiliate hierarchy
     */
    @Override
    public int getNoOfChildAllowed()
    {
        return model.getNoOfChildAllowed();
    }


    /**
     * Returns the parent affiliate index of this affiliate hierarchy.
     *
     * @return the parent affiliate index of this affiliate hierarchy
     */
    @Override
    public Long getParentAffiliateIndex()
    {
        return model.getParentAffiliateIndex();
    }


    /**
     * Returns the primary key of this affiliate hierarchy.
     *
     * @return the primary key of this affiliate hierarchy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the root parent of this affiliate hierarchy.
     *
     * @return the root parent of this affiliate hierarchy
     */
    @Override
    public Long getRootParent()
    {
        return model.getRootParent();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this affiliate hierarchy.
     *
     * @param affiliateIndex the affiliate index of this affiliate hierarchy
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the affiliate name of this affiliate hierarchy.
     *
     * @param affiliateName the affiliate name of this affiliate hierarchy
     */
    @Override
    public void setAffiliateName(String affiliateName)
    {
        model.setAffiliateName(affiliateName);
    }


    /**
     * Sets the child hierarchy data of this affiliate hierarchy.
     *
     * @param childHierarchyData the child hierarchy data of this affiliate hierarchy
     */
    @Override
    public void setChildHierarchyData(String childHierarchyData)
    {
        model.setChildHierarchyData(childHierarchyData);
    }


    /**
     * Sets the company ID of this affiliate hierarchy.
     *
     * @param companyId the company ID of this affiliate hierarchy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the is root of this affiliate hierarchy.
     *
     * @param isRoot the is root of this affiliate hierarchy
     */
    @Override
    public void setIsRoot(Boolean isRoot)
    {
        model.setIsRoot(isRoot);
    }


    /**
     * Sets the level of this affiliate hierarchy.
     *
     * @param level the level of this affiliate hierarchy
     */
    @Override
    public void setLevel(int level)
    {
        model.setLevel(level);
    }


    /**
     * Sets the no of child allowed of this affiliate hierarchy.
     *
     * @param noOfChildAllowed the no of child allowed of this affiliate hierarchy
     */
    @Override
    public void setNoOfChildAllowed(int noOfChildAllowed)
    {
        model.setNoOfChildAllowed(noOfChildAllowed);
    }


    /**
     * Sets the parent affiliate index of this affiliate hierarchy.
     *
     * @param parentAffiliateIndex the parent affiliate index of this affiliate hierarchy
     */
    @Override
    public void setParentAffiliateIndex(Long parentAffiliateIndex)
    {
        model.setParentAffiliateIndex(parentAffiliateIndex);
    }


    /**
     * Sets the primary key of this affiliate hierarchy.
     *
     * @param primaryKey the primary key of this affiliate hierarchy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the root parent of this affiliate hierarchy.
     *
     * @param rootParent the root parent of this affiliate hierarchy
     */
    @Override
    public void setRootParent(Long rootParent)
    {
        model.setRootParent(rootParent);
    }


    @Override
    protected AffiliateHierarchyWrapper wrap(AffiliateHierarchy affiliateHierarchy)
    {
        return new AffiliateHierarchyWrapper(affiliateHierarchy);
    }
}