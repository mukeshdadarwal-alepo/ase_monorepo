/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.web.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.batchjob.importutil.helper.BatchImportHelper;
import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;


/**
 * The class ImportUtilityAction allows to perform and manage the bulk import operation of
 * data/records into the system.
 */
public class ImportUtilityAction extends GenericCRUDPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(ImportUtilityAction.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(ActionRequest, PortletURL,
     * Class)
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD);
        if ("import".equalsIgnoreCase(cmd))
        {
            return processImport(req, url, entity);
        }
        else if ("getImportStatus".equalsIgnoreCase(cmd))
        {
            return getImportStatus(req);
        }
        else if ("cancelImport".equalsIgnoreCase(cmd))
        {
            return cancelImport(req);
        }
        else if ("delete".equalsIgnoreCase(cmd))
        {
            return processDelete(req);
        }
        else if ("importUserList".equalsIgnoreCase(cmd))
        {
            return processImportUserList(req);
        }
        else
        {
            return super.processSpecific(req, url, entity);
        }
    }


    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        String cmd = ParamUtil.getString(actionRequest, StringPoolExt.CMD);
        if ("downloadImportFile".equalsIgnoreCase(cmd))
        {
            File file = null;
            try
            {
                file = downloadImportFile(actionRequest);
            }
            catch (Exception e)
            {
                logger.error("Error occurred in downloading import file: " + e.getMessage());
            }
            if (file != null && file.exists())
            {
                try
                {
                    super.downloadFile(actionResponse, file.getAbsolutePath());
                }
                catch (Exception e)
                {
                    logger.error("Error occurred: " + e.getMessage());
                }
            }
        }
        else
        {
            super.serveResource(actionRequest, actionResponse);
        }
    }


    /**
     * Downloads the import file.
     *
     * @param req the req
     * @return the File
     * @throws Exception the exception
     */
    private File downloadImportFile(ResourceRequest req) throws Exception
    {
        long importIndex = ParamUtil.getLong(req, "batchImportLogIndex");
        File viewFile = BatchImportHelper.getInstance().createViewFile(importIndex);
        return viewFile;
    }


    /**
     * Cancels the import.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass cancelImport(ActionRequest req) throws Exception
    {
        long importIndex = ParamUtil.getLong(req, "batchImportLogIndex");
        BatchImportHelper.getInstance().cancelImport(importIndex);
        return new ActionResponseClass(0, "Import cancelled");
    }


    /**
     * Returns the import status.
     *
     * @param req the req
     * @return the import status
     * @throws Exception the exception
     */
    private ActionResponseClass getImportStatus(ActionRequest req) throws Exception
    {
        long importIndex = ParamUtil.getLong(req, "batchImportLogIndex");
        BatchImportLogs batchImportStatusObj = BatchImportLogsLocalServiceUtil.getBatchImportLogs(importIndex);
        /*
         * if (batchImportStatusObj.getStatus() == 1) {
         * FileImporter.getInstance().logCurrentStatus(importIndex); batchImportStatusObj
         * = BatchImportLogsLocalServiceUtil.getBatchImportLogs(importIndex); }
         */
        return new ActionResponseClass(0, "Read successful", batchImportStatusObj);
    }


    /**
     * Processes the import.
     *
     * @param req the req
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass processImport(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        try
        {
            logger.info("Started processing uploaded file");
            BatchImportHelper helperObj = BatchImportHelper.getInstance();
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            File sourceUploaded = uploadRequest.getFile("dataFile");
            String fileName = uploadRequest.getFileName("dataFile");
            String fileLocation = System.getProperty("catalina.base") + File.separator + "batchImports";
            String postImportOperation = req.getParameter("postImportOperation");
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
            User user = PortalUtil.getUser(req);
            BatchImportData importData = (BatchImportData) UIHelper.getObject(req, BatchImportData.class);
            importData.setFileName(fileName);
            importData.setPostImportOperation(postImportOperation);
            if (importData.getCommandName().split(",").length > 0)
            {
                String names = importData.getCommandName().toString();
                String[] namesList = names.split(",");
                String name1 = namesList[0];
                importData.setCommandName(name1);
            }
            importData.setImportFile(source);
            importData.setImportedByUserId(user.getScreenName());
            BatchImportLogs batchImportStatusObj = helperObj.importBatchImport(importData);
            logger.info("Import processing completed, responding " + batchImportStatusObj.toString());
            return new ActionResponseClass(0, "Import process started", batchImportStatusObj);
        }
        catch (AlepoCustomException e)
        {
            logger.error(e.getMessage(), e);
            return new ActionResponseClass(9998, "Failed : " + e.getMessage());
        }
        /*
         * catch (Exception e) { logger.error(e.getMessage(), e); return new
         * ActionResponseClass(9999, "Failed : " + e.getMessage()); }
         */
    }


    /**
     * Processes the delete action request.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass processDelete(ActionRequest req) throws Exception
    {
        String[] primaryKeys = ParamUtil.getParameterValues(req, StringPoolExt.DELETEITEM);
        if (primaryKeys != null && primaryKeys.length != 0)
        {
            for (int index = 0; index < primaryKeys.length; index++)
            {
                BatchImportLogsLocalServiceUtil.deleteBatchImportLogs(GetterUtil.getLong(String.valueOf(primaryKeys[index])));
            }
        }
        return new ActionResponseClass(0, "Record(s) deleted successfully");
    }


    public ActionResponseClass processImportUserList(ActionRequest req) throws Exception
    {
        logger.info("Started processing uploaded file");
        UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
        File sourceUploaded = uploadRequest.getFile("dataFile");
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(sourceUploaded), "UTF-8"));
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;
        String string = br.readLine();
        stringBuilder.append(string);
        while ((string = br.readLine()) != null)
        {
            count++;
            stringBuilder.append("," + string);
        }
        DelegateContext ctx = new DelegateContext();
        ctx.getKeyparamMap().putAll(CommonUtils.convertMapForFileUpload(req.getParameterMap()));
        req.removeAttribute("dataFile");
        ctx.setValue("deleteItem", stringBuilder.toString());
        ctx.setValue("append", req.getParameter("append"));
        ctx.setOperationCode("addCustomersToTargetList");
        logger.info("ActionResponseClass " + req.getParameter("append"));
        return processOperation(ctx);
    }
}
