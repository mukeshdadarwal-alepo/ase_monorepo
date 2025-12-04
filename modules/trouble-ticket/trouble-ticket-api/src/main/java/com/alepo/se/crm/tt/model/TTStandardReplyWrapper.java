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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TTStandardReply}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReply
 * @generated
 */
public class TTStandardReplyWrapper extends BaseModelWrapper<TTStandardReply> implements ModelWrapper<TTStandardReply>, TTStandardReply
{

    public TTStandardReplyWrapper(TTStandardReply ttStandardReply)
    {
        super(ttStandardReply);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ttStandardReplyIndex", getTtStandardReplyIndex());
        attributes.put("title", getTitle());
        attributes.put("status", getStatus());
        attributes.put("forAffiliates", isForAffiliates());
        attributes.put("replyText", getReplyText());
        attributes.put("visibility", getVisibility());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long ttStandardReplyIndex = (Long) attributes.get("ttStandardReplyIndex");
        if (ttStandardReplyIndex != null)
        {
            setTtStandardReplyIndex(ttStandardReplyIndex);
        }
        String title = (String) attributes.get("title");
        if (title != null)
        {
            setTitle(title);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Boolean forAffiliates = (Boolean) attributes.get("forAffiliates");
        if (forAffiliates != null)
        {
            setForAffiliates(forAffiliates);
        }
        String replyText = (String) attributes.get("replyText");
        if (replyText != null)
        {
            setReplyText(replyText);
        }
        Integer visibility = (Integer) attributes.get("visibility");
        if (visibility != null)
        {
            setVisibility(visibility);
        }
    }


    /**
     * Returns the company ID of this tt standard reply.
     *
     * @return the company ID of this tt standard reply
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the for affiliates of this tt standard reply.
     *
     * @return the for affiliates of this tt standard reply
     */
    @Override
    public boolean getForAffiliates()
    {
        return model.getForAffiliates();
    }


    /**
     * Returns the primary key of this tt standard reply.
     *
     * @return the primary key of this tt standard reply
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reply text of this tt standard reply.
     *
     * @return the reply text of this tt standard reply
     */
    @Override
    public String getReplyText()
    {
        return model.getReplyText();
    }


    /**
     * Returns the status of this tt standard reply.
     *
     * @return the status of this tt standard reply
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the title of this tt standard reply.
     *
     * @return the title of this tt standard reply
     */
    @Override
    public String getTitle()
    {
        return model.getTitle();
    }


    /**
     * Returns the tt standard reply index of this tt standard reply.
     *
     * @return the tt standard reply index of this tt standard reply
     */
    @Override
    public long getTtStandardReplyIndex()
    {
        return model.getTtStandardReplyIndex();
    }


    /**
     * Returns the visibility of this tt standard reply.
     *
     * @return the visibility of this tt standard reply
     */
    @Override
    public int getVisibility()
    {
        return model.getVisibility();
    }


    /**
     * Returns <code>true</code> if this tt standard reply is for affiliates.
     *
     * @return <code>true</code> if this tt standard reply is for affiliates;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isForAffiliates()
    {
        return model.isForAffiliates();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tt standard reply.
     *
     * @param companyId the company ID of this tt standard reply
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this tt standard reply is for affiliates.
     *
     * @param forAffiliates the for affiliates of this tt standard reply
     */
    @Override
    public void setForAffiliates(boolean forAffiliates)
    {
        model.setForAffiliates(forAffiliates);
    }


    /**
     * Sets the primary key of this tt standard reply.
     *
     * @param primaryKey the primary key of this tt standard reply
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reply text of this tt standard reply.
     *
     * @param replyText the reply text of this tt standard reply
     */
    @Override
    public void setReplyText(String replyText)
    {
        model.setReplyText(replyText);
    }


    /**
     * Sets the status of this tt standard reply.
     *
     * @param status the status of this tt standard reply
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the title of this tt standard reply.
     *
     * @param title the title of this tt standard reply
     */
    @Override
    public void setTitle(String title)
    {
        model.setTitle(title);
    }


    /**
     * Sets the tt standard reply index of this tt standard reply.
     *
     * @param ttStandardReplyIndex the tt standard reply index of this tt standard reply
     */
    @Override
    public void setTtStandardReplyIndex(long ttStandardReplyIndex)
    {
        model.setTtStandardReplyIndex(ttStandardReplyIndex);
    }


    /**
     * Sets the visibility of this tt standard reply.
     *
     * @param visibility the visibility of this tt standard reply
     */
    @Override
    public void setVisibility(int visibility)
    {
        model.setVisibility(visibility);
    }


    @Override
    protected TTStandardReplyWrapper wrap(TTStandardReply ttStandardReply)
    {
        return new TTStandardReplyWrapper(ttStandardReply);
    }
}