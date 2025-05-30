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
package com.alepo.se.crm.subscriber.service.base;

import com.alepo.se.crm.subscriber.model.ManualPromotion;
import com.alepo.se.crm.subscriber.service.ManualPromotionLocalService;
import com.alepo.se.crm.subscriber.service.ManualPromotionLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.persistence.AirtimeTransferHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.BankInstancesPersistence;
import com.alepo.se.crm.subscriber.service.persistence.BillTestTargetPersistence;
import com.alepo.se.crm.subscriber.service.persistence.BillTestUsersPersistence;
import com.alepo.se.crm.subscriber.service.persistence.BillingAllowancePromotionPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ChatbotLogsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CreditLineStatementPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CreditTransferHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CustomQueryFinder;
import com.alepo.se.crm.subscriber.service.persistence.CustomQueryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CustomerPasswordPolicyPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CustomerViewHistoryTabPersistence;
import com.alepo.se.crm.subscriber.service.persistence.CustomerViewTabPersistence;
import com.alepo.se.crm.subscriber.service.persistence.DunningNotificationLogsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.FinancialTransactionsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.FreezeRequestsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ManualPromotionPersistence;
import com.alepo.se.crm.subscriber.service.persistence.PasswordHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.PinHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.PortRequestsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.QrCodeHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.QrCodePersistence;
import com.alepo.se.crm.subscriber.service.persistence.RecurringGiftTransferPersistence;
import com.alepo.se.crm.subscriber.service.persistence.RefillHistoryAllowancePersistence;
import com.alepo.se.crm.subscriber.service.persistence.RefillHistoryLogPersistence;
import com.alepo.se.crm.subscriber.service.persistence.RewardPointsStatementPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SMDPRequestLogsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ServiceStatusHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ServiceTransactionsBankMappingPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ServicesTransactionsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.ServicesTransactionsUpdateHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberAccountPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberDetailPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberHierarchyPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberOTPLogPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberRewardPointHistoryPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberRewardPointPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SubscriptionIdentifierPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SwitchProductConfigEOPDetailsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.SwitchProductConfigEOPPersistence;
import com.alepo.se.crm.subscriber.service.persistence.UserBankLogPersistence;
import com.alepo.se.crm.subscriber.service.persistence.UserDocumentsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.UserPromotionPersistence;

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
 * Provides the base implementation for the manual promotion local service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.subscriber.service.impl.ManualPromotionLocalServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.subscriber.service.impl.ManualPromotionLocalServiceImpl
 * @generated
 */
public abstract class ManualPromotionLocalServiceBaseImpl extends BaseLocalServiceImpl
        implements
            AopService,
            IdentifiableOSGiService,
            ManualPromotionLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>ManualPromotionLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>ManualPromotionLocalServiceUtil</code>.
     */
    /**
     * Adds the manual promotion to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public ManualPromotion addManualPromotion(ManualPromotion manualPromotion)
    {
        manualPromotion.setNew(true);
        return manualPromotionPersistence.update(manualPromotion);
    }


    /**
     * Creates a new manual promotion with the primary key. Does not add the manual
     * promotion to the database.
     *
     * @param manualPromotionIndex the primary key for the new manual promotion
     * @return the new manual promotion
     */
    @Override
    @Transactional(enabled = false)
    public ManualPromotion createManualPromotion(long manualPromotionIndex)
    {
        return manualPromotionPersistence.create(manualPromotionIndex);
    }


    /**
     * Deletes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws PortalException if a manual promotion with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public ManualPromotion deleteManualPromotion(long manualPromotionIndex) throws PortalException
    {
        return manualPromotionPersistence.remove(manualPromotionIndex);
    }


    /**
     * Deletes the manual promotion from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public ManualPromotion deleteManualPromotion(ManualPromotion manualPromotion)
    {
        return manualPromotionPersistence.remove(manualPromotion);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return manualPromotionPersistence.dslQuery(dslQuery);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        Class<?> clazz = getClass();
        return DynamicQueryFactoryUtil.forClass(ManualPromotion.class, clazz.getClassLoader());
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
        return manualPromotionPersistence.findWithDynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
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
        return manualPromotionPersistence.findWithDynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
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
        return manualPromotionPersistence.findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return manualPromotionPersistence.countWithDynamicQuery(dynamicQuery);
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
        return manualPromotionPersistence.countWithDynamicQuery(dynamicQuery, projection);
    }


    @Override
    public ManualPromotion fetchManualPromotion(long manualPromotionIndex)
    {
        return manualPromotionPersistence.fetchByPrimaryKey(manualPromotionIndex);
    }


    /**
     * Returns the manual promotion with the primary key.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion
     * @throws PortalException if a manual promotion with the primary key could not be
     *             found
     */
    @Override
    public ManualPromotion getManualPromotion(long manualPromotionIndex) throws PortalException
    {
        return manualPromotionPersistence.findByPrimaryKey(manualPromotionIndex);
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = new DefaultActionableDynamicQuery();
        actionableDynamicQuery.setBaseLocalService(manualPromotionLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(ManualPromotion.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("manualPromotionIndex");
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = new IndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setBaseLocalService(manualPromotionLocalService);
        indexableActionableDynamicQuery.setClassLoader(getClassLoader());
        indexableActionableDynamicQuery.setModelClass(ManualPromotion.class);
        indexableActionableDynamicQuery.setPrimaryKeyPropertyName("manualPromotionIndex");
        return indexableActionableDynamicQuery;
    }


    protected void initActionableDynamicQuery(ActionableDynamicQuery actionableDynamicQuery)
    {
        actionableDynamicQuery.setBaseLocalService(manualPromotionLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(ManualPromotion.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("manualPromotionIndex");
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return manualPromotionPersistence.create(((Long) primaryKeyObj).longValue());
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return manualPromotionLocalService.deleteManualPromotion((ManualPromotion) persistedModel);
    }


    @Override
    public BasePersistence<ManualPromotion> getBasePersistence()
    {
        return manualPromotionPersistence;
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return manualPromotionPersistence.findByPrimaryKey(primaryKeyObj);
    }


    /**
     * Returns a range of all the manual promotions.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of manual promotions
     */
    @Override
    public List<ManualPromotion> getManualPromotions(int start, int end)
    {
        return manualPromotionPersistence.findAll(start, end);
    }


    /**
     * Returns the number of manual promotions.
     *
     * @return the number of manual promotions
     */
    @Override
    public int getManualPromotionsCount()
    {
        return manualPromotionPersistence.countAll();
    }


    /**
     * Updates the manual promotion in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public ManualPromotion updateManualPromotion(ManualPromotion manualPromotion)
    {
        return manualPromotionPersistence.update(manualPromotion);
    }


    @Deactivate
    protected void deactivate()
    {
        _setLocalServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{ManualPromotionLocalService.class, IdentifiableOSGiService.class, PersistedModelLocalService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        manualPromotionLocalService = (ManualPromotionLocalService) aopProxy;
        _setLocalServiceUtilService(manualPromotionLocalService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return ManualPromotionLocalService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return ManualPromotion.class;
    }


    protected String getModelClassName()
    {
        return ManualPromotion.class.getName();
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
            DataSource dataSource = manualPromotionPersistence.getDataSource();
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


    private void _setLocalServiceUtilService(ManualPromotionLocalService manualPromotionLocalService)
    {
        try
        {
            Field field = ManualPromotionLocalServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, manualPromotionLocalService);
        }
        catch (ReflectiveOperationException reflectiveOperationException)
        {
            throw new RuntimeException(reflectiveOperationException);
        }
    }

    @Reference
    protected AirtimeTransferHistoryPersistence airtimeTransferHistoryPersistence;
    @Reference
    protected BankInstancesPersistence bankInstancesPersistence;
    @Reference
    protected BillingAllowancePromotionPersistence billingAllowancePromotionPersistence;
    @Reference
    protected BillTestTargetPersistence billTestTargetPersistence;
    @Reference
    protected BillTestUsersPersistence billTestUsersPersistence;
    @Reference
    protected ChatbotLogsPersistence chatbotLogsPersistence;
    @Reference
    protected CreditLineStatementPersistence creditLineStatementPersistence;
    @Reference
    protected CreditTransferHistoryPersistence creditTransferHistoryPersistence;
    @Reference
    protected CustomerPasswordPolicyPersistence customerPasswordPolicyPersistence;
    @Reference
    protected CustomerViewHistoryTabPersistence customerViewHistoryTabPersistence;
    @Reference
    protected CustomerViewTabPersistence customerViewTabPersistence;
    @Reference
    protected CustomQueryPersistence customQueryPersistence;
    @Reference
    protected CustomQueryFinder customQueryFinder;
    @Reference
    protected DunningNotificationLogsPersistence dunningNotificationLogsPersistence;
    @Reference
    protected FinancialTransactionsPersistence financialTransactionsPersistence;
    @Reference
    protected FreezeRequestsPersistence freezeRequestsPersistence;
    protected ManualPromotionLocalService manualPromotionLocalService;
    @Reference
    protected ManualPromotionPersistence manualPromotionPersistence;
    @Reference
    protected PasswordHistoryPersistence passwordHistoryPersistence;
    @Reference
    protected PinHistoryPersistence pinHistoryPersistence;
    @Reference
    protected PortRequestsPersistence portRequestsPersistence;
    @Reference
    protected QrCodePersistence qrCodePersistence;
    @Reference
    protected QrCodeHistoryPersistence qrCodeHistoryPersistence;
    @Reference
    protected RecurringGiftTransferPersistence recurringGiftTransferPersistence;
    @Reference
    protected RefillHistoryAllowancePersistence refillHistoryAllowancePersistence;
    @Reference
    protected RefillHistoryLogPersistence refillHistoryLogPersistence;
    @Reference
    protected RewardPointsStatementPersistence rewardPointsStatementPersistence;
    @Reference
    protected ServiceStatusHistoryPersistence serviceStatusHistoryPersistence;
    @Reference
    protected ServicesTransactionsPersistence servicesTransactionsPersistence;
    @Reference
    protected ServicesTransactionsUpdateHistoryPersistence servicesTransactionsUpdateHistoryPersistence;
    @Reference
    protected ServiceTransactionsBankMappingPersistence serviceTransactionsBankMappingPersistence;
    @Reference
    protected SMDPRequestLogsPersistence smdpRequestLogsPersistence;
    @Reference
    protected SubscriberPersistence subscriberPersistence;
    @Reference
    protected SubscriberAccountPersistence subscriberAccountPersistence;
    @Reference
    protected SubscriberDetailPersistence subscriberDetailPersistence;
    @Reference
    protected SubscriberHierarchyPersistence subscriberHierarchyPersistence;
    @Reference
    protected SubscriberNotificationPreferencesPersistence subscriberNotificationPreferencesPersistence;
    @Reference
    protected SubscriberOTPLogPersistence subscriberOTPLogPersistence;
    @Reference
    protected SubscriberRewardPointPersistence subscriberRewardPointPersistence;
    @Reference
    protected SubscriberRewardPointHistoryPersistence subscriberRewardPointHistoryPersistence;
    @Reference
    protected SubscriptionIdentifierPersistence subscriptionIdentifierPersistence;
    @Reference
    protected SwitchProductConfigEOPPersistence switchProductConfigEOPPersistence;
    @Reference
    protected SwitchProductConfigEOPDetailsPersistence switchProductConfigEOPDetailsPersistence;
    @Reference
    protected UserBankLogPersistence userBankLogPersistence;
    @Reference
    protected UserDocumentsPersistence userDocumentsPersistence;
    @Reference
    protected UserPromotionPersistence userPromotionPersistence;
    @Reference
    protected com.liferay.counter.kernel.service.CounterLocalService counterLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.ClassNameLocalService classNameLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.ResourceLocalService resourceLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.UserLocalService userLocalService;
}