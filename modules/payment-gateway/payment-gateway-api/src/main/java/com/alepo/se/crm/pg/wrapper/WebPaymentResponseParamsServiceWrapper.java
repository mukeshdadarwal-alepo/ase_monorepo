package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalService;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceWrapper;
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
public class WebPaymentResponseParamsServiceWrapper extends WebPaymentResponseParamsLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "WebPaymentResponseParams entity does not belong to the current company";


    public WebPaymentResponseParamsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(WebPaymentResponseParamsLocalService webPaymentResponseParamsLocalService)
    {
        setWrappedService(webPaymentResponseParamsLocalService);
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
    public WebPaymentResponseParams addWebPaymentResponseParams(WebPaymentResponseParams webPaymentResponseParams)
    {
        webPaymentResponseParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addWebPaymentResponseParams(webPaymentResponseParams);
    }


    @Override
    public WebPaymentResponseParams createWebPaymentResponseParams(long parameterIndex)
    {
        WebPaymentResponseParams params = super.createWebPaymentResponseParams(parameterIndex);
        params.setCompanyId(CompanyThreadLocal.getCompanyId());
        return params;
    }


    @Override
    public WebPaymentResponseParams fetchWebPaymentResponseParams(long parameterIndex)
    {
        WebPaymentResponseParams params = super.fetchWebPaymentResponseParams(parameterIndex);
        if (params != null && params.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return params;
    }


    @Override
    public WebPaymentResponseParams getWebPaymentResponseParams(long parameterIndex) throws PortalException
    {
        WebPaymentResponseParams params = super.getWebPaymentResponseParams(parameterIndex);
        if (params.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return params;
    }


    @Override
    public WebPaymentResponseParams updateWebPaymentResponseParams(WebPaymentResponseParams webPaymentResponseParams)
    {
        if (webPaymentResponseParams.getCompanyId() == 0)
        {
            webPaymentResponseParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webPaymentResponseParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateWebPaymentResponseParams(webPaymentResponseParams);
    }


    // List and Count Methods
    @Override
    public List<WebPaymentResponseParams> getWebPaymentResponseParamses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebPaymentResponseParamsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebPaymentResponseParams)
        {
            WebPaymentResponseParams params = (WebPaymentResponseParams) persistedModel;
            if (params.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof WebPaymentResponseParams)
        {
            ((WebPaymentResponseParams) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}