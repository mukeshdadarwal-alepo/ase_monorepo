package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalService;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceWrapper;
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
public class RewardPointsStatementServiceWrapper extends RewardPointsStatementLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "RewardPointsStatement entity does not belong to the current company";


    public RewardPointsStatementServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RewardPointsStatementLocalService rewardPointsStatementLocalService)
    {
        setWrappedService(rewardPointsStatementLocalService);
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
    public RewardPointsStatement addRewardPointsStatement(RewardPointsStatement rewardPointsStatement) throws SystemException
    {
        rewardPointsStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRewardPointsStatement(rewardPointsStatement);
    }


    @Override
    public RewardPointsStatement createRewardPointsStatement(long historyIndex)
    {
        RewardPointsStatement statement = super.createRewardPointsStatement(historyIndex);
        statement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return statement;
    }


    @Override
    public RewardPointsStatement fetchRewardPointsStatement(long historyIndex)
    {
        RewardPointsStatement statement = super.fetchRewardPointsStatement(historyIndex);
        if (statement != null && statement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return statement;
    }


    @Override
    public RewardPointsStatement getRewardPointsStatement(long historyIndex) throws PortalException
    {
        RewardPointsStatement statement = super.getRewardPointsStatement(historyIndex);
        if (statement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return statement;
    }


    @Override
    public RewardPointsStatement updateRewardPointsStatement(RewardPointsStatement rewardPointsStatement)
    {
        if (rewardPointsStatement.getCompanyId() == 0)
        {
            rewardPointsStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (rewardPointsStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateRewardPointsStatement(rewardPointsStatement);
    }


    @Override
    public RewardPointsStatement deleteRewardPointsStatement(long historyIndex) throws PortalException
    {
        RewardPointsStatement statement = super.getRewardPointsStatement(historyIndex);
        if (statement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRewardPointsStatement(historyIndex);
    }


    @Override
    public RewardPointsStatement deleteRewardPointsStatement(RewardPointsStatement rewardPointsStatement)
    {
        if (rewardPointsStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRewardPointsStatement(rewardPointsStatement);
    }


    // List and Count Methods
    @Override
    public List<RewardPointsStatement> getRewardPointsStatements(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRewardPointsStatementsCount()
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


    // Persisted Model Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RewardPointsStatement)
        {
            ((RewardPointsStatement) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RewardPointsStatement)
        {
            RewardPointsStatement statement = (RewardPointsStatement) persistedModel;
            if (statement.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws SystemException
    {
        super.createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName);
    }


    @Override
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName,
            long paymentNumber) throws SystemException
    {
        super.createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName, paymentNumber);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}