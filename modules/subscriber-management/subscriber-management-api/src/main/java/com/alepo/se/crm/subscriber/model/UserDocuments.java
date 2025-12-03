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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the UserDocuments service. Represents a row in the
 * &quot;userdocuments&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.UserDocumentsImpl")
@ProviderType
public interface UserDocuments extends PersistedModel, UserDocumentsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.UserDocumentsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<UserDocuments, Long> DOCUMENT_INDEX_ACCESSOR = new Accessor<UserDocuments, Long>()
    {

        @Override
        public Long get(UserDocuments userDocuments)
        {
            return userDocuments.getDocumentIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<UserDocuments> getTypeClass()
        {
            return UserDocuments.class;
        }
    };


    /**
     * Retrieves the file path formatted for display in a web browser. This method ensures
     * that the file path is safe and correctly encoded for inclusion in a URL.
     *
     * @return A string representing the encoded file path suitable for browser
     *         display. @AIGeneratedComment.
     */
    public String getFilePathForBrowserDisplay();
}