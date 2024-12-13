package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.QrCode;
import com.alepo.se.crm.subscriber.service.QrCodeLocalService;
import com.alepo.se.crm.subscriber.service.QrCodeLocalServiceWrapper;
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
public class QrCodeServiceWrapper extends QrCodeLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "QrCode entity does not belong to the current company";


    public QrCodeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(QrCodeLocalService qrCodeLocalService)
    {
        setWrappedService(qrCodeLocalService);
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
    public QrCode addQrCode(QrCode qrCode)
    {
        qrCode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addQrCode(qrCode);
    }


    @Override
    public QrCode createQrCode(long qrCodeIndex)
    {
        QrCode qrCode = super.createQrCode(qrCodeIndex);
        qrCode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return qrCode;
    }


    @Override
    public QrCode deleteQrCode(long qrCodeIndex) throws PortalException
    {
        QrCode qrCode = fetchQrCode(qrCodeIndex);
        if (qrCode == null)
        {
            throw new PortalException("QrCode with index " + qrCodeIndex + " does not exist");
        }
        if (qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteQrCode(qrCodeIndex);
    }


    @Override
    public QrCode deleteQrCode(QrCode qrCode)
    {
        if (qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteQrCode(qrCode);
    }


    @Override
    public QrCode fetchQrCode(long qrCodeIndex)
    {
        QrCode qrCode = super.fetchQrCode(qrCodeIndex);
        if (qrCode != null && qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return qrCode;
    }


    @Override
    public QrCode getQrCode(long qrCodeIndex) throws PortalException
    {
        QrCode qrCode = super.getQrCode(qrCodeIndex);
        if (qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return qrCode;
    }


    @Override
    public QrCode updateQrCode(QrCode qrCode)
    {
        if (qrCode.getCompanyId() == 0)
        {
            qrCode.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateQrCode(qrCode);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public QrCode getQrCodeBySubscriberIndex(long subscriberIndex)
    {
        QrCode qrCode = super.getQrCodeBySubscriberIndex(subscriberIndex);
        if (qrCode != null && qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return qrCode;
    }


    // List and Count Methods
    @Override
    public List<QrCode> getQrCodes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getQrCodesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof QrCode)
        {
            QrCode qrCode = (QrCode) persistedModel;
            if (qrCode.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof QrCode)
        {
            ((QrCode) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}