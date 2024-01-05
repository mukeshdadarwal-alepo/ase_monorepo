/**
 * 
 */
package com.alepo.se.crm.subscriber.utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.portlet.PortletURL;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.search.Document;
import com.liferay.portal.kernel.search.DocumentImpl;
import com.liferay.portal.kernel.search.DocumentSummary;
import com.liferay.portal.kernel.search.Field;
import com.liferay.portal.kernel.search.Indexer;
import com.liferay.portal.kernel.search.SearchEngineUtil;
import com.liferay.portal.kernel.search.SearchException;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.util.PortalUtil;
import com.liferay.portlet.expando.model.ExpandoBridge;
import com.liferay.portlet.expando.util.ExpandoBridgeIndexerUtil;


/**
 * @author alepo
 *
 */
public class SubscriberIndexer implements Indexer
{

    public static final String PORTLET_ID = "subscriberdetails";
    private static final String[] _CLASS_NAMES = new String[]{Subscriber.class.getName()};
    private static final Log logger = LogFactoryUtil.getLog(SubscriberIndexer.class);
    static long companyId = 0L;
    static long groupId = 0L;
    static long userId = 0L;
    public static final String userName = "Admin User";
    public static final String MOBILENUMBER = "mobileNumber";
    public static final String SUBSCRIBER_STATE = "subscriberState";
    public static final String EMAIL = "email";
    public static final String PASSPORT = "passport";
    public static final String CONTRACT_TYPE = "contractType";
    public static final String PLANNAME = "planName";
    public static final String FIRSTNAME = "firstName";
    public static final String LASTNAME = "lastName";


    public SubscriberIndexer()
    {
        try
        {
            companyId = CompanyThreadLocal.getCompanyId();
            if (companyId != 0l)
            {
                Group globalGroup = GroupLocalServiceUtil.getGroup(companyId, "admin");
                groupId = globalGroup.getGroupId();
                userId = UserLocalServiceUtil.getUserIdByScreenName(companyId, "master");
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.search.Indexer#getClassNames()
     */
    @Override
    public String[] getClassNames()
    {
        return _CLASS_NAMES;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.search.Indexer#getDocumentSummary(com.liferay.portal.kernel.search.Document, javax.portlet.PortletURL)
     */
    @Override
    public DocumentSummary getDocumentSummary(Document doc, PortletURL portletURL)
    {
        // Title
        String title = doc.get("subscriberId");
        // Content
        String content = doc.get("firstName");
        content = StringUtil.shorten(content, 200);
        String entryId = doc.get(Field.ENTRY_CLASS_PK);
        portletURL.setParameter("mvcPath", "/ase/subscriberdetails_action");
        portletURL.setParameter("CMD", "view");
        portletURL.setParameter("entryId", entryId);
        return new DocumentSummary(title, content, portletURL);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.search.Indexer#reIndex(java.lang.String, long)
     */
    @Override
    public void reIndex(String className, long classPK) throws SearchException
    {
        try
        {
            SubscriberLocalServiceUtil.reIndex(classPK);
        }
        catch (Exception e)
        {
            throw new SearchException(e);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.search.Indexer#reIndex(java.lang.String[])
     */
    @Override
    public void reIndex(String[] ids) throws SearchException
    {
        try
        {
            SubscriberLocalServiceUtil.reIndex(ids);
        }
        catch (Exception e)
        {
            throw new SearchException(e);
        }
    }


    public void updateEntry(Object object, ExpandoBridge expandoBridge) throws SearchException
    {
        List<Object> entityObject = getSubscriberAndDetailObjects(object);
        Subscriber subscriber = (Subscriber) entityObject.get(0);
        SubscriberDetail subscriberDetail = (SubscriberDetail) entityObject.get(1);
        Document doc = getEntryDocument(subscriber, subscriberDetail, expandoBridge);
        logger.info("Document update UID : " + doc.get(Field.UID));
        SearchEngineUtil.updateDocument(companyId, doc.get(Field.UID), doc);
    }


    private Document getEntryDocument(Subscriber subscriber, SubscriberDetail subscriberDetail, ExpandoBridge expandoBridge)
    {
        logger.debug("Document Entry Company Group User Index : " + companyId + "  " + groupId + "  " + userId);
        String contractType = null;
        String localUserName = PortalUtil.getUserName(userId, userName);
        Document doc = DocumentLocalServiceUtil.createDocument(/* TODO: FIX PRIMARY KEY*/);
        doc.addUID(PORTLET_ID, subscriber.getSubscriberIndex());
        doc.addModifiedDate(new Date());
        doc.addKeyword(Field.COMPANY_ID, companyId);
        doc.addKeyword(Field.PORTLET_ID, PORTLET_ID);
        doc.addKeyword(Field.GROUP_ID, groupId);
        doc.addKeyword(Field.USER_ID, userId);
        doc.addText(Field.USER_NAME, localUserName);
        doc.addText(Field.TITLE, subscriber.getSubscriberId());
        doc.addText(Field.CONTENT, subscriber.getProductName());
        try
        {
            contractType = subscriber.isPrepaid() == true ? "Prepaid" : "Postpaid";
        }
        catch (PortalException | SystemException e)
        {
            e.printStackTrace();
        }
        doc.addText(PLANNAME, subscriber.getProductName());
        doc.addText(FIRSTNAME, subscriberDetail.getFirstName());
        doc.addText(LASTNAME, subscriberDetail.getLastName());
        doc.addText(MOBILENUMBER, subscriberDetail.getMobile());
        doc.addText(SUBSCRIBER_STATE, subscriber.getState().name());
        doc.addText(EMAIL, subscriberDetail.getEmail());
        doc.addText(PASSPORT, subscriberDetail.getUserIdentificationNo());
        doc.addText(CONTRACT_TYPE, contractType);
        doc.addKeyword(Field.ENTRY_CLASS_NAME, Subscriber.class.getName());
        doc.addKeyword(Field.ENTRY_CLASS_PK, subscriber.getSubscriberIndex());
        ExpandoBridgeIndexerUtil.addAttributes(doc, expandoBridge);
        Document updatedDOC = doc;
        try
        {
            updatedDOC = SubscriberIndexerHelper.getInstance().getUpdatedSubscriberDocument(doc, subscriber, subscriberDetail);
        }
        catch (Exception e)
        {
            logger.error("Defined configered fields not indexed : " + e.getMessage());
            logger.debug(e);
        }
        return updatedDOC;
    }


    private List<Object> getSubscriberAndDetailObjects(Object object)
    {
        List<Object> entityObject = new ArrayList<Object>();
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        try
        {
            if (object instanceof Subscriber)
            {
                subscriber = (Subscriber) object;
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            }
            if (object instanceof SubscriberDetail)
            {
                subscriberDetail = (SubscriberDetail) object;
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex());
            }
            entityObject.add(subscriber);
            entityObject.add(subscriberDetail);
        }
        catch (PortalException | SystemException e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return entityObject;
    }


    public Entry deleteEntry(long entryId) throws SearchException
    {
        SearchEngineUtil.deleteDocument(companyId, getEntryUID(entryId));
    }


    public String getEntryUID(long entryId)
    {
        Document doc = DocumentLocalServiceUtil.createDocument(/* TODO: FIX PRIMARY KEY*/);
        doc.addUID(PORTLET_ID, entryId);
        return doc.get(Field.UID);
    }
}