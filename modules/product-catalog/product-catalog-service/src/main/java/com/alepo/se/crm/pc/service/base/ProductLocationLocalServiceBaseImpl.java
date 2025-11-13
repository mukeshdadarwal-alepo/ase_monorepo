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
import com.alepo.se.crm.pc.model.ProductLocation;
import com.alepo.se.crm.pc.service.ProductLocationLocalService;
import com.alepo.se.crm.pc.service.ProductLocationLocalServiceUtil;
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
 * Provides the base implementation for the product location local service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.pc.service.impl.ProductLocationLocalServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.pc.service.impl.ProductLocationLocalServiceImpl
 * @generated
 */
public abstract class ProductLocationLocalServiceBaseImpl extends BaseLocalServiceImpl
        implements
            AopService,
            IdentifiableOSGiService,
            ProductLocationLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>ProductLocationLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>ProductLocationLocalServiceUtil</code>.
     */

    /**
     * Adds the product location to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public ProductLocation addProductLocation(ProductLocation productLocation)
    {
        productLocation.setNew(true);
        return productLocationPersistence.update(productLocation);
    }


    /**
     * Creates a new product location with the primary key. Does not add the product
     * location to the database.
     *
     * @param productlocationindex the primary key for the new product location
     * @return the new product location
     */
    @Override
    @Transactional(enabled = false)
    public ProductLocation createProductLocation(long productlocationindex)
    {
        return productLocationPersistence.create(productlocationindex);
    }


    /**
     * Deletes the product location with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location that was removed
     * @throws PortalException if a product location with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public ProductLocation deleteProductLocation(long productlocationindex) throws PortalException
    {
        return productLocationPersistence.remove(productlocationindex);
    }


    /**
     * Deletes the product location from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public ProductLocation deleteProductLocation(ProductLocation productLocation)
    {
        return productLocationPersistence.remove(productLocation);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return productLocationPersistence.dslQuery(dslQuery);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        Class<?> clazz = getClass();
        return DynamicQueryFactoryUtil.forClass(ProductLocation.class, clazz.getClassLoader());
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
        return productLocationPersistence.findWithDynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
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
        return productLocationPersistence.findWithDynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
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
        return productLocationPersistence.findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return productLocationPersistence.countWithDynamicQuery(dynamicQuery);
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
        return productLocationPersistence.countWithDynamicQuery(dynamicQuery, projection);
    }


    @Override
    public ProductLocation fetchProductLocation(long productlocationindex)
    {
        return productLocationPersistence.fetchByPrimaryKey(productlocationindex);
    }


    /**
     * Returns the product location with the primary key.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location
     * @throws PortalException if a product location with the primary key could not be
     *             found
     */
    @Override
    public ProductLocation getProductLocation(long productlocationindex) throws PortalException
    {
        return productLocationPersistence.findByPrimaryKey(productlocationindex);
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = new DefaultActionableDynamicQuery();
        actionableDynamicQuery.setBaseLocalService(productLocationLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(ProductLocation.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("productlocationindex");
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = new IndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setBaseLocalService(productLocationLocalService);
        indexableActionableDynamicQuery.setClassLoader(getClassLoader());
        indexableActionableDynamicQuery.setModelClass(ProductLocation.class);
        indexableActionableDynamicQuery.setPrimaryKeyPropertyName("productlocationindex");
        return indexableActionableDynamicQuery;
    }


    protected void initActionableDynamicQuery(ActionableDynamicQuery actionableDynamicQuery)
    {
        actionableDynamicQuery.setBaseLocalService(productLocationLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(ProductLocation.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("productlocationindex");
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return productLocationPersistence.create(((Long) primaryKeyObj).longValue());
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return productLocationLocalService.deleteProductLocation((ProductLocation) persistedModel);
    }


    @Override
    public BasePersistence<ProductLocation> getBasePersistence()
    {
        return productLocationPersistence;
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return productLocationPersistence.findByPrimaryKey(primaryKeyObj);
    }


    /**
     * Returns a range of all the product locations.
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @return the range of product locations
     */
    @Override
    public List<ProductLocation> getProductLocations(int start, int end)
    {
        return productLocationPersistence.findAll(start, end);
    }


    /**
     * Returns the number of product locations.
     *
     * @return the number of product locations
     */
    @Override
    public int getProductLocationsCount()
    {
        return productLocationPersistence.countAll();
    }


    /**
     * Updates the product location in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public ProductLocation updateProductLocation(ProductLocation productLocation)
    {
        return productLocationPersistence.update(productLocation);
    }


    @Deactivate
    protected void deactivate()
    {
        _setLocalServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{ProductLocationLocalService.class, IdentifiableOSGiService.class, PersistedModelLocalService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        productLocationLocalService = (ProductLocationLocalService) aopProxy;
        _setLocalServiceUtilService(productLocationLocalService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return ProductLocationLocalService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return ProductLocation.class;
    }


    protected String getModelClassName()
    {
        return ProductLocation.class.getName();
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
            DataSource dataSource = productLocationPersistence.getDataSource();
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


    private void _setLocalServiceUtilService(ProductLocationLocalService productLocationLocalService)
    {
        try
        {
            Field field = ProductLocationLocalServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, productLocationLocalService);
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
    @Reference
    protected PlanBusinessRuleMappingPersistence planBusinessRuleMappingPersistence;
    @Reference
    protected PlanContractMappingPersistence planContractMappingPersistence;
    @Reference
    protected PlanServiceOptionsPersistence planServiceOptionsPersistence;
    protected ProductLocationLocalService productLocationLocalService;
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