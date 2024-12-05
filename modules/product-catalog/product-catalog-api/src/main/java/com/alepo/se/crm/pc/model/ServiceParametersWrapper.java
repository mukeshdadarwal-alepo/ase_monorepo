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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ServiceParameters}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParameters
 * @generated
 */
public class ServiceParametersWrapper extends BaseModelWrapper<ServiceParameters> implements ModelWrapper<ServiceParameters>, ServiceParameters
{

    public ServiceParametersWrapper(ServiceParameters serviceParameters)
    {
        super(serviceParameters);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceParameterIndex", getServiceParameterIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("eventType", getEventType());
        attributes.put("parameterName", getParameterName());
        attributes.put("accessMode", getAccessMode());
        attributes.put("value", getValue());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("actionLink", getActionLink());
        attributes.put("subscriptionColumn", getSubscriptionColumn());
        attributes.put("serviceTransactionColumn", getServiceTransactionColumn());
        attributes.put("valueInputControl", getValueInputControl());
        attributes.put("mapstoUsersColumn", getMapstoUsersColumn());
        attributes.put("displayOrder", getDisplayOrder());
        attributes.put("displayType", getDisplayType());
        attributes.put("validation", getValidation());
        attributes.put("externalProcessor", getExternalProcessor());
        attributes.put("storeValueIn", getStoreValueIn());
        attributes.put("regex", getRegex());
        attributes.put("serviceIdentifier", isServiceIdentifier());
        attributes.put("packageName", getPackageName());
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
        Long serviceParameterIndex = (Long) attributes.get("serviceParameterIndex");
        if (serviceParameterIndex != null)
        {
            setServiceParameterIndex(serviceParameterIndex);
        }
        Integer serviceIndex = (Integer) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        Integer serviceOptionIndex = (Integer) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Integer eventType = (Integer) attributes.get("eventType");
        if (eventType != null)
        {
            setEventType(eventType);
        }
        String parameterName = (String) attributes.get("parameterName");
        if (parameterName != null)
        {
            setParameterName(parameterName);
        }
        String accessMode = (String) attributes.get("accessMode");
        if (accessMode != null)
        {
            setAccessMode(accessMode);
        }
        String value = (String) attributes.get("value");
        if (value != null)
        {
            setValue(value);
        }
        Integer inventoryTypeIndex = (Integer) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        String actionLink = (String) attributes.get("actionLink");
        if (actionLink != null)
        {
            setActionLink(actionLink);
        }
        String subscriptionColumn = (String) attributes.get("subscriptionColumn");
        if (subscriptionColumn != null)
        {
            setSubscriptionColumn(subscriptionColumn);
        }
        String serviceTransactionColumn = (String) attributes.get("serviceTransactionColumn");
        if (serviceTransactionColumn != null)
        {
            setServiceTransactionColumn(serviceTransactionColumn);
        }
        Integer valueInputControl = (Integer) attributes.get("valueInputControl");
        if (valueInputControl != null)
        {
            setValueInputControl(valueInputControl);
        }
        String mapstoUsersColumn = (String) attributes.get("mapstoUsersColumn");
        if (mapstoUsersColumn != null)
        {
            setMapstoUsersColumn(mapstoUsersColumn);
        }
        Integer displayOrder = (Integer) attributes.get("displayOrder");
        if (displayOrder != null)
        {
            setDisplayOrder(displayOrder);
        }
        Integer displayType = (Integer) attributes.get("displayType");
        if (displayType != null)
        {
            setDisplayType(displayType);
        }
        String validation = (String) attributes.get("validation");
        if (validation != null)
        {
            setValidation(validation);
        }
        String externalProcessor = (String) attributes.get("externalProcessor");
        if (externalProcessor != null)
        {
            setExternalProcessor(externalProcessor);
        }
        String storeValueIn = (String) attributes.get("storeValueIn");
        if (storeValueIn != null)
        {
            setStoreValueIn(storeValueIn);
        }
        String regex = (String) attributes.get("regex");
        if (regex != null)
        {
            setRegex(regex);
        }
        Boolean serviceIdentifier = (Boolean) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
        String packageName = (String) attributes.get("packageName");
        if (packageName != null)
        {
            setPackageName(packageName);
        }
    }


    /**
     * Returns the access mode of this service parameters.
     *
     * @return the access mode of this service parameters
     */
    @Override
    public String getAccessMode()
    {
        return model.getAccessMode();
    }


    /**
     * Returns the action link of this service parameters.
     *
     * @return the action link of this service parameters
     */
    @Override
    public String getActionLink()
    {
        return model.getActionLink();
    }


    /**
     * Returns the company ID of this service parameters.
     *
     * @return the company ID of this service parameters
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Retrieves the default value of a service parameter.
     *
     * @return The default value of the service parameter. @AIGeneratedComment.
     */
    @Override
    public String getDefaultValue()
    {
        return model.getDefaultValue();
    }


    /**
     * Returns the display order of this service parameters.
     *
     * @return the display order of this service parameters
     */
    @Override
    public int getDisplayOrder()
    {
        return model.getDisplayOrder();
    }


    /**
     * Returns the display type of this service parameters.
     *
     * @return the display type of this service parameters
     */
    @Override
    public int getDisplayType()
    {
        return model.getDisplayType();
    }


    /**
     * Returns the event type of this service parameters.
     *
     * @return the event type of this service parameters
     */
    @Override
    public int getEventType()
    {
        return model.getEventType();
    }


    /**
     * Returns the external processor of this service parameters.
     *
     * @return the external processor of this service parameters
     */
    @Override
    public String getExternalProcessor()
    {
        return model.getExternalProcessor();
    }


    /**
     * Returns the inventory type index of this service parameters.
     *
     * @return the inventory type index of this service parameters
     */
    @Override
    public int getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the mapsto users column of this service parameters.
     *
     * @return the mapsto users column of this service parameters
     */
    @Override
    public String getMapstoUsersColumn()
    {
        return model.getMapstoUsersColumn();
    }


    /**
     * Returns the package name of this service parameters.
     *
     * @return the package name of this service parameters
     */
    @Override
    public String getPackageName()
    {
        return model.getPackageName();
    }


    /**
     * Returns the parameter name of this service parameters.
     *
     * @return the parameter name of this service parameters
     */
    @Override
    public String getParameterName()
    {
        return model.getParameterName();
    }


    /**
     * Returns the primary key of this service parameters.
     *
     * @return the primary key of this service parameters
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the regex of this service parameters.
     *
     * @return the regex of this service parameters
     */
    @Override
    public String getRegex()
    {
        return model.getRegex();
    }


    /**
     * Returns the service identifier of this service parameters.
     *
     * @return the service identifier of this service parameters
     */
    @Override
    public boolean getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the service index of this service parameters.
     *
     * @return the service index of this service parameters
     */
    @Override
    public int getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this service parameters.
     *
     * @return the service option index of this service parameters
     */
    @Override
    public int getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service parameter index of this service parameters.
     *
     * @return the service parameter index of this service parameters
     */
    @Override
    public long getServiceParameterIndex()
    {
        return model.getServiceParameterIndex();
    }


    /**
     * Returns the service transaction column of this service parameters.
     *
     * @return the service transaction column of this service parameters
     */
    @Override
    public String getServiceTransactionColumn()
    {
        return model.getServiceTransactionColumn();
    }


    /**
     * Returns the store value in of this service parameters.
     *
     * @return the store value in of this service parameters
     */
    @Override
    public String getStoreValueIn()
    {
        return model.getStoreValueIn();
    }


    /**
     * Returns the subscription column of this service parameters.
     *
     * @return the subscription column of this service parameters
     */
    @Override
    public String getSubscriptionColumn()
    {
        return model.getSubscriptionColumn();
    }


    /**
     * Returns the validation of this service parameters.
     *
     * @return the validation of this service parameters
     */
    @Override
    public String getValidation()
    {
        return model.getValidation();
    }


    /**
     * Returns the value of this service parameters.
     *
     * @return the value of this service parameters
     */
    @Override
    public String getValue()
    {
        return model.getValue();
    }


    /**
     * Returns the value input control of this service parameters.
     *
     * @return the value input control of this service parameters
     */
    @Override
    public int getValueInputControl()
    {
        return model.getValueInputControl();
    }


    /**
     * Checks if the current service parameters are set as identifiers for an addon.
     *
     * @return True if the current service parameters are identifiers for an addon, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isIdentifierForAddon()
    {
        return model.isIdentifierForAddon();
    }


    /**
     * Determines if the service option at the specified index is an identifier for an
     * addon.
     *
     * @param serviceOptionIndex The index of the service option to check.
     * @return True if the service option at the given index is an identifier for an
     *         addon, false otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isIdentifierForAddon(int serviceOptionIndex)
    {
        return model.isIdentifierForAddon(serviceOptionIndex);
    }


    /**
     * Returns <code>true</code> if this service parameters is service identifier.
     *
     * @return <code>true</code> if this service parameters is service identifier;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isServiceIdentifier()
    {
        return model.isServiceIdentifier();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the access mode of this service parameters.
     *
     * @param accessMode the access mode of this service parameters
     */
    @Override
    public void setAccessMode(String accessMode)
    {
        model.setAccessMode(accessMode);
    }


    /**
     * Sets the action link of this service parameters.
     *
     * @param actionLink the action link of this service parameters
     */
    @Override
    public void setActionLink(String actionLink)
    {
        model.setActionLink(actionLink);
    }


    /**
     * Sets the company ID of this service parameters.
     *
     * @param companyId the company ID of this service parameters
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the default value for a service parameter.
     *
     * @param value_ The default value to set for the service
     *            parameter. @AIGeneratedComment.
     */
    @Override
    public void setDefaultValue(String value_)
    {
        model.setDefaultValue(value_);
    }


    /**
     * Sets the display order of this service parameters.
     *
     * @param displayOrder the display order of this service parameters
     */
    @Override
    public void setDisplayOrder(int displayOrder)
    {
        model.setDisplayOrder(displayOrder);
    }


    /**
     * Sets the display type of this service parameters.
     *
     * @param displayType the display type of this service parameters
     */
    @Override
    public void setDisplayType(int displayType)
    {
        model.setDisplayType(displayType);
    }


    /**
     * Sets the event type of this service parameters.
     *
     * @param eventType the event type of this service parameters
     */
    @Override
    public void setEventType(int eventType)
    {
        model.setEventType(eventType);
    }


    /**
     * Sets the external processor of this service parameters.
     *
     * @param externalProcessor the external processor of this service parameters
     */
    @Override
    public void setExternalProcessor(String externalProcessor)
    {
        model.setExternalProcessor(externalProcessor);
    }


    /**
     * Sets the inventory type index of this service parameters.
     *
     * @param inventoryTypeIndex the inventory type index of this service parameters
     */
    @Override
    public void setInventoryTypeIndex(int inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the mapsto users column of this service parameters.
     *
     * @param mapstoUsersColumn the mapsto users column of this service parameters
     */
    @Override
    public void setMapstoUsersColumn(String mapstoUsersColumn)
    {
        model.setMapstoUsersColumn(mapstoUsersColumn);
    }


    /**
     * Sets the package name of this service parameters.
     *
     * @param packageName the package name of this service parameters
     */
    @Override
    public void setPackageName(String packageName)
    {
        model.setPackageName(packageName);
    }


    /**
     * Sets the parameter name of this service parameters.
     *
     * @param parameterName the parameter name of this service parameters
     */
    @Override
    public void setParameterName(String parameterName)
    {
        model.setParameterName(parameterName);
    }


    /**
     * Sets the primary key of this service parameters.
     *
     * @param primaryKey the primary key of this service parameters
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the regex of this service parameters.
     *
     * @param regex the regex of this service parameters
     */
    @Override
    public void setRegex(String regex)
    {
        model.setRegex(regex);
    }


    /**
     * Sets whether this service parameters is service identifier.
     *
     * @param serviceIdentifier the service identifier of this service parameters
     */
    @Override
    public void setServiceIdentifier(boolean serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the service index of this service parameters.
     *
     * @param serviceIndex the service index of this service parameters
     */
    @Override
    public void setServiceIndex(int serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this service parameters.
     *
     * @param serviceOptionIndex the service option index of this service parameters
     */
    @Override
    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service parameter index of this service parameters.
     *
     * @param serviceParameterIndex the service parameter index of this service parameters
     */
    @Override
    public void setServiceParameterIndex(long serviceParameterIndex)
    {
        model.setServiceParameterIndex(serviceParameterIndex);
    }


    /**
     * Sets the service transaction column of this service parameters.
     *
     * @param serviceTransactionColumn the service transaction column of this service
     *            parameters
     */
    @Override
    public void setServiceTransactionColumn(String serviceTransactionColumn)
    {
        model.setServiceTransactionColumn(serviceTransactionColumn);
    }


    /**
     * Sets the store value in of this service parameters.
     *
     * @param storeValueIn the store value in of this service parameters
     */
    @Override
    public void setStoreValueIn(String storeValueIn)
    {
        model.setStoreValueIn(storeValueIn);
    }


    /**
     * Sets the subscription column of this service parameters.
     *
     * @param subscriptionColumn the subscription column of this service parameters
     */
    @Override
    public void setSubscriptionColumn(String subscriptionColumn)
    {
        model.setSubscriptionColumn(subscriptionColumn);
    }


    /**
     * Sets the validation of this service parameters.
     *
     * @param validation the validation of this service parameters
     */
    @Override
    public void setValidation(String validation)
    {
        model.setValidation(validation);
    }


    /**
     * Sets the value of this service parameters.
     *
     * @param value the value of this service parameters
     */
    @Override
    public void setValue(String value)
    {
        model.setValue(value);
    }


    /**
     * Sets the value input control of this service parameters.
     *
     * @param valueInputControl the value input control of this service parameters
     */
    @Override
    public void setValueInputControl(int valueInputControl)
    {
        model.setValueInputControl(valueInputControl);
    }


    @Override
    protected ServiceParametersWrapper wrap(ServiceParameters serviceParameters)
    {
        return new ServiceParametersWrapper(serviceParameters);
    }
}