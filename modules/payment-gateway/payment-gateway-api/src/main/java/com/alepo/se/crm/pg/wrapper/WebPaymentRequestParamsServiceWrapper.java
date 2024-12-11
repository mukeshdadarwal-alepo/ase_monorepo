package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalService;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceWrapper;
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
public class WebPaymentRequestParamsServiceWrapper extends WebPaymentRequestParamsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(WebPaymentRequestParamsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "WebPaymentRequestParams entity does not belong to the current company";


    public WebPaymentRequestParamsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(WebPaymentRequestParamsLocalService webPaymentRequestParamsLocalService)
    {
        setWrappedService(webPaymentRequestParamsLocalService);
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
    public WebPaymentRequestParams addWebPaymentRequestParams(WebPaymentRequestParams webPaymentRequestParams)
    {
        webPaymentRequestParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addWebPaymentRequestParams(webPaymentRequestParams);
    }


    @Override
    public WebPaymentRequestParams createWebPaymentRequestParams(long parameterIndex)
    {
        WebPaymentRequestParams webPaymentRequestParams = super.createWebPaymentRequestParams(parameterIndex);
        webPaymentRequestParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentRequestParams;
    }


    @Override
    public WebPaymentRequestParams deleteWebPaymentRequestParams(long parameterIndex) throws PortalException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchWebPaymentRequestParams(parameterIndex);
        if (webPaymentRequestParams == null)
        {
            throw new PortalException("WebPaymentRequestParams with index " + parameterIndex + " does not exist");
        }
        if (webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentRequestParams(parameterIndex);
    }


    @Override
    public WebPaymentRequestParams deleteWebPaymentRequestParams(WebPaymentRequestParams webPaymentRequestParams)
    {
        if (webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentRequestParams(webPaymentRequestParams);
    }


    @Override
    public WebPaymentRequestParams fetchWebPaymentRequestParams(long parameterIndex)
    {
        WebPaymentRequestParams webPaymentRequestParams = super.fetchWebPaymentRequestParams(parameterIndex);
        if (webPaymentRequestParams != null && webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch WebPaymentRequestParams belonging to different company");
            return null;
        }
        return webPaymentRequestParams;
    }


    @Override
    public WebPaymentRequestParams getWebPaymentRequestParams(long parameterIndex) throws PortalException
    {
        WebPaymentRequestParams webPaymentRequestParams = super.getWebPaymentRequestParams(parameterIndex);
        if (webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return webPaymentRequestParams;
    }


    @Override
    public WebPaymentRequestParams updateWebPaymentRequestParams(WebPaymentRequestParams webPaymentRequestParams)
    {
        if (webPaymentRequestParams.getCompanyId() == 0)
        {
            webPaymentRequestParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateWebPaymentRequestParams(webPaymentRequestParams);
    }


    // List and Count methods
    @Override
    public List<WebPaymentRequestParams> getWebPaymentRequestParamses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebPaymentRequestParamsesCount()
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


    // Persisted Model methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebPaymentRequestParams)
        {
            ((WebPaymentRequestParams) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebPaymentRequestParams)
        {
            WebPaymentRequestParams webPaymentRequestParams = (WebPaymentRequestParams) persistedModel;
            if (webPaymentRequestParams.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}