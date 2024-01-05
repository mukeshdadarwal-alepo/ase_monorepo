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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.UserDocumentsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the user documents local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.UserDocumentsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.UserDocuments", service = AopService.class)
public class UserDocumentsLocalServiceImpl extends UserDocumentsLocalServiceBaseImpl
{

    protected static final Log logger = LogFactoryUtil.getLog(UserDocumentsLocalServiceImpl.class);


    /**
     * This method is used to upload the user document for verification.
     */
    public UserDocuments uploadDocument(Map<String, Object> keyparamMap) throws SystemException
    {
        UserDocuments userdoucment = UserDocumentsLocalServiceUtil.createUserDocuments(0L);
        userdoucment.setDocumentIndex(CounterLocalServiceUtil.increment(UserDocuments.class.getName()));;
        userdoucment.setCreatedDate(new Date());
        userdoucment.setCreatedBy(GetterUtil.getLong(keyparamMap.getOrDefault("createdBy", "0").toString()));
        userdoucment.setLastModifiedDate(new Date());
        userdoucment.setDescription(GetterUtil.getString(keyparamMap.getOrDefault("description", "").toString()));
        userdoucment.setFilePath(GetterUtil.getString(keyparamMap.get("filePath").toString()));
        userdoucment.setFilename(GetterUtil.getString(keyparamMap.get("Filename").toString()));
        userdoucment.setContentType(GetterUtil.getString(keyparamMap.getOrDefault("ContentType", "").toString()));
        userdoucment.setContentLength(GetterUtil.getLong(keyparamMap.getOrDefault("ContentLength", "0").toString()));
        userdoucment.setSubscriberIndex(GetterUtil.getLong(keyparamMap.get("subscriberIndex").toString(), 0));
        userdoucment.setDocumentType(GetterUtil.getString(keyparamMap.getOrDefault("documentType", "").toString()));
        userdoucment.setDocument(GetterUtil.getString(keyparamMap.getOrDefault("document", "").toString()));
        userdoucment.setVerificationStatus(GetterUtil.getString(keyparamMap.getOrDefault("verificationStatus", "").toString()));
        userdoucment.setIsAffiliateDocument(GetterUtil.getBoolean(keyparamMap.getOrDefault("isAffiliateDocument", "false").toString()));
        userdoucment = UserDocumentsLocalServiceUtil.addUserDocuments(userdoucment);
        return userdoucment;
    }


    public void deletePhotoOfSubscriber(long subscriberIndex)
    {
        String deleteQuery = "delete from userdocuments where document='Subscriber Photograph' and subscriberindex= " + subscriberIndex;
        try
        {
            CustomQueryLocalServiceUtil.queryExecute(deleteQuery, null);
        }
        catch (SystemException e)
        {
            logger.error("Failed To Execute Query [" + deleteQuery + "] - " + e.getMessage());
            logger.trace(e);
        }
    }


    public UserDocuments updateUserDocuments(UserDocuments userDocuments) throws SystemException
    {
        userDocuments.setNew(false);
        userDocuments.setLastModifiedDate(new Date());
        return userDocumentsPersistence.update(userDocuments);
    }


    public boolean isPhotoPresent(long subscriberIndex) throws SystemException
    {
        DynamicQuery dynamicQuery = UserDocumentsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("document").eq("Subscriber photograph"));
        dynamicQuery.setProjection(ProjectionFactoryUtil.count("documentIndex"));
        List<Object> list = UserDocumentsLocalServiceUtil.dynamicQuery(dynamicQuery);
        if (list != null && list.size() != 0)
        {
            Integer count = (Integer) list.get(0);
            if (count != null && count >= 1)
            {
                return true;
            }
        }
        return false;
    }


    public UserDocuments getSubscriberPic(long subscriberIndex)
    {
        try
        {
            return userDocumentsPersistence.findBySubscriberDocument(subscriberIndex, "Subscriber photograph");
        }
        catch (Exception e)
        {
            logger.warn("The profile picture is not set!");
        }
        return null;
    }
}