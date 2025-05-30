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
package com.alepo.se.crm.tt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TroubleTicketCategory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategory
 * @generated
 */
public class TroubleTicketCategoryWrapper extends BaseModelWrapper<TroubleTicketCategory>
        implements
            ModelWrapper<TroubleTicketCategory>,
            TroubleTicketCategory
{

    public TroubleTicketCategoryWrapper(TroubleTicketCategory troubleTicketCategory)
    {
        super(troubleTicketCategory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ttCategoryIndex", getTtCategoryIndex());
        attributes.put("ttType", getTtType());
        attributes.put("ttCategoryName", getTtCategoryName());
        attributes.put("ttCategoryDescription", getTtCategoryDescription());
        attributes.put("ttApplicableFor", getTtApplicableFor());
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
        Long ttCategoryIndex = (Long) attributes.get("ttCategoryIndex");
        if (ttCategoryIndex != null)
        {
            setTtCategoryIndex(ttCategoryIndex);
        }
        String ttType = (String) attributes.get("ttType");
        if (ttType != null)
        {
            setTtType(ttType);
        }
        String ttCategoryName = (String) attributes.get("ttCategoryName");
        if (ttCategoryName != null)
        {
            setTtCategoryName(ttCategoryName);
        }
        String ttCategoryDescription = (String) attributes.get("ttCategoryDescription");
        if (ttCategoryDescription != null)
        {
            setTtCategoryDescription(ttCategoryDescription);
        }
        String ttApplicableFor = (String) attributes.get("ttApplicableFor");
        if (ttApplicableFor != null)
        {
            setTtApplicableFor(ttApplicableFor);
        }
    }


    /**
     * Returns the company ID of this trouble ticket category.
     *
     * @return the company ID of this trouble ticket category
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this trouble ticket category.
     *
     * @return the primary key of this trouble ticket category
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tt applicable for of this trouble ticket category.
     *
     * @return the tt applicable for of this trouble ticket category
     */
    @Override
    public String getTtApplicableFor()
    {
        return model.getTtApplicableFor();
    }


    /**
     * Returns the tt category description of this trouble ticket category.
     *
     * @return the tt category description of this trouble ticket category
     */
    @Override
    public String getTtCategoryDescription()
    {
        return model.getTtCategoryDescription();
    }


    /**
     * Returns the tt category index of this trouble ticket category.
     *
     * @return the tt category index of this trouble ticket category
     */
    @Override
    public long getTtCategoryIndex()
    {
        return model.getTtCategoryIndex();
    }


    /**
     * Returns the tt category name of this trouble ticket category.
     *
     * @return the tt category name of this trouble ticket category
     */
    @Override
    public String getTtCategoryName()
    {
        return model.getTtCategoryName();
    }


    /**
     * Returns the tt type of this trouble ticket category.
     *
     * @return the tt type of this trouble ticket category
     */
    @Override
    public String getTtType()
    {
        return model.getTtType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this trouble ticket category.
     *
     * @param companyId the company ID of this trouble ticket category
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this trouble ticket category.
     *
     * @param primaryKey the primary key of this trouble ticket category
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tt applicable for of this trouble ticket category.
     *
     * @param ttApplicableFor the tt applicable for of this trouble ticket category
     */
    @Override
    public void setTtApplicableFor(String ttApplicableFor)
    {
        model.setTtApplicableFor(ttApplicableFor);
    }


    /**
     * Sets the tt category description of this trouble ticket category.
     *
     * @param ttCategoryDescription the tt category description of this trouble ticket
     *            category
     */
    @Override
    public void setTtCategoryDescription(String ttCategoryDescription)
    {
        model.setTtCategoryDescription(ttCategoryDescription);
    }


    /**
     * Sets the tt category index of this trouble ticket category.
     *
     * @param ttCategoryIndex the tt category index of this trouble ticket category
     */
    @Override
    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        model.setTtCategoryIndex(ttCategoryIndex);
    }


    /**
     * Sets the tt category name of this trouble ticket category.
     *
     * @param ttCategoryName the tt category name of this trouble ticket category
     */
    @Override
    public void setTtCategoryName(String ttCategoryName)
    {
        model.setTtCategoryName(ttCategoryName);
    }


    /**
     * Sets the tt type of this trouble ticket category.
     *
     * @param ttType the tt type of this trouble ticket category
     */
    @Override
    public void setTtType(String ttType)
    {
        model.setTtType(ttType);
    }


    @Override
    protected TroubleTicketCategoryWrapper wrap(TroubleTicketCategory troubleTicketCategory)
    {
        return new TroubleTicketCategoryWrapper(troubleTicketCategory);
    }
}