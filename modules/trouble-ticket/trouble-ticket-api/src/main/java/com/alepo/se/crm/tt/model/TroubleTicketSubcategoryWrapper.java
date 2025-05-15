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
 * This class is a wrapper for {@link TroubleTicketSubcategory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketSubcategory
 * @generated
 */
public class TroubleTicketSubcategoryWrapper extends BaseModelWrapper<TroubleTicketSubcategory>
        implements
            ModelWrapper<TroubleTicketSubcategory>,
            TroubleTicketSubcategory
{

    public TroubleTicketSubcategoryWrapper(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        super(troubleTicketSubcategory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ttSubcategoryIndex", getTtSubcategoryIndex());
        attributes.put("ttSubcategoryName", getTtSubcategoryName());
        attributes.put("ttSubcategoryDescription", getTtSubcategoryDescription());
        attributes.put("ttSubcategoryPriority", getTtSubcategoryPriority());
        attributes.put("ttSubcategorySeverity", getTtSubcategorySeverity());
        attributes.put("estimatedHoursToClose", getEstimatedHoursToClose());
        attributes.put("ttCategoryIndex", getTtCategoryIndex());
        attributes.put("availableFor", getAvailableFor());
        attributes.put("additionalDetails", getAdditionalDetails());
        attributes.put("assignToAffiliate", isAssignToAffiliate());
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
        Long ttSubcategoryIndex = (Long) attributes.get("ttSubcategoryIndex");
        if (ttSubcategoryIndex != null)
        {
            setTtSubcategoryIndex(ttSubcategoryIndex);
        }
        String ttSubcategoryName = (String) attributes.get("ttSubcategoryName");
        if (ttSubcategoryName != null)
        {
            setTtSubcategoryName(ttSubcategoryName);
        }
        String ttSubcategoryDescription = (String) attributes.get("ttSubcategoryDescription");
        if (ttSubcategoryDescription != null)
        {
            setTtSubcategoryDescription(ttSubcategoryDescription);
        }
        String ttSubcategoryPriority = (String) attributes.get("ttSubcategoryPriority");
        if (ttSubcategoryPriority != null)
        {
            setTtSubcategoryPriority(ttSubcategoryPriority);
        }
        String ttSubcategorySeverity = (String) attributes.get("ttSubcategorySeverity");
        if (ttSubcategorySeverity != null)
        {
            setTtSubcategorySeverity(ttSubcategorySeverity);
        }
        Integer estimatedHoursToClose = (Integer) attributes.get("estimatedHoursToClose");
        if (estimatedHoursToClose != null)
        {
            setEstimatedHoursToClose(estimatedHoursToClose);
        }
        Long ttCategoryIndex = (Long) attributes.get("ttCategoryIndex");
        if (ttCategoryIndex != null)
        {
            setTtCategoryIndex(ttCategoryIndex);
        }
        String availableFor = (String) attributes.get("availableFor");
        if (availableFor != null)
        {
            setAvailableFor(availableFor);
        }
        String additionalDetails = (String) attributes.get("additionalDetails");
        if (additionalDetails != null)
        {
            setAdditionalDetails(additionalDetails);
        }
        Boolean assignToAffiliate = (Boolean) attributes.get("assignToAffiliate");
        if (assignToAffiliate != null)
        {
            setAssignToAffiliate(assignToAffiliate);
        }
        String ttApplicableFor = (String) attributes.get("ttApplicableFor");
        if (ttApplicableFor != null)
        {
            setTtApplicableFor(ttApplicableFor);
        }
    }


    /**
     * Returns the additional details of this trouble ticket subcategory.
     *
     * @return the additional details of this trouble ticket subcategory
     */
    @Override
    public String getAdditionalDetails()
    {
        return model.getAdditionalDetails();
    }


    /**
     * Returns the assign to affiliate of this trouble ticket subcategory.
     *
     * @return the assign to affiliate of this trouble ticket subcategory
     */
    @Override
    public boolean getAssignToAffiliate()
    {
        return model.getAssignToAffiliate();
    }


    /**
     * Returns the available for of this trouble ticket subcategory.
     *
     * @return the available for of this trouble ticket subcategory
     */
    @Override
    public String getAvailableFor()
    {
        return model.getAvailableFor();
    }


    /**
     * Returns the company ID of this trouble ticket subcategory.
     *
     * @return the company ID of this trouble ticket subcategory
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the estimated hours to close of this trouble ticket subcategory.
     *
     * @return the estimated hours to close of this trouble ticket subcategory
     */
    @Override
    public int getEstimatedHoursToClose()
    {
        return model.getEstimatedHoursToClose();
    }


    /**
     * Returns the primary key of this trouble ticket subcategory.
     *
     * @return the primary key of this trouble ticket subcategory
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tt applicable for of this trouble ticket subcategory.
     *
     * @return the tt applicable for of this trouble ticket subcategory
     */
    @Override
    public String getTtApplicableFor()
    {
        return model.getTtApplicableFor();
    }


    /**
     * Returns the tt category index of this trouble ticket subcategory.
     *
     * @return the tt category index of this trouble ticket subcategory
     */
    @Override
    public long getTtCategoryIndex()
    {
        return model.getTtCategoryIndex();
    }


    /**
     * Returns the tt subcategory description of this trouble ticket subcategory.
     *
     * @return the tt subcategory description of this trouble ticket subcategory
     */
    @Override
    public String getTtSubcategoryDescription()
    {
        return model.getTtSubcategoryDescription();
    }


    /**
     * Returns the tt subcategory index of this trouble ticket subcategory.
     *
     * @return the tt subcategory index of this trouble ticket subcategory
     */
    @Override
    public long getTtSubcategoryIndex()
    {
        return model.getTtSubcategoryIndex();
    }


    /**
     * Returns the tt subcategory name of this trouble ticket subcategory.
     *
     * @return the tt subcategory name of this trouble ticket subcategory
     */
    @Override
    public String getTtSubcategoryName()
    {
        return model.getTtSubcategoryName();
    }


    /**
     * Returns the tt subcategory priority of this trouble ticket subcategory.
     *
     * @return the tt subcategory priority of this trouble ticket subcategory
     */
    @Override
    public String getTtSubcategoryPriority()
    {
        return model.getTtSubcategoryPriority();
    }


    /**
     * Returns the tt subcategory severity of this trouble ticket subcategory.
     *
     * @return the tt subcategory severity of this trouble ticket subcategory
     */
    @Override
    public String getTtSubcategorySeverity()
    {
        return model.getTtSubcategorySeverity();
    }


    /**
     * Returns <code>true</code> if this trouble ticket subcategory is assign to
     * affiliate.
     *
     * @return <code>true</code> if this trouble ticket subcategory is assign to
     *         affiliate; <code>false</code> otherwise
     */
    @Override
    public boolean isAssignToAffiliate()
    {
        return model.isAssignToAffiliate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the additional details of this trouble ticket subcategory.
     *
     * @param additionalDetails the additional details of this trouble ticket subcategory
     */
    @Override
    public void setAdditionalDetails(String additionalDetails)
    {
        model.setAdditionalDetails(additionalDetails);
    }


    /**
     * Sets whether this trouble ticket subcategory is assign to affiliate.
     *
     * @param assignToAffiliate the assign to affiliate of this trouble ticket subcategory
     */
    @Override
    public void setAssignToAffiliate(boolean assignToAffiliate)
    {
        model.setAssignToAffiliate(assignToAffiliate);
    }


    /**
     * Sets the available for of this trouble ticket subcategory.
     *
     * @param availableFor the available for of this trouble ticket subcategory
     */
    @Override
    public void setAvailableFor(String availableFor)
    {
        model.setAvailableFor(availableFor);
    }


    /**
     * Sets the company ID of this trouble ticket subcategory.
     *
     * @param companyId the company ID of this trouble ticket subcategory
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the estimated hours to close of this trouble ticket subcategory.
     *
     * @param estimatedHoursToClose the estimated hours to close of this trouble ticket
     *            subcategory
     */
    @Override
    public void setEstimatedHoursToClose(int estimatedHoursToClose)
    {
        model.setEstimatedHoursToClose(estimatedHoursToClose);
    }


    /**
     * Sets the primary key of this trouble ticket subcategory.
     *
     * @param primaryKey the primary key of this trouble ticket subcategory
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tt applicable for of this trouble ticket subcategory.
     *
     * @param ttApplicableFor the tt applicable for of this trouble ticket subcategory
     */
    @Override
    public void setTtApplicableFor(String ttApplicableFor)
    {
        model.setTtApplicableFor(ttApplicableFor);
    }


    /**
     * Sets the tt category index of this trouble ticket subcategory.
     *
     * @param ttCategoryIndex the tt category index of this trouble ticket subcategory
     */
    @Override
    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        model.setTtCategoryIndex(ttCategoryIndex);
    }


    /**
     * Sets the tt subcategory description of this trouble ticket subcategory.
     *
     * @param ttSubcategoryDescription the tt subcategory description of this trouble
     *            ticket subcategory
     */
    @Override
    public void setTtSubcategoryDescription(String ttSubcategoryDescription)
    {
        model.setTtSubcategoryDescription(ttSubcategoryDescription);
    }


    /**
     * Sets the tt subcategory index of this trouble ticket subcategory.
     *
     * @param ttSubcategoryIndex the tt subcategory index of this trouble ticket
     *            subcategory
     */
    @Override
    public void setTtSubcategoryIndex(long ttSubcategoryIndex)
    {
        model.setTtSubcategoryIndex(ttSubcategoryIndex);
    }


    /**
     * Sets the tt subcategory name of this trouble ticket subcategory.
     *
     * @param ttSubcategoryName the tt subcategory name of this trouble ticket subcategory
     */
    @Override
    public void setTtSubcategoryName(String ttSubcategoryName)
    {
        model.setTtSubcategoryName(ttSubcategoryName);
    }


    /**
     * Sets the tt subcategory priority of this trouble ticket subcategory.
     *
     * @param ttSubcategoryPriority the tt subcategory priority of this trouble ticket
     *            subcategory
     */
    @Override
    public void setTtSubcategoryPriority(String ttSubcategoryPriority)
    {
        model.setTtSubcategoryPriority(ttSubcategoryPriority);
    }


    /**
     * Sets the tt subcategory severity of this trouble ticket subcategory.
     *
     * @param ttSubcategorySeverity the tt subcategory severity of this trouble ticket
     *            subcategory
     */
    @Override
    public void setTtSubcategorySeverity(String ttSubcategorySeverity)
    {
        model.setTtSubcategorySeverity(ttSubcategorySeverity);
    }


    @Override
    protected TroubleTicketSubcategoryWrapper wrap(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return new TroubleTicketSubcategoryWrapper(troubleTicketSubcategory);
    }
}