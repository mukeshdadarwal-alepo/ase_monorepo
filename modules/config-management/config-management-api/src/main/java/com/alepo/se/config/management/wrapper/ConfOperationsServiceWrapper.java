package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.ConfOperations;
import com.alepo.se.config.management.service.ConfOperationsLocalService;
import com.alepo.se.config.management.service.ConfOperationsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ConfOperationsServiceWrapper extends ConfOperationsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ConfOperationsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ConfOperations entity does not belong to the current company";


    public ConfOperationsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ConfOperationsLocalService confOperationsLocalService)
    {
        setWrappedService(confOperationsLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public ConfOperations addConfOperations(ConfOperations confOperations) throws SystemException
    {
        confOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addConfOperations(confOperations);
    }


    @Override
    @Transactional(enabled = false)
    public ConfOperations createConfOperations(long recId)
    {
        ConfOperations confOperations = super.createConfOperations(recId);
        confOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return confOperations;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfOperations deleteConfOperations(long recId) throws PortalException
    {
        ConfOperations confOperations = fetchConfOperations(recId);
        if (confOperations == null)
        {
            throw new PortalException("ConfOperations with ID " + recId + " does not exist");
        }
        if (confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfOperations(recId);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfOperations deleteConfOperations(ConfOperations confOperations) throws SystemException
    {
        if (confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfOperations(confOperations);
    }


    @Override
    public ConfOperations fetchConfOperations(long recId)
    {
        ConfOperations confOperations = super.fetchConfOperations(recId);
        if (confOperations != null && confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ConfOperations belonging to different company");
            return null;
        }
        return confOperations;
    }


    @Override
    public ConfOperations getConfOperations(long recId) throws PortalException
    {
        ConfOperations confOperations = super.getConfOperations(recId);
        if (confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return confOperations;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ConfOperations updateConfOperations(ConfOperations confOperations)
    {
        if (confOperations.getCompanyId() == 0)
        {
            confOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateConfOperations(confOperations);
    }


    // List and Count methods
    @Override
    public List<ConfOperations> getConfOperationses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getConfOperationsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ConfOperations)
        {
            ConfOperations confOperations = (ConfOperations) persistedModel;
            if (confOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ConfOperations)
        {
            ((ConfOperations) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}