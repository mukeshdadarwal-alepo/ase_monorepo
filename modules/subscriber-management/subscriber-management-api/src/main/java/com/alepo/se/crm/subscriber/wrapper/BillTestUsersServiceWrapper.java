package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException;
import com.alepo.se.crm.subscriber.model.BillTestUsers;
import com.alepo.se.crm.subscriber.service.BillTestUsersLocalService;
import com.alepo.se.crm.subscriber.service.BillTestUsersLocalServiceWrapper;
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
public class BillTestUsersServiceWrapper extends BillTestUsersLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "BillTestUsers entity does not belong to the current company";


    public BillTestUsersServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillTestUsersLocalService billTestUsersLocalService)
    {
        setWrappedService(billTestUsersLocalService);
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
    public List<BillTestUsers> getRelationsByTargetIndex(long targetIndex) throws SystemException
    {
        DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
        return super.dynamicQuery(query);
    }


    @Override
    public BillTestUsers getRelationsByTargetIndexAndUserId(long targetIndex, long userIIndex) throws NoSuchBillTestUsersException, SystemException
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
            List<BillTestUsers> results = super.dynamicQuery(query);
            if (results.isEmpty())
            {
                throw new NoSuchBillTestUsersException("No relation found for target " + targetIndex + " and user " + userIIndex);
            }
            return results.get(0);
        }
        catch (Exception e)
        {
            throw new SystemException(e);
        }
    }


    // CRUD Operations
    @Override
    public BillTestUsers addBillTestUsers(BillTestUsers billTestUsers) throws SystemException
    {
        billTestUsers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillTestUsers(billTestUsers);
    }


    @Override
    public BillTestUsers createBillTestUsers(long id)
    {
        BillTestUsers billTestUsers = super.createBillTestUsers(id);
        billTestUsers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billTestUsers;
    }


    @Override
    public BillTestUsers deleteBillTestUsers(long id) throws PortalException
    {
        BillTestUsers billTestUsers = fetchBillTestUsers(id);
        if (billTestUsers == null)
        {
            throw new PortalException("BillTestUsers with ID " + id + " does not exist");
        }
        if (billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillTestUsers(id);
    }


    @Override
    public BillTestUsers deleteBillTestUsers(BillTestUsers billTestUsers)
    {
        if (billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillTestUsers(billTestUsers);
    }


    @Override
    public BillTestUsers fetchBillTestUsers(long id)
    {
        BillTestUsers billTestUsers = super.fetchBillTestUsers(id);
        if (billTestUsers != null && billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return billTestUsers;
    }


    @Override
    public BillTestUsers getBillTestUsers(long id) throws PortalException
    {
        BillTestUsers billTestUsers = super.getBillTestUsers(id);
        if (billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return billTestUsers;
    }


    @Override
    public BillTestUsers updateBillTestUsers(BillTestUsers billTestUsers)
    {
        if (billTestUsers.getCompanyId() == 0)
        {
            billTestUsers.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillTestUsers(billTestUsers);
    }


    // List and Count methods
    @Override
    public List<BillTestUsers> getBillTestUserses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBillTestUsersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillTestUsers)
        {
            BillTestUsers billTestUsers = (BillTestUsers) persistedModel;
            if (billTestUsers.getCompanyId() != CompanyThreadLocal.getCompanyId())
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