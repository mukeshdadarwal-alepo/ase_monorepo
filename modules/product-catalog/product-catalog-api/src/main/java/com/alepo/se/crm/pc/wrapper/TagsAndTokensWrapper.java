package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalService;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceWrapper;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;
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
public class TagsAndTokensWrapper extends TagsAndTokensLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TagsAndTokensWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "TagsAndTokens entity does not belong to the current company";


    public TagsAndTokensWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TagsAndTokensLocalService tagsAndTokensLocalService)
    {
        setWrappedService(tagsAndTokensLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public void deleteTags(Class<?> entity, long entityIndex) throws SystemException
    {
        List<TagsAndTokens> tags = getTagsAndTokens(entityIndex, entity);
        for (TagsAndTokens tag : tags)
        {
            if (tag.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new SystemException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        super.deleteTags(entity, entityIndex);
    }


    @Override
    public String getTag(long entityIndex, Class<?> entity) throws SystemException
    {
        return super.getTag(entityIndex, entity);
    }


    @Override
    public List<TagsAndTokens> getTagsAndTokens(long entityIndex, Class<?> entity) throws SystemException
    {
        return super.getTagsAndTokens(entityIndex, entity);
    }


    @Override
    public List<TagsAndTokens> getTagsAndTokensListByPlan(long planIndex) throws SystemException, NoSuchTagsAndTokensException
    {
        return super.getTagsAndTokensListByPlan(planIndex);
    }


    @Override
    public void addTagsAndTokens(long entityIndex, Class<?> entity, String tags) throws SystemException
    {
        super.addTagsAndTokens(entityIndex, entity, tags);
    }


    @Override
    public List<String> getServiceTagsAndTokensListByPlan(String planName) throws SystemException
    {
        return super.getServiceTagsAndTokensListByPlan(planName);
    }


    // CRUD Operations
    @Override
    public TagsAndTokens addTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        tagsAndTokens.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTagsAndTokens(tagsAndTokens);
    }


    @Override
    public TagsAndTokens createTagsAndTokens(TagsAndTokensPK tagsAndTokensPK)
    {
        TagsAndTokens tagsAndTokens = super.createTagsAndTokens(tagsAndTokensPK);
        tagsAndTokens.setCompanyId(CompanyThreadLocal.getCompanyId());
        return tagsAndTokens;
    }


    @Override
    public TagsAndTokens deleteTagsAndTokens(TagsAndTokensPK tagsAndTokensPK) throws PortalException
    {
        TagsAndTokens tagsAndTokens = getTagsAndTokens(tagsAndTokensPK);
        if (tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTagsAndTokens(tagsAndTokensPK);
    }


    @Override
    public TagsAndTokens deleteTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        if (tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTagsAndTokens(tagsAndTokens);
    }


    @Override
    public TagsAndTokens fetchTagsAndTokens(TagsAndTokensPK tagsAndTokensPK)
    {
        TagsAndTokens tagsAndTokens = super.fetchTagsAndTokens(tagsAndTokensPK);
        if (tagsAndTokens != null && tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return tagsAndTokens;
    }


    @Override
    public TagsAndTokens getTagsAndTokens(TagsAndTokensPK tagsAndTokensPK) throws PortalException
    {
        TagsAndTokens tagsAndTokens = super.getTagsAndTokens(tagsAndTokensPK);
        if (tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return tagsAndTokens;
    }


    @Override
    public TagsAndTokens updateTagsAndTokens(TagsAndTokens tagsAndTokens)
    {
        if (tagsAndTokens.getCompanyId() == 0)
        {
            tagsAndTokens.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateTagsAndTokens(tagsAndTokens);
    }


    // List and Count Methods
    @Override
    public List<TagsAndTokens> getTagsAndTokenses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTagsAndTokensesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TagsAndTokens)
        {
            TagsAndTokens tagsAndTokens = (TagsAndTokens) persistedModel;
            if (tagsAndTokens.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof TagsAndTokens)
        {
            ((TagsAndTokens) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }
}