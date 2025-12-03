package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.UserPromotion;
import com.alepo.se.crm.subscriber.service.UserPromotionLocalService;
import com.alepo.se.crm.subscriber.service.UserPromotionLocalServiceWrapper;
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

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class UserPromotionServiceWrapper extends UserPromotionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserPromotionServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "UserPromotion entity does not belong to the current company";


    public UserPromotionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserPromotionLocalService userPromotionLocalService)
    {
        setWrappedService(userPromotionLocalService);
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
    public UserPromotion addUserPromotion(UserPromotion userPromotion)
    {
        userPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserPromotion(userPromotion);
    }


    @Override
    public UserPromotion createUserPromotion(long userPromotionIndex)
    {
        UserPromotion userPromotion = super.createUserPromotion(userPromotionIndex);
        userPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userPromotion;
    }


    @Override
    public UserPromotion deleteUserPromotion(long userPromotionIndex) throws PortalException
    {
        UserPromotion userPromotion = fetchUserPromotion(userPromotionIndex);
        if (userPromotion == null)
        {
            throw new PortalException("UserPromotion with index " + userPromotionIndex + " does not exist");
        }
        if (userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserPromotion(userPromotionIndex);
    }


    @Override
    public UserPromotion deleteUserPromotion(UserPromotion userPromotion) throws SystemException
    {
        if (userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserPromotion(userPromotion);
    }


    @Override
    public UserPromotion fetchUserPromotion(long userPromotionIndex)
    {
        UserPromotion userPromotion = super.fetchUserPromotion(userPromotionIndex);
        if (userPromotion != null && userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch UserPromotion belonging to different company");
            return null;
        }
        return userPromotion;
    }


    @Override
    public UserPromotion getUserPromotion(long userPromotionIndex) throws PortalException
    {
        UserPromotion userPromotion = super.getUserPromotion(userPromotionIndex);
        if (userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return userPromotion;
    }


    @Override
    public UserPromotion updateUserPromotion(UserPromotion userPromotion)
    {
        if (userPromotion.getCompanyId() == 0)
        {
            userPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateUserPromotion(userPromotion);
    }


    // List and Count methods
    @Override
    public List<UserPromotion> getUserPromotions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getUserPromotionsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserPromotion)
        {
            UserPromotion userPromotion = (UserPromotion) persistedModel;
            if (userPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof UserPromotion)
        {
            ((UserPromotion) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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