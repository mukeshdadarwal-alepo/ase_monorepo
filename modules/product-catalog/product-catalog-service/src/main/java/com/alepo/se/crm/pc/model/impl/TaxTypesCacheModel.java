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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.TaxTypes;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TaxTypes in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TaxTypesCacheModel implements CacheModel<TaxTypes>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TaxTypesCacheModel))
        {
            return false;
        }
        TaxTypesCacheModel taxTypesCacheModel = (TaxTypesCacheModel) object;
        if (taxTypeIndex == taxTypesCacheModel.taxTypeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, taxTypeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(37);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", state=");
        sb.append(state);
        sb.append(", taxOneDesc=");
        sb.append(taxOneDesc);
        sb.append(", taxOneRate=");
        sb.append(taxOneRate);
        sb.append(", taxOneApplyState=");
        sb.append(taxOneApplyState);
        sb.append(", taxTwoDesc=");
        sb.append(taxTwoDesc);
        sb.append(", taxTwoRate=");
        sb.append(taxTwoRate);
        sb.append(", taxTwoApplyState=");
        sb.append(taxTwoApplyState);
        sb.append(", taxThreeDesc=");
        sb.append(taxThreeDesc);
        sb.append(", taxThreeRate=");
        sb.append(taxThreeRate);
        sb.append(", taxThreeApplyState=");
        sb.append(taxThreeApplyState);
        sb.append(", taxOneGlCode=");
        sb.append(taxOneGlCode);
        sb.append(", taxTwoGlCode=");
        sb.append(taxTwoGlCode);
        sb.append(", taxThreeGlCode=");
        sb.append(taxThreeGlCode);
        sb.append(", inclusive=");
        sb.append(inclusive);
        sb.append(", useExternalTaxService=");
        sb.append(useExternalTaxService);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TaxTypes toEntityModel()
    {
        TaxTypesImpl taxTypesImpl = new TaxTypesImpl();
        taxTypesImpl.setCompanyId(companyId);
        taxTypesImpl.setTaxTypeIndex(taxTypeIndex);
        if (name == null)
        {
            taxTypesImpl.setName("");
        }
        else
        {
            taxTypesImpl.setName(name);
        }
        if (state == null)
        {
            taxTypesImpl.setState("");
        }
        else
        {
            taxTypesImpl.setState(state);
        }
        if (taxOneDesc == null)
        {
            taxTypesImpl.setTaxOneDesc("");
        }
        else
        {
            taxTypesImpl.setTaxOneDesc(taxOneDesc);
        }
        taxTypesImpl.setTaxOneRate(taxOneRate);
        taxTypesImpl.setTaxOneApplyState(taxOneApplyState);
        if (taxTwoDesc == null)
        {
            taxTypesImpl.setTaxTwoDesc("");
        }
        else
        {
            taxTypesImpl.setTaxTwoDesc(taxTwoDesc);
        }
        taxTypesImpl.setTaxTwoRate(taxTwoRate);
        taxTypesImpl.setTaxTwoApplyState(taxTwoApplyState);
        if (taxThreeDesc == null)
        {
            taxTypesImpl.setTaxThreeDesc("");
        }
        else
        {
            taxTypesImpl.setTaxThreeDesc(taxThreeDesc);
        }
        taxTypesImpl.setTaxThreeRate(taxThreeRate);
        taxTypesImpl.setTaxThreeApplyState(taxThreeApplyState);
        taxTypesImpl.setTaxOneGlCode(taxOneGlCode);
        taxTypesImpl.setTaxTwoGlCode(taxTwoGlCode);
        taxTypesImpl.setTaxThreeGlCode(taxThreeGlCode);
        taxTypesImpl.setInclusive(inclusive);
        taxTypesImpl.setUseExternalTaxService(useExternalTaxService);
        taxTypesImpl.resetOriginalValues();
        return taxTypesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        taxTypeIndex = objectInput.readLong();
        name = objectInput.readUTF();
        state = objectInput.readUTF();
        taxOneDesc = objectInput.readUTF();
        taxOneRate = objectInput.readFloat();
        taxOneApplyState = objectInput.readBoolean();
        taxTwoDesc = objectInput.readUTF();
        taxTwoRate = objectInput.readFloat();
        taxTwoApplyState = objectInput.readBoolean();
        taxThreeDesc = objectInput.readUTF();
        taxThreeRate = objectInput.readFloat();
        taxThreeApplyState = objectInput.readBoolean();
        taxOneGlCode = objectInput.readInt();
        taxTwoGlCode = objectInput.readInt();
        taxThreeGlCode = objectInput.readInt();
        inclusive = objectInput.readBoolean();
        useExternalTaxService = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(taxTypeIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (state == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(state);
        }
        if (taxOneDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxOneDesc);
        }
        objectOutput.writeFloat(taxOneRate);
        objectOutput.writeBoolean(taxOneApplyState);
        if (taxTwoDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxTwoDesc);
        }
        objectOutput.writeFloat(taxTwoRate);
        objectOutput.writeBoolean(taxTwoApplyState);
        if (taxThreeDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxThreeDesc);
        }
        objectOutput.writeFloat(taxThreeRate);
        objectOutput.writeBoolean(taxThreeApplyState);
        objectOutput.writeInt(taxOneGlCode);
        objectOutput.writeInt(taxTwoGlCode);
        objectOutput.writeInt(taxThreeGlCode);
        objectOutput.writeBoolean(inclusive);
        objectOutput.writeBoolean(useExternalTaxService);
    }

    public long companyId;
    public long taxTypeIndex;
    public String name;
    public String state;
    public String taxOneDesc;
    public float taxOneRate;
    public boolean taxOneApplyState;
    public String taxTwoDesc;
    public float taxTwoRate;
    public boolean taxTwoApplyState;
    public String taxThreeDesc;
    public float taxThreeRate;
    public boolean taxThreeApplyState;
    public int taxOneGlCode;
    public int taxTwoGlCode;
    public int taxThreeGlCode;
    public boolean inclusive;
    public boolean useExternalTaxService;
}