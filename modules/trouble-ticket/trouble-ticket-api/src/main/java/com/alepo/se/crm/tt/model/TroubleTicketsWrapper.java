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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TroubleTickets}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTickets
 * @generated
 */
public class TroubleTicketsWrapper extends BaseModelWrapper<TroubleTickets> implements ModelWrapper<TroubleTickets>, TroubleTickets
{

    public TroubleTicketsWrapper(TroubleTickets troubleTickets)
    {
        super(troubleTickets);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("troubleTicketIndex", getTroubleTicketIndex());
        attributes.put("troubleTicketType", getTroubleTicketType());
        attributes.put("problemDescription", getProblemDescription());
        attributes.put("resoultionDescription", getResoultionDescription());
        attributes.put("severity", getSeverity());
        attributes.put("raisedFor", getRaisedFor());
        attributes.put("status", getStatus());
        attributes.put("lastStatusUpdateTime", getLastStatusUpdateTime());
        attributes.put("lastModify", getLastModify());
        attributes.put("createDate", getCreateDate());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("ttCategoryIndex", getTtCategoryIndex());
        attributes.put("ticketOwner", getTicketOwner());
        attributes.put("priority", getPriority());
        attributes.put("synopsis", getSynopsis());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("mobile", getMobile());
        attributes.put("masterTicketId", getMasterTicketId());
        attributes.put("isMbr", isIsMbr());
        attributes.put("hierarchyType", getHierarchyType());
        attributes.put("ttSubCategoryIndex", getTtSubCategoryIndex());
        attributes.put("assignedAffiliateIndex", getAssignedAffiliateIndex());
        attributes.put("userGroupIndex", getUserGroupIndex());
        attributes.put("internalComments", getInternalComments());
        attributes.put("externalComments", getExternalComments());
        attributes.put("lastUpdatedFromIP", getLastUpdatedFromIP());
        attributes.put("ticketDueDate", getTicketDueDate());
        attributes.put("ttCloseDate", getTtCloseDate());
        attributes.put("additionalDetails", getAdditionalDetails());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customField6", getCustomField6());
        attributes.put("customField7", getCustomField7());
        attributes.put("customField8", getCustomField8());
        attributes.put("customField9", getCustomField9());
        attributes.put("customField10", getCustomField10());
        attributes.put("customField11", getCustomField11());
        attributes.put("customField12", getCustomField12());
        attributes.put("customField13", getCustomField13());
        attributes.put("customField14", getCustomField14());
        attributes.put("customField15", getCustomField15());
        attributes.put("customField16", getCustomField16());
        attributes.put("customField17", getCustomField17());
        attributes.put("customField18", getCustomField18());
        attributes.put("customField19", getCustomField19());
        attributes.put("customField20", getCustomField20());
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
        Long troubleTicketIndex = (Long) attributes.get("troubleTicketIndex");
        if (troubleTicketIndex != null)
        {
            setTroubleTicketIndex(troubleTicketIndex);
        }
        String troubleTicketType = (String) attributes.get("troubleTicketType");
        if (troubleTicketType != null)
        {
            setTroubleTicketType(troubleTicketType);
        }
        String problemDescription = (String) attributes.get("problemDescription");
        if (problemDescription != null)
        {
            setProblemDescription(problemDescription);
        }
        String resoultionDescription = (String) attributes.get("resoultionDescription");
        if (resoultionDescription != null)
        {
            setResoultionDescription(resoultionDescription);
        }
        String severity = (String) attributes.get("severity");
        if (severity != null)
        {
            setSeverity(severity);
        }
        String raisedFor = (String) attributes.get("raisedFor");
        if (raisedFor != null)
        {
            setRaisedFor(raisedFor);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Date lastStatusUpdateTime = (Date) attributes.get("lastStatusUpdateTime");
        if (lastStatusUpdateTime != null)
        {
            setLastStatusUpdateTime(lastStatusUpdateTime);
        }
        Date lastModify = (Date) attributes.get("lastModify");
        if (lastModify != null)
        {
            setLastModify(lastModify);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        String createdBy = (String) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        Long ttCategoryIndex = (Long) attributes.get("ttCategoryIndex");
        if (ttCategoryIndex != null)
        {
            setTtCategoryIndex(ttCategoryIndex);
        }
        String ticketOwner = (String) attributes.get("ticketOwner");
        if (ticketOwner != null)
        {
            setTicketOwner(ticketOwner);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        String synopsis = (String) attributes.get("synopsis");
        if (synopsis != null)
        {
            setSynopsis(synopsis);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long mobile = (Long) attributes.get("mobile");
        if (mobile != null)
        {
            setMobile(mobile);
        }
        Integer masterTicketId = (Integer) attributes.get("masterTicketId");
        if (masterTicketId != null)
        {
            setMasterTicketId(masterTicketId);
        }
        Boolean isMbr = (Boolean) attributes.get("isMbr");
        if (isMbr != null)
        {
            setIsMbr(isMbr);
        }
        Integer hierarchyType = (Integer) attributes.get("hierarchyType");
        if (hierarchyType != null)
        {
            setHierarchyType(hierarchyType);
        }
        Long ttSubCategoryIndex = (Long) attributes.get("ttSubCategoryIndex");
        if (ttSubCategoryIndex != null)
        {
            setTtSubCategoryIndex(ttSubCategoryIndex);
        }
        Long assignedAffiliateIndex = (Long) attributes.get("assignedAffiliateIndex");
        if (assignedAffiliateIndex != null)
        {
            setAssignedAffiliateIndex(assignedAffiliateIndex);
        }
        Long userGroupIndex = (Long) attributes.get("userGroupIndex");
        if (userGroupIndex != null)
        {
            setUserGroupIndex(userGroupIndex);
        }
        String internalComments = (String) attributes.get("internalComments");
        if (internalComments != null)
        {
            setInternalComments(internalComments);
        }
        String externalComments = (String) attributes.get("externalComments");
        if (externalComments != null)
        {
            setExternalComments(externalComments);
        }
        String lastUpdatedFromIP = (String) attributes.get("lastUpdatedFromIP");
        if (lastUpdatedFromIP != null)
        {
            setLastUpdatedFromIP(lastUpdatedFromIP);
        }
        Date ticketDueDate = (Date) attributes.get("ticketDueDate");
        if (ticketDueDate != null)
        {
            setTicketDueDate(ticketDueDate);
        }
        Date ttCloseDate = (Date) attributes.get("ttCloseDate");
        if (ttCloseDate != null)
        {
            setTtCloseDate(ttCloseDate);
        }
        String additionalDetails = (String) attributes.get("additionalDetails");
        if (additionalDetails != null)
        {
            setAdditionalDetails(additionalDetails);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        String customField6 = (String) attributes.get("customField6");
        if (customField6 != null)
        {
            setCustomField6(customField6);
        }
        String customField7 = (String) attributes.get("customField7");
        if (customField7 != null)
        {
            setCustomField7(customField7);
        }
        String customField8 = (String) attributes.get("customField8");
        if (customField8 != null)
        {
            setCustomField8(customField8);
        }
        String customField9 = (String) attributes.get("customField9");
        if (customField9 != null)
        {
            setCustomField9(customField9);
        }
        String customField10 = (String) attributes.get("customField10");
        if (customField10 != null)
        {
            setCustomField10(customField10);
        }
        String customField11 = (String) attributes.get("customField11");
        if (customField11 != null)
        {
            setCustomField11(customField11);
        }
        String customField12 = (String) attributes.get("customField12");
        if (customField12 != null)
        {
            setCustomField12(customField12);
        }
        String customField13 = (String) attributes.get("customField13");
        if (customField13 != null)
        {
            setCustomField13(customField13);
        }
        String customField14 = (String) attributes.get("customField14");
        if (customField14 != null)
        {
            setCustomField14(customField14);
        }
        String customField15 = (String) attributes.get("customField15");
        if (customField15 != null)
        {
            setCustomField15(customField15);
        }
        String customField16 = (String) attributes.get("customField16");
        if (customField16 != null)
        {
            setCustomField16(customField16);
        }
        String customField17 = (String) attributes.get("customField17");
        if (customField17 != null)
        {
            setCustomField17(customField17);
        }
        String customField18 = (String) attributes.get("customField18");
        if (customField18 != null)
        {
            setCustomField18(customField18);
        }
        String customField19 = (String) attributes.get("customField19");
        if (customField19 != null)
        {
            setCustomField19(customField19);
        }
        String customField20 = (String) attributes.get("customField20");
        if (customField20 != null)
        {
            setCustomField20(customField20);
        }
    }


    /**
     * Returns the additional details of this trouble tickets.
     *
     * @return the additional details of this trouble tickets
     */
    @Override
    public String getAdditionalDetails()
    {
        return model.getAdditionalDetails();
    }


    /**
     * Returns the affiliate index of this trouble tickets.
     *
     * @return the affiliate index of this trouble tickets
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the assigned affiliate index of this trouble tickets.
     *
     * @return the assigned affiliate index of this trouble tickets
     */
    @Override
    public long getAssignedAffiliateIndex()
    {
        return model.getAssignedAffiliateIndex();
    }


    /**
     * Retrieves the category of the trouble ticket.
     *
     * @return The category string of the current trouble ticket
     *         instance. @AIGeneratedComment.
     */
    @Override
    public String getCategory()
    {
        return model.getCategory();
    }


    /**
     * Returns the company ID of this trouble tickets.
     *
     * @return the company ID of this trouble tickets
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this trouble tickets.
     *
     * @return the create date of this trouble tickets
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the created by of this trouble tickets.
     *
     * @return the created by of this trouble tickets
     */
    @Override
    public String getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the custom field1 of this trouble tickets.
     *
     * @return the custom field1 of this trouble tickets
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field10 of this trouble tickets.
     *
     * @return the custom field10 of this trouble tickets
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Returns the custom field11 of this trouble tickets.
     *
     * @return the custom field11 of this trouble tickets
     */
    @Override
    public String getCustomField11()
    {
        return model.getCustomField11();
    }


    /**
     * Returns the custom field12 of this trouble tickets.
     *
     * @return the custom field12 of this trouble tickets
     */
    @Override
    public String getCustomField12()
    {
        return model.getCustomField12();
    }


    /**
     * Returns the custom field13 of this trouble tickets.
     *
     * @return the custom field13 of this trouble tickets
     */
    @Override
    public String getCustomField13()
    {
        return model.getCustomField13();
    }


    /**
     * Returns the custom field14 of this trouble tickets.
     *
     * @return the custom field14 of this trouble tickets
     */
    @Override
    public String getCustomField14()
    {
        return model.getCustomField14();
    }


    /**
     * Returns the custom field15 of this trouble tickets.
     *
     * @return the custom field15 of this trouble tickets
     */
    @Override
    public String getCustomField15()
    {
        return model.getCustomField15();
    }


    /**
     * Returns the custom field16 of this trouble tickets.
     *
     * @return the custom field16 of this trouble tickets
     */
    @Override
    public String getCustomField16()
    {
        return model.getCustomField16();
    }


    /**
     * Returns the custom field17 of this trouble tickets.
     *
     * @return the custom field17 of this trouble tickets
     */
    @Override
    public String getCustomField17()
    {
        return model.getCustomField17();
    }


    /**
     * Returns the custom field18 of this trouble tickets.
     *
     * @return the custom field18 of this trouble tickets
     */
    @Override
    public String getCustomField18()
    {
        return model.getCustomField18();
    }


    /**
     * Returns the custom field19 of this trouble tickets.
     *
     * @return the custom field19 of this trouble tickets
     */
    @Override
    public String getCustomField19()
    {
        return model.getCustomField19();
    }


    /**
     * Returns the custom field2 of this trouble tickets.
     *
     * @return the custom field2 of this trouble tickets
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field20 of this trouble tickets.
     *
     * @return the custom field20 of this trouble tickets
     */
    @Override
    public String getCustomField20()
    {
        return model.getCustomField20();
    }


    /**
     * Returns the custom field3 of this trouble tickets.
     *
     * @return the custom field3 of this trouble tickets
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this trouble tickets.
     *
     * @return the custom field4 of this trouble tickets
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this trouble tickets.
     *
     * @return the custom field5 of this trouble tickets
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom field6 of this trouble tickets.
     *
     * @return the custom field6 of this trouble tickets
     */
    @Override
    public String getCustomField6()
    {
        return model.getCustomField6();
    }


    /**
     * Returns the custom field7 of this trouble tickets.
     *
     * @return the custom field7 of this trouble tickets
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Returns the custom field8 of this trouble tickets.
     *
     * @return the custom field8 of this trouble tickets
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Returns the custom field9 of this trouble tickets.
     *
     * @return the custom field9 of this trouble tickets
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Retrieves the name of the department associated with the trouble ticket.
     *
     * @return The department name string linked to the trouble
     *         ticket. @AIGeneratedComment.
     */
    @Override
    public String getDepartmentName()
    {
        return model.getDepartmentName();
    }


    /**
     * Returns the external comments of this trouble tickets.
     *
     * @return the external comments of this trouble tickets
     */
    @Override
    public String getExternalComments()
    {
        return model.getExternalComments();
    }


    /**
     * Returns the hierarchy type of this trouble tickets.
     *
     * @return the hierarchy type of this trouble tickets
     */
    @Override
    public Integer getHierarchyType()
    {
        return model.getHierarchyType();
    }


    /**
     * Returns the internal comments of this trouble tickets.
     *
     * @return the internal comments of this trouble tickets
     */
    @Override
    public String getInternalComments()
    {
        return model.getInternalComments();
    }


    /**
     * Returns the is mbr of this trouble tickets.
     *
     * @return the is mbr of this trouble tickets
     */
    @Override
    public boolean getIsMbr()
    {
        return model.getIsMbr();
    }


    /**
     * Returns the last modify of this trouble tickets.
     *
     * @return the last modify of this trouble tickets
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Returns the last status update time of this trouble tickets.
     *
     * @return the last status update time of this trouble tickets
     */
    @Override
    public Date getLastStatusUpdateTime()
    {
        return model.getLastStatusUpdateTime();
    }


    /**
     * Returns the last updated from ip of this trouble tickets.
     *
     * @return the last updated from ip of this trouble tickets
     */
    @Override
    public String getLastUpdatedFromIP()
    {
        return model.getLastUpdatedFromIP();
    }


    /**
     * Returns the master ticket ID of this trouble tickets.
     *
     * @return the master ticket ID of this trouble tickets
     */
    @Override
    public Integer getMasterTicketId()
    {
        return model.getMasterTicketId();
    }


    /**
     * Returns the mobile of this trouble tickets.
     *
     * @return the mobile of this trouble tickets
     */
    @Override
    public long getMobile()
    {
        return model.getMobile();
    }


    /**
     * Retrieves the numerical representation of the previous status of the trouble
     * ticket.
     *
     * @return The integer value representing the old status of the trouble
     *         ticket. @AIGeneratedComment.
     */
    @Override
    public int getOldStatus()
    {
        return model.getOldStatus();
    }


    /**
     * Returns the primary key of this trouble tickets.
     *
     * @return the primary key of this trouble tickets
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this trouble tickets.
     *
     * @return the priority of this trouble tickets
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the problem description of this trouble tickets.
     *
     * @return the problem description of this trouble tickets
     */
    @Override
    public String getProblemDescription()
    {
        return model.getProblemDescription();
    }


    /**
     * Returns the raised for of this trouble tickets.
     *
     * @return the raised for of this trouble tickets
     */
    @Override
    public String getRaisedFor()
    {
        return model.getRaisedFor();
    }


    /**
     * Returns the resoultion description of this trouble tickets.
     *
     * @return the resoultion description of this trouble tickets
     */
    @Override
    public String getResoultionDescription()
    {
        return model.getResoultionDescription();
    }


    /**
     * Returns the severity of this trouble tickets.
     *
     * @return the severity of this trouble tickets
     */
    @Override
    public String getSeverity()
    {
        return model.getSeverity();
    }


    /**
     * Returns the status of this trouble tickets.
     *
     * @return the status of this trouble tickets
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Retrieves the subcategory of the trouble ticket.
     *
     * @return The subcategory string of the current trouble ticket
     *         instance. @AIGeneratedComment.
     */
    @Override
    public String getSubCategory()
    {
        return model.getSubCategory();
    }


    /**
     * Returns the subscriber index of this trouble tickets.
     *
     * @return the subscriber index of this trouble tickets
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the synopsis of this trouble tickets.
     *
     * @return the synopsis of this trouble tickets
     */
    @Override
    public String getSynopsis()
    {
        return model.getSynopsis();
    }


    /**
     * Returns the ticket due date of this trouble tickets.
     *
     * @return the ticket due date of this trouble tickets
     */
    @Override
    public Date getTicketDueDate()
    {
        return model.getTicketDueDate();
    }


    /**
     * Retrieves the previous status of the trouble ticket.
     *
     * @return The old status string of the trouble ticket before the last
     *         update. @AIGeneratedComment.
     */
    @Override
    public String getTicketOldStatus()
    {
        return model.getTicketOldStatus();
    }


    /**
     * Returns the ticket owner of this trouble tickets.
     *
     * @return the ticket owner of this trouble tickets
     */
    @Override
    public String getTicketOwner()
    {
        return model.getTicketOwner();
    }


    /**
     * Retrieves the priority level of the trouble ticket.
     *
     * @return The priority string indicating the urgency of the trouble
     *         ticket. @AIGeneratedComment.
     */
    @Override
    public String getTicketPriority()
    {
        return model.getTicketPriority();
    }


    /**
     * Retrieves the current status of the trouble ticket.
     *
     * @return The current status string of the trouble ticket. @AIGeneratedComment.
     */
    @Override
    public String getTicketStatus()
    {
        return model.getTicketStatus();
    }


    /**
     * Returns the trouble ticket index of this trouble tickets.
     *
     * @return the trouble ticket index of this trouble tickets
     */
    @Override
    public long getTroubleTicketIndex()
    {
        return model.getTroubleTicketIndex();
    }


    /**
     * Returns the trouble ticket type of this trouble tickets.
     *
     * @return the trouble ticket type of this trouble tickets
     */
    @Override
    public String getTroubleTicketType()
    {
        return model.getTroubleTicketType();
    }


    /**
     * Returns the tt category index of this trouble tickets.
     *
     * @return the tt category index of this trouble tickets
     */
    @Override
    public long getTtCategoryIndex()
    {
        return model.getTtCategoryIndex();
    }


    /**
     * Returns the tt close date of this trouble tickets.
     *
     * @return the tt close date of this trouble tickets
     */
    @Override
    public Date getTtCloseDate()
    {
        return model.getTtCloseDate();
    }


    /**
     * Returns the tt sub category index of this trouble tickets.
     *
     * @return the tt sub category index of this trouble tickets
     */
    @Override
    public long getTtSubCategoryIndex()
    {
        return model.getTtSubCategoryIndex();
    }


    /**
     * Returns the user group index of this trouble tickets.
     *
     * @return the user group index of this trouble tickets
     */
    @Override
    public long getUserGroupIndex()
    {
        return model.getUserGroupIndex();
    }


    /**
     * Returns <code>true</code> if this trouble tickets is is mbr.
     *
     * @return <code>true</code> if this trouble tickets is is mbr; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsMbr()
    {
        return model.isIsMbr();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the additional details of this trouble tickets.
     *
     * @param additionalDetails the additional details of this trouble tickets
     */
    @Override
    public void setAdditionalDetails(String additionalDetails)
    {
        model.setAdditionalDetails(additionalDetails);
    }


    /**
     * Sets the affiliate index of this trouble tickets.
     *
     * @param affiliateIndex the affiliate index of this trouble tickets
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the assigned affiliate index of this trouble tickets.
     *
     * @param assignedAffiliateIndex the assigned affiliate index of this trouble tickets
     */
    @Override
    public void setAssignedAffiliateIndex(long assignedAffiliateIndex)
    {
        model.setAssignedAffiliateIndex(assignedAffiliateIndex);
    }


    /**
     * Sets the company ID of this trouble tickets.
     *
     * @param companyId the company ID of this trouble tickets
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this trouble tickets.
     *
     * @param createDate the create date of this trouble tickets
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the created by of this trouble tickets.
     *
     * @param createdBy the created by of this trouble tickets
     */
    @Override
    public void setCreatedBy(String createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the custom field1 of this trouble tickets.
     *
     * @param customField1 the custom field1 of this trouble tickets
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field10 of this trouble tickets.
     *
     * @param customField10 the custom field10 of this trouble tickets
     */
    @Override
    public void setCustomField10(String customField10)
    {
        model.setCustomField10(customField10);
    }


    /**
     * Sets the custom field11 of this trouble tickets.
     *
     * @param customField11 the custom field11 of this trouble tickets
     */
    @Override
    public void setCustomField11(String customField11)
    {
        model.setCustomField11(customField11);
    }


    /**
     * Sets the custom field12 of this trouble tickets.
     *
     * @param customField12 the custom field12 of this trouble tickets
     */
    @Override
    public void setCustomField12(String customField12)
    {
        model.setCustomField12(customField12);
    }


    /**
     * Sets the custom field13 of this trouble tickets.
     *
     * @param customField13 the custom field13 of this trouble tickets
     */
    @Override
    public void setCustomField13(String customField13)
    {
        model.setCustomField13(customField13);
    }


    /**
     * Sets the custom field14 of this trouble tickets.
     *
     * @param customField14 the custom field14 of this trouble tickets
     */
    @Override
    public void setCustomField14(String customField14)
    {
        model.setCustomField14(customField14);
    }


    /**
     * Sets the custom field15 of this trouble tickets.
     *
     * @param customField15 the custom field15 of this trouble tickets
     */
    @Override
    public void setCustomField15(String customField15)
    {
        model.setCustomField15(customField15);
    }


    /**
     * Sets the custom field16 of this trouble tickets.
     *
     * @param customField16 the custom field16 of this trouble tickets
     */
    @Override
    public void setCustomField16(String customField16)
    {
        model.setCustomField16(customField16);
    }


    /**
     * Sets the custom field17 of this trouble tickets.
     *
     * @param customField17 the custom field17 of this trouble tickets
     */
    @Override
    public void setCustomField17(String customField17)
    {
        model.setCustomField17(customField17);
    }


    /**
     * Sets the custom field18 of this trouble tickets.
     *
     * @param customField18 the custom field18 of this trouble tickets
     */
    @Override
    public void setCustomField18(String customField18)
    {
        model.setCustomField18(customField18);
    }


    /**
     * Sets the custom field19 of this trouble tickets.
     *
     * @param customField19 the custom field19 of this trouble tickets
     */
    @Override
    public void setCustomField19(String customField19)
    {
        model.setCustomField19(customField19);
    }


    /**
     * Sets the custom field2 of this trouble tickets.
     *
     * @param customField2 the custom field2 of this trouble tickets
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field20 of this trouble tickets.
     *
     * @param customField20 the custom field20 of this trouble tickets
     */
    @Override
    public void setCustomField20(String customField20)
    {
        model.setCustomField20(customField20);
    }


    /**
     * Sets the custom field3 of this trouble tickets.
     *
     * @param customField3 the custom field3 of this trouble tickets
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this trouble tickets.
     *
     * @param customField4 the custom field4 of this trouble tickets
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this trouble tickets.
     *
     * @param customField5 the custom field5 of this trouble tickets
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom field6 of this trouble tickets.
     *
     * @param customField6 the custom field6 of this trouble tickets
     */
    @Override
    public void setCustomField6(String customField6)
    {
        model.setCustomField6(customField6);
    }


    /**
     * Sets the custom field7 of this trouble tickets.
     *
     * @param customField7 the custom field7 of this trouble tickets
     */
    @Override
    public void setCustomField7(String customField7)
    {
        model.setCustomField7(customField7);
    }


    /**
     * Sets the custom field8 of this trouble tickets.
     *
     * @param customField8 the custom field8 of this trouble tickets
     */
    @Override
    public void setCustomField8(String customField8)
    {
        model.setCustomField8(customField8);
    }


    /**
     * Sets the custom field9 of this trouble tickets.
     *
     * @param customField9 the custom field9 of this trouble tickets
     */
    @Override
    public void setCustomField9(String customField9)
    {
        model.setCustomField9(customField9);
    }


    /**
     * Sets the external comments of this trouble tickets.
     *
     * @param externalComments the external comments of this trouble tickets
     */
    @Override
    public void setExternalComments(String externalComments)
    {
        model.setExternalComments(externalComments);
    }


    /**
     * Sets the hierarchy type of this trouble tickets.
     *
     * @param hierarchyType the hierarchy type of this trouble tickets
     */
    @Override
    public void setHierarchyType(Integer hierarchyType)
    {
        model.setHierarchyType(hierarchyType);
    }


    /**
     * Sets the internal comments of this trouble tickets.
     *
     * @param internalComments the internal comments of this trouble tickets
     */
    @Override
    public void setInternalComments(String internalComments)
    {
        model.setInternalComments(internalComments);
    }


    /**
     * Sets whether this trouble tickets is is mbr.
     *
     * @param isMbr the is mbr of this trouble tickets
     */
    @Override
    public void setIsMbr(boolean isMbr)
    {
        model.setIsMbr(isMbr);
    }


    /**
     * Sets the last modify of this trouble tickets.
     *
     * @param lastModify the last modify of this trouble tickets
     */
    @Override
    public void setLastModify(Date lastModify)
    {
        model.setLastModify(lastModify);
    }


    /**
     * Sets the last status update time of this trouble tickets.
     *
     * @param lastStatusUpdateTime the last status update time of this trouble tickets
     */
    @Override
    public void setLastStatusUpdateTime(Date lastStatusUpdateTime)
    {
        model.setLastStatusUpdateTime(lastStatusUpdateTime);
    }


    /**
     * Sets the last updated from ip of this trouble tickets.
     *
     * @param lastUpdatedFromIP the last updated from ip of this trouble tickets
     */
    @Override
    public void setLastUpdatedFromIP(String lastUpdatedFromIP)
    {
        model.setLastUpdatedFromIP(lastUpdatedFromIP);
    }


    /**
     * Sets the master ticket ID of this trouble tickets.
     *
     * @param masterTicketId the master ticket ID of this trouble tickets
     */
    @Override
    public void setMasterTicketId(Integer masterTicketId)
    {
        model.setMasterTicketId(masterTicketId);
    }


    /**
     * Sets the mobile of this trouble tickets.
     *
     * @param mobile the mobile of this trouble tickets
     */
    @Override
    public void setMobile(long mobile)
    {
        model.setMobile(mobile);
    }


    /**
     * Updates the previous status of the trouble ticket with the provided value.
     *
     * @param oldStatus The integer value representing the previous status to
     *            set. @AIGeneratedComment.
     */
    @Override
    public void setOldStatus(int oldStatus)
    {
        model.setOldStatus(oldStatus);
    }


    /**
     * Sets the primary key of this trouble tickets.
     *
     * @param primaryKey the primary key of this trouble tickets
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this trouble tickets.
     *
     * @param priority the priority of this trouble tickets
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the problem description of this trouble tickets.
     *
     * @param problemDescription the problem description of this trouble tickets
     */
    @Override
    public void setProblemDescription(String problemDescription)
    {
        model.setProblemDescription(problemDescription);
    }


    /**
     * Sets the raised for of this trouble tickets.
     *
     * @param raisedFor the raised for of this trouble tickets
     */
    @Override
    public void setRaisedFor(String raisedFor)
    {
        model.setRaisedFor(raisedFor);
    }


    /**
     * Sets the resoultion description of this trouble tickets.
     *
     * @param resoultionDescription the resoultion description of this trouble tickets
     */
    @Override
    public void setResoultionDescription(String resoultionDescription)
    {
        model.setResoultionDescription(resoultionDescription);
    }


    /**
     * Sets the severity of this trouble tickets.
     *
     * @param severity the severity of this trouble tickets
     */
    @Override
    public void setSeverity(String severity)
    {
        model.setSeverity(severity);
    }


    /**
     * Sets the status of this trouble tickets.
     *
     * @param status the status of this trouble tickets
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber index of this trouble tickets.
     *
     * @param subscriberIndex the subscriber index of this trouble tickets
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the synopsis of this trouble tickets.
     *
     * @param synopsis the synopsis of this trouble tickets
     */
    @Override
    public void setSynopsis(String synopsis)
    {
        model.setSynopsis(synopsis);
    }


    /**
     * Sets the ticket due date of this trouble tickets.
     *
     * @param ticketDueDate the ticket due date of this trouble tickets
     */
    @Override
    public void setTicketDueDate(Date ticketDueDate)
    {
        model.setTicketDueDate(ticketDueDate);
    }


    /**
     * Sets the ticket owner of this trouble tickets.
     *
     * @param ticketOwner the ticket owner of this trouble tickets
     */
    @Override
    public void setTicketOwner(String ticketOwner)
    {
        model.setTicketOwner(ticketOwner);
    }


    /**
     * Sets the trouble ticket index of this trouble tickets.
     *
     * @param troubleTicketIndex the trouble ticket index of this trouble tickets
     */
    @Override
    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        model.setTroubleTicketIndex(troubleTicketIndex);
    }


    /**
     * Sets the trouble ticket type of this trouble tickets.
     *
     * @param troubleTicketType the trouble ticket type of this trouble tickets
     */
    @Override
    public void setTroubleTicketType(String troubleTicketType)
    {
        model.setTroubleTicketType(troubleTicketType);
    }


    /**
     * Sets the tt category index of this trouble tickets.
     *
     * @param ttCategoryIndex the tt category index of this trouble tickets
     */
    @Override
    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        model.setTtCategoryIndex(ttCategoryIndex);
    }


    /**
     * Sets the tt close date of this trouble tickets.
     *
     * @param ttCloseDate the tt close date of this trouble tickets
     */
    @Override
    public void setTtCloseDate(Date ttCloseDate)
    {
        model.setTtCloseDate(ttCloseDate);
    }


    /**
     * Sets the tt sub category index of this trouble tickets.
     *
     * @param ttSubCategoryIndex the tt sub category index of this trouble tickets
     */
    @Override
    public void setTtSubCategoryIndex(long ttSubCategoryIndex)
    {
        model.setTtSubCategoryIndex(ttSubCategoryIndex);
    }


    /**
     * Sets the user group index of this trouble tickets.
     *
     * @param userGroupIndex the user group index of this trouble tickets
     */
    @Override
    public void setUserGroupIndex(long userGroupIndex)
    {
        model.setUserGroupIndex(userGroupIndex);
    }


    @Override
    protected TroubleTicketsWrapper wrap(TroubleTickets troubleTickets)
    {
        return new TroubleTicketsWrapper(troubleTickets);
    }
}