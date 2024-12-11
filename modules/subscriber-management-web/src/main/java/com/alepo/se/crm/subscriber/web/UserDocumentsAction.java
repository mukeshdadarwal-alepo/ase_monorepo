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
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import org.apache.commons.lang.StringUtils;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.xml.bind.DatatypeConverter;


/**
 * Handles the actions related to user documents in a CRUD (Create, Read, Update, Delete)
 * portlet. This class extends GenericCRUDPortlet to provide specific functionalities for
 * managing user documents.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class UserDocumentsAction extends GenericCRUDPortlet
{
    private static final long BYTES_PER_GB = 1_000_000_000;
    private static final long BYTES_PER_MB = 1_000_000;
    private static final long BYTES_PER_KB = 1000;
    /**
     * Processes a create action for a given entity. This method is responsible for
     * handling the creation logic and may throw a custom exception if the operation
     * fails.
     *
     * @param req The action request containing the data needed for the creation of the
     *            entity.
     * @param entity The class of the entity to be created.
     * @throws AlepoCustomException If there is an issue with the creation operation.
     *
     * @AIGeneratedComment.
     */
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
            ctx.getKeyparamMap().putAll(CommonUtils.convertMapForFileUpload(req.getParameterMap()));
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            File source = uploadRequest.getFile("dataFile");
            if (source != null)
            {
                String allowedFileExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions"),StringUtils.EMPTY);
                long allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"), 0);
                long contentLength = source.length();
                String fileName = uploadRequest.getFileName("dataFile");
                int lastDotIndex = StringUtils.lastIndexOf(fileName, ".");
                if (lastDotIndex != -1) {
                    String fileExtension = fileName.substring(lastDotIndex + 1).toLowerCase();
                    if (!allowedFileExtensions.contains(fileExtension)) {
                        DelegateResponse fileResponse = new DelegateResponse();
                        fileResponse.setStatusKey("documentUpload", SubscriberManagementErrorKeys.KEY_FILE_EXTENSION_NOT_ALLOWED, fileExtension);
                        return new ActionResponseClass(fileResponse.getStatusCode(), fileResponse.getStatusMessage(), ctx.getValue("newObject"));
                    }
                }
                if (allowedFileContentLength != -1 && allowedFileContentLength < contentLength)
                {
                    DelegateResponse fileResponse = new DelegateResponse();
                    fileResponse.setStatusKey("documentUpload", SubscriberManagementErrorKeys.KEY_FILE_SIZE_BIGGER_THAN_ALLOWED,
                            formatFileSize(allowedFileContentLength), formatFileSize(contentLength));
                    return new ActionResponseClass(fileResponse.getStatusCode(), fileResponse.getStatusMessage(), ctx.getValue("newObject"));
                }
                String subscriberId = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex).getSubscriberId();
                String filePath = userDocumentsConfig.get("fileUploadPath").toString() + File.separator + subscriberId;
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


    /**
     * Processes a delete action for a given entity. This method handles the deletion
     * logic and may throw a custom exception if the operation fails.
     *
     * @param req The action request containing necessary information for the delete
     *            operation.
     * @param entity The class of the entity to be deleted.
     * @throws AlepoCustomException If there is an issue with the delete operation.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
            /**
             * Initializes a map to hold request parameters, where each key maps to an
             * array of String values.
             *
             * @AIGeneratedComment.
             */
            Map<String, String[]> parameterMap = new HashMap<String, String[]>();
            parameterMap.put("pKeys", pKeys);
            int deletedRecords = 0;
            int notDeletedRecords = 0;
            String operation = "deleteSubscriberDocument";
            /**
             * Initializes a map to hold error messages with corresponding error codes.
             *
             * @AIGeneratedComment.
             */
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


    /**
     * Handles the serving of resource requests in a portlet environment. This method
     * processes resource actions and provides appropriate responses.
     *
     * @param actionRequest The resource request object containing request data.
     * @param actionResponse The resource response object for sending back data to the
     *            client.
     * @throws IOException If an I/O error occurs during request processing.
     * @throws PortletException If a portlet-specific error occurs during request
     *             processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Converts a byte array to a hexadecimal String representation.
     *
     * @param array The byte array to be converted to a hexadecimal string.
     * @return The hexadecimal string representation of the byte array.
     *
     * @AIGeneratedComment.
     */
    public static String toHexString(byte[] array)
    {
        return DatatypeConverter.printHexBinary(array);
    }


    /**
     * Converts a String to its corresponding byte array representation.
     *
     * @param s The string to be converted to a byte array.
     * @return The byte array representing the input string.
     *
     * @AIGeneratedComment.
     */
    public static byte[] toByteArray(String s)
    {
        return DatatypeConverter.parseHexBinary(s);
    }
    /**
     * Formats the given file size in bytes into a human-readable string representation.
     * The file size is displayed in the largest appropriate unit (GB, MB, KB, or bytes).
     *
     * @param bytes The file size in bytes to be formatted.
     * @return A string representation of the file size in the appropriate unit.
     *
     *  @AIGeneratedComment.
     */
    private String formatFileSize(long bytes) {
        if (bytes < 0) {
            return "0 bytes"; // Return a meaningful value for negative input
        }
        if (bytes >= BYTES_PER_GB) {
            return String.format("%.2f GB", (double) bytes / BYTES_PER_GB);
        }
        else if (bytes >= BYTES_PER_MB) {
            return String.format("%.2f MB", (double) bytes / BYTES_PER_MB);
        }
        else if (bytes >= BYTES_PER_KB) {
            return String.format("%.2f KB", (double) bytes / BYTES_PER_KB);
        }
        else {
            return bytes + " bytes";
        }
    }
}