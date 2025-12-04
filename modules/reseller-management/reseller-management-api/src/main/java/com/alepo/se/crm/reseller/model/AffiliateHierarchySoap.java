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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.reseller.service.http.AffiliateHierarchyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AffiliateHierarchySoap implements Serializable
{

    public static AffiliateHierarchySoap toSoapModel(AffiliateHierarchy model)
    {
        AffiliateHierarchySoap soapModel = new AffiliateHierarchySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setAffiliateName(model.getAffiliateName());
        soapModel.setParentAffiliateIndex(model.getParentAffiliateIndex());
        soapModel.setRootParent(model.getRootParent());
        soapModel.setIsRoot(model.getIsRoot());
        soapModel.setNoOfChildAllowed(model.getNoOfChildAllowed());
        soapModel.setLevel(model.getLevel());
        soapModel.setChildHierarchyData(model.getChildHierarchyData());
        return soapModel;
    }


    public static AffiliateHierarchySoap[] toSoapModels(AffiliateHierarchy[] models)
    {
        AffiliateHierarchySoap[] soapModels = new AffiliateHierarchySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AffiliateHierarchySoap[][] toSoapModels(AffiliateHierarchy[][] models)
    {
        AffiliateHierarchySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AffiliateHierarchySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AffiliateHierarchySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AffiliateHierarchySoap[] toSoapModels(List<AffiliateHierarchy> models)
    {
        List<AffiliateHierarchySoap> soapModels = new ArrayList<AffiliateHierarchySoap>(models.size());
        for (AffiliateHierarchy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AffiliateHierarchySoap[soapModels.size()]);
    }


    public AffiliateHierarchySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _affiliateIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAffiliateIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getAffiliateName()
    {
        return _affiliateName;
    }


    public void setAffiliateName(String affiliateName)
    {
        _affiliateName = affiliateName;
    }


    public Long getParentAffiliateIndex()
    {
        return _parentAffiliateIndex;
    }


    public void setParentAffiliateIndex(Long parentAffiliateIndex)
    {
        _parentAffiliateIndex = parentAffiliateIndex;
    }


    public Long getRootParent()
    {
        return _rootParent;
    }


    public void setRootParent(Long rootParent)
    {
        _rootParent = rootParent;
    }


    public Boolean getIsRoot()
    {
        return _isRoot;
    }


    public void setIsRoot(Boolean isRoot)
    {
        _isRoot = isRoot;
    }


    public int getNoOfChildAllowed()
    {
        return _noOfChildAllowed;
    }


    public void setNoOfChildAllowed(int noOfChildAllowed)
    {
        _noOfChildAllowed = noOfChildAllowed;
    }


    public int getLevel()
    {
        return _level;
    }


    public void setLevel(int level)
    {
        _level = level;
    }


    public String getChildHierarchyData()
    {
        return _childHierarchyData;
    }


    public void setChildHierarchyData(String childHierarchyData)
    {
        _childHierarchyData = childHierarchyData;
    }

    private long _companyId;
    private long _affiliateIndex;
    private String _affiliateName;
    private Long _parentAffiliateIndex;
    private Long _rootParent;
    private Boolean _isRoot;
    private int _noOfChildAllowed;
    private int _level;
    private String _childHierarchyData;
}