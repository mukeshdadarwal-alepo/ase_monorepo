package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalService;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceWrapper;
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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ProvisioningLogsServiceWrapper extends ProvisioningLogsLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningLogs entity does not belong to the current company";


    public ProvisioningLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningLogsLocalService provisioningLogsLocalService)
    {
        setWrappedService(provisioningLogsLocalService);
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
    public ProvisioningLogs addProvisioningLogs(ProvisioningLogs provisioningLogs) throws SystemException
    {
        if (GetterUtil.getLong(provisioningLogs.getCompanyId(), 0) == 0)
        {
            provisioningLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.addProvisioningLogs(provisioningLogs);
    }


    @Override
    public ProvisioningLogs createProvisioningLogs(long provisioningLogIndex)
    {
        ProvisioningLogs provisioningLogs = super.createProvisioningLogs(provisioningLogIndex);
        provisioningLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningLogs;
    }


    @Override
    public ProvisioningLogs fetchProvisioningLogs(long provisioningLogIndex)
    {
        ProvisioningLogs provisioningLogs = super.fetchProvisioningLogs(provisioningLogIndex);
        if (provisioningLogs != null && provisioningLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return provisioningLogs;
    }


    @Override
    public ProvisioningLogs getProvisioningLogs(long provisioningLogIndex) throws PortalException
    {
        ProvisioningLogs provisioningLogs = super.getProvisioningLogs(provisioningLogIndex);
        if (provisioningLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return provisioningLogs;
    }


    @Override
    public ProvisioningLogs updateProvisioningLogs(ProvisioningLogs provisioningLogs)
    {
        if (provisioningLogs.getCompanyId() == 0)
        {
            provisioningLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProvisioningLogs(provisioningLogs);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex)
            throws NoSuchProvisioningLogsException, SystemException
    {
        return super.getByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex);
    }


    @Override
    public ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning) throws NoSuchProvisioningLogsException, SystemException
    {
        return super.getByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning);
    }


    @Override
    public ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId) throws NoSuchProvisioningLogsException, SystemException
    {
        return super.getByProvisioningTransactionId(provisioningTransactionId);
    }


    @Override
    public List<ProvisioningLogs> getByUserIndexAndTransactionIndex(long userindex, long serviceTransactionIndex)
            throws NoSuchProvisioningLogsException, SystemException
    {
        return super.getByUserIndexAndTransactionIndex(userindex, serviceTransactionIndex);
    }


    // Additional Methods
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) persistedModel;
            if (provisioningLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public List<ProvisioningLogs> getProvisioningLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProvisioningLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}