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
 * The extended model interface for the OperationLimits service. Represents a row in the
 * &quot;operationlimits&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.administrator.model.impl.OperationLimitsImpl")
@ProviderType
public interface OperationLimits extends OperationLimitsModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.administrator.model.impl.OperationLimitsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<OperationLimits, Long> OPERATION_LIMIT_INDEX_ACCESSOR = new Accessor<OperationLimits, Long>()
    {

        @Override
        public Long get(OperationLimits operationLimits)
        {
            return operationLimits.getOperationLimitIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<OperationLimits> getTypeClass()
        {
            return OperationLimits.class;
        }
    };
}