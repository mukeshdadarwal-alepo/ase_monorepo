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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link MessageAttributes}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributes
 * @generated
 */
public class MessageAttributesWrapper extends BaseModelWrapper<MessageAttributes> implements MessageAttributes, ModelWrapper<MessageAttributes>
{

    public MessageAttributesWrapper(MessageAttributes messageAttributes)
    {
        super(messageAttributes);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("messageAttributeIndex", getMessageAttributeIndex());
        attributes.put("applicationInterface", getApplicationInterface());
        attributes.put("attributeName", getAttributeName());
        attributes.put("attributeCode", getAttributeCode());
        attributes.put("attributeType", getAttributeType());
        attributes.put("vendorId", getVendorId());
        attributes.put("parentAttributeId", getParentAttributeId());
        attributes.put("isParent", isIsParent());
        attributes.put("formId", getFormId());
        attributes.put("valueInputControl", getValueInputControl());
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
        Long messageAttributeIndex = (Long) attributes.get("messageAttributeIndex");
        if (messageAttributeIndex != null)
        {
            setMessageAttributeIndex(messageAttributeIndex);
        }
        String applicationInterface = (String) attributes.get("applicationInterface");
        if (applicationInterface != null)
        {
            setApplicationInterface(applicationInterface);
        }
        String attributeName = (String) attributes.get("attributeName");
        if (attributeName != null)
        {
            setAttributeName(attributeName);
        }
        String attributeCode = (String) attributes.get("attributeCode");
        if (attributeCode != null)
        {
            setAttributeCode(attributeCode);
        }
        String attributeType = (String) attributes.get("attributeType");
        if (attributeType != null)
        {
            setAttributeType(attributeType);
        }
        String vendorId = (String) attributes.get("vendorId");
        if (vendorId != null)
        {
            setVendorId(vendorId);
        }
        Long parentAttributeId = (Long) attributes.get("parentAttributeId");
        if (parentAttributeId != null)
        {
            setParentAttributeId(parentAttributeId);
        }
        Boolean isParent = (Boolean) attributes.get("isParent");
        if (isParent != null)
        {
            setIsParent(isParent);
        }
        Integer formId = (Integer) attributes.get("formId");
        if (formId != null)
        {
            setFormId(formId);
        }
        Integer valueInputControl = (Integer) attributes.get("valueInputControl");
        if (valueInputControl != null)
        {
            setValueInputControl(valueInputControl);
        }
    }


    /**
     * Returns the application interface of this message attributes.
     *
     * @return the application interface of this message attributes
     */
    @Override
    public String getApplicationInterface()
    {
        return model.getApplicationInterface();
    }


    /**
     * Returns the attribute code of this message attributes.
     *
     * @return the attribute code of this message attributes
     */
    @Override
    public String getAttributeCode()
    {
        return model.getAttributeCode();
    }


    /**
     * Returns the attribute name of this message attributes.
     *
     * @return the attribute name of this message attributes
     */
    @Override
    public String getAttributeName()
    {
        return model.getAttributeName();
    }


    /**
     * Returns the attribute type of this message attributes.
     *
     * @return the attribute type of this message attributes
     */
    @Override
    public String getAttributeType()
    {
        return model.getAttributeType();
    }


    /**
     * Returns the company ID of this message attributes.
     *
     * @return the company ID of this message attributes
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the form ID of this message attributes.
     *
     * @return the form ID of this message attributes
     */
    @Override
    public int getFormId()
    {
        return model.getFormId();
    }


    /**
     * Returns the is parent of this message attributes.
     *
     * @return the is parent of this message attributes
     */
    @Override
    public boolean getIsParent()
    {
        return model.getIsParent();
    }


    /**
     * Returns the message attribute index of this message attributes.
     *
     * @return the message attribute index of this message attributes
     */
    @Override
    public long getMessageAttributeIndex()
    {
        return model.getMessageAttributeIndex();
    }


    /**
     * Returns the parent attribute ID of this message attributes.
     *
     * @return the parent attribute ID of this message attributes
     */
    @Override
    public long getParentAttributeId()
    {
        return model.getParentAttributeId();
    }


    /**
     * Returns the primary key of this message attributes.
     *
     * @return the primary key of this message attributes
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the value input control of this message attributes.
     *
     * @return the value input control of this message attributes
     */
    @Override
    public int getValueInputControl()
    {
        return model.getValueInputControl();
    }


    /**
     * Returns the vendor ID of this message attributes.
     *
     * @return the vendor ID of this message attributes
     */
    @Override
    public String getVendorId()
    {
        return model.getVendorId();
    }


    /**
     * Returns <code>true</code> if this message attributes is is parent.
     *
     * @return <code>true</code> if this message attributes is is parent;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsParent()
    {
        return model.isIsParent();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the application interface of this message attributes.
     *
     * @param applicationInterface the application interface of this message attributes
     */
    @Override
    public void setApplicationInterface(String applicationInterface)
    {
        model.setApplicationInterface(applicationInterface);
    }


    /**
     * Sets the attribute code of this message attributes.
     *
     * @param attributeCode the attribute code of this message attributes
     */
    @Override
    public void setAttributeCode(String attributeCode)
    {
        model.setAttributeCode(attributeCode);
    }


    /**
     * Sets the attribute name of this message attributes.
     *
     * @param attributeName the attribute name of this message attributes
     */
    @Override
    public void setAttributeName(String attributeName)
    {
        model.setAttributeName(attributeName);
    }


    /**
     * Sets the attribute type of this message attributes.
     *
     * @param attributeType the attribute type of this message attributes
     */
    @Override
    public void setAttributeType(String attributeType)
    {
        model.setAttributeType(attributeType);
    }


    /**
     * Sets the company ID of this message attributes.
     *
     * @param companyId the company ID of this message attributes
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the form ID of this message attributes.
     *
     * @param formId the form ID of this message attributes
     */
    @Override
    public void setFormId(int formId)
    {
        model.setFormId(formId);
    }


    /**
     * Sets whether this message attributes is is parent.
     *
     * @param isParent the is parent of this message attributes
     */
    @Override
    public void setIsParent(boolean isParent)
    {
        model.setIsParent(isParent);
    }


    /**
     * Sets the message attribute index of this message attributes.
     *
     * @param messageAttributeIndex the message attribute index of this message attributes
     */
    @Override
    public void setMessageAttributeIndex(long messageAttributeIndex)
    {
        model.setMessageAttributeIndex(messageAttributeIndex);
    }


    /**
     * Sets the parent attribute ID of this message attributes.
     *
     * @param parentAttributeId the parent attribute ID of this message attributes
     */
    @Override
    public void setParentAttributeId(long parentAttributeId)
    {
        model.setParentAttributeId(parentAttributeId);
    }


    /**
     * Sets the primary key of this message attributes.
     *
     * @param primaryKey the primary key of this message attributes
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the value input control of this message attributes.
     *
     * @param valueInputControl the value input control of this message attributes
     */
    @Override
    public void setValueInputControl(int valueInputControl)
    {
        model.setValueInputControl(valueInputControl);
    }


    /**
     * Sets the vendor ID of this message attributes.
     *
     * @param vendorId the vendor ID of this message attributes
     */
    @Override
    public void setVendorId(String vendorId)
    {
        model.setVendorId(vendorId);
    }


    @Override
    protected MessageAttributesWrapper wrap(MessageAttributes messageAttributes)
    {
        return new MessageAttributesWrapper(messageAttributes);
    }
}