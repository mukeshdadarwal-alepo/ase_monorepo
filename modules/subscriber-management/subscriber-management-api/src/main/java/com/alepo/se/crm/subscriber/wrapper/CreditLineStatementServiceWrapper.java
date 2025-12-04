package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalService;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceWrapper;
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
public class CreditLineStatementServiceWrapper extends CreditLineStatementLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CreditLineStatementServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CreditLineStatement entity does not belong to the current company";


    public CreditLineStatementServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CreditLineStatementLocalService creditLineStatementLocalService)
    {
        setWrappedService(creditLineStatementLocalService);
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
    public CreditLineStatement addCreditLineStatement(CreditLineStatement creditLineStatement) throws SystemException
    {
        creditLineStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCreditLineStatement(creditLineStatement);
    }


    @Override
    public CreditLineStatement createCreditLineStatement(long statementIndex)
    {
        CreditLineStatement creditLineStatement = super.createCreditLineStatement(statementIndex);
        creditLineStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return creditLineStatement;
    }


    @Override
    public CreditLineStatement deleteCreditLineStatement(long statementIndex) throws PortalException
    {
        CreditLineStatement creditLineStatement = fetchCreditLineStatement(statementIndex);
        if (creditLineStatement == null)
        {
            throw new PortalException("CreditLineStatement with ID " + statementIndex + " does not exist");
        }
        if (creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCreditLineStatement(statementIndex);
    }


    @Override
    public CreditLineStatement deleteCreditLineStatement(CreditLineStatement creditLineStatement) throws SystemException
    {
        if (creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCreditLineStatement(creditLineStatement);
    }


    @Override
    public CreditLineStatement fetchCreditLineStatement(long statementIndex)
    {
        CreditLineStatement creditLineStatement = super.fetchCreditLineStatement(statementIndex);
        if (creditLineStatement != null && creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch CreditLineStatement belonging to different company");
            return null;
        }
        return creditLineStatement;
    }


    @Override
    public CreditLineStatement getCreditLineStatement(long statementIndex) throws PortalException
    {
        CreditLineStatement creditLineStatement = super.getCreditLineStatement(statementIndex);
        if (creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return creditLineStatement;
    }


    @Override
    public CreditLineStatement updateCreditLineStatement(CreditLineStatement creditLineStatement)
    {
        if (creditLineStatement.getCompanyId() == 0)
        {
            creditLineStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCreditLineStatement(creditLineStatement);
    }


    // List and Count methods
    @Override
    public List<CreditLineStatement> getCreditLineStatements(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCreditLineStatementsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Action Dynamic Query methods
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
        if (persistedModel instanceof CreditLineStatement)
        {
            CreditLineStatement creditLineStatement = (CreditLineStatement) persistedModel;
            if (creditLineStatement.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CreditLineStatement)
        {
            ((CreditLineStatement) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}