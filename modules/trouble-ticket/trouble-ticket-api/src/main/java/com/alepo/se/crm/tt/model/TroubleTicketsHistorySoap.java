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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TroubleTicketsHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TroubleTicketsHistorySoap implements Serializable
{

    public static TroubleTicketsHistorySoap toSoapModel(TroubleTicketsHistory model)
    {
        TroubleTicketsHistorySoap soapModel = new TroubleTicketsHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTroubleTicketIndex(model.getTroubleTicketIndex());
        soapModel.setTroubleTicketType(model.getTroubleTicketType());
        soapModel.setHistoryDate(model.getHistoryDate());
        soapModel.setUpdatedBy(model.getUpdatedBy());
        soapModel.setProblemDescription(model.getProblemDescription());
        soapModel.setResoultionDescription(model.getResoultionDescription());
        soapModel.setSeverity(model.getSeverity());
        soapModel.setRaisedFor(model.getRaisedFor());
        soapModel.setStatus(model.getStatus());
        soapModel.setLastStatusUpdateTime(model.getLastStatusUpdateTime());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setTtCategoryIndex(model.getTtCategoryIndex());
        soapModel.setTtSubCategoryIndex(model.getTtSubCategoryIndex());
        soapModel.setTicketOwner(model.getTicketOwner());
        soapModel.setPriority(model.getPriority());
        soapModel.setSynopsis(model.getSynopsis());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setMobile(model.getMobile());
        soapModel.setMasterTicketId(model.getMasterTicketId());
        soapModel.setAssignedAffiliateIndex(model.getAssignedAffiliateIndex());
        soapModel.setUserGroupIndex(model.getUserGroupIndex());
        soapModel.setInternalComments(model.getInternalComments());
        soapModel.setExternalComments(model.getExternalComments());
        soapModel.setLastUpdatedFromIP(model.getLastUpdatedFromIP());
        soapModel.setTicketDueDate(model.getTicketDueDate());
        soapModel.setTtCloseDate(model.getTtCloseDate());
        soapModel.setLastModify(model.getLastModify());
        soapModel.setAdditionalDetails(model.getAdditionalDetails());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomField6(model.getCustomField6());
        soapModel.setCustomField7(model.getCustomField7());
        soapModel.setCustomField8(model.getCustomField8());
        soapModel.setCustomField9(model.getCustomField9());
        soapModel.setCustomField10(model.getCustomField10());
        soapModel.setCustomField11(model.getCustomField11());
        soapModel.setCustomField12(model.getCustomField12());
        soapModel.setCustomField13(model.getCustomField13());
        soapModel.setCustomField14(model.getCustomField14());
        soapModel.setCustomField15(model.getCustomField15());
        soapModel.setCustomField16(model.getCustomField16());
        soapModel.setCustomField17(model.getCustomField17());
        soapModel.setCustomField18(model.getCustomField18());
        soapModel.setCustomField19(model.getCustomField19());
        soapModel.setCustomField20(model.getCustomField20());
        return soapModel;
    }


    public static TroubleTicketsHistorySoap[] toSoapModels(TroubleTicketsHistory[] models)
    {
        TroubleTicketsHistorySoap[] soapModels = new TroubleTicketsHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketsHistorySoap[][] toSoapModels(TroubleTicketsHistory[][] models)
    {
        TroubleTicketsHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TroubleTicketsHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TroubleTicketsHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketsHistorySoap[] toSoapModels(List<TroubleTicketsHistory> models)
    {
        List<TroubleTicketsHistorySoap> soapModels = new ArrayList<TroubleTicketsHistorySoap>(models.size());
        for (TroubleTicketsHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TroubleTicketsHistorySoap[soapModels.size()]);
    }


    public TroubleTicketsHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _troubleTicketIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTroubleTicketIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTroubleTicketIndex()
    {
        return _troubleTicketIndex;
    }


    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        _troubleTicketIndex = troubleTicketIndex;
    }


    public String getTroubleTicketType()
    {
        return _troubleTicketType;
    }


    public void setTroubleTicketType(String troubleTicketType)
    {
        _troubleTicketType = troubleTicketType;
    }


    public Date getHistoryDate()
    {
        return _historyDate;
    }


    public void setHistoryDate(Date historyDate)
    {
        _historyDate = historyDate;
    }


    public String getUpdatedBy()
    {
        return _updatedBy;
    }


    public void setUpdatedBy(String updatedBy)
    {
        _updatedBy = updatedBy;
    }


    public String getProblemDescription()
    {
        return _problemDescription;
    }


    public void setProblemDescription(String problemDescription)
    {
        _problemDescription = problemDescription;
    }


    public String getResoultionDescription()
    {
        return _resoultionDescription;
    }


    public void setResoultionDescription(String resoultionDescription)
    {
        _resoultionDescription = resoultionDescription;
    }


    public String getSeverity()
    {
        return _severity;
    }


    public void setSeverity(String severity)
    {
        _severity = severity;
    }


    public String getRaisedFor()
    {
        return _raisedFor;
    }


    public void setRaisedFor(String raisedFor)
    {
        _raisedFor = raisedFor;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public Date getLastStatusUpdateTime()
    {
        return _lastStatusUpdateTime;
    }


    public void setLastStatusUpdateTime(Date lastStatusUpdateTime)
    {
        _lastStatusUpdateTime = lastStatusUpdateTime;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }


    public long getTtCategoryIndex()
    {
        return _ttCategoryIndex;
    }


    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        _ttCategoryIndex = ttCategoryIndex;
    }


    public long getTtSubCategoryIndex()
    {
        return _ttSubCategoryIndex;
    }


    public void setTtSubCategoryIndex(long ttSubCategoryIndex)
    {
        _ttSubCategoryIndex = ttSubCategoryIndex;
    }


    public String getTicketOwner()
    {
        return _ticketOwner;
    }


    public void setTicketOwner(String ticketOwner)
    {
        _ticketOwner = ticketOwner;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public String getSynopsis()
    {
        return _synopsis;
    }


    public void setSynopsis(String synopsis)
    {
        _synopsis = synopsis;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getMobile()
    {
        return _mobile;
    }


    public void setMobile(long mobile)
    {
        _mobile = mobile;
    }


    public Integer getMasterTicketId()
    {
        return _masterTicketId;
    }


    public void setMasterTicketId(Integer masterTicketId)
    {
        _masterTicketId = masterTicketId;
    }


    public long getAssignedAffiliateIndex()
    {
        return _assignedAffiliateIndex;
    }


    public void setAssignedAffiliateIndex(long assignedAffiliateIndex)
    {
        _assignedAffiliateIndex = assignedAffiliateIndex;
    }


    public long getUserGroupIndex()
    {
        return _userGroupIndex;
    }


    public void setUserGroupIndex(long userGroupIndex)
    {
        _userGroupIndex = userGroupIndex;
    }


    public String getInternalComments()
    {
        return _internalComments;
    }


    public void setInternalComments(String internalComments)
    {
        _internalComments = internalComments;
    }


    public String getExternalComments()
    {
        return _externalComments;
    }


    public void setExternalComments(String externalComments)
    {
        _externalComments = externalComments;
    }


    public String getLastUpdatedFromIP()
    {
        return _lastUpdatedFromIP;
    }


    public void setLastUpdatedFromIP(String lastUpdatedFromIP)
    {
        _lastUpdatedFromIP = lastUpdatedFromIP;
    }


    public Date getTicketDueDate()
    {
        return _ticketDueDate;
    }


    public void setTicketDueDate(Date ticketDueDate)
    {
        _ticketDueDate = ticketDueDate;
    }


    public Date getTtCloseDate()
    {
        return _ttCloseDate;
    }


    public void setTtCloseDate(Date ttCloseDate)
    {
        _ttCloseDate = ttCloseDate;
    }


    public Date getLastModify()
    {
        return _lastModify;
    }


    public void setLastModify(Date lastModify)
    {
        _lastModify = lastModify;
    }


    public String getAdditionalDetails()
    {
        return _additionalDetails;
    }


    public void setAdditionalDetails(String additionalDetails)
    {
        _additionalDetails = additionalDetails;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public String getCustomField6()
    {
        return _customField6;
    }


    public void setCustomField6(String customField6)
    {
        _customField6 = customField6;
    }


    public String getCustomField7()
    {
        return _customField7;
    }


    public void setCustomField7(String customField7)
    {
        _customField7 = customField7;
    }


    public String getCustomField8()
    {
        return _customField8;
    }


    public void setCustomField8(String customField8)
    {
        _customField8 = customField8;
    }


    public String getCustomField9()
    {
        return _customField9;
    }


    public void setCustomField9(String customField9)
    {
        _customField9 = customField9;
    }


    public String getCustomField10()
    {
        return _customField10;
    }


    public void setCustomField10(String customField10)
    {
        _customField10 = customField10;
    }


    public String getCustomField11()
    {
        return _customField11;
    }


    public void setCustomField11(String customField11)
    {
        _customField11 = customField11;
    }


    public String getCustomField12()
    {
        return _customField12;
    }


    public void setCustomField12(String customField12)
    {
        _customField12 = customField12;
    }


    public String getCustomField13()
    {
        return _customField13;
    }


    public void setCustomField13(String customField13)
    {
        _customField13 = customField13;
    }


    public String getCustomField14()
    {
        return _customField14;
    }


    public void setCustomField14(String customField14)
    {
        _customField14 = customField14;
    }


    public String getCustomField15()
    {
        return _customField15;
    }


    public void setCustomField15(String customField15)
    {
        _customField15 = customField15;
    }


    public String getCustomField16()
    {
        return _customField16;
    }


    public void setCustomField16(String customField16)
    {
        _customField16 = customField16;
    }


    public String getCustomField17()
    {
        return _customField17;
    }


    public void setCustomField17(String customField17)
    {
        _customField17 = customField17;
    }


    public String getCustomField18()
    {
        return _customField18;
    }


    public void setCustomField18(String customField18)
    {
        _customField18 = customField18;
    }


    public String getCustomField19()
    {
        return _customField19;
    }


    public void setCustomField19(String customField19)
    {
        _customField19 = customField19;
    }


    public String getCustomField20()
    {
        return _customField20;
    }


    public void setCustomField20(String customField20)
    {
        _customField20 = customField20;
    }

    private long _companyId;
    private long _troubleTicketIndex;
    private String _troubleTicketType;
    private Date _historyDate;
    private String _updatedBy;
    private String _problemDescription;
    private String _resoultionDescription;
    private String _severity;
    private String _raisedFor;
    private int _status;
    private Date _lastStatusUpdateTime;
    private Date _createDate;
    private String _createdBy;
    private long _ttCategoryIndex;
    private long _ttSubCategoryIndex;
    private String _ticketOwner;
    private int _priority;
    private String _synopsis;
    private long _subscriberIndex;
    private long _affiliateIndex;
    private long _mobile;
    private Integer _masterTicketId;
    private long _assignedAffiliateIndex;
    private long _userGroupIndex;
    private String _internalComments;
    private String _externalComments;
    private String _lastUpdatedFromIP;
    private Date _ticketDueDate;
    private Date _ttCloseDate;
    private Date _lastModify;
    private String _additionalDetails;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private String _customField6;
    private String _customField7;
    private String _customField8;
    private String _customField9;
    private String _customField10;
    private String _customField11;
    private String _customField12;
    private String _customField13;
    private String _customField14;
    private String _customField15;
    private String _customField16;
    private String _customField17;
    private String _customField18;
    private String _customField19;
    private String _customField20;
}