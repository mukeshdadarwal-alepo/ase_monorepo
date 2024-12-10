package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.service.ContractLocalService;
import com.alepo.se.crm.pc.service.ContractLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class ContractServiceWrapper extends ContractLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ContractServiceWrapper.class);


    public ContractServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ContractLocalService contractLocalService)
    {
        setWrappedService(contractLocalService);
    }


    // Dynamic query methods with company ID restrictions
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Custom implementation methods with company ID handling
    @Override
    public Contract findByName(String name) throws SystemException
    {
        // Using persistence directly as it already handles company ID
        return super.findByName(name);
    }


    @Override
    public List<Contract> getContractsByServiceOptionPlan(long serviceOptionIndex) throws SystemException
    {
        // Already uses dynamic queries with company ID restrictions
        return super.getContractsByServiceOptionPlan(serviceOptionIndex);
    }


    @Override
    public List<Contract> getContractsByName(String name) throws SystemException
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        return dynamicQuery(query); // Uses wrapped dynamicQuery with company ID
                                    // restriction
    }


    // Base operations with company ID handling
    @Override
    public Contract addContract(Contract contract)
    {
        contract.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addContract(contract);
    }


    @Override
    public Contract createContract(long contractIndex)
    {
        Contract contract = super.createContract(contractIndex);
        contract.setCompanyId(CompanyThreadLocal.getCompanyId());
        return contract;
    }


    @Override
    public Contract fetchContract(long contractIndex)
    {
        Contract contract = super.fetchContract(contractIndex);
        if (contract != null && contract.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return contract;
    }


    @Override
    public Contract getContract(long contractIndex) throws PortalException
    {
        Contract contract = super.getContract(contractIndex);
        if (contract.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Contract does not exist for current company");
        }
        return contract;
    }


    @Override
    public List<Contract> getContracts(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getContractsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public Contract updateContract(Contract contract)
    {
        if (contract.getCompanyId() == 0)
        {
            contract.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateContract(contract);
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Contract)
        {
            Contract contract = (Contract) persistedModel;
            if (contract.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Contract does not exist for current company");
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