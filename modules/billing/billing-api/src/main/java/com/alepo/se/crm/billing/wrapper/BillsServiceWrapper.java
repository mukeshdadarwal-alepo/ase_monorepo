package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalService;
import com.alepo.se.crm.billing.service.BillsLocalServiceWrapper;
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
public class BillsServiceWrapper extends BillsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BillsServiceWrapper.class);


    public BillsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillsLocalService billsLocalService)
    {
        setWrappedService(billsLocalService);
    }


    // Dynamic query methods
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


    // Basic operations with company ID handling
    @Override
    public Bills addBills(Bills bills) throws SystemException
    {
        bills.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBills(bills);
    }


    @Override
    public Bills createBills(long billIndex)
    {
        Bills bills = super.createBills(billIndex);
        bills.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bills;
    }


    @Override
    public Bills fetchBills(long billIndex)
    {
        Bills bills = super.fetchBills(billIndex);
        if (bills != null && bills.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return bills;
    }


    @Override
    public Bills getBills(long billIndex) throws PortalException
    {
        Bills bills = super.getBills(billIndex);
        if (bills.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Bills does not exist for current company");
        }
        return bills;
    }


    // Custom methods from LocalServiceImpl with company ID handling
    @Override
    public Bills getBills(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return super.getBills(billIndex, userIndex);
    }


    @Override
    public List<Bills> getOutstandingInvociesOfSubscriber(long userIndex) throws PortalException, SystemException
    {
        DynamicQuery query = super.dynamicQuery();
        query = DynamicQueryUtil.addCompanyIdRestriction(query);
        return super.getOutstandingInvociesOfSubscriber(userIndex);
    }


    @Override
    public float getBillAmount(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return super.getBillAmount(billIndex, userIndex);
    }


    @Override
    public void checkIfPaymentAlreadyProcessed(Bills bill, long userIndex) throws AlepoRollBackException
    {
        super.checkIfPaymentAlreadyProcessed(bill, userIndex);
    }


    @Override
    public Bills getLastBill(long subscriberIndex)
    {
        return super.getLastBill(subscriberIndex);
    }


    @Override
    public List<Bills> fetchBillsBySubscriberIndex(long subscriberIndex) throws PortalException, SystemException
    {
        return super.fetchBillsBySubscriberIndex(subscriberIndex);
    }


    @Override
    public List<Bills> getUnPaidBills(long subscriberIndex) throws SystemException
    {
        return super.getUnPaidBills(subscriberIndex);
    }


    @Override
    public List<Bills> getBillses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBillsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Bills)
        {
            Bills bills = (Bills) persistedModel;
            if (bills.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Bills does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public Bills updateBills(Bills bills)
    {
        if (bills.getCompanyId() == 0)
        {
            bills.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateBills(bills);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}