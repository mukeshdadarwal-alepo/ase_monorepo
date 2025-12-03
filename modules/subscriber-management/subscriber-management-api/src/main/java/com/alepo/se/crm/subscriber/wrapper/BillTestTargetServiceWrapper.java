package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;
import com.alepo.se.crm.subscriber.service.BillTestTargetLocalService;
import com.alepo.se.crm.subscriber.service.BillTestTargetLocalServiceWrapper;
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
public class BillTestTargetServiceWrapper extends BillTestTargetLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BillTestTargetServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BillTestTarget entity does not belong to the current company";


    public BillTestTargetServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillTestTargetLocalService billTestTargetLocalService)
    {
        setWrappedService(billTestTargetLocalService);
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
    public BillTestTarget addBillTestTarget(BillTestTarget billTestTarget)
    {
        billTestTarget.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillTestTarget(billTestTarget);
    }


    @Override
    public BillTestTarget createBillTestTarget(long billTestTargetIndex)
    {
        BillTestTarget billTestTarget = super.createBillTestTarget(billTestTargetIndex);
        billTestTarget.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billTestTarget;
    }


    @Override
    public BillTestTarget deleteBillTestTarget(long billTestTargetIndex) throws PortalException
    {
        BillTestTarget billTestTarget = fetchBillTestTarget(billTestTargetIndex);
        if (billTestTarget == null)
        {
            throw new PortalException("BillTestTarget with index " + billTestTargetIndex + " does not exist");
        }
        if (billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillTestTarget(billTestTargetIndex);
    }


    @Override
    public BillTestTarget deleteBillTestTarget(BillTestTarget billTestTarget) throws SystemException
    {
        if (billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillTestTarget(billTestTarget);
    }


    @Override
    public BillTestTarget fetchBillTestTarget(long billTestTargetIndex)
    {
        BillTestTarget billTestTarget = super.fetchBillTestTarget(billTestTargetIndex);
        if (billTestTarget != null && billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch BillTestTarget belonging to different company");
            return null;
        }
        return billTestTarget;
    }


    @Override
    public BillTestTarget getBillTestTarget(long billTestTargetIndex) throws PortalException
    {
        BillTestTarget billTestTarget = super.getBillTestTarget(billTestTargetIndex);
        if (billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return billTestTarget;
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public BillTestTarget getByBillTestTargetName(String billTestTargetName) throws SystemException, NoSuchBillTestTargetException
    {
        return super.getByBillTestTargetName(billTestTargetName);
        // Note: No need to add company ID check as the finder method already includes it
    }


    // List and Count Methods
    @Override
    public List<BillTestTarget> getBillTestTargets(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBillTestTargetsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query Methods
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


    // Other Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillTestTarget)
        {
            BillTestTarget billTestTarget = (BillTestTarget) persistedModel;
            if (billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public BillTestTarget updateBillTestTarget(BillTestTarget billTestTarget)
    {
        if (billTestTarget.getCompanyId() == 0)
        {
            billTestTarget.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (billTestTarget.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillTestTarget(billTestTarget);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}