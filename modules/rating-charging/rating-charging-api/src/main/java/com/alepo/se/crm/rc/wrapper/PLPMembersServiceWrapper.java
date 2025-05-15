package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.PLPMembers;
import com.alepo.se.crm.rc.service.PLPMembersLocalService;
import com.alepo.se.crm.rc.service.PLPMembersLocalServiceWrapper;
import com.alepo.se.crm.rc.service.persistence.PLPMembersPK;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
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
public class PLPMembersServiceWrapper extends PLPMembersLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PLPMembersServiceWrapper.class);


    public PLPMembersServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PLPMembersLocalService plpMembersLocalService)
    {
        setWrappedService(plpMembersLocalService);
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
    public PLPMembers addPLPMembers(PLPMembers plpMembers)
    {
        plpMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPLPMembers(plpMembers);
    }


    @Override
    public PLPMembers createPLPMembers(PLPMembersPK plpMembersPK)
    {
        PLPMembers plpMembers = super.createPLPMembers(plpMembersPK);
        plpMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return plpMembers;
    }


    @Override
    public PLPMembers updatePLPMembers(PLPMembers plpMembers)
    {
        if (plpMembers.getCompanyId() == 0)
        {
            plpMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePLPMembers(plpMembers);
    }


    // Fetch/Get methods with Company ID verification
    @Override
    public PLPMembers fetchPLPMembers(PLPMembersPK plpMembersPK)
    {
        PLPMembers plpMembers = super.fetchPLPMembers(plpMembersPK);
        if (plpMembers != null && plpMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return plpMembers;
    }


    @Override
    public PLPMembers getPLPMembers(PLPMembersPK plpMembersPK) throws PortalException
    {
        PLPMembers plpMembers = super.getPLPMembers(plpMembersPK);
        if (plpMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PLPMembers does not exist for current company");
        }
        return plpMembers;
    }


    // List methods with Company ID restrictions
    @Override
    public List<PLPMembers> getPLPMemberses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPLPMembersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PLPMembers)
        {
            PLPMembers plpMembers = (PLPMembers) persistedModel;
            if (plpMembers.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PLPMembers does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PLPMembers)
        {
            PLPMembers plpMembers = (PLPMembers) persistedModel;
            plpMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // Other utility methods that need company ID handling
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}