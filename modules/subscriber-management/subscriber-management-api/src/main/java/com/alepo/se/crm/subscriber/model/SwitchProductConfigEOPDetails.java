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
 * The extended model interface for the SwitchProductConfigEOPDetails service. Represents
 * a row in the &quot;switchproductconfigeopdetails&quot; database table, with each column
 * mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsImpl")
@ProviderType
public interface SwitchProductConfigEOPDetails extends PersistedModel, SwitchProductConfigEOPDetailsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface.
     */
    public static final Accessor<SwitchProductConfigEOPDetails, Long> PLAN_CHANGE_DETAILS_INDEX_ACCESSOR = new Accessor<SwitchProductConfigEOPDetails, Long>()
    {

        @Override
        public Long get(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
        {
            return switchProductConfigEOPDetails.getPlanChangeDetailsIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SwitchProductConfigEOPDetails> getTypeClass()
        {
            return SwitchProductConfigEOPDetails.class;
        }
    };


    public SwitchProductConfigEOPDetails deepClone();


    public void updateTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOption()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public com.alepo.se.crm.pc.model.Services fetchService()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}