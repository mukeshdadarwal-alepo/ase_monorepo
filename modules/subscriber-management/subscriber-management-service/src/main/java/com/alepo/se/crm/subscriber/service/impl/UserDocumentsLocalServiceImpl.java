package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.UserDocumentsLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Implements local service methods for managing user documents. This class provides the
 * concrete implementation of the local service interface for operations related to
 * UserDocuments entities, such as uploading, updating, and deleting documents.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.UserDocuments", service = AopService.class)
public class UserDocumentsLocalServiceImpl extends UserDocumentsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.UserDocumentsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil</code>.
     */

    protected static final Log logger = LogFactoryUtil.getLog(UserDocumentsLocalServiceImpl.class);


    /**
     * Handles the upload of a document and creates a new UserDocuments entity. This
     * method takes a map of parameters which includes the necessary information to upload
     * a document and creates a UserDocuments entity to represent this document in the
     * system.
     *
     * @param keyparamMap A map containing the parameters required for the document
     *            upload.
     * @return The newly created UserDocuments entity representing the uploaded document.
     * @throws SystemException If there is a system-level failure during the upload
     *             process.
     *
     * @AIGeneratedComment.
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


    /**
     * Deletes the photo of a subscriber identified by the subscriber index. This method
     * removes the associated UserDocuments entity that contains the subscriber's photo,
     * effectively deleting the photo from the system.
     *
     * @param subscriberIndex The unique index of the subscriber whose photo is to be
     *            deleted.
     *
     * @AIGeneratedComment.
     */
    public void deletePhotoOfSubscriber(long subscriberIndex)
    {
        String deleteQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER.USER_DOCUMENTS.DELETE_SUBSCRIBER_PHOTO");
        deleteQuery = deleteQuery.replace("${SUBSCRIBER_INDEX}", String.valueOf(subscriberIndex));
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


    /**
     * Updates the user documents data in the system. This method is used to update the
     * information of a UserDocuments entity, such as changing the attached documents or
     * updating metadata.
     *
     * @param userDocuments The UserDocuments entity with updated information.
     * @return The updated UserDocuments entity after persistence.
     * @throws SystemException If there is a system-level failure during the update
     *             process.
     *
     * @AIGeneratedComment.
     */
    public UserDocuments updateUserDocuments(UserDocuments userDocuments) throws SystemException
    {
        userDocuments.setNew(false);
        userDocuments.setLastModifiedDate(new Date());
        return super.updateUserDocuments(userDocuments);
    }


    /**
     * Checks if a photo is associated with the given subscriber index. This method
     * determines whether a subscriber's photo exists in the system by checking the
     * corresponding UserDocuments entity.
     *
     * @param subscriberIndex The unique index of the subscriber to check for a photo.
     * @return true if a photo is present, false otherwise.
     * @throws SystemException If there is a system-level failure during the operation.
     *
     * @AIGeneratedComment.
     */
    public boolean isPhotoPresent(long subscriberIndex) throws SystemException
    {
        DynamicQuery dynamicQuery = UserDocumentsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("document").eq("Subscriber photograph"));
        dynamicQuery.setProjection(ProjectionFactoryUtil.count("documentIndex"));
        List<Object> list = UserDocumentsLocalServiceUtil.dynamicQuery(dynamicQuery);
        if (list != null && list.size() != 0)
        {
            Long count = (Long) list.get(0);
            if (count != null && count >= 1)
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Retrieves the profile picture associated with a given subscriber. The method
     * fetches the UserDocuments entity where the subscriber's picture is stored.
     *
     * @param subscriberIndex The unique index of the subscriber whose picture is to be
     *            retrieved.
     * @return The UserDocuments entity containing the subscriber's picture, or null if
     *         not found.
     *
     * @AIGeneratedComment.
     */
    public UserDocuments getSubscriberPic(long subscriberIndex)
    {
        try
        {
            return userDocumentsPersistence.findBySubscriberDocument(subscriberIndex, "Subscriber photograph", CompanyThreadLocal.getCompanyId());
        }
        catch (Exception e)
        {
            logger.warn("The profile picture is not set!");
        }
        return null;
    }
}
