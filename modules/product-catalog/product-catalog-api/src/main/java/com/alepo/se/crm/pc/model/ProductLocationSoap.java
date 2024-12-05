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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ProductLocationServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProductLocationSoap implements Serializable
{

    public static ProductLocationSoap toSoapModel(ProductLocation model)
    {
        ProductLocationSoap soapModel = new ProductLocationSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProductlocationindex(model.getProductlocationindex());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setLocationIndex(model.getLocationIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setPpCardTemplateIndex(model.getPpCardTemplateIndex());
        return soapModel;
    }


    public static ProductLocationSoap[] toSoapModels(ProductLocation[] models)
    {
        ProductLocationSoap[] soapModels = new ProductLocationSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProductLocationSoap[][] toSoapModels(ProductLocation[][] models)
    {
        ProductLocationSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProductLocationSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProductLocationSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProductLocationSoap[] toSoapModels(List<ProductLocation> models)
    {
        List<ProductLocationSoap> soapModels = new ArrayList<ProductLocationSoap>(models.size());
        for (ProductLocation model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProductLocationSoap[soapModels.size()]);
    }


    public ProductLocationSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _productlocationindex;
    }


    public void setPrimaryKey(long pk)
    {
        setProductlocationindex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProductlocationindex()
    {
        return _productlocationindex;
    }


    public void setProductlocationindex(long productlocationindex)
    {
        _productlocationindex = productlocationindex;
    }


    public Long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(Long planIndex)
    {
        _planIndex = planIndex;
    }


    public int getLocationIndex()
    {
        return _locationIndex;
    }


    public void setLocationIndex(int locationIndex)
    {
        _locationIndex = locationIndex;
    }


    public int getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(int affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getPpCardTemplateIndex()
    {
        return _ppCardTemplateIndex;
    }


    public void setPpCardTemplateIndex(long ppCardTemplateIndex)
    {
        _ppCardTemplateIndex = ppCardTemplateIndex;
    }

    private long _companyId;
    private long _productlocationindex;
    private Long _planIndex;
    private int _locationIndex;
    private int _affiliateIndex;
    private long _ppCardTemplateIndex;
}