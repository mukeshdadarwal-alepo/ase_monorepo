/*
 * Alepo Copyright
 */
package com.alepo.se.crm.tt.utils.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;
import com.alepo.se.crm.tt.service.TicketAttachmentsLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsHistoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.DatatypeConverter;

import org.apache.commons.io.FileUtils;


public class TroubleTicketAction extends TroubleTicketUtilsAction
{

    protected static final Log logger = LogFactoryUtil.getLog(TroubleTicketAction.class);


    public ActionResponseClass fileUpload(ActionRequest req)
    {
        ActionResponseClass response = new ActionResponseClass();
        Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "TroubleTickets");
        try
        {
            List<String> allowedFileExtensions = new ArrayList<String>();
            if (userDocumentsConfig.containsKey("allowedFileExtensions"))
            {
                allowedFileExtensions = Arrays.asList(GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions")).split(","));
            }
            long allowedFileContentLength = 0;
            if (userDocumentsConfig.containsKey("allowedFileContentLength"))
            {
                allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"));
            }
            User user = PortalUtil.getUser(req);
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            File source = uploadRequest.getFile("dataFile");
            if (source != null && source.exists())
            {
                long contentLength = source.length();
                String contentType = uploadRequest.getContentType("dataFile");
                String fileName = uploadRequest.getFileName("dataFile");
                long ticketIndex = ParamUtil.getLong(req, "recId");
                checkDuplicateFile(fileName, ticketIndex);
                String extension = fileName.substring(fileName.lastIndexOf('.') + 1);
                if (allowedFileExtensions.size() > 0 && !allowedFileExtensions.contains(extension))
                {
                    response.setStatusKey("File Upload ", "Invalid file type [" + extension + "]");
                    throw new Exception(TroubleTicketErrorKeys.KEY_INVALID_ATTACHMENT);
                }
                if (allowedFileContentLength > 0 && allowedFileContentLength < contentLength)
                {
                    float allowedLengthInKB = Long.valueOf(allowedFileContentLength) / 1024;
                    float actualLengthInKB = Long.valueOf(contentLength) / 1024;
                    response.setStatusKey("File Upload ", TroubleTicketErrorKeys.KEY_INVALID_FILE_SIZE, String.valueOf(allowedLengthInKB),
                            String.valueOf(actualLengthInKB));
                    throw new Exception(TroubleTicketErrorKeys.KEY_INVALID_FILE_SIZE);
                }
                byte[] contents = FileUtils.readFileToByteArray(source);
                TicketAttachments attachment = TicketAttachmentsLocalServiceUtil
                        .createTicketAttachments(CounterLocalServiceUtil.increment(TicketAttachments.class.getName()));
                attachment.setTicketIndex(ParamUtil.getLong(req, "recId"));
                attachment.setCreatedBy(user.getScreenName());
				attachment.setCreatedDate(AjaxHelper.getCurrentDateTime()/* new Date() */);
                attachment.setDescription(GetterUtil.getString(req.getParameter("description")));
                attachment.setContents(toHexString(contents));
                attachment.setFilename(fileName);
                attachment.setContentType(contentType);
                attachment.setContentLength(contentLength);
                TicketAttachmentsLocalServiceUtil.addTicketAttachments(attachment);
                TroubleTickets troubleTickets = TroubleTicketsLocalServiceUtil.getTroubleTickets(ParamUtil.getLong(req, "recId"));
                TroubleTicketsHistory history = TroubleTicketsLocalServiceUtil.getHistory(troubleTickets);
                history.setInternalComments("Attachement named - " + fileName + " UPLOADED");
                TroubleTicketsHistoryLocalServiceUtil.addTroubleTicketsHistory(history);
                return new ActionResponseClass(0, "Attachment uploaded successfully", attachment);
            }
            response.setStatusKey("File Upload ", TroubleTicketErrorKeys.KEY_INVALID_ATTACHMENT);
        }
        catch (AlepoCustomException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("File Upload", e.getErrorKey(), e.getArgs());
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.trace(ex);
        }
        return response;
    }


    /**
     * This method is used to check duplicate file name
     * 
     * @param fileName
     * @param ticketIndex
     * @throws AlepoCustomException
     */
    private void checkDuplicateFile(String fileName, long ticketIndex) throws AlepoCustomException
    {
        try
        {
            List<TicketAttachments> ticketAttachmentList = TicketAttachmentsLocalServiceUtil.getTicketAttachmentsByTicketIndex(ticketIndex);
            for (TicketAttachments ticketAttachment : ticketAttachmentList)
            {
                if (fileName.equalsIgnoreCase(ticketAttachment.getFilename()))
                {
                    throw new AlepoCustomException("File Upload", TroubleTicketErrorKeys.FILE_NAME_ALREADY_EXIST_WITH_GIVEN_NAME);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Error in checking duplicate file: " + e.getMessage());
        }
    }


    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        try
        {
            HttpServletResponse response1 = PortalUtil.getHttpServletResponse(actionResponse);
            String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
            if (cmd.equals("downloadFile"))
            {
                Long attachmentIndex = GetterUtil.getLong(actionRequest.getParameter("attachmentIndex"));
                if (attachmentIndex != 0)
                {
                    TicketAttachments file = TicketAttachmentsLocalServiceUtil.getTicketAttachments(attachmentIndex);
                    response1.setContentType("application/json");
                    String fileLocation = System.getProperty("catalina.base") + File.separator + "temp" + File.separator;
                    String folderLocation = file.getAttachmentIndex() + "_" + PortalUtil.getUserId(actionRequest);
                    File destination = new File(fileLocation + File.separator + folderLocation);
                    if (!destination.exists())
                    {
                        boolean directoryCreated = destination.mkdir();
                        if (!directoryCreated)
                        {
                            logger.error("failed to create directory @" + destination.getAbsolutePath());
                        }
                    }
                    File tempFile = new File(destination, file.getFilename());
                    FileUtils.writeByteArrayToFile(tempFile, toByteArray(file.getContents()));
                    super.downloadFile(actionResponse, tempFile.getAbsolutePath().replace("\\", "//"));
                }
            }
            else
            {
                super.serveResource(actionRequest, actionResponse);
            }
        }
        catch (PortalException | AlepoCustomException e)
        {
            logger.error("Failed to process request" + e.getMessage());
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