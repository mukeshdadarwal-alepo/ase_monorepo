package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.ServerNode;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.ServerNodeLocalService;
import com.alepo.se.administrator.service.ServerNodeLocalServiceWrapper;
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
public class ServerNodeServiceWrapper extends ServerNodeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServerNodeServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServerNode entity does not belong to the current company";


    public ServerNodeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServerNodeLocalService serverNodeLocalService)
    {
        setWrappedService(serverNodeLocalService);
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
    public ServerNode addServerNode(ServerNode serverNode) throws SystemException
    {
        serverNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServerNode(serverNode);
    }


    @Override
    @Transactional(enabled = false)
    public ServerNode createServerNode(long serverIp)
    {
        ServerNode serverNode = super.createServerNode(serverIp);
        serverNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serverNode;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ServerNode deleteServerNode(long serverIp) throws PortalException
    {
        ServerNode serverNode = fetchServerNode(serverIp);
        if (serverNode == null)
        {
            throw new PortalException("ServerNode with IP " + serverIp + " does not exist");
        }
        if (serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServerNode(serverIp);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ServerNode deleteServerNode(ServerNode serverNode) throws SystemException
    {
        if (serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServerNode(serverNode);
    }


    @Override
    public ServerNode fetchServerNode(long serverIp)
    {
        ServerNode serverNode = super.fetchServerNode(serverIp);
        if (serverNode != null && serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ServerNode belonging to different company");
            return null;
        }
        return serverNode;
    }


    @Override
    public ServerNode getServerNode(long serverIp) throws PortalException
    {
        ServerNode serverNode = super.getServerNode(serverIp);
        if (serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serverNode;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ServerNode updateServerNode(ServerNode serverNode)
    {
        if (serverNode.getCompanyId() == 0)
        {
            serverNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServerNode(serverNode);
    }


    // List and Count methods
    @Override
    public List<ServerNode> getServerNodes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServerNodesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServerNode)
        {
            ServerNode serverNode = (ServerNode) persistedModel;
            if (serverNode.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServerNode)
        {
            ((ServerNode) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}