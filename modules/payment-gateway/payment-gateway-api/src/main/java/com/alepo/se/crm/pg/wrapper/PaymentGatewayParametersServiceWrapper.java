package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalService;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class PaymentGatewayParametersServiceWrapper extends PaymentGatewayParametersLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "PaymentGatewayParameters entity does not belong to the current company";


    public PaymentGatewayParametersServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentGatewayParametersLocalService paymentGatewayParametersLocalService)
    {
        setWrappedService(paymentGatewayParametersLocalService);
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
    public PaymentGatewayParameters addPaymentGatewayParameters(PaymentGatewayParameters paymentGatewayParameters) throws SystemException
    {
        paymentGatewayParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPaymentGatewayParameters(paymentGatewayParameters);
    }


    @Override
    public PaymentGatewayParameters createPaymentGatewayParameters(long parameterIndex)
    {
        PaymentGatewayParameters parameters = super.createPaymentGatewayParameters(parameterIndex);
        parameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return parameters;
    }


    @Override
    public PaymentGatewayParameters fetchPaymentGatewayParameters(long parameterIndex)
    {
        PaymentGatewayParameters parameters = super.fetchPaymentGatewayParameters(parameterIndex);
        if (parameters != null && parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return parameters;
    }


    @Override
    public PaymentGatewayParameters getPaymentGatewayParameters(long parameterIndex) throws PortalException
    {
        PaymentGatewayParameters parameters = super.getPaymentGatewayParameters(parameterIndex);
        if (parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return parameters;
    }


    @Override
    public PaymentGatewayParameters updatePaymentGatewayParameters(PaymentGatewayParameters paymentGatewayParameters)
    {
        if (paymentGatewayParameters.getCompanyId() == 0)
        {
            paymentGatewayParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (paymentGatewayParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePaymentGatewayParameters(paymentGatewayParameters);
    }


    @Override
    public void deleteByGatewayIndex(long gatewayIndex) throws Exception
    {
        List<PaymentGatewayParameters> parameters = findByGatewayIndex(gatewayIndex);
        for (PaymentGatewayParameters param : parameters)
        {
            if (param.getCompanyId() == CompanyThreadLocal.getCompanyId())
            {
                super.deletePaymentGatewayParameters(param);
            }
        }
    }


    // List and Count Methods
    @Override
    public List<PaymentGatewayParameters> getPaymentGatewayParameterses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPaymentGatewayParametersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PaymentGatewayParameters)
        {
            PaymentGatewayParameters parameters = (PaymentGatewayParameters) persistedModel;
            if (parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PaymentGatewayParameters)
        {
            ((PaymentGatewayParameters) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}