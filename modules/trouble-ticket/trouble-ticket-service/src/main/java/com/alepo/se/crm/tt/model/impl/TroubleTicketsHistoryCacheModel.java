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

import com.alepo.se.crm.tt.model.TroubleTicketsHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing TroubleTicketsHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TroubleTicketsHistoryCacheModel implements CacheModel<TroubleTicketsHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TroubleTicketsHistoryCacheModel))
        {
            return false;
        }
        TroubleTicketsHistoryCacheModel troubleTicketsHistoryCacheModel = (TroubleTicketsHistoryCacheModel) object;
        if (troubleTicketIndex == troubleTicketsHistoryCacheModel.troubleTicketIndex)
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
        sb.append(", historyDate=");
        sb.append(historyDate);
        sb.append(", updatedBy=");
        sb.append(updatedBy);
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
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", ttSubCategoryIndex=");
        sb.append(ttSubCategoryIndex);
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
        sb.append(", lastModify=");
        sb.append(lastModify);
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
    public TroubleTicketsHistory toEntityModel()
    {
        TroubleTicketsHistoryImpl troubleTicketsHistoryImpl = new TroubleTicketsHistoryImpl();
        troubleTicketsHistoryImpl.setCompanyId(companyId);
        troubleTicketsHistoryImpl.setTroubleTicketIndex(troubleTicketIndex);
        if (troubleTicketType == null)
        {
            troubleTicketsHistoryImpl.setTroubleTicketType("");
        }
        else
        {
            troubleTicketsHistoryImpl.setTroubleTicketType(troubleTicketType);
        }
        if (historyDate == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setHistoryDate(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setHistoryDate(new Date(historyDate));
        }
        if (updatedBy == null)
        {
            troubleTicketsHistoryImpl.setUpdatedBy("");
        }
        else
        {
            troubleTicketsHistoryImpl.setUpdatedBy(updatedBy);
        }
        if (problemDescription == null)
        {
            troubleTicketsHistoryImpl.setProblemDescription("");
        }
        else
        {
            troubleTicketsHistoryImpl.setProblemDescription(problemDescription);
        }
        if (resoultionDescription == null)
        {
            troubleTicketsHistoryImpl.setResoultionDescription("");
        }
        else
        {
            troubleTicketsHistoryImpl.setResoultionDescription(resoultionDescription);
        }
        if (severity == null)
        {
            troubleTicketsHistoryImpl.setSeverity("");
        }
        else
        {
            troubleTicketsHistoryImpl.setSeverity(severity);
        }
        if (raisedFor == null)
        {
            troubleTicketsHistoryImpl.setRaisedFor("");
        }
        else
        {
            troubleTicketsHistoryImpl.setRaisedFor(raisedFor);
        }
        troubleTicketsHistoryImpl.setStatus(status);
        if (lastStatusUpdateTime == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setLastStatusUpdateTime(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setLastStatusUpdateTime(new Date(lastStatusUpdateTime));
        }
        if (createDate == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setCreateDate(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setCreateDate(new Date(createDate));
        }
        if (createdBy == null)
        {
            troubleTicketsHistoryImpl.setCreatedBy("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCreatedBy(createdBy);
        }
        troubleTicketsHistoryImpl.setTtCategoryIndex(ttCategoryIndex);
        troubleTicketsHistoryImpl.setTtSubCategoryIndex(ttSubCategoryIndex);
        if (ticketOwner == null)
        {
            troubleTicketsHistoryImpl.setTicketOwner("");
        }
        else
        {
            troubleTicketsHistoryImpl.setTicketOwner(ticketOwner);
        }
        troubleTicketsHistoryImpl.setPriority(priority);
        if (synopsis == null)
        {
            troubleTicketsHistoryImpl.setSynopsis("");
        }
        else
        {
            troubleTicketsHistoryImpl.setSynopsis(synopsis);
        }
        troubleTicketsHistoryImpl.setSubscriberIndex(subscriberIndex);
        troubleTicketsHistoryImpl.setAffiliateIndex(affiliateIndex);
        troubleTicketsHistoryImpl.setMobile(mobile);
        troubleTicketsHistoryImpl.setMasterTicketId(masterTicketId);
        troubleTicketsHistoryImpl.setAssignedAffiliateIndex(assignedAffiliateIndex);
        troubleTicketsHistoryImpl.setUserGroupIndex(userGroupIndex);
        if (internalComments == null)
        {
            troubleTicketsHistoryImpl.setInternalComments("");
        }
        else
        {
            troubleTicketsHistoryImpl.setInternalComments(internalComments);
        }
        if (externalComments == null)
        {
            troubleTicketsHistoryImpl.setExternalComments("");
        }
        else
        {
            troubleTicketsHistoryImpl.setExternalComments(externalComments);
        }
        if (lastUpdatedFromIP == null)
        {
            troubleTicketsHistoryImpl.setLastUpdatedFromIP("");
        }
        else
        {
            troubleTicketsHistoryImpl.setLastUpdatedFromIP(lastUpdatedFromIP);
        }
        if (ticketDueDate == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setTicketDueDate(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setTicketDueDate(new Date(ticketDueDate));
        }
        if (ttCloseDate == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setTtCloseDate(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setTtCloseDate(new Date(ttCloseDate));
        }
        if (lastModify == Long.MIN_VALUE)
        {
            troubleTicketsHistoryImpl.setLastModify(null);
        }
        else
        {
            troubleTicketsHistoryImpl.setLastModify(new Date(lastModify));
        }
        if (additionalDetails == null)
        {
            troubleTicketsHistoryImpl.setAdditionalDetails("");
        }
        else
        {
            troubleTicketsHistoryImpl.setAdditionalDetails(additionalDetails);
        }
        if (customField1 == null)
        {
            troubleTicketsHistoryImpl.setCustomField1("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            troubleTicketsHistoryImpl.setCustomField2("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            troubleTicketsHistoryImpl.setCustomField3("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            troubleTicketsHistoryImpl.setCustomField4("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            troubleTicketsHistoryImpl.setCustomField5("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField5(customField5);
        }
        if (customField6 == null)
        {
            troubleTicketsHistoryImpl.setCustomField6("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            troubleTicketsHistoryImpl.setCustomField7("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            troubleTicketsHistoryImpl.setCustomField8("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            troubleTicketsHistoryImpl.setCustomField9("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            troubleTicketsHistoryImpl.setCustomField10("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField10(customField10);
        }
        if (customField11 == null)
        {
            troubleTicketsHistoryImpl.setCustomField11("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField11(customField11);
        }
        if (customField12 == null)
        {
            troubleTicketsHistoryImpl.setCustomField12("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField12(customField12);
        }
        if (customField13 == null)
        {
            troubleTicketsHistoryImpl.setCustomField13("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField13(customField13);
        }
        if (customField14 == null)
        {
            troubleTicketsHistoryImpl.setCustomField14("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField14(customField14);
        }
        if (customField15 == null)
        {
            troubleTicketsHistoryImpl.setCustomField15("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField15(customField15);
        }
        if (customField16 == null)
        {
            troubleTicketsHistoryImpl.setCustomField16("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField16(customField16);
        }
        if (customField17 == null)
        {
            troubleTicketsHistoryImpl.setCustomField17("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField17(customField17);
        }
        if (customField18 == null)
        {
            troubleTicketsHistoryImpl.setCustomField18("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField18(customField18);
        }
        if (customField19 == null)
        {
            troubleTicketsHistoryImpl.setCustomField19("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField19(customField19);
        }
        if (customField20 == null)
        {
            troubleTicketsHistoryImpl.setCustomField20("");
        }
        else
        {
            troubleTicketsHistoryImpl.setCustomField20(customField20);
        }
        troubleTicketsHistoryImpl.resetOriginalValues();
        return troubleTicketsHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        troubleTicketIndex = objectInput.readLong();
        troubleTicketType = objectInput.readUTF();
        historyDate = objectInput.readLong();
        updatedBy = objectInput.readUTF();
        problemDescription = objectInput.readUTF();
        resoultionDescription = objectInput.readUTF();
        severity = objectInput.readUTF();
        raisedFor = objectInput.readUTF();
        status = objectInput.readInt();
        lastStatusUpdateTime = objectInput.readLong();
        createDate = objectInput.readLong();
        createdBy = objectInput.readUTF();
        ttCategoryIndex = objectInput.readLong();
        ttSubCategoryIndex = objectInput.readLong();
        ticketOwner = objectInput.readUTF();
        priority = objectInput.readInt();
        synopsis = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        mobile = objectInput.readLong();
        masterTicketId = objectInput.readInt();
        assignedAffiliateIndex = objectInput.readLong();
        userGroupIndex = objectInput.readLong();
        internalComments = objectInput.readUTF();
        externalComments = objectInput.readUTF();
        lastUpdatedFromIP = objectInput.readUTF();
        ticketDueDate = objectInput.readLong();
        ttCloseDate = objectInput.readLong();
        lastModify = objectInput.readLong();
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
        objectOutput.writeLong(historyDate);
        if (updatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatedBy);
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
        objectOutput.writeLong(ttSubCategoryIndex);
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
        objectOutput.writeLong(lastModify);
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
    public long historyDate;
    public String updatedBy;
    public String problemDescription;
    public String resoultionDescription;
    public String severity;
    public String raisedFor;
    public int status;
    public long lastStatusUpdateTime;
    public long createDate;
    public String createdBy;
    public long ttCategoryIndex;
    public long ttSubCategoryIndex;
    public String ticketOwner;
    public int priority;
    public String synopsis;
    public long subscriberIndex;
    public long affiliateIndex;
    public long mobile;
    public int masterTicketId;
    public long assignedAffiliateIndex;
    public long userGroupIndex;
    public String internalComments;
    public String externalComments;
    public String lastUpdatedFromIP;
    public long ticketDueDate;
    public long ttCloseDate;
    public long lastModify;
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