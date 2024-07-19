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
package com.alepo.report.birt.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ReportRoleMapping service. Represents a row in the
 * &quot;reportrolemapping&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see ReportRoleMappingModel
 * @generated
 */
@ImplementationClassName("com.alepo.report.birt.model.impl.ReportRoleMappingImpl")
@ProviderType
public interface ReportRoleMapping extends PersistedModel, ReportRoleMappingModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.report.birt.model.impl.ReportRoleMappingImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<ReportRoleMapping, Long> MAPPING_INDEX_ACCESSOR = new Accessor<ReportRoleMapping, Long>()
    {

        @Override
        public Long get(ReportRoleMapping reportRoleMapping)
        {
            return reportRoleMapping.getMappingIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ReportRoleMapping> getTypeClass()
        {
            return ReportRoleMapping.class;
        }
    };
}