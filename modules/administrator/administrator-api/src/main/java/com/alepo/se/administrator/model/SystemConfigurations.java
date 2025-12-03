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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the SystemConfigurations service. Represents a row in
 * the &quot;systemconfigurations&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.administrator.model.impl.SystemConfigurationsImpl")
@ProviderType
public interface SystemConfigurations extends PersistedModel, SystemConfigurationsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.administrator.model.impl.SystemConfigurationsImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface.
     */
    public static final Accessor<SystemConfigurations, Long> COMPANY_ID_ACCESSOR = new Accessor<SystemConfigurations, Long>()
    {

        @Override
        public Long get(SystemConfigurations systemConfigurations)
        {
            return systemConfigurations.getCompanyId();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SystemConfigurations> getTypeClass()
        {
            return SystemConfigurations.class;
        }
    };
    public static final Accessor<SystemConfigurations, Long> SUB_SYSTEM_INDEX_ACCESSOR = new Accessor<SystemConfigurations, Long>()
    {

        @Override
        public Long get(SystemConfigurations systemConfigurations)
        {
            return systemConfigurations.getSubSystemIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SystemConfigurations> getTypeClass()
        {
            return SystemConfigurations.class;
        }
    };
    public static final Accessor<SystemConfigurations, String> CONFIG_GROUP_ACCESSOR = new Accessor<SystemConfigurations, String>()
    {

        @Override
        public String get(SystemConfigurations systemConfigurations)
        {
            return systemConfigurations.getConfigGroup();
        }


        @Override
        public Class<String> getAttributeClass()
        {
            return String.class;
        }


        @Override
        public Class<SystemConfigurations> getTypeClass()
        {
            return SystemConfigurations.class;
        }
    };
    public static final Accessor<SystemConfigurations, String> CONFIG_KEY_ACCESSOR = new Accessor<SystemConfigurations, String>()
    {

        @Override
        public String get(SystemConfigurations systemConfigurations)
        {
            return systemConfigurations.getConfigKey();
        }


        @Override
        public Class<String> getAttributeClass()
        {
            return String.class;
        }


        @Override
        public Class<SystemConfigurations> getTypeClass()
        {
            return SystemConfigurations.class;
        }
    };
}