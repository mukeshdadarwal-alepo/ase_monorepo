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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.TroubleTickets;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing TroubleTickets in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TroubleTicketsCacheModel implements CacheModel<TroubleTickets>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TroubleTicketsCacheModel))
        {
            return false;
        }
        TroubleTicketsCacheModel troubleTicketsCacheModel = (TroubleTicketsCacheModel) object;
        if (troubleTicketIndex == troubleTicketsCacheModel.troubleTicketIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, troubleTicketIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(103);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", troubleTicketIndex=");
        sb.append(troubleTicketIndex);
        sb.append(", troubleTicketType=");
        sb.append(troubleTicketType);
        sb.append(", problemDescription=");
        sb.append(problemDescription);
        sb.append(", resoultionDescription=");
        sb.append(resoultionDescription);
        sb.append(", severity=");
        sb.append(severity);
        sb.append(", raisedFor=");
        sb.append(raisedFor);
        sb.append(", status=");
        sb.append(status);
        sb.append(", lastStatusUpdateTime=");
        sb.append(lastStatusUpdateTime);
        sb.append(", lastModify=");
        sb.append(lastModify);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", ticketOwner=");
        sb.append(ticketOwner);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", synopsis=");
        sb.append(synopsis);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", mobile=");
        sb.append(mobile);
        sb.append(", masterTicketId=");
        sb.append(masterTicketId);
        sb.append(", isMbr=");
        sb.append(isMbr);
        sb.append(", hierarchyType=");
        sb.append(hierarchyType);
        sb.append(", ttSubCategoryIndex=");
        sb.append(ttSubCategoryIndex);
        sb.append(", assignedAffiliateIndex=");
        sb.append(assignedAffiliateIndex);
        sb.append(", userGroupIndex=");
        sb.append(userGroupIndex);
        sb.append(", internalComments=");
        sb.append(internalComments);
        sb.append(", externalComments=");
        sb.append(externalComments);
        sb.append(", lastUpdatedFromIP=");
        sb.append(lastUpdatedFromIP);
        sb.append(", ticketDueDate=");
        sb.append(ticketDueDate);
        sb.append(", ttCloseDate=");
        sb.append(ttCloseDate);
        sb.append(", additionalDetails=");
        sb.append(additionalDetails);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customField6=");
        sb.append(customField6);
        sb.append(", customField7=");
        sb.append(customField7);
        sb.append(", customField8=");
        sb.append(customField8);
        sb.append(", customField9=");
        sb.append(customField9);
        sb.append(", customField10=");
        sb.append(customField10);
        sb.append(", customField11=");
        sb.append(customField11);
        sb.append(", customField12=");
        sb.append(customField12);
        sb.append(", customField13=");
        sb.append(customField13);
        sb.append(", customField14=");
        sb.append(customField14);
        sb.append(", customField15=");
        sb.append(customField15);
        sb.append(", customField16=");
        sb.append(customField16);
        sb.append(", customField17=");
        sb.append(customField17);
        sb.append(", customField18=");
        sb.append(customField18);
        sb.append(", customField19=");
        sb.append(customField19);
        sb.append(", customField20=");
        sb.append(customField20);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TroubleTickets toEntityModel()
    {
        TroubleTicketsImpl troubleTicketsImpl = new TroubleTicketsImpl();
        troubleTicketsImpl.setCompanyId(companyId);
        troubleTicketsImpl.setTroubleTicketIndex(troubleTicketIndex);
        if (troubleTicketType == null)
        {
            troubleTicketsImpl.setTroubleTicketType("");
        }
        else
        {
            troubleTicketsImpl.setTroubleTicketType(troubleTicketType);
        }
        if (problemDescription == null)
        {
            troubleTicketsImpl.setProblemDescription("");
        }
        else
        {
            troubleTicketsImpl.setProblemDescription(problemDescription);
        }
        if (resoultionDescription == null)
        {
            troubleTicketsImpl.setResoultionDescription("");
        }
        else
        {
            troubleTicketsImpl.setResoultionDescription(resoultionDescription);
        }
        if (severity == null)
        {
            troubleTicketsImpl.setSeverity("");
        }
        else
        {
            troubleTicketsImpl.setSeverity(severity);
        }
        if (raisedFor == null)
        {
            troubleTicketsImpl.setRaisedFor("");
        }
        else
        {
            troubleTicketsImpl.setRaisedFor(raisedFor);
        }
        troubleTicketsImpl.setStatus(status);
        if (lastStatusUpdateTime == Long.MIN_VALUE)
        {
            troubleTicketsImpl.setLastStatusUpdateTime(null);
        }
        else
        {
            troubleTicketsImpl.setLastStatusUpdateTime(new Date(lastStatusUpdateTime));
        }
        if (lastModify == Long.MIN_VALUE)
        {
            troubleTicketsImpl.setLastModify(null);
        }
        else
        {
            troubleTicketsImpl.setLastModify(new Date(lastModify));
        }
        if (createDate == Long.MIN_VALUE)
        {
            troubleTicketsImpl.setCreateDate(null);
        }
        else
        {
            troubleTicketsImpl.setCreateDate(new Date(createDate));
        }
        if (createdBy == null)
        {
            troubleTicketsImpl.setCreatedBy("");
        }
        else
        {
            troubleTicketsImpl.setCreatedBy(createdBy);
        }
        troubleTicketsImpl.setTtCategoryIndex(ttCategoryIndex);
        if (ticketOwner == null)
        {
            troubleTicketsImpl.setTicketOwner("");
        }
        else
        {
            troubleTicketsImpl.setTicketOwner(ticketOwner);
        }
        troubleTicketsImpl.setPriority(priority);
        if (synopsis == null)
        {
            troubleTicketsImpl.setSynopsis("");
        }
        else
        {
            troubleTicketsImpl.setSynopsis(synopsis);
        }
        troubleTicketsImpl.setSubscriberIndex(subscriberIndex);
        troubleTicketsImpl.setAffiliateIndex(affiliateIndex);
        troubleTicketsImpl.setMobile(mobile);
        troubleTicketsImpl.setMasterTicketId(masterTicketId);
        troubleTicketsImpl.setIsMbr(isMbr);
        troubleTicketsImpl.setHierarchyType(hierarchyType);
        troubleTicketsImpl.setTtSubCategoryIndex(ttSubCategoryIndex);
        troubleTicketsImpl.setAssignedAffiliateIndex(assignedAffiliateIndex);
        troubleTicketsImpl.setUserGroupIndex(userGroupIndex);
        if (internalComments == null)
        {
            troubleTicketsImpl.setInternalComments("");
        }
        else
        {
            troubleTicketsImpl.setInternalComments(internalComments);
        }
        if (externalComments == null)
        {
            troubleTicketsImpl.setExternalComments("");
        }
        else
        {
            troubleTicketsImpl.setExternalComments(externalComments);
        }
        if (lastUpdatedFromIP == null)
        {
            troubleTicketsImpl.setLastUpdatedFromIP("");
        }
        else
        {
            troubleTicketsImpl.setLastUpdatedFromIP(lastUpdatedFromIP);
        }
        if (ticketDueDate == Long.MIN_VALUE)
        {
            troubleTicketsImpl.setTicketDueDate(null);
        }
        else
        {
            troubleTicketsImpl.setTicketDueDate(new Date(ticketDueDate));
        }
        if (ttCloseDate == Long.MIN_VALUE)
        {
            troubleTicketsImpl.setTtCloseDate(null);
        }
        else
        {
            troubleTicketsImpl.setTtCloseDate(new Date(ttCloseDate));
        }
        if (additionalDetails == null)
        {
            troubleTicketsImpl.setAdditionalDetails("");
        }
        else
        {
            troubleTicketsImpl.setAdditionalDetails(additionalDetails);
        }
        if (customField1 == null)
        {
            troubleTicketsImpl.setCustomField1("");
        }
        else
        {
            troubleTicketsImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            troubleTicketsImpl.setCustomField2("");
        }
        else
        {
            troubleTicketsImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            troubleTicketsImpl.setCustomField3("");
        }
        else
        {
            troubleTicketsImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            troubleTicketsImpl.setCustomField4("");
        }
        else
        {
            troubleTicketsImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            troubleTicketsImpl.setCustomField5("");
        }
        else
        {
            troubleTicketsImpl.setCustomField5(customField5);
        }
        if (customField6 == null)
        {
            troubleTicketsImpl.setCustomField6("");
        }
        else
        {
            troubleTicketsImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            troubleTicketsImpl.setCustomField7("");
        }
        else
        {
            troubleTicketsImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            troubleTicketsImpl.setCustomField8("");
        }
        else
        {
            troubleTicketsImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            troubleTicketsImpl.setCustomField9("");
        }
        else
        {
            troubleTicketsImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            troubleTicketsImpl.setCustomField10("");
        }
        else
        {
            troubleTicketsImpl.setCustomField10(customField10);
        }
        if (customField11 == null)
        {
            troubleTicketsImpl.setCustomField11("");
        }
        else
        {
            troubleTicketsImpl.setCustomField11(customField11);
        }
        if (customField12 == null)
        {
            troubleTicketsImpl.setCustomField12("");
        }
        else
        {
            troubleTicketsImpl.setCustomField12(customField12);
        }
        if (customField13 == null)
        {
            troubleTicketsImpl.setCustomField13("");
        }
        else
        {
            troubleTicketsImpl.setCustomField13(customField13);
        }
        if (customField14 == null)
        {
            troubleTicketsImpl.setCustomField14("");
        }
        else
        {
            troubleTicketsImpl.setCustomField14(customField14);
        }
        if (customField15 == null)
        {
            troubleTicketsImpl.setCustomField15("");
        }
        else
        {
            troubleTicketsImpl.setCustomField15(customField15);
        }
        if (customField16 == null)
        {
            troubleTicketsImpl.setCustomField16("");
        }
        else
        {
            troubleTicketsImpl.setCustomField16(customField16);
        }
        if (customField17 == null)
        {
            troubleTicketsImpl.setCustomField17("");
        }
        else
        {
            troubleTicketsImpl.setCustomField17(customField17);
        }
        if (customField18 == null)
        {
            troubleTicketsImpl.setCustomField18("");
        }
        else
        {
            troubleTicketsImpl.setCustomField18(customField18);
        }
        if (customField19 == null)
        {
            troubleTicketsImpl.setCustomField19("");
        }
        else
        {
            troubleTicketsImpl.setCustomField19(customField19);
        }
        if (customField20 == null)
        {
            troubleTicketsImpl.setCustomField20("");
        }
        else
        {
            troubleTicketsImpl.setCustomField20(customField20);
        }
        troubleTicketsImpl.resetOriginalValues();
        return troubleTicketsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        troubleTicketIndex = objectInput.readLong();
        troubleTicketType = objectInput.readUTF();
        problemDescription = objectInput.readUTF();
        resoultionDescription = objectInput.readUTF();
        severity = objectInput.readUTF();
        raisedFor = objectInput.readUTF();
        status = objectInput.readInt();
        lastStatusUpdateTime = objectInput.readLong();
        lastModify = objectInput.readLong();
        createDate = objectInput.readLong();
        createdBy = objectInput.readUTF();
        ttCategoryIndex = objectInput.readLong();
        ticketOwner = objectInput.readUTF();
        priority = objectInput.readInt();
        synopsis = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        mobile = objectInput.readLong();
        masterTicketId = objectInput.readInt();
        isMbr = objectInput.readBoolean();
        hierarchyType = objectInput.readInt();
        ttSubCategoryIndex = objectInput.readLong();
        assignedAffiliateIndex = objectInput.readLong();
        userGroupIndex = objectInput.readLong();
        internalComments = objectInput.readUTF();
        externalComments = objectInput.readUTF();
        lastUpdatedFromIP = objectInput.readUTF();
        ticketDueDate = objectInput.readLong();
        ttCloseDate = objectInput.readLong();
        additionalDetails = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customField6 = objectInput.readUTF();
        customField7 = objectInput.readUTF();
        customField8 = objectInput.readUTF();
        customField9 = objectInput.readUTF();
        customField10 = objectInput.readUTF();
        customField11 = objectInput.readUTF();
        customField12 = objectInput.readUTF();
        customField13 = objectInput.readUTF();
        customField14 = objectInput.readUTF();
        customField15 = objectInput.readUTF();
        customField16 = objectInput.readUTF();
        customField17 = objectInput.readUTF();
        customField18 = objectInput.readUTF();
        customField19 = objectInput.readUTF();
        customField20 = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(troubleTicketIndex);
        if (troubleTicketType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(troubleTicketType);
        }
        if (problemDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(problemDescription);
        }
        if (resoultionDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(resoultionDescription);
        }
        if (severity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(severity);
        }
        if (raisedFor == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(raisedFor);
        }
        objectOutput.writeInt(status);
        objectOutput.writeLong(lastStatusUpdateTime);
        objectOutput.writeLong(lastModify);
        objectOutput.writeLong(createDate);
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
        objectOutput.writeLong(ttCategoryIndex);
        if (ticketOwner == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ticketOwner);
        }
        objectOutput.writeInt(priority);
        if (synopsis == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(synopsis);
        }
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(mobile);
        objectOutput.writeInt(masterTicketId);
        objectOutput.writeBoolean(isMbr);
        objectOutput.writeInt(hierarchyType);
        objectOutput.writeLong(ttSubCategoryIndex);
        objectOutput.writeLong(assignedAffiliateIndex);
        objectOutput.writeLong(userGroupIndex);
        if (internalComments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(internalComments);
        }
        if (externalComments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(externalComments);
        }
        if (lastUpdatedFromIP == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lastUpdatedFromIP);
        }
        objectOutput.writeLong(ticketDueDate);
        objectOutput.writeLong(ttCloseDate);
        if (additionalDetails == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(additionalDetails);
        }
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        if (customField6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField6);
        }
        if (customField7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField7);
        }
        if (customField8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField8);
        }
        if (customField9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField9);
        }
        if (customField10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField10);
        }
        if (customField11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField11);
        }
        if (customField12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField12);
        }
        if (customField13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField13);
        }
        if (customField14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField14);
        }
        if (customField15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField15);
        }
        if (customField16 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField16);
        }
        if (customField17 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField17);
        }
        if (customField18 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField18);
        }
        if (customField19 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField19);
        }
        if (customField20 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField20);
        }
    }

    public long companyId;
    public long troubleTicketIndex;
    public String troubleTicketType;
    public String problemDescription;
    public String resoultionDescription;
    public String severity;
    public String raisedFor;
    public int status;
    public long lastStatusUpdateTime;
    public long lastModify;
    public long createDate;
    public String createdBy;
    public long ttCategoryIndex;
    public String ticketOwner;
    public int priority;
    public String synopsis;
    public long subscriberIndex;
    public long affiliateIndex;
    public long mobile;
    public int masterTicketId;
    public boolean isMbr;
    public int hierarchyType;
    public long ttSubCategoryIndex;
    public long assignedAffiliateIndex;
    public long userGroupIndex;
    public String internalComments;
    public String externalComments;
    public String lastUpdatedFromIP;
    public long ticketDueDate;
    public long ttCloseDate;
    public String additionalDetails;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public String customField6;
    public String customField7;
    public String customField8;
    public String customField9;
    public String customField10;
    public String customField11;
    public String customField12;
    public String customField13;
    public String customField14;
    public String customField15;
    public String customField16;
    public String customField17;
    public String customField18;
    public String customField19;
    public String customField20;
}