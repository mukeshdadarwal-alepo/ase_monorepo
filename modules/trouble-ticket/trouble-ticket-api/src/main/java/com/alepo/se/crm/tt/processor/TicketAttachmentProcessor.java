package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TicketAttachmentsLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.xml.bind.DatatypeConverter;

import org.apache.commons.io.FileUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The TicketAttachmentProcessor class handles the processing of ticket attachments.
 *
 * This class is responsible for managing the lifecycle of ticket attachments, including
 * adding, reading, and deleting attachments as part of a ticketing system. It extends the
 * RequestProcessorAbstract to leverage shared processing capabilities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TicketAttachmentProcessor extends RequestProcessorAbstract
{

    final protected static Log logger = LogFactoryUtil.getLog(TicketAttachmentProcessor.class);


    /**
     * Constructor for TicketAttachmentProcessor which initializes the processor. May
     * throw an exception if initialization fails.
     *
     * @throws Exception If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public TicketAttachmentProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request to manage ticket attachments.
     *
     * @param ctx The context containing information about the delegate request.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        String beanOperation_ = String.valueOf((ctx.getValue("command")));
        try
        {
            if (beanOperation_.equalsIgnoreCase("add") || beanOperation_.equalsIgnoreCase("update"))
            {
                response = addTicketAttachment(ctx, response);
            }
            else if (beanOperation_.equalsIgnoreCase("read"))
            {
                response = readTicketAttachment(ctx, response);
            }
            else if (beanOperation_.equalsIgnoreCase("delete"))
            {
                response = deleteTicketAttachment(ctx, response);
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED, beanOperation_);
            }
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    /**
     * Adds an attachment to a ticket based on the provided context and updates the
     * response.
     *
     * @param ctx The context containing information about the ticket and the attachment
     *            to be added.
     * @param response The current delegate response to be updated with the new attachment
     *            information.
     * @return The updated response after adding the ticket attachment.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse addTicketAttachment(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String tempUploadPath = "";
            if (ctx.containsKey("tempUploadPath"))
            {
                tempUploadPath = ctx.getValue("tempUploadPath").toString();
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                return response;
            }
            // SER-5893
            long troubleTicketIndex = 0;
            if (ctx.containsKey("troubleTicketIndex"))
            {
                troubleTicketIndex = Long.parseLong(ctx.getValue("troubleTicketIndex").toString());
            }
            TroubleTickets entityImpl = ctx.containsKey("com.alepo.se.crm.tt.model.TroubleTickets")
                    ? (TroubleTickets) ctx.getValue("com.alepo.se.crm.tt.model.TroubleTickets")
                    : null;
            if (entityImpl == null && troubleTicketIndex == 0)
            {
                response.setStatusKey(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING);
                return response;
            }
            if (entityImpl != null)
            {
                troubleTicketIndex = entityImpl.getTroubleTicketIndex();
            }
            if (entityImpl == null)
            {
                entityImpl = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicketIndex);
            }
            ctx.setValue("subscriberIndex", entityImpl.getSubscriberIndex());
            String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "");
            outputfilePath += "/Ticket_Attachments/" + tempUploadPath;
            File folder = new File(outputfilePath);
            File[] listOfFiles = folder.listFiles();
            if (listOfFiles != null)
            {
                for (int i = 0; i < listOfFiles.length; i++)
                {
                    File file = listOfFiles[i];
                    if (file.isFile())
                    {
                        long ticketIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("troubleTicketIndex")));
                        checkDuplicateFile(file.getName(), ticketIndex);
                        byte[] contents = FileUtils.readFileToByteArray(file);
                        TicketAttachments attachment = TicketAttachmentsLocalServiceUtil
                                .createTicketAttachments(CounterLocalServiceUtil.increment(TicketAttachments.class.getName()));
                        attachment.setTicketIndex(entityImpl.getTroubleTicketIndex());
                        ctx.setValue("TICKETINDEX", attachment.getTicketIndex());
                        User sysUser = ctx.containsKey("performBy")
                                ? UserLocalServiceUtil.getUserByScreenName(PortalUtil.getDefaultCompanyId(), ctx.getValue("performBy").toString())
                                : UserLocalServiceUtil.getUserByScreenName(PortalUtil.getDefaultCompanyId(), "wsrc");
                        if (ctx.getSource().equalsIgnoreCase("Selfcare Portal") || ctx.containsKey("performBy"))
                        {
                            attachment.setCreatedBy(sysUser.getScreenName());
                        }
                        else
                        {
                            attachment.setCreatedBy(SubscriberLocalServiceUtil.getSubscriber(entityImpl.getSubscriberIndex()).getSubscriberId());
                        }
                        attachment.setCreatedDate(new Date());
                        if (ctx.containsKey("attachmentDescription"))
                        {
                            attachment.setDescription(ctx.getValue("attachmentDescription").toString());
                        }
                        attachment.setContents(toHexString(contents));
                        attachment.setFilename(file.getName());
                        ctx.setValue("FILENAME", attachment.getFilename());
                        if (ctx.containsKey("contentType"))
                        {
                            attachment.setContentType(ctx.getValue("contentType").toString());
                        }
                        attachment.setContentLength(contents.length);
                        TicketAttachmentsLocalServiceUtil.addTicketAttachments(attachment);
                        boolean isDeleted = file.delete();
                        if (!isDeleted)
                        {
                            logger_.error("Failed to delete attachment file " + file.getAbsolutePath());
                        }
                    }
                }
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            response.setStatusKey("TroubleTicketOperation", e.getErrorKey(), e.getArgs());
        }
        catch (IOException e)
        {
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_ADD_ATTACHMENT);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_ADD_ATTACHMENT);
        }
        return response;
    }


    /**
     * Checks for the existence of a file with the same name in the context of a given
     * ticket. Throws an exception if a duplicate file is found.
     *
     * @param fileName The name of the file to check for duplicates.
     * @param ticketIndex The index of the ticket to check within.
     * @throws AlepoCustomException If a duplicate file is found.
     *
     * @AIGeneratedComment.
     */
    // This method is used to check duplicate file name
    private void checkDuplicateFile(String fileName, long ticketIndex) throws AlepoCustomException
    {
        try
        {
            List<TicketAttachments> ticketAttachmentList = TicketAttachmentsLocalServiceUtil.getTicketAttachmentsByTicketIndex(ticketIndex);
            for (TicketAttachments ticketAttachment : ticketAttachmentList)
            {
                if (fileName.equalsIgnoreCase(ticketAttachment.getFilename()))
                {
                    throw new AlepoCustomException("TroubleTicketOperation", TroubleTicketErrorKeys.FILE_NAME_ALREADY_EXIST_WITH_GIVEN_NAME);
                }
            }
        }
        catch (SystemException e)
        {
            logger.warn("Error in checking duplicate file: " + e.getMessage());
        }
    }


    /**
     * Deletes a ticket attachment based on the context provided and updates the response.
     *
     * @param ctx The context containing information about the ticket attachment to be
     *            deleted.
     * @param response The current delegate response to be updated after the deletion.
     * @return The updated response after the ticket attachment has been deleted.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse deleteTicketAttachment(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            TroubleTickets entityImpl = (TroubleTickets) ctx.getValue("com.alepo.se.crm.tt.model.TroubleTickets");
            DynamicQuery deleteQuery = TicketAttachmentsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ticketIndex").eq(entityImpl.getTroubleTicketIndex()));
            List<Object> list = TicketAttachmentsLocalServiceUtil.dynamicQuery(deleteQuery);
            for (Iterator iterator = list.iterator(); iterator.hasNext();)
            {
                TicketAttachments ticketAttachments = (TicketAttachments) iterator.next();
                TicketAttachmentsLocalServiceUtil.deleteTicketAttachments(ticketAttachments);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_DELETE_ATTACHMENT);
        }
        return response;
    }


    /**
     * Reads a ticket attachment from the system and appends it to the response.
     *
     * @param ctx The context containing information about the current delegate operation.
     * @param response The current delegate response to which the ticket attachment will
     *            be appended.
     * @return The updated response after reading the ticket attachment.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse readTicketAttachment(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "");
            outputfilePath += "/Ticket_Attachments/";
            TicketAttachments ticketAttachments = TicketAttachmentsLocalServiceUtil
                    .getTicketAttachments(GetterUtil.getLong(ctx.getValue("attachmentIndex").toString()));
            if (ticketAttachments != null)
            {
                boolean writeFile = false;
                File file = new File(outputfilePath + ticketAttachments.getTicketIndex() + "/" + ticketAttachments.getFilename());
                if (!file.getParentFile().exists())
                {
                    boolean success = (new File(file.getParent())).mkdir();
                    if (success)
                    {
                        logger_.debug("Directory Created " + file.getParent());
                        writeFile = true;
                    }
                    else
                    {
                        writeFile = false;
                    }
                }
                else
                {
                    writeFile = true;
                }
                if (writeFile)
                {
                    try
                    {
                        FileUtils.writeByteArrayToFile(file, toByteArray(ticketAttachments.getContents()));
                    }
                    catch (IOException e)
                    {
                        logger_.error(e.getMessage());
                        logger_.trace(e);
                        response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_WRITE_MESSAGE_FILE);
                    }
                }
                else
                {
                    logger_.info("Not able to create parent folder");
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_FIND_MESSAGE_RECORD);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_DELETE_ATTACHMENT);
        }
        return response;
    }


    /**
     * Generates a hexadecimal string representation of the provided byte array.
     *
     * @param array The byte array to convert to a hex string.
     * @return A string containing the hexadecimal representation of the byte array.
     *
     * @AIGeneratedComment.
     */
    public String toHexString(byte[] array)
    {
        return DatatypeConverter.printHexBinary(array);
    }


    /**
     * Converts a string into a byte array using UTF-8 encoding.
     *
     * @param s The string to be converted.
     * @return The resulting byte array after conversion.
     *
     * @AIGeneratedComment.
     */
    public static byte[] toByteArray(String s)
    {
        return DatatypeConverter.parseHexBinary(s);
    }
}