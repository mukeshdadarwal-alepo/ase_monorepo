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
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalService;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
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
 * Provides the base implementation for the plan business rule mapping local service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.pc.service.impl.PlanBusinessRuleMappingLocalServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.pc.service.impl.PlanBusinessRuleMappingLocalServiceImpl
 * @generated
 */
public abstract class PlanBusinessRuleMappingLocalServiceBaseImpl extends BaseLocalServiceImpl
        implements
            AopService,
            IdentifiableOSGiService,
            PlanBusinessRuleMappingLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>PlanBusinessRuleMappingLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>PlanBusinessRuleMappingLocalServiceUtil</code>.
     */

    /**
     * Adds the plan business rule mapping to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public PlanBusinessRuleMapping addPlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        planBusinessRuleMapping.setNew(true);
        return planBusinessRuleMappingPersistence.update(planBusinessRuleMapping);
    }


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    @Override
    @Transactional(enabled = false)
    public PlanBusinessRuleMapping createPlanBusinessRuleMapping(long planRuleMappingIndex)
    {
        return planBusinessRuleMappingPersistence.create(planRuleMappingIndex);
    }


    /**
     * Deletes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public PlanBusinessRuleMapping deletePlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException
    {
        return planBusinessRuleMappingPersistence.remove(planRuleMappingIndex);
    }


    /**
     * Deletes the plan business rule mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public PlanBusinessRuleMapping deletePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return planBusinessRuleMappingPersistence.remove(planBusinessRuleMapping);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return planBusinessRuleMappingPersistence.dslQuery(dslQuery);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        Class<?> clazz = getClass();
        return DynamicQueryFactoryUtil.forClass(PlanBusinessRuleMapping.class, clazz.getClassLoader());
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
        return planBusinessRuleMappingPersistence.findWithDynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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
        return planBusinessRuleMappingPersistence.findWithDynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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
        return planBusinessRuleMappingPersistence.findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return planBusinessRuleMappingPersistence.countWithDynamicQuery(dynamicQuery);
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
        return planBusinessRuleMappingPersistence.countWithDynamicQuery(dynamicQuery, projection);
    }


    @Override
    public PlanBusinessRuleMapping fetchPlanBusinessRuleMapping(long planRuleMappingIndex)
    {
        return planBusinessRuleMappingPersistence.fetchByPrimaryKey(planRuleMappingIndex);
    }


    /**
     * Returns the plan business rule mapping with the primary key.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    @Override
    public PlanBusinessRuleMapping getPlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException
    {
        return planBusinessRuleMappingPersistence.findByPrimaryKey(planRuleMappingIndex);
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = new DefaultActionableDynamicQuery();
        actionableDynamicQuery.setBaseLocalService(planBusinessRuleMappingLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(PlanBusinessRuleMapping.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("planRuleMappingIndex");
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = new IndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setBaseLocalService(planBusinessRuleMappingLocalService);
        indexableActionableDynamicQuery.setClassLoader(getClassLoader());
        indexableActionableDynamicQuery.setModelClass(PlanBusinessRuleMapping.class);
        indexableActionableDynamicQuery.setPrimaryKeyPropertyName("planRuleMappingIndex");
        return indexableActionableDynamicQuery;
    }


    protected void initActionableDynamicQuery(ActionableDynamicQuery actionableDynamicQuery)
    {
        actionableDynamicQuery.setBaseLocalService(planBusinessRuleMappingLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(PlanBusinessRuleMapping.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("planRuleMappingIndex");
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return planBusinessRuleMappingPersistence.create(((Long) primaryKeyObj).longValue());
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return planBusinessRuleMappingLocalService.deletePlanBusinessRuleMapping((PlanBusinessRuleMapping) persistedModel);
    }


    @Override
    public BasePersistence<PlanBusinessRuleMapping> getBasePersistence()
    {
        return planBusinessRuleMappingPersistence;
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return planBusinessRuleMappingPersistence.findByPrimaryKey(primaryKeyObj);
    }


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> getPlanBusinessRuleMappings(int start, int end)
    {
        return planBusinessRuleMappingPersistence.findAll(start, end);
    }


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
     */
    @Override
    public int getPlanBusinessRuleMappingsCount()
    {
        return planBusinessRuleMappingPersistence.countAll();
    }


    /**
     * Updates the plan business rule mapping in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public PlanBusinessRuleMapping updatePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return planBusinessRuleMappingPersistence.update(planBusinessRuleMapping);
    }


    @Deactivate
    protected void deactivate()
    {
        _setLocalServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{PlanBusinessRuleMappingLocalService.class, IdentifiableOSGiService.class, PersistedModelLocalService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        planBusinessRuleMappingLocalService = (PlanBusinessRuleMappingLocalService) aopProxy;
        _setLocalServiceUtilService(planBusinessRuleMappingLocalService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return PlanBusinessRuleMappingLocalService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return PlanBusinessRuleMapping.class;
    }


    protected String getModelClassName()
    {
        return PlanBusinessRuleMapping.class.getName();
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
            DataSource dataSource = planBusinessRuleMappingPersistence.getDataSource();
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


    private void _setLocalServiceUtilService(PlanBusinessRuleMappingLocalService planBusinessRuleMappingLocalService)
    {
        try
        {
            Field field = PlanBusinessRuleMappingLocalServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, planBusinessRuleMappingLocalService);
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
    @Reference
    protected PaymentPromotionPolicyDetailPersistence paymentPromotionPolicyDetailPersistence;
    @Reference
    protected PlanPersistence planPersistence;
    protected PlanBusinessRuleMappingLocalService planBusinessRuleMappingLocalService;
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