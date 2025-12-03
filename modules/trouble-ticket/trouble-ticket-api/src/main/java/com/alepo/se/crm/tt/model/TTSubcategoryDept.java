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

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the TTSubcategoryDept service. Represents a row in the
 * &quot;TTSubcategoryDept&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptImpl")
@ProviderType
public interface TTSubcategoryDept extends PersistedModel, TTSubcategoryDeptModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<TTSubcategoryDept, Long> TT_SUBCATEGORY_DEPT_INDEX_ACCESSOR = new Accessor<TTSubcategoryDept, Long>()
    {

        @Override
        public Long get(TTSubcategoryDept ttSubcategoryDept)
        {
            return ttSubcategoryDept.getTtSubcategoryDeptIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<TTSubcategoryDept> getTypeClass()
        {
            return TTSubcategoryDept.class;
        }
    };
}