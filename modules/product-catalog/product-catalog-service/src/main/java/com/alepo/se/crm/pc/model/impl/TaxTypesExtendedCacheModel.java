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

import com.alepo.se.crm.pc.model.TaxTypesExtended;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TaxTypesExtended in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TaxTypesExtendedCacheModel implements CacheModel<TaxTypesExtended>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TaxTypesExtendedCacheModel))
        {
            return false;
        }
        TaxTypesExtendedCacheModel taxTypesExtendedCacheModel = (TaxTypesExtendedCacheModel) object;
        if (taxTypeExtendedIndex == taxTypesExtendedCacheModel.taxTypeExtendedIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, taxTypeExtendedIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(63);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", taxTypeExtendedIndex=");
        sb.append(taxTypeExtendedIndex);
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append(", taxFourDesc=");
        sb.append(taxFourDesc);
        sb.append(", taxFourRate=");
        sb.append(taxFourRate);
        sb.append(", taxFourApplyState=");
        sb.append(taxFourApplyState);
        sb.append(", taxFourGlCode=");
        sb.append(taxFourGlCode);
        sb.append(", taxFiveDesc=");
        sb.append(taxFiveDesc);
        sb.append(", taxFiveRate=");
        sb.append(taxFiveRate);
        sb.append(", taxFiveApplyState=");
        sb.append(taxFiveApplyState);
        sb.append(", taxFiveGlCode=");
        sb.append(taxFiveGlCode);
        sb.append(", taxSixDesc=");
        sb.append(taxSixDesc);
        sb.append(", taxSixRate=");
        sb.append(taxSixRate);
        sb.append(", taxSixApplyState=");
        sb.append(taxSixApplyState);
        sb.append(", taxSixGlCode=");
        sb.append(taxSixGlCode);
        sb.append(", taxSevenDesc=");
        sb.append(taxSevenDesc);
        sb.append(", taxSevenRate=");
        sb.append(taxSevenRate);
        sb.append(", taxSevenApplyState=");
        sb.append(taxSevenApplyState);
        sb.append(", taxSevenGlCode=");
        sb.append(taxSevenGlCode);
        sb.append(", taxEightDesc=");
        sb.append(taxEightDesc);
        sb.append(", taxEightRate=");
        sb.append(taxEightRate);
        sb.append(", taxEightApplyState=");
        sb.append(taxEightApplyState);
        sb.append(", taxEightGlCode=");
        sb.append(taxEightGlCode);
        sb.append(", taxNineDesc=");
        sb.append(taxNineDesc);
        sb.append(", taxNineRate=");
        sb.append(taxNineRate);
        sb.append(", taxNineApplyState=");
        sb.append(taxNineApplyState);
        sb.append(", taxNineGlCode=");
        sb.append(taxNineGlCode);
        sb.append(", taxTenDesc=");
        sb.append(taxTenDesc);
        sb.append(", taxTenRate=");
        sb.append(taxTenRate);
        sb.append(", taxTenApplyState=");
        sb.append(taxTenApplyState);
        sb.append(", taxTenGlCode=");
        sb.append(taxTenGlCode);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TaxTypesExtended toEntityModel()
    {
        TaxTypesExtendedImpl taxTypesExtendedImpl = new TaxTypesExtendedImpl();
        taxTypesExtendedImpl.setCompanyId(companyId);
        taxTypesExtendedImpl.setTaxTypeExtendedIndex(taxTypeExtendedIndex);
        taxTypesExtendedImpl.setTaxTypeIndex(taxTypeIndex);
        if (taxFourDesc == null)
        {
            taxTypesExtendedImpl.setTaxFourDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxFourDesc(taxFourDesc);
        }
        taxTypesExtendedImpl.setTaxFourRate(taxFourRate);
        taxTypesExtendedImpl.setTaxFourApplyState(taxFourApplyState);
        taxTypesExtendedImpl.setTaxFourGlCode(taxFourGlCode);
        if (taxFiveDesc == null)
        {
            taxTypesExtendedImpl.setTaxFiveDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxFiveDesc(taxFiveDesc);
        }
        taxTypesExtendedImpl.setTaxFiveRate(taxFiveRate);
        taxTypesExtendedImpl.setTaxFiveApplyState(taxFiveApplyState);
        taxTypesExtendedImpl.setTaxFiveGlCode(taxFiveGlCode);
        if (taxSixDesc == null)
        {
            taxTypesExtendedImpl.setTaxSixDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxSixDesc(taxSixDesc);
        }
        taxTypesExtendedImpl.setTaxSixRate(taxSixRate);
        taxTypesExtendedImpl.setTaxSixApplyState(taxSixApplyState);
        taxTypesExtendedImpl.setTaxSixGlCode(taxSixGlCode);
        if (taxSevenDesc == null)
        {
            taxTypesExtendedImpl.setTaxSevenDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxSevenDesc(taxSevenDesc);
        }
        taxTypesExtendedImpl.setTaxSevenRate(taxSevenRate);
        taxTypesExtendedImpl.setTaxSevenApplyState(taxSevenApplyState);
        taxTypesExtendedImpl.setTaxSevenGlCode(taxSevenGlCode);
        if (taxEightDesc == null)
        {
            taxTypesExtendedImpl.setTaxEightDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxEightDesc(taxEightDesc);
        }
        taxTypesExtendedImpl.setTaxEightRate(taxEightRate);
        taxTypesExtendedImpl.setTaxEightApplyState(taxEightApplyState);
        taxTypesExtendedImpl.setTaxEightGlCode(taxEightGlCode);
        if (taxNineDesc == null)
        {
            taxTypesExtendedImpl.setTaxNineDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxNineDesc(taxNineDesc);
        }
        taxTypesExtendedImpl.setTaxNineRate(taxNineRate);
        taxTypesExtendedImpl.setTaxNineApplyState(taxNineApplyState);
        taxTypesExtendedImpl.setTaxNineGlCode(taxNineGlCode);
        if (taxTenDesc == null)
        {
            taxTypesExtendedImpl.setTaxTenDesc("");
        }
        else
        {
            taxTypesExtendedImpl.setTaxTenDesc(taxTenDesc);
        }
        taxTypesExtendedImpl.setTaxTenRate(taxTenRate);
        taxTypesExtendedImpl.setTaxTenApplyState(taxTenApplyState);
        taxTypesExtendedImpl.setTaxTenGlCode(taxTenGlCode);
        taxTypesExtendedImpl.resetOriginalValues();
        return taxTypesExtendedImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        taxTypeExtendedIndex = objectInput.readLong();
        taxTypeIndex = objectInput.readLong();
        taxFourDesc = objectInput.readUTF();
        taxFourRate = objectInput.readFloat();
        taxFourApplyState = objectInput.readBoolean();
        taxFourGlCode = objectInput.readInt();
        taxFiveDesc = objectInput.readUTF();
        taxFiveRate = objectInput.readFloat();
        taxFiveApplyState = objectInput.readBoolean();
        taxFiveGlCode = objectInput.readInt();
        taxSixDesc = objectInput.readUTF();
        taxSixRate = objectInput.readFloat();
        taxSixApplyState = objectInput.readBoolean();
        taxSixGlCode = objectInput.readInt();
        taxSevenDesc = objectInput.readUTF();
        taxSevenRate = objectInput.readFloat();
        taxSevenApplyState = objectInput.readBoolean();
        taxSevenGlCode = objectInput.readInt();
        taxEightDesc = objectInput.readUTF();
        taxEightRate = objectInput.readFloat();
        taxEightApplyState = objectInput.readBoolean();
        taxEightGlCode = objectInput.readInt();
        taxNineDesc = objectInput.readUTF();
        taxNineRate = objectInput.readFloat();
        taxNineApplyState = objectInput.readBoolean();
        taxNineGlCode = objectInput.readInt();
        taxTenDesc = objectInput.readUTF();
        taxTenRate = objectInput.readFloat();
        taxTenApplyState = objectInput.readBoolean();
        taxTenGlCode = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(taxTypeExtendedIndex);
        objectOutput.writeLong(taxTypeIndex);
        if (taxFourDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxFourDesc);
        }
        objectOutput.writeFloat(taxFourRate);
        objectOutput.writeBoolean(taxFourApplyState);
        objectOutput.writeInt(taxFourGlCode);
        if (taxFiveDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxFiveDesc);
        }
        objectOutput.writeFloat(taxFiveRate);
        objectOutput.writeBoolean(taxFiveApplyState);
        objectOutput.writeInt(taxFiveGlCode);
        if (taxSixDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxSixDesc);
        }
        objectOutput.writeFloat(taxSixRate);
        objectOutput.writeBoolean(taxSixApplyState);
        objectOutput.writeInt(taxSixGlCode);
        if (taxSevenDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxSevenDesc);
        }
        objectOutput.writeFloat(taxSevenRate);
        objectOutput.writeBoolean(taxSevenApplyState);
        objectOutput.writeInt(taxSevenGlCode);
        if (taxEightDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxEightDesc);
        }
        objectOutput.writeFloat(taxEightRate);
        objectOutput.writeBoolean(taxEightApplyState);
        objectOutput.writeInt(taxEightGlCode);
        if (taxNineDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxNineDesc);
        }
        objectOutput.writeFloat(taxNineRate);
        objectOutput.writeBoolean(taxNineApplyState);
        objectOutput.writeInt(taxNineGlCode);
        if (taxTenDesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxTenDesc);
        }
        objectOutput.writeFloat(taxTenRate);
        objectOutput.writeBoolean(taxTenApplyState);
        objectOutput.writeInt(taxTenGlCode);
    }

    public long companyId;
    public long taxTypeExtendedIndex;
    public long taxTypeIndex;
    public String taxFourDesc;
    public float taxFourRate;
    public boolean taxFourApplyState;
    public int taxFourGlCode;
    public String taxFiveDesc;
    public float taxFiveRate;
    public boolean taxFiveApplyState;
    public int taxFiveGlCode;
    public String taxSixDesc;
    public float taxSixRate;
    public boolean taxSixApplyState;
    public int taxSixGlCode;
    public String taxSevenDesc;
    public float taxSevenRate;
    public boolean taxSevenApplyState;
    public int taxSevenGlCode;
    public String taxEightDesc;
    public float taxEightRate;
    public boolean taxEightApplyState;
    public int taxEightGlCode;
    public String taxNineDesc;
    public float taxNineRate;
    public boolean taxNineApplyState;
    public int taxNineGlCode;
    public String taxTenDesc;
    public float taxTenRate;
    public boolean taxTenApplyState;
    public int taxTenGlCode;
}