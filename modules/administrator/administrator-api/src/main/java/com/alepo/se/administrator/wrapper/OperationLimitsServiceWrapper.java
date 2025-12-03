package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.OperationLimitsLocalService;
import com.alepo.se.administrator.service.OperationLimitsLocalServiceWrapper;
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
public class OperationLimitsServiceWrapper extends OperationLimitsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(OperationLimitsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "OperationLimits entity does not belong to the current company";


    public OperationLimitsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(OperationLimitsLocalService operationLimitsLocalService)
    {
        setWrappedService(operationLimitsLocalService);
    }


    // Custom Implementation Methods
    @Override
    public boolean isOperationExist(long operationsEventIndex)
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.isOperationExist(operationsEventIndex);
    }


    @Override
    public boolean isConfigurationExistForEventAndRoleId(long operationsEventIndex, long roleId)
    {
        // No need to modify as it uses getListByEventAndRoleId which handles company ID
        return super.isConfigurationExistForEventAndRoleId(operationsEventIndex, roleId);
    }


    @Override
    public boolean isConfigurationExistForLimitTypeAndEvent(long operationsEventIndex, int applyLimitFor)
    {
        // No need to modify as it uses getListByEventAndLimitType which handles company
        // ID
        return super.isConfigurationExistForLimitTypeAndEvent(operationsEventIndex, applyLimitFor);
    }


    @Override
    public List<OperationLimits> getListByEventAndLimitType(long operationsEventIndex, int applyLimitFor) throws SystemException
    {
        // The dynamic query is already wrapped with company ID restriction in
        // DynamicQueryUtil
        return super.getListByEventAndLimitType(operationsEventIndex, applyLimitFor);
    }


    @Override
    public List<OperationLimits> getListByEventAndRoleId(long operationsEventIndex, long roleId) throws SystemException
    {
        // The dynamic query is already wrapped with company ID restriction in
        // DynamicQueryUtil
        return super.getListByEventAndRoleId(operationsEventIndex, roleId);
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
    public OperationLimits addOperationLimits(OperationLimits operationLimits)
    {
        operationLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addOperationLimits(operationLimits);
    }


    @Override
    public OperationLimits createOperationLimits(long operationLimitIndex)
    {
        OperationLimits operationLimits = super.createOperationLimits(operationLimitIndex);
        operationLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationLimits;
    }


    @Override
    public OperationLimits deleteOperationLimits(long operationLimitIndex) throws PortalException
    {
        OperationLimits operationLimits = fetchOperationLimits(operationLimitIndex);
        if (operationLimits == null)
        {
            throw new PortalException("OperationLimits not found with ID: " + operationLimitIndex);
        }
        if (operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationLimits(operationLimitIndex);
    }


    @Override
    public OperationLimits deleteOperationLimits(OperationLimits operationLimits)
    {
        if (operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationLimits(operationLimits);
    }


    @Override
    public OperationLimits fetchOperationLimits(long operationLimitIndex)
    {
        OperationLimits operationLimits = super.fetchOperationLimits(operationLimitIndex);
        if (operationLimits != null && operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch OperationLimits belonging to different company");
            return null;
        }
        return operationLimits;
    }


    @Override
    public OperationLimits getOperationLimits(long operationLimitIndex) throws PortalException
    {
        OperationLimits operationLimits = super.getOperationLimits(operationLimitIndex);
        if (operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return operationLimits;
    }


    @Override
    public OperationLimits updateOperationLimits(OperationLimits operationLimits)
    {
        if (operationLimits.getCompanyId() == 0)
        {
            operationLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateOperationLimits(operationLimits);
    }


    // List and Count methods
    @Override
    public List<OperationLimits> getOperationLimitses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getOperationLimitsesCount()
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
        if (persistedModel instanceof OperationLimits)
        {
            OperationLimits operationLimits = (OperationLimits) persistedModel;
            if (operationLimits.getCompanyId() != CompanyThreadLocal.getCompanyId())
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