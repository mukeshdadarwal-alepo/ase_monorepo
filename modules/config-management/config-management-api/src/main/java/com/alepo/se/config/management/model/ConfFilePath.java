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
package com.alepo.se.config.management.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ConfFilePath service. Represents a row in the
 * &quot;conffilepaths&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see ConfFilePathModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.config.management.model.impl.ConfFilePathImpl")
@ProviderType
public interface ConfFilePath extends ConfFilePathModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.config.management.model.impl.ConfFilePathImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<ConfFilePath, Long> REC_ID_ACCESSOR = new Accessor<ConfFilePath, Long>()
    {

        @Override
        public Long get(ConfFilePath confFilePath)
        {
            return confFilePath.getRecId();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ConfFilePath> getTypeClass()
        {
            return ConfFilePath.class;
        }
    };
}