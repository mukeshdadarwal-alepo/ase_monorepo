package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalService;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceWrapper;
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
public class PaymentGatewayConfigServiceWrapper extends PaymentGatewayConfigLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PaymentGatewayConfigServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PaymentGatewayConfig entity does not belong to the current company";


    public PaymentGatewayConfigServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentGatewayConfigLocalService paymentGatewayConfigLocalService)
    {
        setWrappedService(paymentGatewayConfigLocalService);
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
    public PaymentGatewayConfig addPaymentGatewayConfig(PaymentGatewayConfig paymentGatewayConfig) throws SystemException
    {
        paymentGatewayConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPaymentGatewayConfig(paymentGatewayConfig);
    }


    @Override
    public PaymentGatewayConfig createPaymentGatewayConfig(long gatewayIndex)
    {
        PaymentGatewayConfig paymentGatewayConfig = super.createPaymentGatewayConfig(gatewayIndex);
        paymentGatewayConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentGatewayConfig;
    }


    @Override
    public PaymentGatewayConfig deletePaymentGatewayConfig(long gatewayIndex) throws PortalException
    {
        PaymentGatewayConfig paymentGatewayConfig = fetchPaymentGatewayConfig(gatewayIndex);
        if (paymentGatewayConfig == null)
        {
            throw new PortalException("PaymentGatewayConfig with index " + gatewayIndex + " does not exist");
        }
        if (paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePaymentGatewayConfig(gatewayIndex);
    }


    @Override
    public PaymentGatewayConfig deletePaymentGatewayConfig(PaymentGatewayConfig paymentGatewayConfig) throws SystemException
    {
        if (paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePaymentGatewayConfig(paymentGatewayConfig);
    }


    @Override
    public PaymentGatewayConfig fetchPaymentGatewayConfig(long gatewayIndex)
    {
        PaymentGatewayConfig paymentGatewayConfig = super.fetchPaymentGatewayConfig(gatewayIndex);
        if (paymentGatewayConfig != null && paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PaymentGatewayConfig belonging to different company");
            return null;
        }
        return paymentGatewayConfig;
    }


    @Override
    public PaymentGatewayConfig getPaymentGatewayConfig(long gatewayIndex) throws PortalException
    {
        PaymentGatewayConfig paymentGatewayConfig = super.getPaymentGatewayConfig(gatewayIndex);
        if (paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return paymentGatewayConfig;
    }


    @Override
    public PaymentGatewayConfig updatePaymentGatewayConfig(PaymentGatewayConfig paymentGatewayConfig)
    {
        if (paymentGatewayConfig.getCompanyId() == 0)
        {
            paymentGatewayConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePaymentGatewayConfig(paymentGatewayConfig);
    }


    // List and Count methods
    @Override
    public List<PaymentGatewayConfig> getPaymentGatewayConfigs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPaymentGatewayConfigsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PaymentGatewayConfig)
        {
            PaymentGatewayConfig paymentGatewayConfig = (PaymentGatewayConfig) persistedModel;
            if (paymentGatewayConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PaymentGatewayConfig)
        {
            ((PaymentGatewayConfig) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}