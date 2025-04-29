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
package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.WebhookConfigLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the webhook config local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.WebhookConfigLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.WebhookConfig", service = AopService.class)
public class WebhookConfigLocalServiceImpl extends WebhookConfigLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.WebhookConfigLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil</code>.
     */
    public List<WebhookConfig> getActiveWebhookConfigsByEventType(String eventType, long companyId)
    {
        return this.webhookConfigPersistence.findByActiveEventType(companyId, eventType, true);
    }


    @Indexable(type = IndexableType.REINDEX)
    @Override
    public WebhookConfig addWebhookConfig(WebhookConfig webhookConfig)
    {
        webhookConfig.setNew(true);
        webhookConfig.setSecret(encryptSecret(webhookConfig.getSecret()));
        return webhookConfigPersistence.update(webhookConfig);
    }


    @Indexable(type = IndexableType.REINDEX)
    @Override
    public WebhookConfig updateWebhookConfig(WebhookConfig webhookConfig)
    {
        try
        {
            WebhookConfig webConfig = WebhookConfigLocalServiceUtil.getWebhookConfig(webhookConfig.getWebhookConfigId());
            String secret = decryptSecret(webhookConfig.getSecret());
            if (StringUtils.isBlank(secret) && webConfig.getSecret() != encryptSecret(webhookConfig.getSecret()))
            {
                webhookConfig.setSecret(encryptSecret(webhookConfig.getSecret()));
            }
        }
        catch (Exception e)
        {
        }
        return webhookConfigPersistence.update(webhookConfig);
    }


    private String encryptSecret(String secret)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(secret);
        }
        catch (Exception e)
        {
        }
        return null;
    }


    private String decryptSecret(String secret)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(getClass().getName());
        try
        {
            return algo.decrypt(secret);
        }
        catch (Exception exception)
        {
            return null;
        }
    }
}