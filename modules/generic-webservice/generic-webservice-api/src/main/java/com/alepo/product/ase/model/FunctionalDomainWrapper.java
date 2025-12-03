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
package com.alepo.product.ase.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link FunctionalDomain}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomain
 * @generated
 */
public class FunctionalDomainWrapper extends BaseModelWrapper<FunctionalDomain> implements FunctionalDomain, ModelWrapper<FunctionalDomain>
{

    public FunctionalDomainWrapper(FunctionalDomain functionalDomain)
    {
        super(functionalDomain);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("WebserivceIndex", getWebserivceIndex());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long WebserivceIndex = (Long) attributes.get("WebserivceIndex");
        if (WebserivceIndex != null)
        {
            setWebserivceIndex(WebserivceIndex);
        }
    }


    /**
     * Returns the primary key of this functional domain.
     *
     * @return the primary key of this functional domain
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the webserivce index of this functional domain.
     *
     * @return the webserivce index of this functional domain
     */
    @Override
    public long getWebserivceIndex()
    {
        return model.getWebserivceIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the primary key of this functional domain.
     *
     * @param primaryKey the primary key of this functional domain
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the webserivce index of this functional domain.
     *
     * @param WebserivceIndex the webserivce index of this functional domain
     */
    @Override
    public void setWebserivceIndex(long WebserivceIndex)
    {
        model.setWebserivceIndex(WebserivceIndex);
    }


    @Override
    protected FunctionalDomainWrapper wrap(FunctionalDomain functionalDomain)
    {
        return new FunctionalDomainWrapper(functionalDomain);
    }
}