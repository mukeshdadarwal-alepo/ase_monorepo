package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.ConfFilePath;
import com.alepo.se.config.management.service.ConfFilePathLocalService;
import com.alepo.se.config.management.service.ConfFilePathLocalServiceWrapper;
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
public class ConfFilePathServiceWrapper extends ConfFilePathLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ConfFilePathServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ConfFilePath entity does not belong to the current company";


    public ConfFilePathServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ConfFilePathLocalService confFilePathLocalService)
    {
        setWrappedService(confFilePathLocalService);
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
    public ConfFilePath addConfFilePath(ConfFilePath confFilePath)
    {
        confFilePath.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addConfFilePath(confFilePath);
    }


    @Override
    public ConfFilePath createConfFilePath(long recId)
    {
        ConfFilePath confFilePath = super.createConfFilePath(recId);
        confFilePath.setCompanyId(CompanyThreadLocal.getCompanyId());
        return confFilePath;
    }


    @Override
    public ConfFilePath deleteConfFilePath(long recId) throws PortalException
    {
        ConfFilePath confFilePath = fetchConfFilePath(recId);
        if (confFilePath == null)
        {
            throw new PortalException("ConfFilePath with ID " + recId + " does not exist");
        }
        if (confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfFilePath(recId);
    }


    @Override
    public ConfFilePath deleteConfFilePath(ConfFilePath confFilePath)
    {
        if (confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfFilePath(confFilePath);
    }


    @Override
    public ConfFilePath fetchConfFilePath(long recId)
    {
        ConfFilePath confFilePath = super.fetchConfFilePath(recId);
        if (confFilePath != null && confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ConfFilePath belonging to different company");
            return null;
        }
        return confFilePath;
    }


    @Override
    public ConfFilePath getConfFilePath(long recId) throws PortalException
    {
        ConfFilePath confFilePath = super.getConfFilePath(recId);
        if (confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return confFilePath;
    }


    @Override
    public ConfFilePath updateConfFilePath(ConfFilePath confFilePath)
    {
        if (confFilePath.getCompanyId() == 0)
        {
            confFilePath.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateConfFilePath(confFilePath);
    }


    // List and Count Methods
    @Override
    public List<ConfFilePath> getConfFilePaths(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getConfFilePathsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ConfFilePath)
        {
            ConfFilePath confFilePath = (ConfFilePath) persistedModel;
            if (confFilePath.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ConfFilePath)
        {
            ((ConfFilePath) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}