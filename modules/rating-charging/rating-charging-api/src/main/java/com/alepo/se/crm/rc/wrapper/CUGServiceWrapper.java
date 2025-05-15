package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.CUG;
import com.alepo.se.crm.rc.service.CUGLocalService;
import com.alepo.se.crm.rc.service.CUGLocalServiceWrapper;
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
public class CUGServiceWrapper extends CUGLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CUGServiceWrapper.class);


    public CUGServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CUGLocalService cugLocalService)
    {
        setWrappedService(cugLocalService);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public String getToken(String cugId) throws PortalException, SystemException
    {
        CUG cug = getCUG(cugId);
        if (cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot access CUG from different company");
        }
        return super.getToken(cugId);
    }


    @Override
    public CUG deleteCUG(CUG cug) throws SystemException
    {
        if (cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete CUG from different company");
            return cug;
        }
        return super.deleteCUG(cug);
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


    // CRUD Operations with Company ID handling
    @Override
    public CUG addCUG(CUG cug)
    {
        cug.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCUG(cug);
    }


    @Override
    public CUG createCUG(String cugId)
    {
        CUG cug = super.createCUG(cugId);
        cug.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cug;
    }


    @Override
    public CUG updateCUG(CUG cug)
    {
        if (cug.getCompanyId() == 0)
        {
            cug.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCUG(cug);
    }


    @Override
    public CUG deleteCUG(String cugId) throws PortalException
    {
        CUG cug = super.getCUG(cugId);
        if (cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete CUG from different company");
        }
        return super.deleteCUG(cugId);
    }


    @Override
    public CUG fetchCUG(String cugId)
    {
        CUG cug = super.fetchCUG(cugId);
        if (cug != null && cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return cug;
    }


    @Override
    public CUG getCUG(String cugId) throws PortalException
    {
        CUG cug = super.getCUG(cugId);
        if (cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CUG does not exist for current company");
        }
        return cug;
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CUG)
        {
            CUG cug = (CUG) persistedModel;
            if (cug.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CUG does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<CUG> getCUGs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCUGsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}