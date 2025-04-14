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

import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryService;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryServiceUtil;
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

import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.db.DB;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.jdbc.SqlUpdate;
import com.liferay.portal.kernel.dao.jdbc.SqlUpdateFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.module.framework.service.IdentifiableOSGiService;
import com.liferay.portal.kernel.service.BaseServiceImpl;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.Field;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides the base implementation for the services transactions update history remote
 * service.
 *
 * <p>
 * This implementation exists only as a container for the default service methods
 * generated by ServiceBuilder. All custom service methods should be put in
 * {@link com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsUpdateHistoryServiceImpl}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsUpdateHistoryServiceImpl
 * @generated
 */
public abstract class ServicesTransactionsUpdateHistoryServiceBaseImpl extends BaseServiceImpl
        implements
            AopService,
            IdentifiableOSGiService,
            ServicesTransactionsUpdateHistoryService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Use
     * <code>ServicesTransactionsUpdateHistoryService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>ServicesTransactionsUpdateHistoryServiceUtil</code>.
     */
    @Deactivate
    protected void deactivate()
    {
        _setServiceUtilService(null);
    }


    @Override
    public Class<?>[] getAopInterfaces()
    {
        return new Class<?>[]{ServicesTransactionsUpdateHistoryService.class, IdentifiableOSGiService.class};
    }


    @Override
    public void setAopProxy(Object aopProxy)
    {
        servicesTransactionsUpdateHistoryService = (ServicesTransactionsUpdateHistoryService) aopProxy;
        _setServiceUtilService(servicesTransactionsUpdateHistoryService);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return ServicesTransactionsUpdateHistoryService.class.getName();
    }


    protected Class<?> getModelClass()
    {
        return ServicesTransactionsUpdateHistory.class;
    }


    protected String getModelClassName()
    {
        return ServicesTransactionsUpdateHistory.class.getName();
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
            DataSource dataSource = servicesTransactionsUpdateHistoryPersistence.getDataSource();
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


    private void _setServiceUtilService(ServicesTransactionsUpdateHistoryService servicesTransactionsUpdateHistoryService)
    {
        try
        {
            Field field = ServicesTransactionsUpdateHistoryServiceUtil.class.getDeclaredField("_service");
            field.setAccessible(true);
            field.set(null, servicesTransactionsUpdateHistoryService);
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
    protected com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalService servicesTransactionsUpdateHistoryLocalService;
    protected ServicesTransactionsUpdateHistoryService servicesTransactionsUpdateHistoryService;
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
    protected com.liferay.portal.kernel.service.ClassNameService classNameService;
    @Reference
    protected com.liferay.portal.kernel.service.ResourceLocalService resourceLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.UserLocalService userLocalService;
    @Reference
    protected com.liferay.portal.kernel.service.UserService userService;
}