package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.CUGMembers;
import com.alepo.se.crm.rc.service.CUGMembersLocalService;
import com.alepo.se.crm.rc.service.CUGMembersLocalServiceWrapper;
import com.alepo.se.crm.rc.service.persistence.CUGMembersPK;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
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
public class CUGMembersServiceWrapper extends CUGMembersLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CUGMembersServiceWrapper.class);


    public CUGMembersServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CUGMembersLocalService cugMembersLocalService)
    {
        setWrappedService(cugMembersLocalService);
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
    public CUGMembers addCUGMembers(CUGMembers cugMembers)
    {
        cugMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCUGMembers(cugMembers);
    }


    @Override
    public CUGMembers createCUGMembers(CUGMembersPK cugMembersPK)
    {
        CUGMembers cugMembers = super.createCUGMembers(cugMembersPK);
        cugMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cugMembers;
    }


    @Override
    public CUGMembers updateCUGMembers(CUGMembers cugMembers)
    {
        if (cugMembers.getCompanyId() == 0)
        {
            cugMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCUGMembers(cugMembers);
    }


    @Override
    public CUGMembers deleteCUGMembers(CUGMembersPK cugMembersPK) throws PortalException
    {
        CUGMembers cugMembers = super.getCUGMembers(cugMembersPK);
        if (cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete CUGMembers from different company");
        }
        return super.deleteCUGMembers(cugMembersPK);
    }


    @Override
    public CUGMembers deleteCUGMembers(CUGMembers cugMembers)
    {
        if (cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete CUGMembers from different company");
            return cugMembers;
        }
        return super.deleteCUGMembers(cugMembers);
    }


    @Override
    public CUGMembers fetchCUGMembers(CUGMembersPK cugMembersPK)
    {
        CUGMembers cugMembers = super.fetchCUGMembers(cugMembersPK);
        if (cugMembers != null && cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return cugMembers;
    }


    @Override
    public CUGMembers getCUGMembers(CUGMembersPK cugMembersPK) throws PortalException
    {
        CUGMembers cugMembers = super.getCUGMembers(cugMembersPK);
        if (cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CUGMembers does not exist for current company");
        }
        return cugMembers;
    }


    // PersistedModel Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return super.createPersistedModel(primaryKeyObj);
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof CUGMembers)
        {
            CUGMembers cugMembers = (CUGMembers) persistedModel;
            if (cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Cannot delete CUGMembers from different company");
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CUGMembers)
        {
            CUGMembers cugMembers = (CUGMembers) persistedModel;
            if (cugMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CUGMembers does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<CUGMembers> getCUGMemberses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCUGMembersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}