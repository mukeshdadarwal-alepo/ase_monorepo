package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.QrCodeHistory;
import com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalService;
import com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalServiceWrapper;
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
public class QrCodeHistoryServiceWrapper extends QrCodeHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(QrCodeHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "QrCodeHistory entity does not belong to the current company";


    public QrCodeHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(QrCodeHistoryLocalService qrCodeHistoryLocalService)
    {
        setWrappedService(qrCodeHistoryLocalService);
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
    public QrCodeHistory addQrCodeHistory(QrCodeHistory qrCodeHistory) throws SystemException
    {
        qrCodeHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addQrCodeHistory(qrCodeHistory);
    }


    @Override
    public QrCodeHistory createQrCodeHistory(long qrCodeHistoryIndex)
    {
        QrCodeHistory qrCodeHistory = super.createQrCodeHistory(qrCodeHistoryIndex);
        qrCodeHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return qrCodeHistory;
    }


    @Override
    public QrCodeHistory deleteQrCodeHistory(long qrCodeHistoryIndex) throws PortalException
    {
        QrCodeHistory qrCodeHistory = fetchQrCodeHistory(qrCodeHistoryIndex);
        if (qrCodeHistory == null)
        {
            throw new PortalException("QrCodeHistory with index " + qrCodeHistoryIndex + " does not exist");
        }
        if (qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteQrCodeHistory(qrCodeHistoryIndex);
    }


    @Override
    public QrCodeHistory deleteQrCodeHistory(QrCodeHistory qrCodeHistory) throws SystemException
    {
        if (qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteQrCodeHistory(qrCodeHistory);
    }


    @Override
    public QrCodeHistory fetchQrCodeHistory(long qrCodeHistoryIndex)
    {
        QrCodeHistory qrCodeHistory = super.fetchQrCodeHistory(qrCodeHistoryIndex);
        if (qrCodeHistory != null && qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch QrCodeHistory belonging to different company");
            return null;
        }
        return qrCodeHistory;
    }


    @Override
    public QrCodeHistory getQrCodeHistory(long qrCodeHistoryIndex) throws PortalException
    {
        QrCodeHistory qrCodeHistory = super.getQrCodeHistory(qrCodeHistoryIndex);
        if (qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return qrCodeHistory;
    }


    @Override
    public QrCodeHistory updateQrCodeHistory(QrCodeHistory qrCodeHistory)
    {
        if (qrCodeHistory.getCompanyId() == 0)
        {
            qrCodeHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateQrCodeHistory(qrCodeHistory);
    }


    // List and Count methods
    @Override
    public List<QrCodeHistory> getQrCodeHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getQrCodeHistoriesCount()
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
        if (persistedModel instanceof QrCodeHistory)
        {
            QrCodeHistory qrCodeHistory = (QrCodeHistory) persistedModel;
            if (qrCodeHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof QrCodeHistory)
        {
            ((QrCodeHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}