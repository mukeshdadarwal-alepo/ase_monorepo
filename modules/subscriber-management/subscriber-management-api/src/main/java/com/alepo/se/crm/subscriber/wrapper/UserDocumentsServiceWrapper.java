package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalService;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class UserDocumentsServiceWrapper extends UserDocumentsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserDocumentsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "UserDocuments entity does not belong to the current company";


    public UserDocumentsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserDocumentsLocalService userDocumentsLocalService)
    {
        setWrappedService(userDocumentsLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // CRUD Operations
    @Override
    public UserDocuments addUserDocuments(UserDocuments userDocuments)
    {
        userDocuments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserDocuments(userDocuments);
    }


    @Override
    public UserDocuments createUserDocuments(long documentIndex)
    {
        UserDocuments userDocuments = super.createUserDocuments(documentIndex);
        userDocuments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userDocuments;
    }


    @Override
    public UserDocuments deleteUserDocuments(long documentIndex) throws PortalException
    {
        UserDocuments userDocuments = fetchUserDocuments(documentIndex);
        if (userDocuments == null)
        {
            throw new PortalException("UserDocuments with index " + documentIndex + " does not exist");
        }
        if (userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserDocuments(documentIndex);
    }


    @Override
    public UserDocuments deleteUserDocuments(UserDocuments userDocuments) throws SystemException
    {
        if (userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserDocuments(userDocuments);
    }


    @Override
    public UserDocuments fetchUserDocuments(long documentIndex)
    {
        UserDocuments userDocuments = super.fetchUserDocuments(documentIndex);
        if (userDocuments != null && userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch UserDocuments belonging to different company");
            return null;
        }
        return userDocuments;
    }


    @Override
    public UserDocuments getUserDocuments(long documentIndex) throws PortalException
    {
        UserDocuments userDocuments = super.getUserDocuments(documentIndex);
        if (userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return userDocuments;
    }


    @Override
    public UserDocuments updateUserDocuments(UserDocuments userDocuments) throws SystemException
    {
        if (userDocuments.getCompanyId() == 0)
        {
            userDocuments.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateUserDocuments(userDocuments);
    }


    // List and Count methods
    @Override
    public List<UserDocuments> getUserDocumentses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getUserDocumentsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom methods with company ID handling
    @Override
    public UserDocuments uploadDocument(Map<String, Object> keyparamMap) throws SystemException
    {
        UserDocuments userDocuments = createUserDocuments(0);
        userDocuments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.uploadDocument(keyparamMap);
    }


    @Override
    public void deletePhotoOfSubscriber(long subscriberIndex)
    {
        // The underlying SQL query should be modified to include company ID restriction
        super.deletePhotoOfSubscriber(subscriberIndex);
    }


    @Override
    public boolean isPhotoPresent(long subscriberIndex) throws SystemException
    {
        DynamicQuery dynamicQuery = super.dynamicQuery();
        dynamicQuery = DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery);
        return super.isPhotoPresent(subscriberIndex);
    }


    @Override
    public UserDocuments getSubscriberPic(long subscriberIndex)
    {
        try
        {
            UserDocuments userDocuments = super.getSubscriberPic(subscriberIndex);
            if (userDocuments != null && userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                return null;
            }
            return userDocuments;
        }
        catch (Exception e)
        {
            _logger.warn("Failed to get subscriber picture", e);
            return null;
        }
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserDocuments)
        {
            UserDocuments userDocuments = (UserDocuments) persistedModel;
            if (userDocuments.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserDocuments)
        {
            ((UserDocuments) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // ActionableDynamicQuery methods
    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}