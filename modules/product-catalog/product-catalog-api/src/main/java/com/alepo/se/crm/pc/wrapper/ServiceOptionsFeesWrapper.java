package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalService;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceWrapper;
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
public class ServiceOptionsFeesWrapper extends ServiceOptionsFeesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceOptionsFeesWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceOptionsFees entity does not belong to the current company";


    public ServiceOptionsFeesWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceOptionsFeesLocalService serviceOptionsFeesLocalService)
    {
        setWrappedService(serviceOptionsFeesLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public List<Object> getReferenceColumns(String referenceTable) throws SystemException
    {
        return super.getReferenceColumns(referenceTable);
    }


    @Override
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(long serviceOptionIndex, int feeCategory)
    {
        return super.findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    @Override
    public List<ServiceOptionsFees> findByServiceOption(long serviceOptionIndex)
    {
        return super.findByServiceOption(serviceOptionIndex);
    }


    @Override
    public ServiceOptionsFees findByServiceOptionAndFeeType(long serviceOptionIndex, long feeTypeIndex) throws SystemException
    {
        return super.findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    @Override
    public ServiceOptionsFees findByServiceOptionAndFeeTypeGLCode(long serviceOptionIndex, int glCode) throws SystemException
    {
        return super.findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex, glCode);
    }


    @Override
    public ServiceOptionsFees updateServiceOptionsFees(long serviceOptionIndex, long feeTypeIndex, double feeAmount, String optionFeePriceColumn,
            double feeMultiplier, boolean formulateFeeFlag, int feeCategory) throws SystemException
    {
        ServiceOptionsFees result = super.updateServiceOptionsFees(serviceOptionIndex, feeTypeIndex, feeAmount, optionFeePriceColumn, feeMultiplier,
                formulateFeeFlag, feeCategory);
        if (result.getCompanyId() == 0)
        {
            result.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return result;
    }


    @Override
    public void cloneServiceOptionFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        super.cloneServiceOptionFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    // CRUD Operations
    @Override
    public ServiceOptionsFees addServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        serviceOptionsFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServiceOptionsFees(serviceOptionsFees);
    }


    @Override
    public ServiceOptionsFees createServiceOptionsFees(long serviceOptionFeeIndex)
    {
        ServiceOptionsFees serviceOptionsFees = super.createServiceOptionsFees(serviceOptionFeeIndex);
        serviceOptionsFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceOptionsFees;
    }


    @Override
    public ServiceOptionsFees deleteServiceOptionsFees(long serviceOptionFeeIndex) throws PortalException
    {
        ServiceOptionsFees serviceOptionsFees = getServiceOptionsFees(serviceOptionFeeIndex);
        if (serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServiceOptionsFees(serviceOptionFeeIndex);
    }


    @Override
    public ServiceOptionsFees deleteServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        if (serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServiceOptionsFees(serviceOptionsFees);
    }


    @Override
    public ServiceOptionsFees fetchServiceOptionsFees(long serviceOptionFeeIndex)
    {
        ServiceOptionsFees serviceOptionsFees = super.fetchServiceOptionsFees(serviceOptionFeeIndex);
        if (serviceOptionsFees != null && serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return serviceOptionsFees;
    }


    @Override
    public ServiceOptionsFees getServiceOptionsFees(long serviceOptionFeeIndex) throws PortalException
    {
        ServiceOptionsFees serviceOptionsFees = super.getServiceOptionsFees(serviceOptionFeeIndex);
        if (serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serviceOptionsFees;
    }


    @Override
    public ServiceOptionsFees updateServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        if (serviceOptionsFees.getCompanyId() == 0)
        {
            serviceOptionsFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServiceOptionsFees(serviceOptionsFees);
    }


    // List and Count Methods
    @Override
    public List<ServiceOptionsFees> getServiceOptionsFeeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceOptionsFeesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceOptionsFees)
        {
            ServiceOptionsFees serviceOptionsFees = (ServiceOptionsFees) persistedModel;
            if (serviceOptionsFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServiceOptionsFees)
        {
            ((ServiceOptionsFees) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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