package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TTStandardReply;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalService;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalServiceWrapper;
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
public class TTStandardReplyServiceWrapper extends TTStandardReplyLocalServiceWrapper
{

    public TTStandardReplyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TTStandardReplyLocalService ttStandardReplyLocalService)
    {
        setWrappedService(ttStandardReplyLocalService);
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


    // ActionableDynamicQuery handling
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


    // CRUD Operations with Company ID handling
    @Override
    public TTStandardReply addTTStandardReply(TTStandardReply ttStandardReply)
    {
        ttStandardReply.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTTStandardReply(ttStandardReply);
    }


    @Override
    public TTStandardReply createTTStandardReply(long ttStandardReplyIndex)
    {
        TTStandardReply ttStandardReply = super.createTTStandardReply(ttStandardReplyIndex);
        ttStandardReply.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttStandardReply;
    }


    @Override
    public TTStandardReply getTTStandardReply(long ttStandardReplyIndex) throws PortalException
    {
        TTStandardReply ttStandardReply = super.getTTStandardReply(ttStandardReplyIndex);
        if (ttStandardReply.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TTStandardReply does not exist for current company");
        }
        return ttStandardReply;
    }


    @Override
    public TTStandardReply fetchTTStandardReply(long ttStandardReplyIndex)
    {
        TTStandardReply ttStandardReply = super.fetchTTStandardReply(ttStandardReplyIndex);
        if (ttStandardReply != null && ttStandardReply.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ttStandardReply;
    }


    @Override
    public TTStandardReply updateTTStandardReply(TTStandardReply ttStandardReply)
    {
        if (ttStandardReply.getCompanyId() == 0)
        {
            ttStandardReply.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTTStandardReply(ttStandardReply);
    }


    // Custom method from LocalServiceImpl
    @Override
    public TTStandardReply getTTStandardReplyByTitle(String title) throws SystemException
    {
        return super.getTTStandardReplyByTitle(title);
    }


    // PersistedModel handling
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TTStandardReply)
        {
            TTStandardReply ttStandardReply = (TTStandardReply) persistedModel;
            if (ttStandardReply.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TTStandardReply does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<TTStandardReply> getTTStandardReplies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTTStandardRepliesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }
}