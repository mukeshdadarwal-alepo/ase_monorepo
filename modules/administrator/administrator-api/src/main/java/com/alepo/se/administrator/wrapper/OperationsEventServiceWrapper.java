package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.OperationsEventLocalService;
import com.alepo.se.administrator.service.OperationsEventLocalServiceWrapper;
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
public class OperationsEventServiceWrapper extends OperationsEventLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(OperationsEventServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "OperationsEvent entity does not belong to the current company";


    public OperationsEventServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(OperationsEventLocalService operationsEventLocalService)
    {
        setWrappedService(operationsEventLocalService);
    }


    // Custom Implementation Methods
    @Override
    public OperationsEvent getOperationsEvent(String commandName) throws NoSuchOperationsEventException, SystemException
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.getOperationsEvent(commandName);
    }


    @Override
    public String getFieldsToUpdate(String operationCode) throws NoSuchOperationsEventException, SystemException
    {
        // No need to modify as it uses getOperationsEvent which already handles company
        // ID
        return super.getFieldsToUpdate(operationCode);
    }


    @Override
    public String getEntityClasses(String operationCode) throws NoSuchOperationsEventException, SystemException, AlepoRollBackException
    {
        // No need to modify as it uses getOperationsEvent which already handles company
        // ID
        return super.getEntityClasses(operationCode);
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
    public OperationsEvent addOperationsEvent(OperationsEvent operationsEvent)
    {
        operationsEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addOperationsEvent(operationsEvent);
    }


    @Override
    public OperationsEvent createOperationsEvent(long operationsEventIndex)
    {
        OperationsEvent operationsEvent = super.createOperationsEvent(operationsEventIndex);
        operationsEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsEvent;
    }


    @Override
    public OperationsEvent deleteOperationsEvent(long operationsEventIndex) throws PortalException
    {
        OperationsEvent operationsEvent = fetchOperationsEvent(operationsEventIndex);
        if (operationsEvent == null)
        {
            throw new PortalException("OperationsEvent not found with ID: " + operationsEventIndex);
        }
        if (operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsEvent(operationsEventIndex);
    }


    @Override
    public OperationsEvent deleteOperationsEvent(OperationsEvent operationsEvent)
    {
        if (operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsEvent(operationsEvent);
    }


    @Override
    public OperationsEvent fetchOperationsEvent(long operationsEventIndex)
    {
        OperationsEvent operationsEvent = super.fetchOperationsEvent(operationsEventIndex);
        if (operationsEvent != null && operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch OperationsEvent belonging to different company");
            return null;
        }
        return operationsEvent;
    }


    @Override
    public OperationsEvent getOperationsEvent(long operationsEventIndex) throws PortalException
    {
        OperationsEvent operationsEvent = super.getOperationsEvent(operationsEventIndex);
        if (operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return operationsEvent;
    }


    @Override
    public OperationsEvent updateOperationsEvent(OperationsEvent operationsEvent) throws SystemException
    {
        if (operationsEvent.getCompanyId() == 0)
        {
            operationsEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateOperationsEvent(operationsEvent);
    }


    // List and Count methods
    @Override
    public List<OperationsEvent> getOperationsEvents(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getOperationsEventsCount()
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
        if (persistedModel instanceof OperationsEvent)
        {
            OperationsEvent operationsEvent = (OperationsEvent) persistedModel;
            if (operationsEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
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