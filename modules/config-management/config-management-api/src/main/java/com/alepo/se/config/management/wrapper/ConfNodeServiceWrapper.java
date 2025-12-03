package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.ConfNode;
import com.alepo.se.config.management.service.ConfNodeLocalService;
import com.alepo.se.config.management.service.ConfNodeLocalServiceWrapper;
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
public class ConfNodeServiceWrapper extends ConfNodeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ConfNodeServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ConfNode entity does not belong to the current company";


    public ConfNodeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ConfNodeLocalService confNodeLocalService)
    {
        setWrappedService(confNodeLocalService);
    }


    // Dynamic Query Methods with Company ID restrictions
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
    @Indexable(type = IndexableType.REINDEX)
    public ConfNode addConfNode(ConfNode confNode) throws SystemException
    {
        confNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addConfNode(confNode);
    }


    @Override
    @Transactional(enabled = false)
    public ConfNode createConfNode(long recId)
    {
        ConfNode confNode = super.createConfNode(recId);
        confNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return confNode;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfNode deleteConfNode(long recId) throws PortalException
    {
        ConfNode confNode = fetchConfNode(recId);
        if (confNode == null)
        {
            throw new PortalException("ConfNode with ID " + recId + " does not exist");
        }
        if (confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfNode(recId);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfNode deleteConfNode(ConfNode confNode)
    {
        if (confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfNode(confNode);
    }


    @Override
    public ConfNode fetchConfNode(long recId)
    {
        ConfNode confNode = super.fetchConfNode(recId);
        if (confNode != null && confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ConfNode belonging to different company");
            return null;
        }
        return confNode;
    }


    @Override
    public ConfNode getConfNode(long recId) throws PortalException
    {
        ConfNode confNode = super.getConfNode(recId);
        if (confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return confNode;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ConfNode updateConfNode(ConfNode confNode)
    {
        if (confNode.getCompanyId() == 0)
        {
            confNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateConfNode(confNode);
    }


    // List and Count methods with Company ID filtering
    @Override
    public List<ConfNode> getConfNodes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getConfNodesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // PersistedModel methods with Company ID validation
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ConfNode)
        {
            ConfNode confNode = (ConfNode) persistedModel;
            if (confNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ConfNode)
        {
            ((ConfNode) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}