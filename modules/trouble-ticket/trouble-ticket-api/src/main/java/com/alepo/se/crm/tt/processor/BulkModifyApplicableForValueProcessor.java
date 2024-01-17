package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.service.persistence.TicketHierarchyUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


@Component(service = RequestProcessorAbstract.class)
public class BulkModifyApplicableForValueProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(BulkModifyApplicableForValueProcessor.class);


    public BulkModifyApplicableForValueProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        return getApplicableForValueOfTicketRaisedFor(ctx, delegateResponse);
    }


    private Set<Long> fetchTicketHierarchy(Set<Long> ticketSet, TicketHierarchy ticketH)
    {
        try
        {
            int i = 0;
            List<TicketHierarchy> IndexList = TicketHierarchyUtil.findByParentTicketIndex(ticketH.getTicketIndex());
            for (TicketHierarchy b : IndexList)
            {
                ticketSet.add(b.getTicketIndex());
                if (b.getIsParent() == 0)
                {
                    i++;
                    continue;
                }
                else if (IndexList.size() == i)
                {
                    break;
                }
                fetchTicketHierarchy(ticketSet, b);
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getStackTrace());
        }
        return ticketSet;
    }


    private DelegateResponse getApplicableForValueOfTicketRaisedFor(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        Map<String, String> resultMap = new HashMap<>();
        resultMap.put("category", null);
        resultMap.put("subCategory", null);
        try
        {
            String[] tickets = ctx.getStringValue("ticketIds").replace("[", "").replace("]", "").split(",");
            String troubleTicketCategoryApplicableFor = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "TroubleTicketCategoryApplicableFor");
            Set<Long> ticketSet = new HashSet<>();
            for (String ticket1 : tickets)
            {
                if (!"undefined".equals(ticket1))
                {
                    ticketSet.add(Long.valueOf(ticket1.trim()));
                    TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(Long.valueOf(ticket1.trim()));
                    if (ticketHierarchy.getIsRoot() == 1)
                    {
                        ticketSet.add(Long.valueOf(ticket1.trim()));
                        List<TicketHierarchy> childTicketHierarchyFromParentIndexList = TicketHierarchyUtil
                                .findByParentTicketIndex(Long.valueOf(ticket1.trim()));
                        for (TicketHierarchy hierarchy : childTicketHierarchyFromParentIndexList)
                        {
                            ticketSet.add(hierarchy.getTicketIndex());
                        }
                        List<TicketHierarchy> childTicketHierarchyFromRootIndexList = TicketHierarchyUtil
                                .findByRootTicketIndex(Long.valueOf(ticket1.trim()));
                        for (TicketHierarchy hierarchy : childTicketHierarchyFromRootIndexList)
                        {
                            ticketSet.add(hierarchy.getTicketIndex());
                        }
                    }
                    else
                    {
                        List<TicketHierarchy> ticketHierarchyObj = TicketHierarchyUtil.findByParentTicketIndex(Long.valueOf(ticket1.trim()));
                        for (TicketHierarchy hierarchy : ticketHierarchyObj)
                        {
                            fetchTicketHierarchy(ticketSet, hierarchy);
                        }
                    }
                }
            }
            logger.info("Tickets: " + ticketSet);
            for (Long ticket : ticketSet)
            {
                TroubleTickets ticketObj = TroubleTicketsLocalServiceUtil.getTroubleTickets(ticket);
                if (resultMap.get("raisedFor") == null)
                {
                    resultMap.put("raisedFor", ticketObj.getRaisedFor());
                }
                else if (!resultMap.get("raisedFor").equalsIgnoreCase(ticketObj.getRaisedFor()))
                {
                    resultMap.put("raisedFor", troubleTicketCategoryApplicableFor);
                }
            }
            delegateResponse.setValue("raisedFor", resultMap.get("raisedFor"));
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger.error("Error while bulk modifiying the tickets", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_TICKET);
        }
        return delegateResponse;
    }
}