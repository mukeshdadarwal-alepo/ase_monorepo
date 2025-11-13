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
package com.alepo.se.crm.pc.service.base;

import com.alepo.se.crm.pc.exception.*;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalService;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.pc.service.persistence.AccountsSwitchFeesPersistence;
import com.alepo.se.crm.pc.service.persistence.AffiliatePlanPersistence;
import com.alepo.se.crm.pc.service.persistence.BillingPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.BusinessRulePersistence;
import com.alepo.se.crm.pc.service.persistence.ChargePolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.ContractPersistence;
import com.alepo.se.crm.pc.service.persistence.CreditTransferLimitsPersistence;
import com.alepo.se.crm.pc.service.persistence.CreditTransferPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.DiscountPoliciesPersistence;
import com.alepo.se.crm.pc.service.persistence.FeesTypePersistence;
import com.alepo.se.crm.pc.service.persistence.FreezeAccountPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.InternetUsageActivityPersistence;
import com.alepo.se.crm.pc.service.persistence.LocationMappingPersistence;
import com.alepo.se.crm.pc.service.persistence.LocationPlanMappingPersistence;
import com.alepo.se.crm.pc.service.persistence.PackageAdvisorActivityLogPersistence;
import com.alepo.se.crm.pc.service.persistence.PackageAdvisorLogPersistence;
import com.alepo.se.crm.pc.service.persistence.PackageAdvisorPersistence;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingPersistence;
import com.alepo.se.crm.pc.service.persistence.PaymentPromotionPolicyDetailPersistence;
import com.alepo.se.crm.pc.service.persistence.PaymentPromotionPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.PlanBusinessRuleMappingPersistence;
import com.alepo.se.crm.pc.service.persistence.PlanContractMappingPersistence;
import com.alepo.se.crm.pc.service.persistence.PlanPersistence;
import com.alepo.se.crm.pc.service.persistence.PlanServiceOptionsPersistence;
import com.alepo.se.crm.pc.service.persistence.ProductLocationPersistence;
import com.alepo.se.crm.pc.service.persistence.PromotionalOfferPersistence;
import com.alepo.se.crm.pc.service.persistence.PromotionalPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.RewardPointPoliciesPersistence;
import com.alepo.se.crm.pc.service.persistence.RolloverPoliciesPersistence;
import com.alepo.se.crm.pc.service.persistence.ServiceAllowancePersistence;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionContractFeesPersistence;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionsFeesPersistence;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionsPersistence;
import com.alepo.se.crm.pc.service.persistence.ServiceParametersPersistence;
import com.alepo.se.crm.pc.service.persistence.ServicesPersistence;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPersistence;
import com.alepo.se.crm.pc.service.persistence.TaxTypesExtendedPersistence;
import com.alepo.se.crm.pc.service.persistence.TaxTypesPersistence;
import com.alepo.se.crm.pc.service.persistence.UsageActivityRangePersistence;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.db.DB;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.jdbc.SqlUpdate;
import com.liferay.portal.kernel.dao.jdbc.SqlUpdateFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DefaultActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.module.framework.service.IdentifiableOSGiService;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalServiceImpl;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.Serializable;

import java.lang.reflect.Field;

import java.util.List;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides the base implementation for the payment promotion policy detail local service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyDetailLocalServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyDetailLocalServiceImpl
 * @generated
 */
public abstract class PaymentPromotionPolicyDetailLocalServiceBaseImpl extends BaseLocalServiceImpl
        implements
            AopService,
            IdentifiableOSGiService,
            PaymentPromotionPolicyDetailLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>PaymentPromotionPolicyDetailLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>PaymentPromotionPolicyDetailLocalServiceUtil</code>.
     */

    /**
     * Adds the payment promotion policy detail to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public PaymentPromotionPolicyDetail addPaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        paymentPromotionPolicyDetail.setNew(true);
        return paymentPromotionPolicyDetailPersistence.update(paymentPromotionPolicyDetail);
    }


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    @Override
    @Transactional(enabled = false)
    public PaymentPromotionPolicyDetail createPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return paymentPromotionPolicyDetailPersistence.create(promotionDetailIndex);
    }


    /**
     * Deletes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException
    {
        return paymentPromotionPolicyDetailPersistence.remove(promotionDetailIndex);
    }


    /**
     * Deletes the payment promotion policy detail from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return paymentPromotionPolicyDetailPersistence.remove(paymentPromotionPolicyDetail);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return paymentPromotionPolicyDetailPersistence.dslQuery(dslQuery);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        Class<?> clazz = getClass();
        return DynamicQueryFactoryUtil.forClass(PaymentPromotionPolicyDetail.class, clazz.getClassLoader());
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return paymentPromotionPolicyDetailPersistence.findWithDynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return paymentPromotionPolicyDetailPersistence.findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return paymentPromotionPolicyDetailPersistence.findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return paymentPromotionPolicyDetailPersistence.countWithDynamicQuery(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return paymentPromotionPolicyDetailPersistence.countWithDynamicQuery(dynamicQuery, projection);
    }


    @Override
    public PaymentPromotionPolicyDetail fetchPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return paymentPromotionPolicyDetailPersistence.fetchByPrimaryKey(promotionDetailIndex);
    }


    /**
     * Returns the payment promotion policy detail with the primary key.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException
    {
        return paymentPromotionPolicyDetailPersistence.findByPrimaryKey(promotionDetailIndex);
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = new DefaultActionableDynamicQuery();
        actionableDynamicQuery.setBaseLocalService(paymentPromotionPolicyDetailLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(PaymentPromotionPolicyDetail.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("promotionDetailIndex");
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = new IndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setBaseLocalService(paymentPromotionPolicyDetailLocalService);
        indexableActionableDynamicQuery.setClassLoader(getClassLoader());
        indexableActionableDynamicQuery.setModelClass(PaymentPromotionPolicyDetail.class);
        indexableActionableDynamicQuery.setPrimaryKeyPropertyName("promotionDetailIndex");
        return indexableActionableDynamicQuery;
    }


    protected void initActionableDynamicQuery(ActionableDynamicQuery actionableDynamicQuery)
    {
        actionableDynamicQuery.setBaseLocalService(paymentPromotionPolicyDetailLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(PaymentPromotionPolicyDetail.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("promotionDetailIndex");
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return paymentPromotionPolicyDetailPersistence.create(((Long) primaryKeyObj).longValue());
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return paymentPromotionPolicyDetailLocalService.deletePaymentPromotionPolicyDetail((PaymentPromotionPolicyDetail) persistedModel);
    }


    @Override
    public BasePersistence<PaymentPromotionPolicyDetail> getBasePersistence()
    {
        return paymentPromotionPolicyDetailPersistence;
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return paymentPromotionPolicyDetailPersistence.findByPrimaryKey(primaryKeyObj);
    }


    /**
     * Returns a range of all the payment promotion policy details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetails(int start, int end)
    {
        return paymentPromotionPolicyDetailPersistence.findAll(start, end);
    }


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    @Override
    public int getPaymentPromotionPolicyDetailsCount()
    {
        return paymentPromotionPolicyDetailPersistence.countAll();
    }


    /**
     * Updates the payment promotion policy detail in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public PaymentPromotionPolicyDetail updatePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return paymentPromotionPolicyDetailPersistence.update(paymentPromotionPolicyDetail);
    }


    @Deactivate
    protected void deactivate()
    {
        _setLocalServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{PaymentPromotionPolicyDetailLocalService.class, IdentifiableOSGiService.class, PersistedModelLocalService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        paymentPromotionPolicyDetailLocalService = (PaymentPromotionPolicyDetailLocalService) aopProxy;
        _setLocalServiceUtilService(paymentPromotionPolicyDetailLocalService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return PaymentPromotionPolicyDetailLocalService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return PaymentPromotionPolicyDetail.class;
    }


    protected String getModelClassName()
    {
        return PaymentPromotionPolicyDetail.class.getName();
    }


    /**
     * Performs a SQL query.
     *
     * @param sql the sql query
     */
    protected void runSQL(String sql)
    {
        try
        {
            DataSource dataSource = paymentPromotionPolicyDetailPersistence.getDataSource();
            DB db = DBManagerUtil.getDB();
            sql = db.buildSQL(sql);
            sql = PortalUtil.transformSQL(sql);
            SqlUpdate sqlUpdate = SqlUpdateFactoryUtil.getSqlUpdate(dataSource, sql);
            sqlUpdate.update();
        }
        catch (Exception exception)
        {
            throw new SystemException(exception);
        }
    }


    private void _setLocalServiceUtilService(PaymentPromotionPolicyDetailLocalService paymentPromotionPolicyDetailLocalService)
    {
        try
        {
            Field field = PaymentPromotionPolicyDetailLocalServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, paymentPromotionPolicyDetailLocalService);
        }
        catch (ReflectiveOperationException reflectiveOperationException)
        {
            throw new RuntimeException(reflectiveOperationException);
        }
    }

    @Reference
    protected AccountsSwitchFeesPersistence accountsSwitchFeesPersistence;
    @Reference
    protected AffiliatePlanPersistence affiliatePlanPersistence;
    @Reference
    protected BillingPolicyPersistence billingPolicyPersistence;
    @Reference
    protected BusinessRulePersistence businessRulePersistence;
    @Reference
    protected ChargePolicyPersistence chargePolicyPersistence;
    @Reference
    protected ContractPersistence contractPersistence;
    @Reference
    protected CreditTransferLimitsPersistence creditTransferLimitsPersistence;
    @Reference
    protected CreditTransferPolicyPersistence creditTransferPolicyPersistence;
    @Reference
    protected DiscountPoliciesPersistence discountPoliciesPersistence;
    @Reference
    protected FeesTypePersistence feesTypePersistence;
    @Reference
    protected FreezeAccountPolicyPersistence freezeAccountPolicyPersistence;
    @Reference
    protected InternetUsageActivityPersistence internetUsageActivityPersistence;
    @Reference
    protected LocationMappingPersistence locationMappingPersistence;
    @Reference
    protected LocationPlanMappingPersistence locationPlanMappingPersistence;
    @Reference
    protected PackageAdvisorPersistence packageAdvisorPersistence;
    @Reference
    protected PackageAdvisorActivityLogPersistence packageAdvisorActivityLogPersistence;
    @Reference
    protected PackageAdvisorLogPersistence packageAdvisorLogPersistence;
    @Reference
    protected ParameterMappingPersistence parameterMappingPersistence;
    @Reference
    protected PaymentPromotionPolicyPersistence paymentPromotionPolicyPersistence;
    protected PaymentPromotionPolicyDetailLocalService paymentPromotionPolicyDetailLocalService;
    @Reference
    protected PaymentPromotionPolicyDetailPersistence paymentPromotionPolicyDetailPersistence;
    @Reference
    protected PlanPersistence planPersistence;
    @Reference
    protected PlanBusinessRuleMappingPersistence planBusinessRuleMappingPersistence;
    @Reference
    protected PlanContractMappingPersistence planContractMappingPersistence;
    @Reference
    protected PlanServiceOptionsPersistence planServiceOptionsPersistence;
    @Reference
    protected ProductLocationPersistence productLocationPersistence;
    @Reference
    protected PromotionalOfferPersistence promotionalOfferPersistence;
    @Reference
    protected PromotionalPolicyPersistence promotionalPolicyPersistence;
    @Reference
    protected RewardPointPoliciesPersistence rewardPointPoliciesPersistence;
    @Reference
    protected RolloverPoliciesPersistence rolloverPoliciesPersistence;
    @Reference
    protected ServiceAllowancePersistence serviceAllowancePersistence;
    @Reference
    protected ServiceOptionContractFeesPersistence serviceOptionContractFeesPersistence;
    @Reference
    protected ServiceOptionsPersistence serviceOptionsPersistence;
    @Reference
    protected ServiceOptionsFeesPersistence serviceOptionsFeesPersistence;
    @Reference
    protected ServiceParametersPersistence serviceParametersPersistence;
    @Reference
    protected ServicesPersistence servicesPersistence;
    @Reference
    protected TagsAndTokensPersistence tagsAndTokensPersistence;
    @Reference
    protected TaxTypesPersistence taxTypesPersistence;
    @Reference
    protected TaxTypesExtendedPersistence taxTypesExtendedPersistence;
    @Reference
    protected UsageActivityRangePersistence usageActivityRangePersistence;
    @Reference
    protected com.liferay.counter.kernel.service.CounterLocalService counterLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.ClassNameLocalService classNameLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.ResourceLocalService resourceLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.UserLocalService userLocalService;
}