package com.alepo.se.crm.inventory.web;

import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletConfig;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.action.GenericAction;
import com.alepo.product.ase.model.DispatchOrder;
import com.alepo.product.ase.model.DispatchOrderDetail;
import com.alepo.product.ase.service.DispatchOrderLocalServiceUtil;
import com.alepo.product.ase.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.product.ase.service.InventoryTypeLocalServiceUtil;
import com.alepo.product.ase.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.util.StringPoolExt;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.service.UserLocalServiceUtil;


public class ReturnInventoryAction extends GenericAction
{

    private static Log log = LogFactoryUtil.getLog(InventoryReturnAction.class);


    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        log.trace("Opration name :" + renderRequest.getParameter(StringPoolExt.CMD));
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if ("return".equals(cmd))
        {
            getReturnOrderDetails(renderRequest);
            return mapping.findForward("ase.returninventory.return");
        }
        return mapping.findForward("ase.returninventory.view");
    }


    public void getReturnOrderDetails(RenderRequest renderRequest)
    {
        try
        {
            //long dispatchOrderIndex = ParamUtil.getLong(renderRequest, "dispatchOrderIndex");
            List<ReturnDetail> returnDetailList = new ArrayList<ReturnDetail>();
            List<DispatchOrderDetail> dispatchList = new ArrayList<DispatchOrderDetail>();
            String[] dispatchOrderItems = renderRequest.getParameter("dispatchOrderItems").split(",");
        
        
        	for(String dispatchOrderItem:  dispatchOrderItems){
        		log.info("dispatchOrderItem "+dispatchOrderItem);
        		dispatchList.add(DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(Long.parseLong(dispatchOrderItem)));
        	}
            String screenName = "";
            /*if (dispatchOrder.getSystemUserIndex() > 0)
            {
                screenName = UserLocalServiceUtil.getUser(dispatchOrder.getSystemUserIndex()).getScreenName();
            }*/
            double total = 0;
            for (DispatchOrderDetail dispatchDetail : dispatchList)
            {
            	total = total + dispatchDetail.getCost();
                ReturnDetail returnDetail = new ReturnDetail(dispatchDetail,
                        InventoryTypeLocalServiceUtil.getInventoryType(dispatchDetail.getInventoryTypeIndex()),
                        SalesReturnDetailLocalServiceUtil.getByDispatchOrderItemIndex(dispatchDetail.getDispatchOrderDetailIndex()));
                returnDetailList.add(returnDetail);
            }
            renderRequest.setAttribute("screenName", "");
            renderRequest.setAttribute("total", total);
            //renderRequest.setAttribute("dispatchOrder", dispatchOrder);
            renderRequest.setAttribute("returnDetailList", returnDetailList);
        }
        catch (PortalException e)
        {
            log.error(e);
        }
        catch (SystemException e)
        {
            log.error(e);
        }
        catch (Throwable e)
        {
            log.debug("error in fetch::" + e.getMessage());
            log.error(e);
        }
    }
}
