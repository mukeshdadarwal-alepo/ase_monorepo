package com.alepo.product.ase.action;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.xml.bind.DatatypeConverter;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import com.alepo.action.GenericCRUDAction;
import com.alepo.ase.action.ActionResponseClass;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.CommonUtils;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.AdminErrorCodes;
import com.alepo.delegate.processor.base.SubscriberManagementErrorKeys;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.UserDocuments;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.UserDocumentsLocalServiceUtil;
import com.alepo.util.StringPoolExt;
import com.alepo.utils.UIHelper;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.util.PortalUtil;


public class UserDocumentsAction extends GenericCRUDAction
{

    public ActionResponseClass processCreate(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        DelegateContext ctx = new DelegateContext();
        long subscriberIndex = GetterUtil.getInteger(req.getParameter("subscriberIndex"));
        Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "UserDocuments");
        try
        {
            if (subscriberIndex == 0)
            {
                return new ActionResponseClass(9999, "Missing Parameter [subscriberIndex]", null);
            }
            ctx.setOperationCode("documentUpload");
            ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(req.getParameterMap()));
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            File source = uploadRequest.getFile("dataFile");
            if (source != null)
            {
                long allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"), 0);
                long contentLength = source.length();
                if (allowedFileContentLength != -1 && allowedFileContentLength < contentLength)
                {
                    DelegateResponse fileResponse = new DelegateResponse();
                    fileResponse.setStatusKey("documentUpload", SubscriberManagementErrorKeys.KEY_FILE_SIZE_BIGGER_THAN_ALLOWED,
                            String.valueOf(allowedFileContentLength), String.valueOf(contentLength));
	                return new ActionResponseClass(fileResponse.getStatusCode(), fileResponse.getStatusMessage(), ctx.getValue("newObject"));
                }
                String subscriberId = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex).getSubscriberId();
                String filePath = userDocumentsConfig.get("fileUploadPath").toString() + File.separator + subscriberId;
                String fileName = uploadRequest.getFileName("dataFile");
                String contentType = uploadRequest.getContentType("dataFile");
                filePath += File.separator + fileName;
                FileUtil.copyFile(source.getAbsolutePath(), filePath);
                ctx.setValue("filePath", filePath);
                ctx.setValue("Filename", fileName);
                ctx.setValue("ContentType", contentType);
                ctx.setValue("ContentLength", source.length());
            }
            DelegateResponse response = DelegateHandler.getInstance().process(ctx, "documentUpload");
            return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage(), ctx.getValue("newObject"));
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException(SubscriberManagementErrorKeys.KEY_FAILED);
        }
    }


    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
            Map<String, String[]> parameterMap = new HashMap<String, String[]>();
            parameterMap.put("pKeys", pKeys);
            int deletedRecords = 0;
            int notDeletedRecords = 0;
            String operation = "deleteSubscriberDocument";
            Map<Long, String> errorMap = new HashMap<Long, String>();
            String entityName = GetterUtil.getString(entity.getSimpleName(), StringPool.BLANK);
            for (int i = 0; i < pKeys.length; i++)
            {
                logger.debug("Deleting " + pKeys[i]);
                // code added to delte file
                String filePath = UserDocumentsLocalServiceUtil.getUserDocuments(Long.parseLong(pKeys[i])).getFilePath();
                try
                {
                    File file = new File(filePath);
                    boolean isDelete = file.delete();
                    if (isDelete)
                    {
                        logger.debug("File deleted from file path [" + filePath + "]");
                    }
                }
                catch (Exception e)
                {
                    logger.debug("error while deleting file at path  [" + filePath + "]");
                }
                DelegateContext ctx = new DelegateContext();
                ctx.setValue("subscriberIndex", UserDocumentsLocalServiceUtil.getUserDocuments(Long.parseLong(pKeys[i])).getSubscriberIndex());
                ctx.setValue("primaryKey", pKeys[i]);
                ctx.setOperationCode("deleteSubscriberDocument");
                ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(req.getParameterMap()));
                response = DelegateHandler.getInstance().process(ctx, operation);
                if (response.getStatusCode() == 0l)
                {
                    deletedRecords++;
                }
                else
                {
                    notDeletedRecords++;
                    errorMap.put(response.getStatusCode(), response.getStatusMessage());
                }
            }
            if (deletedRecords == pKeys.length)
            {
                response.setStatusKey(operation, AdminErrorCodes.KEY_RECORD_DELETED_SUCCESSFULLY, String.valueOf(deletedRecords),
                        LanguageUtil.get(CommonUtils.getUserLocale(), entityName));
            }
            else if (deletedRecords == 0 && pKeys.length > 0)
            {
                response.setStatusKey(operation, AdminErrorCodes.KEY_FAIELD_TO_DELETE_ALL, String.valueOf(notDeletedRecords),
                        LanguageUtil.get(CommonUtils.getUserLocale(), entityName));
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAIELD_TO_DELETE, e, e.getMessage());
        }
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage());
    }


    @Override
    public void serveResource(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, ResourceRequest actionRequest,
            ResourceResponse actionResponse) throws Exception
    {
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if (cmd.equals("downloadFile"))
        {
            UserDocuments fileDetails;
            Long fileIndex = Long.parseLong(actionRequest.getParameter("documentIndex"));
            if (fileIndex != 0)
            {
                fileDetails = UserDocumentsLocalServiceUtil.getUserDocuments(fileIndex);
                super.downloadFile(actionResponse, fileDetails.getFilePath().replace("\\", "//"));
            }
        }
        else
        {
            super.serveResource(mapping, form, portletConfig, actionRequest, actionResponse);
        }
    }


    public static String toHexString(byte[] array)
    {
        return DatatypeConverter.printHexBinary(array);
    }


    public static byte[] toByteArray(String s)
    {
        return DatatypeConverter.parseHexBinary(s);
    }
}
