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
 * The extended model interface for the TTStandardReply service. Represents a row in the
 * &quot;ttstandardreply&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReplyModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.tt.model.impl.TTStandardReplyImpl")
@ProviderType
public interface TTStandardReply extends PersistedModel, TTStandardReplyModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.tt.model.impl.TTStandardReplyImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<TTStandardReply, Long> TT_STANDARD_REPLY_INDEX_ACCESSOR = new Accessor<TTStandardReply, Long>()
    {

        @Override
        public Long get(TTStandardReply ttStandardReply)
        {
            return ttStandardReply.getTtStandardReplyIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<TTStandardReply> getTypeClass()
        {
            return TTStandardReply.class;
        }
    };
}