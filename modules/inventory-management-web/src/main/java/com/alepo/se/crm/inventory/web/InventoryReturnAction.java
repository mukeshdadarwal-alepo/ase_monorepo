package com.alepo.se.crm.inventory.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.model.SalesReturn;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;


public class InventoryReturnAction extends GenericPortlet
{

    private static Log log = LogFactoryUtil.getLog(InventoryReturnAction.class);


    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        log.trace("Opration name :" + renderRequest.getParameter(StringPoolExt.CMD));
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if ("return".equals(cmd))
        {
            getReturnOrderDetails(renderRequest);
            renderRequest.setAttribute("mvcPath", "/inventorysale/inventory_return.jsp");
            // return mapping.findForward("ase.dispatchorder.return");
        }
        else
        {
            renderRequest.setAttribute("mvcPath", "/dispatchorder/dispatchorder_list.jsp");
        }
        super.renderSpecific(renderRequest, renderResponse);
        // return mapping.findForward("ase.dispatchorder.view");
    }


    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        Map<String, Object> overriderRequest = new HashMap<String, Object>();
        overriderRequest.put("isPathAvailable", "true");
        overriderRequest.put("operationString", "generateReport");
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if (cmd.equals("downloadFile"))
        {
            try
            {
                String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
                String outputFilePath = globalFilePath + File.separator + "dispatch" + File.separator;
                String templateFileName = globalFilePath + File.separator + "dispatchorder.rptdesign";
                long dispatchOrderIndex = ParamUtil.getLong(actionRequest, "dispatchOrderIndex");
                DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
                String fileName = getDispatchOrderPath(dispatchOrder.getDispatchDate(), dispatchOrder.getDispatchOrderIndex());
                File file = new File(outputFilePath + File.separator + fileName);
                overriderRequest.put("operationString", "generateReport");
                overriderRequest.put("index", dispatchOrderIndex);
                overriderRequest.put("design-file", templateFileName);
                overriderRequest.put("fileName", file.getAbsolutePath());
                super.generateAndDownloadFile(actionRequest, actionResponse, overriderRequest);
            }
            catch (PortalException e)
            {
                throw new PortletException(e.getMessage());
            }
        }
        else if (cmd.equals("downloadRefundFile"))
        {
            try
            {
                String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
                String outputFilePath = globalFilePath + File.separator + "salereturn" + File.separator;
                String templateFileName = globalFilePath + File.separator + "salereturn.rptdesign";
                long returnIndex = ParamUtil.getLong(actionRequest, "returnIndex");
                SalesReturn salesReturn = SalesReturnLocalServiceUtil.getSalesReturn(returnIndex);
                String fileName = getSaleReturnOrderPath(salesReturn.getDateOfReturn(), salesReturn.getReturnIndex());
                File file = new File(outputFilePath + File.separator + fileName);
                overriderRequest.put("index", returnIndex);
                overriderRequest.put("design-file", templateFileName);
                overriderRequest.put("fileName", file.getAbsolutePath());
                super.generateAndDownloadFile(actionRequest, actionResponse, overriderRequest);
            }
            catch (PortalException e)
            {
                throw new PortletException(e.getMessage());
            }
        }
        else
        {
            super.serveResource(actionRequest, actionResponse);
        }
    }


    private String getDispatchOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "dispatchorder_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    private String getSaleReturnOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "salereturn_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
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