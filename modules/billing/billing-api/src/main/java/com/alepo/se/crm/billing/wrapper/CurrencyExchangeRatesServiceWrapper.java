package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.CurrencyExchangeRates;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalService;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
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
public class CurrencyExchangeRatesServiceWrapper extends CurrencyExchangeRatesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CurrencyExchangeRatesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CurrencyExchangeRates entity does not belong to the current company";


    public CurrencyExchangeRatesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CurrencyExchangeRatesLocalService currencyExchangeRatesLocalService)
    {
        setWrappedService(currencyExchangeRatesLocalService);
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
    public CurrencyExchangeRates addCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates) throws SystemException
    {
        currencyExchangeRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCurrencyExchangeRates(currencyExchangeRates);
    }


    @Override
    public CurrencyExchangeRates createCurrencyExchangeRates(long exchangeRateId)
    {
        CurrencyExchangeRates currencyExchangeRates = super.createCurrencyExchangeRates(exchangeRateId);
        currencyExchangeRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return currencyExchangeRates;
    }


    @Override
    public CurrencyExchangeRates deleteCurrencyExchangeRates(long exchangeRateId) throws PortalException
    {
        CurrencyExchangeRates currencyExchangeRates = fetchCurrencyExchangeRates(exchangeRateId);
        if (currencyExchangeRates == null)
        {
            throw new PortalException("CurrencyExchangeRates with ID " + exchangeRateId + " does not exist");
        }
        if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCurrencyExchangeRates(exchangeRateId);
    }


    @Override
    public CurrencyExchangeRates deleteCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates)
    {
        if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCurrencyExchangeRates(currencyExchangeRates);
    }


    @Override
    public CurrencyExchangeRates fetchCurrencyExchangeRates(long exchangeRateId)
    {
        CurrencyExchangeRates currencyExchangeRates = super.fetchCurrencyExchangeRates(exchangeRateId);
        if (currencyExchangeRates != null && currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return currencyExchangeRates;
    }


    @Override
    public CurrencyExchangeRates getCurrencyExchangeRates(long exchangeRateId) throws PortalException
    {
        CurrencyExchangeRates currencyExchangeRates = super.getCurrencyExchangeRates(exchangeRateId);
        if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return currencyExchangeRates;
    }


    @Override
    public CurrencyExchangeRates updateCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates)
    {
        if (currencyExchangeRates.getCompanyId() == 0)
        {
            currencyExchangeRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCurrencyExchangeRates(currencyExchangeRates);
    }


    // Business Methods from LocalServiceImpl
    @Override
    public JSONObject convertCurrency(double amount, String foreignCurrency) throws AlepoRollBackException
    {
        return super.convertCurrency(amount, foreignCurrency);
    }


    @Override
    public JSONObject convertCurrencyForBill(long subscriberIndex, long invoiceNumber, String foreignCurrency) throws AlepoRollBackException
    {
        return super.convertCurrencyForBill(subscriberIndex, invoiceNumber, foreignCurrency);
    }


    @Override
    public CurrencyExchangeRates getCurrencyExchangeRate(String fromCurrency, String toCurrency)
            throws SystemException, com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        DynamicQuery dynamicQuery = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("fromCurrencyName", fromCurrency)).add(RestrictionsFactoryUtil.eq("toCurrencyName", toCurrency)))
                .addOrder(OrderFactoryUtil.desc("importDate"));
        dynamicQuery.setLimit(0, 1);
        List<CurrencyExchangeRates> rates = dynamicQuery(dynamicQuery);
        if (rates.isEmpty())
        {
            throw new com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException();
        }
        return rates.get(0);
    }


    // List and Count Methods
    @Override
    public List<CurrencyExchangeRates> getCurrencyExchangeRateses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getCurrencyExchangeRatesesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


    // ActionableDynamicQuery Methods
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
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CurrencyExchangeRates)
        {
            ((CurrencyExchangeRates) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CurrencyExchangeRates)
        {
            CurrencyExchangeRates currencyExchangeRates = (CurrencyExchangeRates) persistedModel;
            if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof CurrencyExchangeRates)
        {
            CurrencyExchangeRates currencyExchangeRates = (CurrencyExchangeRates) persistedModel;
            if (currencyExchangeRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}