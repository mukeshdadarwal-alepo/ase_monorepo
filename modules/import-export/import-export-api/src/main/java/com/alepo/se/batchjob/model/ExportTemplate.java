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
package com.alepo.se.batchjob.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ExportTemplate service. Represents a row in the
 * &quot;exporttemplate&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Jitendra Jaware
 * @see ExportTemplateModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.batchjob.model.impl.ExportTemplateImpl")
@ProviderType
public interface ExportTemplate extends ExportTemplateModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.batchjob.model.impl.ExportTemplateImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<ExportTemplate, Long> TEMPLATE_INDEX_ACCESSOR = new Accessor<ExportTemplate, Long>()
    {

        @Override
        public Long get(ExportTemplate exportTemplate)
        {
            return exportTemplate.getTemplateIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ExportTemplate> getTypeClass()
        {
            return ExportTemplate.class;
        }
    };
}