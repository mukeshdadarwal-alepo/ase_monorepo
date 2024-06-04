package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.service.persistence.TicketHierarchyUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.collections.MapUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.osgi.service.component.annotations.Component;
import org.springframework.util.CollectionUtils;


@Component(service = RequestProcessorAbstract.class)
public class TicketHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(TicketHierarchyProcessor.class);
    private static final String GET_TICKET_HIERARCHY = "GETHIERARCHY";
    private static final String LOAD_CHILD = "LOADCHILD";
    private static final String CREATE_TICKET_HIERARCHY = "CREATEHIERARCHY";
    private static final String UPDATE_HIERARCHY = "UPDATEHIERARCHY";
    private static final String BULK_UPDATE_HIERARCHY = "BULKUPDATEHIERARCHY";
    private static final Integer INDIVIDUAL_TYPE = 0;
    private static final Integer MASTER_TYPE = 1;
    private static final Integer CHILD_TYPE = 2;


    public TicketHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        try
        {
            String ticketHierarchySupportedOps = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "TicketHierarchySupportedOps");
            String operation = ctx.getOperationCode();
            JSONParser parser = new JSONParser();
            org.json.simple.JSONObject inputJO = (org.json.simple.JSONObject) parser.parse(ticketHierarchySupportedOps);
            logger.info("Supported Ops:" + inputJO);
            logger.info("Operation:" + operation + " contains:" + inputJO.containsKey(operation));
            if (inputJO.containsKey(operation))
            {
                String command = (String) inputJO.get(operation);
                switch (command)
                {
                    case CREATE_TICKET_HIERARCHY :
                        Long ticketIndex = Long.valueOf(ctx.getStringValue("troubleTicketIndex"));
                        TroubleTickets tickets = TroubleTicketsLocalServiceUtil.getTroubleTickets(ticketIndex);
                        createTicketHierarchy(tickets);
                        break;
                    case GET_TICKET_HIERARCHY :
                        getTicketHierarchy(ctx, delegateResponse);
                        break;
                    case LOAD_CHILD :
                        loadChildTickets(ctx, delegateResponse);
                        break;
                    case UPDATE_HIERARCHY :
                        updateTicketHierarchy(ctx, delegateResponse);
                        break;
                    case BULK_UPDATE_HIERARCHY :
                        bulkUpdateTicketHierarchy(ctx, delegateResponse);
                        break;
                    default :
                        logger.error("Operation " + operation + " not supported by " + this.getClass().getName());
                        logger.error("Please add this operation into TicketHierarchySupportedOps system configurations");
                }
            }
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        catch (JSONException e)
        {
            logger.error(e);
        }
        catch (ParseException e)
        {
            logger.error(e);
        }
        return delegateResponse;
    }


    private TicketHierarchy createTicketHierarchy(TroubleTickets troubleTickets) throws SystemException, PortalException
    {
        TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.createTicketHierarchy(troubleTickets.getTroubleTicketIndex());
        logger.info("ticketHierarchy:" + ticketHierarchy);
        ticketHierarchy.setParentTicketIndex(troubleTickets.getIsMbr() ? 0 : troubleTickets.getMasterTicketId());
        ticketHierarchy.setIsParent(0);
        ticketHierarchy.setIsRoot(troubleTickets.getIsMbr() ? 1 : 0);
        if (null == troubleTickets.getMasterTicketId() || troubleTickets.getMasterTicketId() == 0)
        {
            // setting hierarchy type as Individual Tickets
            troubleTickets.setHierarchyType(INDIVIDUAL_TYPE);
        }
        else if (null != troubleTickets.getMasterTicketId() && troubleTickets.getMasterTicketId() != 0)
        {
            // setting hierarchy type as Child Tickets
            troubleTickets.setHierarchyType(CHILD_TYPE);
            TroubleTickets masterticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTickets.getMasterTicketId());
            if (masterticket.getMasterTicketId() == 0)
            {
                // setting hierarchy type as Master Tickets
                masterticket.setHierarchyType(MASTER_TYPE);
            }
            else
            {
                masterticket.setHierarchyType(CHILD_TYPE);
            }
            TroubleTicketsLocalServiceUtil.updateTicketHierarchyType(masterticket);
        }
        // if its a root then set root index and level as 0
        if (troubleTickets.getIsMbr())
        {
            ticketHierarchy.setRootTicketIndex(0);
            ticketHierarchy.setLevel(0);
        }
        else
        {
            // If its a non root index then check if parent is root and set root
            // accordingly
            // also set level one more than the parent level also set parents isParent
            // flag
            try
            {
                TicketHierarchy parentTicketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(troubleTickets.getMasterTicketId());
                ticketHierarchy.setRootTicketIndex(
                        parentTicketHierarchy.getIsRoot() == 1 ? parentTicketHierarchy.getTicketIndex() : parentTicketHierarchy.getRootTicketIndex());
                ticketHierarchy.setLevel(parentTicketHierarchy.getLevel() + 1);
                parentTicketHierarchy.setIsParent(1);
                parentTicketHierarchy = TicketHierarchyLocalServiceUtil.updateTicketHierarchy(parentTicketHierarchy);
            }
            catch (Exception e)
            {
                logger.error(e);
            }
        }
        TroubleTicketsLocalServiceUtil.updateTicketHierarchyType(troubleTickets);
        return TicketHierarchyLocalServiceUtil.addTicketHierarchy(ticketHierarchy);
    }


    private void updateTicketHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws PortalException, SystemException
    {
        Long troubleTicketIndexFromCtx = Long.valueOf(ctx.getStringValue("troubleTicketIndex"));
        TroubleTickets troubleTickets = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicketIndexFromCtx);
        ctx.setValue("subscriberIndex", troubleTickets.getSubscriberIndex());
        boolean isMbr = troubleTickets.getIsMbr();
        long masterTId = troubleTickets.getMasterTicketId();
        logger.info("MBR:" + isMbr + " MasterTicketId:" + masterTId);
        TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(troubleTicketIndexFromCtx);
        updateHierarchyType(troubleTickets);
        if (ticketHierarchy == null)
        {
            logger.info("No record found in ticket hierarchy");
            if (isMbr || masterTId != 0)
            {
                createTicketHierarchy(troubleTickets);
            }
        }
        else
        {
            logger.info("Record found in ticket hierarchy");
            long oldTicketIndex = ticketHierarchy.getParentTicketIndex();
            if (masterTId == 0)
            {
                logger.info("ticket converted as individual ticket");
                deleteTicketHierarchy(troubleTicketIndexFromCtx, ctx, delegateResponse);
            }
            else if (masterTId != oldTicketIndex)
            {
                logger.info("ticket moved from one parent to another");
                updateParentTicketIndex(masterTId, ticketHierarchy, oldTicketIndex);
            }
        }
    }


    private void updateParentTicketIndex(long masterTId, TicketHierarchy ticketHierarchy, long oldTicketIndex) throws SystemException, PortalException
    {
        ticketHierarchy.setParentTicketIndex(masterTId);
        TicketHierarchy parentTicketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(masterTId);
        long rootTicketIndex = 0;
        int level = 0;
        int levelDifference = 0;
        if (parentTicketHierarchy != null)
        {
            // update root index
            if (parentTicketHierarchy.getIsRoot() == 1)
            {
                rootTicketIndex = masterTId;
            }
            else
            {
                rootTicketIndex = parentTicketHierarchy.getRootTicketIndex();
            }
            // update level
            level = parentTicketHierarchy.getLevel();
            // find difference in level by subtracting new level - old level
            levelDifference = (level + 1) - ticketHierarchy.getLevel();
        }
        ticketHierarchy.setRootTicketIndex(rootTicketIndex);
        ticketHierarchy.setLevel(level + 1);
        TicketHierarchyLocalServiceUtil.updateTicketHierarchy(ticketHierarchy);
        // Update old parents isParent flag, if this was the only child of
        // previous
        // parent, we need to reset its flag
        updateOldParentFlag(oldTicketIndex);
        // Set new parents isParent flag to true
        parentTicketHierarchy.setIsParent(1);
        TicketHierarchyLocalServiceUtil.updateTicketHierarchy(parentTicketHierarchy);
        // if parent update children root
        // if parent update children level
        if (ticketHierarchy.getIsParent() == 1)
        {
            updateChildrenRootAndLevel(ticketHierarchy.getTicketIndex(), rootTicketIndex, levelDifference);
        }
    }


    private void updateChildrenRootAndLevel(long ticketIndex, long rootTicketIndex, int difference) throws SystemException
    {
        List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(ticketIndex);
        for (TicketHierarchy child : childTicketHierarchyList)
        {
            child.setRootTicketIndex(rootTicketIndex);
            child.setLevel(child.getLevel() + difference);
            TicketHierarchyLocalServiceUtil.updateTicketHierarchy(child);
        }
    }


    private void updateOldParentFlag(long oldParentIndex) throws SystemException, PortalException
    {
        List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(oldParentIndex);
        logger.info("Children:" + childTicketHierarchyList.size());
        if (childTicketHierarchyList.size() == 0)
        {
            TicketHierarchy parentHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(oldParentIndex);
            parentHierarchy.setIsParent(0);
            parentHierarchy = TicketHierarchyLocalServiceUtil.updateTicketHierarchy(parentHierarchy);
        }
    }


    private void deleteTicketHierarchy(long troubleTicketIndexFromCtx, DelegateContext ctx, DelegateResponse delegateResponse)
            throws PortalException, SystemException
    {
        try
        {
            TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(troubleTicketIndexFromCtx);
            if (ticketHierarchy != null)
            {
                // if current Ticket is marked as parent and has children under it, cannot
                // delete
                List<TicketHierarchy> listOfChild = TicketHierarchyUtil.findByParentTicketIndex(troubleTicketIndexFromCtx);
                if (ticketHierarchy.getIsRoot() == 0)
                {
                    // if current Ticket is not a root
                    // check the count of children under this Ticket
                    // parent, if its empty set
                    // parents isParent to 0
                    List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(troubleTicketIndexFromCtx);
                    logger.info("Children:" + childTicketHierarchyList.size());
                    if (childTicketHierarchyList.size() >= 0)
                    {
                        ticketHierarchy.setIsParent(1);
                        ticketHierarchy.setLevel(0);
                        ticketHierarchy.setRootTicketIndex(0);
                        ticketHierarchy.setParentTicketIndex(0);
                        ticketHierarchy.setIsRoot(1);
                        ticketHierarchy = TicketHierarchyLocalServiceUtil.updateTicketHierarchy(ticketHierarchy);
                    }
                }
                else if (ticketHierarchy.getIsParent() == 0 && listOfChild.size() == 0 && ticketHierarchy.getIsRoot() == 0)
                {
                    TicketHierarchyLocalServiceUtil.deleteTicketHierarchy(troubleTicketIndexFromCtx);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Ticket entry not found in hierarchy to delete");
        }
    }


    private void loadChildTickets(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException
    {
        if (!ctx.containsKey("troubleTicketIndex"))
        {
            throw new SystemException("ticketIndex Not Present in request.");
        }
        long ticketIndexFromCtx = Long.parseLong(ctx.getStringValue("troubleTicketIndex"));
        JSONArray childArray = new JSONArray();
        try
        {
            List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(ticketIndexFromCtx);
            if (CollectionUtils.isEmpty(childTicketHierarchyList))
            {
                return;
            }
            if (CollectionUtils.isEmpty(childTicketHierarchyList))
            {
                return;
            }
            for (TicketHierarchy hierarchy : childTicketHierarchyList)
            {
                JSONObject json = new JSONObject();
                long ticketIndex = hierarchy.getTicketIndex();
                long parentTicketIndex = hierarchy.getParentTicketIndex();
                long rootTicketIndex = hierarchy.getRootTicketIndex();
                boolean isParent = hierarchy.getIsParent() == 1 ? true : false;
                int level = hierarchy.getLevel();
                json.put("name", ticketIndex);
                json.put("parentTicketIndex", parentTicketIndex);
                json.put("rootTicketIndex", rootTicketIndex);
                json.put("isParent", isParent);
                json.put("isRoot", false);
                json.put("level", level);
                json.put("iconSkin", "diy01");
                JSONArray array = new JSONArray();
                json.put("children", array);
                childArray.put(json);
            }
        }
        catch (Exception e)
        {
            logger.error("Error while fetching child ticket of " + ticketIndexFromCtx, e);
        }
        logger.info("Total number of child ticketIndex found = " + childArray.length());
        delegateResponse.setValue("additional", childArray);
    }


    private void getTicketHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException, JSONException
    {
        if (!ctx.containsKey("troubleTicketIndex"))
        {
            throw new SystemException("Ticket Index Not Present in request.");
        }
        long ticketIndexFromCtx = Long.parseLong(ctx.getStringValue("troubleTicketIndex"));
        Map<Integer, TicketHierarchy> hierarchyMap = getHierarchyForTicket(ticketIndexFromCtx);
        logger_.info("hierarchyMap:" + hierarchyMap);
        if (MapUtils.isEmpty(hierarchyMap))
        {
            logger.info("Ticket entry not found in hierarchy");
            return;
        }
        Map<Integer, TicketHierarchy> reverseMap = new TreeMap<>(Collections.reverseOrder());
        reverseMap.putAll(hierarchyMap);
        List<TicketHierarchy> hierarchies = new ArrayList<>();
        for (Map.Entry<Integer, TicketHierarchy> entry : reverseMap.entrySet())
        {
            TicketHierarchy value = entry.getValue();
            logger_.info("value:" + value);
            hierarchies.add(value);
        }
        createJsonResponse(hierarchies, delegateResponse, ticketIndexFromCtx);
    }


    public Map<Integer, TicketHierarchy> getHierarchyForTicket(Long ticketIndex)
    {
        Map<Integer, TicketHierarchy> levelMap = new TreeMap<>();
        logger.info("Getting Hierarchy for Ticket " + ticketIndex);
        try
        {
            TicketHierarchy hierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(ticketIndex);
            if (hierarchy == null)
            {
                logger.info("Ticket Hierarchy not found.");
                return levelMap;
            }
            int level = hierarchy.getLevel();
            levelMap.put(level, hierarchy);
            Long parentIndex = hierarchy.getParentTicketIndex();
            while (parentIndex != 0)
            {
                TicketHierarchy subHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(parentIndex);
                if (subHierarchy != null)
                {
                    parentIndex = subHierarchy.getParentTicketIndex();
                    levelMap.put(subHierarchy.getLevel(), subHierarchy);
                }
            }
            return levelMap;
        }
        catch (Exception ex)
        {
            logger.error("Error while fetching ticket hierarchy for index " + ticketIndex, ex);
            return null;
        }
    }


    private void createJsonResponse(List<TicketHierarchy> hierarchies, DelegateResponse delegateResponse, long ticketIndexFromCtx)
            throws JSONException
    {
        TicketHierarchy rootTicket = null;
        JSONObject children = new JSONObject();
        logger.info("Iterating on the list");
        for (TicketHierarchy hierarchy : hierarchies)
        {
            boolean isRoot = hierarchy.getIsRoot() == 1 ? true : false;
            if (isRoot)
            {
                logger.info("Root Ticket not adding in current");
                rootTicket = (TicketHierarchy) hierarchy.clone();
                continue;
            }
            long ticketIndex = hierarchy.getTicketIndex();
            long parentTicketIndex = hierarchy.getParentTicketIndex();
            long rootTicketIndex = hierarchy.getRootTicketIndex();
            boolean isParent = hierarchy.getIsParent() == 1 ? true : false;
            int level = hierarchy.getLevel();
            JSONObject json = new JSONObject();
            json.put("name", ticketIndex);
            json.put("parentTicketIndex", parentTicketIndex);
            json.put("rootTicketIndex", rootTicketIndex);
            json.put("isParent", isParent);
            json.put("level", level);
            json.put("iconSkin", "diy01");
            JSONArray childrenArray = new JSONArray();
            int len = children.length();
            if (children != null && len > 0)
            {
                childrenArray.put(children);
            }
            json.put("children", childrenArray);
            children = json;
        }
        JSONObject response = new JSONObject();
        if (rootTicket != null)
        {
            long ticketIndex = rootTicket.getTicketIndex();
            int level = rootTicket.getLevel();
            boolean isParent = rootTicket.getIsParent() == 1 ? true : false;
            response.put("name", ticketIndex);
            response.put("isParent", isParent);
            response.put("isRoot", true);
            response.put("level", level);
            response.put("iconSkin", "diy01");
            JSONArray childrenArray = new JSONArray();
            int len = children.length();
            if (children != null && len > 0)
            {
                childrenArray.put(children);
            }
            response.put("children", childrenArray);
            response.put("size", hierarchies.size());
        }
        delegateResponse.setValue("additional", response);
    }


    private void updateHierarchyType(TroubleTickets troubleTickets)
    {
        try
        {
            if (troubleTickets.getHierarchyType() == 0 || troubleTickets.getHierarchyType() == 1)
            {
                if (troubleTickets.getMasterTicketId() != 0)
                {
                    troubleTickets.setHierarchyType(CHILD_TYPE);
                    TroubleTickets masterticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTickets.getMasterTicketId());
                    masterticket.setHierarchyType(MASTER_TYPE);
                }
            }
            if (troubleTickets.getHierarchyType() == 2)
            {
                if (troubleTickets.getMasterTicketId() != 0)
                {
                    TroubleTickets masterticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTickets.getMasterTicketId());
                    if (masterticket.getMasterTicketId() == 0)
                    {
                        masterticket.setHierarchyType(MASTER_TYPE);
                    }
                    else
                    {
                        masterticket.setHierarchyType(CHILD_TYPE);
                    }
                    TroubleTicketsLocalServiceUtil.updateTicketHierarchyType(masterticket);
                }
                else if (troubleTickets.getMasterTicketId() == 0)
                {
                    String checkChildQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
                    checkChildQuery = checkChildQuery.replace("SELECT_CLAUSE", "TROUBLETICKETINDEX, MASTERTICKETID");
                    checkChildQuery = checkChildQuery.replace("WHERE_CLAUSE", "MASTERTICKETID = " + troubleTickets.getTroubleTicketIndex());
                    int checkChildCount = ((CustomQueryLocalServiceUtil.queryResultSet(checkChildQuery, 0, 10)).size());
                    logger.info("There are " + checkChildCount + "child under " + troubleTickets.getTroubleTicketIndex());
                    if (checkChildCount == 0)
                    {
                        troubleTickets.setHierarchyType(INDIVIDUAL_TYPE);
                    }
                    else if (checkChildCount > 0)
                    {
                        troubleTickets.setHierarchyType(MASTER_TYPE);
                    }
                }
            }
            TroubleTicketsLocalServiceUtil.updateTicketHierarchyType(troubleTickets);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
        }
    }


    private void bulkUpdateTicketHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws PortalException, SystemException
    {
        try
        {
            String[] tickets = ctx.getStringValue("ticketIds").replace("[", "").replace("]", "").split(",");
            for (String ticket : tickets)
            {
                if (!"undefined".equals(ticket))
                {
                    Long TTIndex = Long.valueOf(ticket.trim());
                    TroubleTickets troubleTickets = TroubleTicketsLocalServiceUtil.getTroubleTickets(TTIndex);
                    logger.info("troubleTickets");
                    boolean isMbr = troubleTickets.getIsMbr();
                    long masterTId = troubleTickets.getMasterTicketId();
                    logger.info("MBR:" + isMbr + " MasterTicketId:" + masterTId);
                    TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(TTIndex);
                    logger.info("ticketHierarchy");
                    if (ticketHierarchy == null)
                    {
                        logger.info("No record found in ticket hierarchy");
                        if (isMbr || masterTId != 0)
                        {
                            createTicketHierarchy(troubleTickets);
                        }
                    }
                    else
                    {
                        logger.info("Record found in ticket hierarchy");
                        long oldTicketIndex = ticketHierarchy.getParentTicketIndex();
                        if (masterTId == 0)
                        {
                            logger.info("ticket converted as individual ticket");
                            deleteTicketHierarchy(TTIndex, ctx, delegateResponse);
                        }
                        else if (masterTId != oldTicketIndex)
                        {
                            logger.info("ticket moved from one parent to another");
                            updateParentTicketIndex(masterTId, ticketHierarchy, oldTicketIndex);
                        }
                    }
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
        }
    }
}