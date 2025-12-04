package com.alepo.se.crm.pg.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalService;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceWrapper;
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
public class WebPaymentLogsServiceWrapper extends WebPaymentLogsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(WebPaymentLogsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "WebPaymentLogs entity does not belong to the current company";


    public WebPaymentLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(WebPaymentLogsLocalService webPaymentLogsLocalService)
    {
        setWrappedService(webPaymentLogsLocalService);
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
    public WebPaymentLogs addWebPaymentLogs(WebPaymentLogs webPaymentLogs) throws SystemException
    {
        webPaymentLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addWebPaymentLogs(webPaymentLogs);
    }


    @Override
    public WebPaymentLogs createWebPaymentLogs(long paymentLogIndex)
    {
        WebPaymentLogs webPaymentLogs = super.createWebPaymentLogs(paymentLogIndex);
        webPaymentLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentLogs;
    }


    @Override
    public WebPaymentLogs deleteWebPaymentLogs(long paymentLogIndex) throws PortalException
    {
        WebPaymentLogs webPaymentLogs = fetchWebPaymentLogs(paymentLogIndex);
        if (webPaymentLogs == null)
        {
            throw new PortalException("WebPaymentLogs with ID " + paymentLogIndex + " does not exist");
        }
        if (webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentLogs(paymentLogIndex);
    }


    @Override
    public WebPaymentLogs deleteWebPaymentLogs(WebPaymentLogs webPaymentLogs) throws SystemException
    {
        if (webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebPaymentLogs(webPaymentLogs);
    }


    @Override
    public WebPaymentLogs fetchWebPaymentLogs(long paymentLogIndex)
    {
        WebPaymentLogs webPaymentLogs = super.fetchWebPaymentLogs(paymentLogIndex);
        if (webPaymentLogs != null && webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch WebPaymentLogs belonging to different company");
            return null;
        }
        return webPaymentLogs;
    }


    @Override
    public WebPaymentLogs getWebPaymentLogs(long paymentLogIndex) throws PortalException
    {
        WebPaymentLogs webPaymentLogs = super.getWebPaymentLogs(paymentLogIndex);
        if (webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return webPaymentLogs;
    }


    @Override
    public WebPaymentLogs updateWebPaymentLogs(WebPaymentLogs webPaymentLogs)
    {
        if (webPaymentLogs.getCompanyId() == 0)
        {
            webPaymentLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateWebPaymentLogs(webPaymentLogs);
    }


    // List and Count methods
    @Override
    public List<WebPaymentLogs> getWebPaymentLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebPaymentLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebPaymentLogs)
        {
            ((WebPaymentLogs) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebPaymentLogs)
        {
            WebPaymentLogs webPaymentLogs = (WebPaymentLogs) persistedModel;
            if (webPaymentLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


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