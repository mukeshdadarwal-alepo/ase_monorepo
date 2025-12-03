package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;
import com.alepo.se.crm.pg.service.WebPaymentRetryResponseLocalService;
import com.alepo.se.crm.pg.service.WebPaymentRetryResponseLocalServiceWrapper;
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
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class WebPaymentRetryResponseServiceWrapper extends WebPaymentRetryResponseLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(WebPaymentRetryResponseServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "WebPaymentRetryResponse entity does not belong to the current company";


    public WebPaymentRetryResponseServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(WebPaymentRetryResponseLocalService webPaymentRetryResponseLocalService)
    {
        setWrappedService(webPaymentRetryResponseLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public WebPaymentRetryResponse addWebPaymentRetryResponse(WebPaymentRetryResponse webPaymentRetryResponse) throws SystemException
    {
        webPaymentRetryResponse.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    @Override
    public WebPaymentRetryResponse createWebPaymentRetryResponse(long responseLogIndex)
    {
        WebPaymentRetryResponse webPaymentRetryResponse = super.createWebPaymentRetryResponse(responseLogIndex);
        webPaymentRetryResponse.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentRetryResponse;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public WebPaymentRetryResponse deleteWebPaymentRetryResponse(long responseLogIndex) throws PortalException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = fetchWebPaymentRetryResponse(responseLogIndex);
        if (webPaymentRetryResponse == null)
        {
            throw new PortalException("WebPaymentRetryResponse with index " + responseLogIndex + " does not exist");
        }
        if (webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentRetryResponse(responseLogIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public WebPaymentRetryResponse deleteWebPaymentRetryResponse(WebPaymentRetryResponse webPaymentRetryResponse) throws SystemException
    {
        if (webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    @Override
    public WebPaymentRetryResponse fetchWebPaymentRetryResponse(long responseLogIndex)
    {
        WebPaymentRetryResponse webPaymentRetryResponse = super.fetchWebPaymentRetryResponse(responseLogIndex);
        if (webPaymentRetryResponse != null && webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch WebPaymentRetryResponse belonging to different company");
            return null;
        }
        return webPaymentRetryResponse;
    }


    @Override
    public WebPaymentRetryResponse getWebPaymentRetryResponse(long responseLogIndex) throws PortalException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = super.getWebPaymentRetryResponse(responseLogIndex);
        if (webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return webPaymentRetryResponse;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public WebPaymentRetryResponse updateWebPaymentRetryResponse(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        if (webPaymentRetryResponse.getCompanyId() == 0)
        {
            webPaymentRetryResponse.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    // List and Count methods
    @Override
    public List<WebPaymentRetryResponse> getWebPaymentRetryResponses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebPaymentRetryResponsesCount()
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
        if (persistedModel instanceof WebPaymentRetryResponse)
        {
            WebPaymentRetryResponse webPaymentRetryResponse = (WebPaymentRetryResponse) persistedModel;
            if (webPaymentRetryResponse.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof WebPaymentRetryResponse)
        {
            ((WebPaymentRetryResponse) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}