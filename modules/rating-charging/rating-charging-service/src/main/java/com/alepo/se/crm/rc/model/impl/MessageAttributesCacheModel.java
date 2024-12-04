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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.MessageAttributes;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing MessageAttributes in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class MessageAttributesCacheModel implements CacheModel<MessageAttributes>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof MessageAttributesCacheModel))
        {
            return false;
        }
        MessageAttributesCacheModel messageAttributesCacheModel = (MessageAttributesCacheModel) object;
        if (messageAttributeIndex == messageAttributesCacheModel.messageAttributeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, messageAttributeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(23);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", messageAttributeIndex=");
        sb.append(messageAttributeIndex);
        sb.append(", applicationInterface=");
        sb.append(applicationInterface);
        sb.append(", attributeName=");
        sb.append(attributeName);
        sb.append(", attributeCode=");
        sb.append(attributeCode);
        sb.append(", attributeType=");
        sb.append(attributeType);
        sb.append(", vendorId=");
        sb.append(vendorId);
        sb.append(", parentAttributeId=");
        sb.append(parentAttributeId);
        sb.append(", isParent=");
        sb.append(isParent);
        sb.append(", formId=");
        sb.append(formId);
        sb.append(", valueInputControl=");
        sb.append(valueInputControl);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public MessageAttributes toEntityModel()
    {
        MessageAttributesImpl messageAttributesImpl = new MessageAttributesImpl();
        messageAttributesImpl.setCompanyId(companyId);
        messageAttributesImpl.setMessageAttributeIndex(messageAttributeIndex);
        if (applicationInterface == null)
        {
            messageAttributesImpl.setApplicationInterface("");
        }
        else
        {
            messageAttributesImpl.setApplicationInterface(applicationInterface);
        }
        if (attributeName == null)
        {
            messageAttributesImpl.setAttributeName("");
        }
        else
        {
            messageAttributesImpl.setAttributeName(attributeName);
        }
        if (attributeCode == null)
        {
            messageAttributesImpl.setAttributeCode("");
        }
        else
        {
            messageAttributesImpl.setAttributeCode(attributeCode);
        }
        if (attributeType == null)
        {
            messageAttributesImpl.setAttributeType("");
        }
        else
        {
            messageAttributesImpl.setAttributeType(attributeType);
        }
        if (vendorId == null)
        {
            messageAttributesImpl.setVendorId("");
        }
        else
        {
            messageAttributesImpl.setVendorId(vendorId);
        }
        messageAttributesImpl.setParentAttributeId(parentAttributeId);
        messageAttributesImpl.setIsParent(isParent);
        messageAttributesImpl.setFormId(formId);
        messageAttributesImpl.setValueInputControl(valueInputControl);
        messageAttributesImpl.resetOriginalValues();
        return messageAttributesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        messageAttributeIndex = objectInput.readLong();
        applicationInterface = objectInput.readUTF();
        attributeName = objectInput.readUTF();
        attributeCode = objectInput.readUTF();
        attributeType = objectInput.readUTF();
        vendorId = objectInput.readUTF();
        parentAttributeId = objectInput.readLong();
        isParent = objectInput.readBoolean();
        formId = objectInput.readInt();
        valueInputControl = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(messageAttributeIndex);
        if (applicationInterface == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(applicationInterface);
        }
        if (attributeName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeName);
        }
        if (attributeCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeCode);
        }
        if (attributeType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeType);
        }
        if (vendorId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(vendorId);
        }
        objectOutput.writeLong(parentAttributeId);
        objectOutput.writeBoolean(isParent);
        objectOutput.writeInt(formId);
        objectOutput.writeInt(valueInputControl);
    }

    public long companyId;
    public long messageAttributeIndex;
    public String applicationInterface;
    public String attributeName;
    public String attributeCode;
    public String attributeType;
    public String vendorId;
    public long parentAttributeId;
    public boolean isParent;
    public int formId;
    public int valueInputControl;
}