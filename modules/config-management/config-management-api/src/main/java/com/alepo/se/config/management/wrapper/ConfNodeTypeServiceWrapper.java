package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.ConfNodeType;
import com.alepo.se.config.management.service.ConfNodeTypeLocalService;
import com.alepo.se.config.management.service.ConfNodeTypeLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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
public class ConfNodeTypeServiceWrapper extends ConfNodeTypeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ConfNodeTypeServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ConfNodeType entity does not belong to the current company";


    public ConfNodeTypeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ConfNodeTypeLocalService confNodeTypeLocalService)
    {
        setWrappedService(confNodeTypeLocalService);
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
    public ConfNodeType addConfNodeType(ConfNodeType confNodeType) throws SystemException
    {
        confNodeType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addConfNodeType(confNodeType);
    }


    @Override
    public ConfNodeType createConfNodeType(long recId)
    {
        ConfNodeType confNodeType = super.createConfNodeType(recId);
        confNodeType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return confNodeType;
    }


    @Override
    public ConfNodeType deleteConfNodeType(long recId) throws PortalException
    {
        ConfNodeType confNodeType = fetchConfNodeType(recId);
        if (confNodeType == null)
        {
            throw new PortalException("ConfNodeType with ID " + recId + " does not exist");
        }
        if (confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfNodeType(recId);
    }


    @Override
    public ConfNodeType deleteConfNodeType(ConfNodeType confNodeType)
    {
        if (confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfNodeType(confNodeType);
    }


    @Override
    public ConfNodeType fetchConfNodeType(long recId)
    {
        ConfNodeType confNodeType = super.fetchConfNodeType(recId);
        if (confNodeType != null && confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ConfNodeType belonging to different company");
            return null;
        }
        return confNodeType;
    }


    @Override
    public ConfNodeType getConfNodeType(long recId) throws PortalException
    {
        ConfNodeType confNodeType = super.getConfNodeType(recId);
        if (confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return confNodeType;
    }


    @Override
    public ConfNodeType updateConfNodeType(ConfNodeType confNodeType)
    {
        if (confNodeType.getCompanyId() == 0)
        {
            confNodeType.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateConfNodeType(confNodeType);
    }


    // List and Count methods
    @Override
    public List<ConfNodeType> getConfNodeTypes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getConfNodeTypesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ConfNodeType)
        {
            ConfNodeType confNodeType = (ConfNodeType) persistedModel;
            if (confNodeType.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ConfNodeType)
        {
            ((ConfNodeType) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}