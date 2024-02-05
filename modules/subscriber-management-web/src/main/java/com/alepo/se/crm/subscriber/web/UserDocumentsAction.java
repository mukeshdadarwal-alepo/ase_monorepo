package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.xml.bind.DatatypeConverter;

import org.apache.commons.lang.StringUtils;


public class UserDocumentsAction extends GenericCRUDPortlet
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
            UserDocuments entityImplObj;
            processUniqueCheck(req, entity);
            try 
            {	
            	entityImplObj = (UserDocuments) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));               
                ctx.setOperationCode("documentUpload");
                ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(req.getParameterMap()));
                UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
                File source = uploadRequest.getFile("dataFile");
                if (source != null)
                {
                	if (entityImplObj.getDescription().split(",").length > 0 && entityImplObj.getDocument().split(",").length > 0 && entityImplObj.getDocumentType().split(",").length > 0 && entityImplObj.getVerificationStatus().split(",").length > 0)
                    {
                    	String desc = entityImplObj.getDescription().toString();
    	                String[] descList = desc.split(",");
    	                String descriptionName = descList[0];
    	                
    	                String document = entityImplObj.getDocument().toString();
    	                String[] documentList = document.split(",");
    	                String documentName = documentList[0];
    	                
    	                String documentType = entityImplObj.getDocumentType().toString();
    					String[] documentTypeList = documentType.split(",");
    	                String documentTypeName = documentTypeList[0];
    	                
    	                String verificationStatus = entityImplObj.getVerificationStatus().toString();
    					String[] verificationStatusList = verificationStatus.split(",");
    	                String verificationStatusName = verificationStatusList[0];
                    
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
	                    ctx.setValue("description", descriptionName);
	                    ctx.setValue("document", documentName);
	                    ctx.setValue("documentType", documentTypeName);
	                    ctx.setValue("verificationStatus", verificationStatusName);
    	                
                    }
                    if (ParamUtil.get(req, "generatePrimaryKey", false))
                    {
                        logger.debug("generatePrimaryKey is set to true using counterLocalService");
                        Map<String, Method> methods = AjaxHelper.getSetterMethods(entity);
                        Method pkMethod = methods.get(StringPoolExt.PRIMARYKEY);
                        pkMethod.invoke(entityImplObj, CounterLocalServiceUtil.increment(entity.getName()));
                    }                            
                } 
            }
            catch (Exception exception)
            {
                throw new AlepoCustomException("CREATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_UNKNOWN_ERROR, exception);
            }           
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException(SubscriberManagementErrorKeys.KEY_FAILED);
        }
        DelegateResponse response = DelegateHandler.getInstance().process(ctx, "documentUpload");
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage(), ctx.getValue("newObject"));     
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
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if (cmd.equals("downloadFile"))
        {
            UserDocuments fileDetails;
            Long fileIndex = Long.parseLong(actionRequest.getParameter("documentIndex"));
            if (fileIndex != 0)
            {
                try
                {
                    fileDetails = UserDocumentsLocalServiceUtil.getUserDocuments(fileIndex);
                    super.downloadFile(actionResponse, fileDetails.getFilePath().replace("\\", "//"));
                }
                catch (AlepoCustomException | PortalException e)
                {
                    // TODO: handle exception
                }
            }
        }
        else
        {
            super.serveResource(actionRequest, actionResponse);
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