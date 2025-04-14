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

import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalService;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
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
 * Provides the base implementation for the freeze requests local service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.subscriber.service.impl.FreezeRequestsLocalServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.subscriber.service.impl.FreezeRequestsLocalServiceImpl
 * @generated
 */
public abstract class FreezeRequestsLocalServiceBaseImpl extends BaseLocalServiceImpl
        implements
            AopService,
            FreezeRequestsLocalService,
            IdentifiableOSGiService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>FreezeRequestsLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>FreezeRequestsLocalServiceUtil</code>.
     */
    /**
     * Adds the freeze requests to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public FreezeRequests addFreezeRequests(FreezeRequests freezeRequests)
    {
        freezeRequests.setNew(true);
        return freezeRequestsPersistence.update(freezeRequests);
    }


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    @Override
    @Transactional(enabled = false)
    public FreezeRequests createFreezeRequests(long freezeRequestIndex)
    {
        return freezeRequestsPersistence.create(freezeRequestIndex);
    }


    /**
     * Deletes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws PortalException if a freeze requests with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public FreezeRequests deleteFreezeRequests(long freezeRequestIndex) throws PortalException
    {
        return freezeRequestsPersistence.remove(freezeRequestIndex);
    }


    /**
     * Deletes the freeze requests from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    @Override
    public FreezeRequests deleteFreezeRequests(FreezeRequests freezeRequests)
    {
        return freezeRequestsPersistence.remove(freezeRequests);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return freezeRequestsPersistence.dslQuery(dslQuery);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        Class<?> clazz = getClass();
        return DynamicQueryFactoryUtil.forClass(FreezeRequests.class, clazz.getClassLoader());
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
        return freezeRequestsPersistence.findWithDynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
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
        return freezeRequestsPersistence.findWithDynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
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
        return freezeRequestsPersistence.findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return freezeRequestsPersistence.countWithDynamicQuery(dynamicQuery);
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
        return freezeRequestsPersistence.countWithDynamicQuery(dynamicQuery, projection);
    }


    @Override
    public FreezeRequests fetchFreezeRequests(long freezeRequestIndex)
    {
        return freezeRequestsPersistence.fetchByPrimaryKey(freezeRequestIndex);
    }


    /**
     * Returns the freeze requests with the primary key.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws PortalException if a freeze requests with the primary key could not be
     *             found
     */
    @Override
    public FreezeRequests getFreezeRequests(long freezeRequestIndex) throws PortalException
    {
        return freezeRequestsPersistence.findByPrimaryKey(freezeRequestIndex);
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = new DefaultActionableDynamicQuery();
        actionableDynamicQuery.setBaseLocalService(freezeRequestsLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(FreezeRequests.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("freezeRequestIndex");
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = new IndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setBaseLocalService(freezeRequestsLocalService);
        indexableActionableDynamicQuery.setClassLoader(getClassLoader());
        indexableActionableDynamicQuery.setModelClass(FreezeRequests.class);
        indexableActionableDynamicQuery.setPrimaryKeyPropertyName("freezeRequestIndex");
        return indexableActionableDynamicQuery;
    }


    protected void initActionableDynamicQuery(ActionableDynamicQuery actionableDynamicQuery)
    {
        actionableDynamicQuery.setBaseLocalService(freezeRequestsLocalService);
        actionableDynamicQuery.setClassLoader(getClassLoader());
        actionableDynamicQuery.setModelClass(FreezeRequests.class);
        actionableDynamicQuery.setPrimaryKeyPropertyName("freezeRequestIndex");
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return freezeRequestsPersistence.create(((Long) primaryKeyObj).longValue());
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return freezeRequestsLocalService.deleteFreezeRequests((FreezeRequests) persistedModel);
    }


    @Override
    public BasePersistence<FreezeRequests> getBasePersistence()
    {
        return freezeRequestsPersistence;
    }


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return freezeRequestsPersistence.findByPrimaryKey(primaryKeyObj);
    }


    /**
     * Returns a range of all the freeze requestses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of freeze requestses
     */
    @Override
    public List<FreezeRequests> getFreezeRequestses(int start, int end)
    {
        return freezeRequestsPersistence.findAll(start, end);
    }


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
     */
    @Override
    public int getFreezeRequestsesCount()
    {
        return freezeRequestsPersistence.countAll();
    }


    /**
     * Updates the freeze requests in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    @Override
    public FreezeRequests updateFreezeRequests(FreezeRequests freezeRequests)
    {
        return freezeRequestsPersistence.update(freezeRequests);
    }


    @Deactivate
    protected void deactivate()
    {
        _setLocalServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{FreezeRequestsLocalService.class, IdentifiableOSGiService.class, PersistedModelLocalService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        freezeRequestsLocalService = (FreezeRequestsLocalService) aopProxy;
        _setLocalServiceUtilService(freezeRequestsLocalService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return FreezeRequestsLocalService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return FreezeRequests.class;
    }


    protected String getModelClassName()
    {
        return FreezeRequests.class.getName();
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
            DataSource dataSource = freezeRequestsPersistence.getDataSource();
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


    private void _setLocalServiceUtilService(FreezeRequestsLocalService freezeRequestsLocalService)
    {
        try
        {
            Field field = FreezeRequestsLocalServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, freezeRequestsLocalService);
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
    protected FreezeRequestsLocalService freezeRequestsLocalService;
    @Reference
    protected FreezeRequestsPersistence freezeRequestsPersistence;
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