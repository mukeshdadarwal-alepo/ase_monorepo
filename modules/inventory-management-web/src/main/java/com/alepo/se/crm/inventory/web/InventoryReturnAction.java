package com.alepo.se.crm.inventory.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.struts.model.ActionForward;
import com.liferay.portal.struts.model.ActionMapping;

import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletConfig;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;




public class InventoryReturnAction extends GenericPortlet
{

    private static Log log = LogFactoryUtil.getLog(InventoryReturnAction.class);


    public ActionForward renderSpecific( RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        log.trace("Opration name :" + renderRequest.getParameter(StringPoolExt.CMD));
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if ("return".equals(cmd))
        {
            getReturnOrderDetails(renderRequest);
            return mapping.findForward("ase.dispatchorder.return");
        }
        return mapping.findForward("ase.dispatchorder.view");
    }


    public void getReturnOrderDetails(RenderRequest renderRequest)
    {
        try
        {
            long dispatchOrderIndex = ParamUtil.getLong(renderRequest, "dispatchOrderIndex");
            List<ReturnDetail> returnDetailList = new ArrayList<ReturnDetail>();
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
            String screenName = "";
            if (dispatchOrder.getSystemUserIndex() > 0)
            {
                screenName = UserLocalServiceUtil.getUser(dispatchOrder.getSystemUserIndex()).getScreenName();
            }
            List<DispatchOrderDetail> dispatchList = dispatchOrder.getDispatchOrderDetail();
            for (DispatchOrderDetail dispatchDetail : dispatchList)
            {
                ReturnDetail returnDetail = new ReturnDetail(dispatchDetail,
                        InventoryTypeLocalServiceUtil.getInventoryType(dispatchDetail.getInventoryTypeIndex()),
                        SalesReturnDetailLocalServiceUtil.getByDispatchOrderItemIndex(dispatchDetail.getDispatchOrderDetailIndex()));
                returnDetailList.add(returnDetail);
            }
            renderRequest.setAttribute("screenName", screenName);
            renderRequest.setAttribute("dispatchOrder", dispatchOrder);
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