package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalService;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceWrapper;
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
public class BankTypesServiceWrapper extends BankTypesLocalServiceWrapper
{

    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Default constructor for BankTypesServiceWrapper. Initializes a new instance of the
     * wrapper for bank types service operations.
     */
    public BankTypesServiceWrapper()
    {
        super(null);
    }


    /**
     * Sets the local bank types service instance. This method is used internally to
     * inject the bank types service dependency.
     *
     * @param bankTypesLocalService The BankTypesLocalService instance to be used by this
     *            wrapper.
     */
    @Reference(unbind = "-")
    private void serviceSetter(BankTypesLocalService bankTypesLocalService)
    {
        setWrappedService(bankTypesLocalService);
    }


    // Only showing methods that need to be modified
    @Override
    public BankTypes getBankType(String bankName) throws NoSuchBankTypesException, SystemException
    {
        BankTypes bank = null;
        try
        {
            DynamicQuery query = DynamicQueryUtil
                    .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("bankName").eq(bankName)));
            bank = (BankTypes) super.dynamicQuery(query).get(0);
            if (bank == null)
            {
                throw new NoSuchBankTypesException("'" + bankName + "' does not exist");
            }
            return bank;
        }
        catch (IndexOutOfBoundsException e)
        {
            throw new NoSuchBankTypesException("'" + bankName + "' does not exist");
        }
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


    @Override
    public List<BankTypes> getBankTypeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBankTypesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // Delegate other methods to original service with company ID handling where
    // needed
    @Override
    public BankTypes addBankTypes(BankTypes bankTypes) throws SystemException
    {
        bankTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBankTypes(bankTypes);
    }


    @Override
    public BankTypes createBankTypes(long bankTypeIndex)
    {
        BankTypes bankTypes = super.createBankTypes(bankTypeIndex);
        bankTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bankTypes;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return super.createPersistedModel(primaryKeyObj);
    }


    @Override
    public BankTypes deleteBankTypes(BankTypes bankTypes)
    {
        return super.deleteBankTypes(bankTypes);
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }


    @Override
    public BankTypes fetchBankTypes(long bankTypeIndex)
    {
        BankTypes bankTypes = super.fetchBankTypes(bankTypeIndex);
        if (bankTypes != null && bankTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return bankTypes;
    }


    @Override
    public BankTypes getBankTypes(long bankTypeIndex) throws PortalException
    {
        BankTypes bankTypes = super.getBankTypes(bankTypeIndex);
        if (bankTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("BankTypes does not exist for current company");
        }
        return bankTypes;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BankTypes)
        {
            BankTypes bankTypes = (BankTypes) persistedModel;
            if (bankTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("BankTypes does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public BankTypes updateBankTypes(BankTypes bankTypes)
    {
        if (bankTypes.getCompanyId() == 0)
        {
            bankTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateBankTypes(bankTypes);
    }
}