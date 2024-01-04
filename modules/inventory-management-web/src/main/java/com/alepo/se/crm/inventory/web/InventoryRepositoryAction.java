/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.struts.model.ActionMapping;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.commons.lang.StringUtils;



// TODO: Auto-generated Javadoc
/**
 * The class InventoryRepositoryAction allows to perform action on the inventory type and list the inventory details.
 */
@SuppressWarnings("serial")
public class InventoryRepositoryAction extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest, PortletURL, Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = actionRequest.getParameter("CMD");
        if (cmd != null && cmd.equals("inventoryview"))
        {
            JSONObject obj = getInventoryType(actionRequest);
            return new ActionResponseClass(0, "Success", obj);
        }
        if (cmd != null && cmd.equals("bulkInventoryTransfer"))
        {
            return processBulkInventoryTransferFile(actionRequest);
        }
        logger.debug("Opration name :" + actionRequest.getParameter(StringPoolExt.CMD));
        String operationIdentifer = ParamUtil.getString(actionRequest, "operationIdentifer", StringPool.BLANK);
        if ("processMultiple".equalsIgnoreCase(operationIdentifer))
        {
            return processMultiple(actionRequest, url, entity);
        }
        else if (cmd.equals("inventoryTransfer"))
        {
            DelegateContext ctx = createContext(actionRequest);
            ActionResponseClass actionResponseClass = processOperation(ctx);
            JSONObject additionalAttributes = actionResponseClass.getAdditionalAttributes();
            if (additionalAttributes != null && actionResponseClass.getStatusCode() == 0)
            {
                String noteIndex = additionalAttributes.getString("noteIndex");
                String logFilePath = additionalAttributes.getString("logFilePath");
                String successCount = additionalAttributes.getString("successCount");
                String failedCount = additionalAttributes.has("failedCount") ? additionalAttributes.getString("failedCount") : "0";
                if (StringUtils.isNotBlank(noteIndex))
                {
                    ctx.setValue("noteIndex", noteIndex);
                    ctx.setOperationCode(PipelineOperationsConstants.SENDSTOCKNOTEMAIL);
                    actionResponseClass = processOperation(ctx);
                    additionalAttributes = actionResponseClass.getAdditionalAttributes();
                }
                String pdfFile = additionalAttributes.getString("pdfFile");
                if (StringUtils.isNotBlank(failedCount))
                {
                    additionalAttributes.put("failedCount", failedCount);
                    actionResponseClass.setAdditionalAttributes(additionalAttributes);
                }
                if (StringUtils.isNotBlank(successCount))
                {
                    additionalAttributes.put("successCount", successCount);
                    actionResponseClass.setAdditionalAttributes(additionalAttributes);
                }
                if (StringUtils.isNotBlank(logFilePath))
                {
                    File file = new File(logFilePath);
                    additionalAttributes.put("logFilePath", file.getName());
                    actionResponseClass.setAdditionalAttributes(additionalAttributes);
                }
                if (StringUtils.isNotBlank(pdfFile))
                {
                    File file = new File(pdfFile);
                    additionalAttributes.put("pdfFile", file.getName());
                    actionResponseClass.setAdditionalAttributes(additionalAttributes);
                }
                logger.trace("additionalAttributes :" + additionalAttributes.toString());
            }
            return actionResponseClass;
        }
        return super.processSpecific(actionRequest, url, entity);
    }


    /**
     * Serves the resource.
     *
     * @param mapping the mapping
     * @param form the form
     * @param portletConfig the portlet config
     * @param actionRequest the action request
     * @param actionResponse the action response
     * @throws Exception the exception
     */
    /*
     * Serves the resource.
     * 
     * @see com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet#serveResource(org.apache.struts. action. ActionMapping, org.apache.struts.action.ActionForm,
     * javax.portlet.PortletConfig, javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
     */
    @Override
    public void serveResource( ResourceRequest actionRequest,
            ResourceResponse actionResponse) throws Exception
    {
        super.serveResource(mapping, form, portletConfig, actionRequest, actionResponse);
    }


    private org.json.JSONObject getJSONResultSet(List<Affiliates> _affList, long affiliateIndex, long transferFromAffiliateIndex,
            ResourceRequest actionRequest) throws JSONException
    {
		List<Affiliates> affList = _affList;
        int extraElement = 0;
        int startIndex = AjaxHelper.getStart(ParamUtil.getString(actionRequest, "iDisplayStart"));
        int amount = AjaxHelper.getCount(ParamUtil.getString(actionRequest, "iDisplayLength"));
        logger.info(affList.size());
        logger.info(startIndex);
        logger.info(amount);
        if (startIndex < affList.size() && startIndex + amount <= affList.size())
        {
            affList = affList.subList(startIndex, startIndex + amount);
        }
        else if (startIndex < affList.size())
        {
            affList = affList.subList(startIndex, affList.size());
        }
        org.json.JSONObject result = new org.json.JSONObject();
        JSONArray arr = new JSONArray();
        for (Affiliates aff : affList)
        {
            JSONArray ja = new JSONArray();
            try
            {
                long affIndex = aff.getAffiliateIndex();
                if (affIndex != affiliateIndex && transferFromAffiliateIndex != affIndex)
                {
                    ja.put(0, aff.getAffiliateName());
                    ja.put(1, String.valueOf(aff.getPartnerType()));
                    arr.put(ja);
                }
                else
                {
                    extraElement++;
                }
            }
            catch (JSONException e)
            {
            }
        }
        result.put("aaData", arr);
        if (arr.length() + extraElement == amount)
        {
            result.put("iTotalRecords", startIndex + arr.length() + extraElement + 1);
            result.put("iTotalDisplayRecords", startIndex + arr.length() + extraElement + 1);
        }
        else if (arr.length() < amount)
        {
            result.put("iTotalRecords", startIndex + arr.length() + extraElement);
            result.put("iTotalDisplayRecords", startIndex + arr.length() + extraElement);
        }
        else
        {
            result.put("iTotalRecords", startIndex + arr.length() + 1 + extraElement);
            result.put("iTotalDisplayRecords", startIndex + arr.length() + 1 + extraElement);
        }
        result.put("actual_records", startIndex + arr.length() + extraElement);
        result.put("sEcho", ParamUtil.getInteger(actionRequest, "sEcho"));
        return result;
    }


    /**
     * * Returns a JSON Object for the inventory type.
     *
     * @param req the req
     * @return the inventory type
     * @throws Exception the exception
     */
    private JSONObject getInventoryType(ActionRequest req) throws Exception
    {
        logger.info("Fetching record from Inventory Type entity");
        InventoryType inventoryTypeObj = null;
        long selectedInventoryType = GetterUtil.getLong(req.getParameter("selectedInventoryType"));
        logger.debug("Fetching record from Inventory Type entity for : " + selectedInventoryType);
        inventoryTypeObj = InventoryTypeLocalServiceUtil.getInventoryType(selectedInventoryType);
        return UIHelper.getJSONObject(inventoryTypeObj);
    }


    private ActionResponseClass processBulkInventoryTransferFile(ActionRequest req) throws Exception
    {
        logger.info("Started processing uploaded file");
        List<String>[] dataItemArray = new List[5];
        for (int i = 0; i < 5; i++)
        {
            dataItemArray[i] = new ArrayList<>();
        }
        List<String> inventoryIndexList = new ArrayList<String>();
        Map<String, Integer> columnNameIndex = new HashMap<String, Integer>();
        UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
        File sourceUploaded = uploadRequest.getFile("dataFile");
        String fileName = uploadRequest.getFileName("dataFile");
        String fileLocation = System.getProperty("catalina.base") + File.separator + "batchImports";
        File importFolder = new File(fileLocation);
        if (!importFolder.exists())
        {
            boolean folderCreated = importFolder.mkdirs();
            if (!folderCreated)
            {
                logger.error("Failed to create import folder :" + importFolder.getAbsolutePath());
            }
        }
        File source = new File(importFolder, fileName);
        logger.info("File Location  " + source.getAbsolutePath());
        FileUtil.move(sourceUploaded, source);
        logger.info("Import file copied to  " + source.getAbsolutePath());
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(source.getAbsoluteFile()), "UTF-8"));
        templateParser(br, dataItemArray, columnNameIndex, inventoryIndexList);
        req.removeAttribute("dataFile");
        logger.info("inventory array after parsing :" + inventoryIndexList);
        DelegateContext ctx = createContext(req);
        ctx.setValue("transferFrom", dataItemArray[columnNameIndex.get("transferFrom")].get(0));
        ctx.setValue("transferTo", dataItemArray[columnNameIndex.get("transferTo")].get(0));
        ctx.setValue("inventoryIndex", String.join(",", inventoryIndexList));
        String transferType = dataItemArray[columnNameIndex.get("transferType")].get(0);
        ctx.setValue("transferType", getTransferTypeValue(transferType));
        ctx.setOperationCode("inventoryTransfer");
        ctx.overRideOldObjectValue("dataFile", "");
        uploadRequest.cleanUp();
        ActionResponseClass actionResponseClass = processOperation(ctx);
        JSONObject additionalAttributes = actionResponseClass.getAdditionalAttributes();
        if (additionalAttributes != null && actionResponseClass.getStatusCode() == 0)
        {
            String noteIndex = additionalAttributes.getString("noteIndex");
            String logFilePath = additionalAttributes.getString("logFilePath");
            String successCount = additionalAttributes.getString("successCount");
            String failedCount = additionalAttributes.getString("failedCount");
            ctx.setValue("noteIndex", noteIndex);
            ctx.setOperationCode(PipelineOperationsConstants.SENDSTOCKNOTEMAIL);
            actionResponseClass = processOperation(ctx);
            additionalAttributes = actionResponseClass.getAdditionalAttributes();
            String pdfFile = additionalAttributes.getString("pdfFile");
            if (StringUtils.isNotBlank(failedCount))
            {
                additionalAttributes.put("failedCount", failedCount);
                actionResponseClass.setAdditionalAttributes(additionalAttributes);
            }
            if (StringUtils.isNotBlank(successCount))
            {
                additionalAttributes.put("successCount", successCount);
                actionResponseClass.setAdditionalAttributes(additionalAttributes);
            }
            if (StringUtils.isNotBlank(logFilePath))
            {
                File file = new File(logFilePath);
                additionalAttributes.put("logFilePath", file.getName());
                actionResponseClass.setAdditionalAttributes(additionalAttributes);
            }
            if (StringUtils.isNotBlank(pdfFile))
            {
                File file = new File(pdfFile);
                additionalAttributes.put("pdfFile", file.getName());
                actionResponseClass.setAdditionalAttributes(additionalAttributes);
            }
        }
        return actionResponseClass;
    }


    private void templateParser(BufferedReader br, List<String>[] dataItemArray, Map<String, Integer> columnNameIndex,
            List<String> inventoryIndexList)
    {
        String line = "";
        boolean first = true;
        int index = 0;
        int dataIndex = 0;
        int methodcode = 0;
        String[] columns = new String[5];
        try
        {
            while ((line = br.readLine()) != null)
            {
                if (first)
                {
                    columns = line.split("\\|", -1);
                    if (columns.length > 1)
                    {
                        first = false;
                        for (String str : columns)
                        {
                            if (!(str.isEmpty()))
                            {
                                columnNameIndex.put(str.replace("@", "").trim(), index);
                                index++;
                            }
                        }
                        logger.debug("Import Header [" + columnNameIndex.toString() + "]");
                        if (columnNameIndex.containsKey("inventoryItem"))
                        {
                            methodcode = 0;
                            index = columnNameIndex.get("inventoryItem");
                        }
                        else
                        {
                            methodcode = 1;
                            index = columnNameIndex.get("serialNumber");
                        }
                    }
                }
                else
                {
                    String[] dataArray = line.split("\\|", -1);
                    try
                    {
                        if (dataArray.length > 1)
                        {
                            dataIndex = 0;
                            for (String str : dataArray)
                            {
                                if (!(str.isEmpty()))
                                {
                                    dataItemArray[dataIndex].add(str.trim());
                                    if (index == dataIndex)
                                    {
                                        InventoryRepository inventoryRepository = null;
                                        if (methodcode == 0)
                                        {
                                            inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(str.trim());
                                        }
                                        else
                                        {
                                            inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryBySerialNumber(str.trim());
                                        }
                                        inventoryIndexList.add(String.valueOf(inventoryRepository.getInventoryRepositoryIndex()));
                                    }
                                    dataIndex++;
                                }
                            }
                        }
                    }
                    catch (Exception e)
                    {
                        logger.error(e);
                    }
                }
            }
            br.close();
        }
        catch (IOException e)
        {
            logger.debug(e);
        }
    }


    private String getTransferTypeValue(String transferTypeString) throws Exception
    {
        String transferType = transferTypeString;
        Map<String, String> StockTransferTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "StockTransferType");
        for (Entry<String, String> entry : StockTransferTypeMap.entrySet())
        {
            if (transferType.equals(entry.getValue()))
            {
                transferType = entry.getKey();
                return transferType;
            }
        }
        return transferType;
    }
}