package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.liferay.mail.kernel.model.FileAttachment;
import com.liferay.mail.kernel.model.MailMessage;
import com.liferay.mail.kernel.service.MailServiceUtil;
import com.liferay.petra.mail.MailEngine;
import com.liferay.petra.mail.MailEngineException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of email notifications.
 *
 * This class extends the Notification class to provide functionality specific to email
 * notifications, such as preparing and sending emails based on triggers and events.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = Notification.class)
public class EmailNotificationProcessor extends Notification
{

    private static final String BCC = "BCC";
    private static final String CC = "CC";
    private String sendStatus;
    List<InternetAddress> bccAdresses = new ArrayList<InternetAddress>();
    List<InternetAddress> ccAdresses = new ArrayList<InternetAddress>();
    List<InternetAddress> adresses = new ArrayList<InternetAddress>();
    String subject;
    private InternetAddress emailFrom;
    /** Email Notification Logger */
    protected static final Log logger = LogFactoryUtil.getLog(EmailNotificationProcessor.class);


    /**
     * Processes the trigger and returns a response. This method contains the logic to
     * process a trigger event in the system, which may involve sending notifications,
     * updating records, or other actions. It returns a TriggerResponse indicating the
     * outcome of the process.
     *
     * @return The TriggerResponse indicating the result of the processing.
     * @throws TriggerProcessException If an error occurs during the trigger processing.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse process() throws TriggerProcessException
    {
        sendStatus = "Sent Successfully";
        TriggerResponse response = new TriggerResponse();
        MailMessage mailMessage = new MailMessage();
        logger.debug("Email Notification Process Started");
        try
        {
            emailFrom = new InternetAddress(parseVariable(event.getSentfrom()));
            if (!StringUtils.isEmpty(event.getCustom1()))
            {
                processCustom1(mailMessage);
            }
            List<String> extraVariables = extractVariables(event.getCustom3());
            List<String> varList = extractVariables(event.getCustom2());
            processExtraVariable(extraVariables);
            String contents = parseContents(parseContents(event.getContents()));
            subject = parseContents(event.getSubject());
            if (hasInlineAttachment(contents))
            {
                byte[] byteArray = (byte[]) resultMap.get("byteArray");
                response = sendEmailWithInlineAttachment(response, contents, byteArray, "image/png");
            }
            else
            {
                mailMessage.setSubject(subject);
                mailMessage.setFrom(emailFrom);
                mailMessage.setCC(ccAdresses.toArray(new InternetAddress[ccAdresses.size()]));
                mailMessage.setBCC(bccAdresses.toArray(new InternetAddress[bccAdresses.size()]));
                mailMessage.setBody(contents);
                // Set HTML format flag if content appears to be HTML
                if (isHtmlContent(contents)) {
                    mailMessage.setHTMLFormat(true);
                    logger.debug("Setting email format to HTML");
                }
                mailMessage = getMailattachemeht(varList, mailMessage);
                response = processResponse(response, mailMessage);
            }
        }
        catch (RuntimeException e)
        {
            throw new TriggerProcessException("Email Request Failed - Email:" + Arrays.toString(mailMessage.getTo()) + ", Error=" + e.getMessage(),
                    e);
        }
        catch (Exception e)
        {
            throw new TriggerProcessException("Email Request Failed - Email:" + Arrays.toString(mailMessage.getTo()) + ", Error=" + e.getMessage(),
                    e);
        }
        logger.info("Email Notification Process Completed");
        return response;
    }


    /**
     * Processes the custom1 category of a MailMessage. This method handles specific
     * actions or transformations needed for the custom1 category within the provided
     * MailMessage object.
     *
     * @param mailMessage The MailMessage object containing the custom1 category to be
     *            processed.
     *
     * @AIGeneratedComment.
     */
    private void processCustom1(MailMessage mailMessage)
    {
        List<String> extraVariables = extractVariables(event.getCustom1());
        if (extraVariables.isEmpty())
        {
            addAddress(event.getCustom1(), event.getCustom1(), adresses);
            mailMessage.setTo(adresses.toArray(new InternetAddress[adresses.size()]));
        }
        else
        {
            for (String var : extraVariables)
            {
                if (resultMap.containsKey(var) && !StringUtils.isEmpty(String.valueOf(resultMap.get(var))))
                {
                    String[] ccs = ((String) resultMap.get(var)).split(",");
                    for (String cc : ccs)
                    {
                        addAddress(cc, var, adresses);
                    }
                }
                else
                {
                    addAddress(parseVariable("[" + var + "]"), var, adresses);
                }
            }
            mailMessage.setTo(adresses.toArray(new InternetAddress[adresses.size()]));
        }
    }


    /**
     * Processes additional variables and applies necessary actions. This method takes a
     * list of extra variables and processes each one, possibly updating state or
     * performing other actions based on the variable content.
     *
     * @param extraVariables A list of extra variables to be processed.
     *
     * @AIGeneratedComment.
     */
    private void processExtraVariable(List<String> extraVariables)
    {
        extraVariables.forEach(var -> {
            Object varValue = resultMap.get(var);
            String varValueString = String.valueOf(varValue);
            if (varValue != null && !StringUtils.isEmpty(varValueString) && resultMap.containsKey(var))
            {
                String[] emails = varValueString.split(",");
                String targetType = var.equalsIgnoreCase(BCC) ? BCC : CC;
                if (targetType.equals(BCC) || targetType.equals(CC))
                {
                    Stream.of(emails).forEach(email -> addAddress(email, targetType, targetType.equals(BCC) ? bccAdresses : ccAdresses));
                }
            }
            else
            {
                String[] ccs = (varValue == null) ? parseVariable("[" + var + "]").split(",") : varValueString.split(",");
                Stream.of(ccs).forEach(cc -> addAddress(cc, var, ccAdresses));
            }
        });
    }


    /**
     * Retrieves a MailMessage with attachments based on the provided variable list. This
     * method processes the list of variable names and attaches the corresponding content
     * to the MailMessage object.
     *
     * @param varList The list of variable names to process for attachments.
     * @param mailMessage The MailMessage object to which attachments will be added.
     * @return The MailMessage object with attachments.
     *
     * @AIGeneratedComment.
     */
    private MailMessage getMailattachemeht(List<String> varList, MailMessage mailMessage)
    {
        /**
         * Initializes a StringBuilder for logging custom2 variables. This StringBuilder
         * is used to accumulate log entries for custom2 variables for further processing
         * or output.
         *
         * @AIGeneratedComment.
         */
        StringBuilder logCustomVar = new StringBuilder("custom2 variables: ");
        /**
         * A StringBuilder instance for constructing log messages related to attachment
         * file paths.
         *
         * @AIGeneratedComment.
         */
        StringBuilder logAttachment = new StringBuilder("attachment file path is ");
        /**
         * A StringBuilder instance for constructing log messages related to the first
         * attachment's file path.
         *
         * @AIGeneratedComment.
         */
        StringBuilder logAttachment1 = new StringBuilder("attachment file path is ");
        StringBuffer sysPath = new StringBuffer();
        MailMessage newMailMessage = mailMessage;
        for (String var : varList)
        {
            logger.info(logCustomVar.append(var).toString());
            String pathPreApainder = "";
            pathPreApainder = getPreFix(var);
            logger.info("path prefix from system= " + pathPreApainder);
            if (resultMap.containsKey(var))
            {
                try
                {
                    String path = (String) resultMap.get(var);
                    if (StringUtils.isEmpty(pathPreApainder))
                    {
                        logger.info(logAttachment.append(path).toString());
                        newMailMessage = attachedFile(newMailMessage, path);
                    }
                    else
                    {
                        sysPath.append(System.getenv(pathPreApainder)).append(System.getProperty("file.separator")).append(path);
                        path = sysPath.toString();
                        logger.info(logAttachment1.append(path).toString());
                        newMailMessage = attachedFile(newMailMessage, path);
                    }
                }
                catch (Throwable th)
                {
                    logger.error("error adding attachement: " + th.getMessage());
                    if (logger.isDebugEnabled())
                    {
                        th.printStackTrace();
                    }
                }
            }
        }
        return newMailMessage;
    }


    /**
     * Processes the response from an email trigger. This method takes the initial
     * response from an email sending operation and processes it further based on the
     * MailMessage details, potentially throwing a TriggerProcessException.
     *
     * @param response The initial TriggerResponse from the email operation.
     * @param mailMessage The MailMessage object with details of the email sent.
     * @return The processed TriggerResponse after applying additional logic.
     * @throws TriggerProcessException if there is an error during the processing of the
     *             response.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse processResponse(TriggerResponse response, MailMessage mailMessage) throws TriggerProcessException
    {
        String separator = "-----------------------------------------------------------\n";
        String endLine = "}\n";
        StringBuffer buff = new StringBuffer(110);
        buff.append("Sending Email: \n ");
        buff.append(separator);
        buff.append("{Email To: ").append(Arrays.toString(mailMessage.getTo())).append(endLine);
        buff.append("{Email From: ").append(mailMessage.getFrom()).append(endLine);
        buff.append("{Email CC: ").append(Arrays.toString(mailMessage.getCC())).append(endLine);
        buff.append("{Email Bcc: ").append(Arrays.toString(mailMessage.getBCC())).append(endLine);
        buff.append("{EMail Subject: ").append(mailMessage.getSubject()).append(endLine);
        buff.append("{Attachment: ").append(getAttachedFilePaths(mailMessage)).append(endLine);
        buff.append("{EMail body: ").append(mailMessage.getBody()).append(endLine);
        buff.append(separator);
        logger.info(buff.toString());
        boolean isSent = sendEmail(mailMessage);
        if (!isSent)
        {
            sendStatus = "Failed to send";
            throw new TriggerProcessException(
                    new StringBuilder().append("Send Email failed - Email=").append(Arrays.toString(mailMessage.getTo())).toString());
        }
        logger.info("Email sent successfully to user: " + Arrays.toString(mailMessage.getTo()));
        response.setResponseDate(new Date());
        response.setNotificationId(getNotificationId());
        response.setStatusCode(102);
        response.setStatusMessage("Email Request processed successfully Emails:" + Arrays.toString(mailMessage.getTo()));
        return response;
    }


    /**
     * Processes the response after attempting to send an email with a MimeMessage. It
     * updates the response based on the success or failure of the email sending.
     *
     * @param response The initial TriggerResponse object to be updated.
     * @param message The MimeMessage used for sending the email.
     * @param htmlContent The HTML content of the email that was sent.
     * @param contentId The ID used for the inline content.
     * @return The updated TriggerResponse object reflecting the result of the email
     *         sending.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse processResponse(TriggerResponse response, MimeMessage message, String htmlContent, String contentId)
            throws TriggerProcessException, MessagingException
    {
        String separator = "-----------------------------------------------------------\n";
        String endLine = "}\n";
        StringBuffer buff = new StringBuffer(110);
        buff.append("Sending Email: \n ");
        buff.append(separator);
        buff.append("{Email To: ").append(Arrays.toString(message.getRecipients(Message.RecipientType.TO))).append(endLine);
        buff.append("{Email From: ").append(Arrays.toString(message.getFrom())).append(endLine);
        buff.append("{Email CC: ").append(Arrays.toString(message.getRecipients(Message.RecipientType.CC))).append(endLine);
        buff.append("{Email Bcc: ").append(Arrays.toString(message.getRecipients(Message.RecipientType.BCC))).append(endLine);
        buff.append("{EMail Subject: ").append(message.getSubject()).append(endLine);
        buff.append("{Inline Content-Id: ").append(contentId).append(endLine);
        buff.append("{EMail body: ").append(htmlContent).append(endLine);
        buff.append(separator);
        logger.info(buff.toString());
        boolean isSent = sendEmail(message);
        if (!isSent)
        {
            sendStatus = "Failed to send";
            throw new TriggerProcessException(new StringBuilder().append("Send Email failed - Email=")
                    .append(Arrays.toString(message.getRecipients(Message.RecipientType.TO))).toString());
        }
        logger.info("Email sent successfully to user: " + Arrays.toString(message.getRecipients(Message.RecipientType.TO)));
        response.setResponseDate(new Date());
        response.setNotificationId(getNotificationId());
        response.setStatusCode(102);
        response.setStatusMessage("Email Request processed successfully Emails:" + Arrays.toString(message.getRecipients(Message.RecipientType.TO)));
        return response;
    }


    /**
     * Sends an email using a MimeMessage object.
     *
     * @param message The MimeMessage containing the email content and configuration.
     * @return True if the email was sent successfully, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean sendEmail(MimeMessage message)
    {
        try
        {
            Transport.send(message);
        }
        catch (MessagingException e)
        {
            return false;
        }
        return true;
    }


    /**
     * Sends an email using the details provided in the MailMessage object. It attempts to
     * send the email and returns a boolean indicating the success of the operation.
     *
     * @param mailMessage The MailMessage object containing the email content and
     *            configuration.
     * @return True if the email was sent successfully, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean sendEmail(MailMessage mailMessage)
    {
        try
        {
            MailEngine.send(mailMessage);
        }
        catch (MailEngineException e)
        {
            return false;
        }
        return true;
    }


    /**
     * Sends an email with an inline attachment and updates the response accordingly.
     *
     * @param response The initial TriggerResponse object to be updated after sending the
     *            email.
     * @param htmlContent The HTML content of the email to be sent.
     * @param byteArray The byte array representing the inline attachment.
     * @param attachmentMimeType The MIME type of the attachment.
     * @return The updated TriggerResponse object after attempting to send the email.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse sendEmailWithInlineAttachment(TriggerResponse response, String htmlContent, byte[] byteArray, String attachmentMimeType)
            throws AddressException
    {
        Session session = null;
        try
        {
            logger.info("\nEmail with Inline attachment initiated\n");
            session = MailServiceUtil.getSession();
            String protocol = GetterUtil.getString(session.getProperty("mail.transport.protocol"), "smtp");
            Transport transport = session.getTransport(protocol);
            // Creating a new MimeMessage
            MimeMessage message = new MimeMessage(session);
            message.setFrom(emailFrom);
            message.setSubject(subject);
            // Setting the recipients of the email (To, CC, BCC)
            addRecipients(message, Message.RecipientType.TO, adresses);
            addRecipients(message, Message.RecipientType.CC, ccAdresses);
            addRecipients(message, Message.RecipientType.BCC, bccAdresses);
            MimeBodyPart messageBodyPart = createMessageBodyPart(htmlContent);
            String contentId = "<" + (String) resultMap.get("contentId") + ">";
            if (StringUtils.isEmpty(contentId))
            {
                logger.info("Content-Id should not be NULL for an inline attachment");
            }
            MimeBodyPart attachmentBodyPart = createInlineAttachment(byteArray, "image/png", contentId);
            // Creating a MimeMultipart container for the message and attachment
            MimeMultipart multipart = createMultipart(messageBodyPart, attachmentBodyPart);
            message.setContent(multipart);
            // Processing the response and returning it
            response = processResponse(response, message, htmlContent, contentId);
        }
        catch (MessagingException e)
        {
            e.printStackTrace();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            // Close the session if it was obtained successfully
            if (session != null)
            {
                try
                {
                    session.getTransport().close();
                }
                catch (MessagingException e)
                {
                    e.printStackTrace();
                }
            }
        }
        return response;
    }


    /**
     * Adds a list of recipients to the provided MimeMessage under a specific recipient
     * type.
     *
     * @param message The MimeMessage object to which recipients are to be added.
     * @param recipientType The type of recipients to add (e.g., TO, CC, BCC).
     * @param recipients A list of InternetAddress objects representing the recipients.
     * @throws MessagingException if there is an issue modifying the MimeMessage.
     *
     * @AIGeneratedComment.
     */
    private void addRecipients(MimeMessage message, Message.RecipientType recipientType, List<InternetAddress> recipients) throws MessagingException
    {
        message.setRecipients(recipientType, recipients.toArray(new InternetAddress[recipients.size()]));
    }


    /**
     * Creates a MimeBodyPart for the email message body using the provided HTML content.
     * This method encapsulates the HTML content in a format suitable for email
     * transmission.
     *
     * @param htmlContent The HTML content to be included in the email message body.
     * @return A MimeBodyPart that contains the HTML content.
     * @throws MessagingException if there is an error creating the message body part.
     *
     * @AIGeneratedComment.
     */
    private MimeBodyPart createMessageBodyPart(String htmlContent) throws MessagingException
    {
        MimeBodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setContent(htmlContent, "text/html");
        return messageBodyPart;
    }


    /**
     * Creates an inline attachment MimeBodyPart from the given byte array and content ID.
     * This method constructs a body part that can be used to embed an attachment directly
     * within the email content.
     *
     * @param byteArray The byte array representing the attachment content.
     * @param attachmentMimeType The MIME type of the attachment.
     * @param contentId The content ID used to reference the attachment within the email.
     * @return A MimeBodyPart representing the inline attachment.
     * @throws MessagingException if there is an error during the creation of the inline
     *             attachment.
     *
     * @AIGeneratedComment.
     */
    private MimeBodyPart createInlineAttachment(byte[] byteArray, String attachmentMimeType, String contentId) throws MessagingException
    {
        MimeBodyPart attachmentBodyPart = new MimeBodyPart();
        DataSource source = new ByteArrayDataSource(byteArray, attachmentMimeType);
        attachmentBodyPart.setDataHandler(new DataHandler(source));
        attachmentBodyPart.setHeader("Content-ID", contentId);
        attachmentBodyPart.setContentID(contentId);
        attachmentBodyPart.setDisposition(MimeBodyPart.INLINE);
        return attachmentBodyPart;
    }


    /**
     * Creates a new MimeMultipart object containing the provided message body and
     * attachment parts. This method is responsible for combining the message content and
     * attachment into a multipart email structure.
     *
     * @param messageBodyPart The body part of the email message.
     * @param attachmentBodyPart The attachment part of the email.
     * @return A MimeMultipart object containing both the message body and the attachment.
     * @throws MessagingException if there is an error creating the multipart content.
     *
     * @AIGeneratedComment.
     */
    private MimeMultipart createMultipart(MimeBodyPart messageBodyPart, MimeBodyPart attachmentBodyPart) throws MessagingException
    {
        MimeMultipart multipart = new MimeMultipart("related");
        multipart.addBodyPart(messageBodyPart);
        multipart.addBodyPart(attachmentBodyPart);
        return multipart;
    }


    /**
     * Adds an email address to the specified list of InternetAddress objects. It takes
     * the raw email address, converts it to an InternetAddress object, and adds it to the
     * provided list.
     *
     * @param address The email address to add.
     * @param varName The variable name associated with the email address, used for
     *            logging.
     * @param addressList The list of InternetAddress objects to which the address will be
     *            added.
     *
     * @AIGeneratedComment.
     */
    private void addAddress(String address, String varName, List<InternetAddress> addressList)
    {
        try
        {
            addressList.add(new InternetAddress(address));
            logger.info("Added address : " + address);
        }
        catch (Exception e)
        {
            logger.error("Invalid Address [" + address + "] defined in variable [" + varName + "] - Error Message: " + e.getMessage());
        }
    }


    /**
     * Retrieves a string representation of all file paths attached to the given
     * MailMessage. This method processes the MailMessage object to extract all the file
     * paths of attachments for logging or other purposes.
     *
     * @param mailMessage The MailMessage object containing the attachments.
     * @return A string containing the concatenated file paths of all attachments.
     *
     * @AIGeneratedComment.
     */
    private String getAttachedFilePaths(MailMessage mailMessage)
    {
        List<FileAttachment> fileAttachments = mailMessage.getFileAttachments();
        /**
         * A list to store file paths of attachments that will be included in the email.
         *
         * @AIGeneratedComment.
         */
        List<String> attachedFilePaths = new ArrayList<String>();
        for (FileAttachment fileAttachment : fileAttachments)
        {
            attachedFilePaths.add(fileAttachment.getFile().toString());
        }
        return Arrays.toString(attachedFilePaths.toArray());
    }


    /**
     * Attaches a file to the MailMessage object based on the provided file path. It
     * modifies the MailMessage to include the attachment for sending.
     *
     * @param mailMessage The MailMessage object to attach the file to.
     * @param path The file system path to the file to be attached.
     * @return The MailMessage object with the attached file.
     *
     * @AIGeneratedComment.
     */
    public MailMessage attachedFile(MailMessage mailMessage, String path)
    {
        mailMessage.addFileAttachment(new File(path));
        return mailMessage;
    }


    /**
     * Extracts the prefix from the provided string. This method is used to obtain the
     * prefix used in email templates or other string identifiers.
     *
     * @param str The string from which to extract the prefix.
     * @return The extracted prefix.
     *
     * @AIGeneratedComment.
     */
    public String getPreFix(String str)
    {
        Pattern p = Pattern.compile("\\$(.+?)\\$");
        Matcher m = p.matcher(str);
        if (m != null && m.find() && !StringUtils.isEmpty(m.group()))
        {
            return m.group().replaceAll(Pattern.quote("$"), "");
        }
        return "";
    }


    /**
     * Checks if the provided HTML content contains an inline attachment. This static
     * method parses the HTML content to determine the presence of inline attachments.
     *
     * @param htmlContent The HTML content to check for inline attachments.
     * @return True if an inline attachment is found, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean hasInlineAttachment(String htmlContent)
    {
        logger.info("\n\n\n" + htmlContent + "\n\n");
        // Regular expression pattern to match inline attachment syntax
        Pattern pattern = Pattern.compile("src=\"cid:([a-zA-Z0-9_-]+)\"");
        // Create a matcher object for the given HTML content
        Matcher matcher = pattern.matcher(htmlContent);
        return matcher.find();
    }


    /**
     * Checks if the provided content appears to be HTML.
     *
     * @param content The content to check
     * @return True if the content appears to be HTML, false otherwise
     */
    private boolean isHtmlContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            return false;
        }

        // Check for common HTML tags
        String lowerContent = content.toLowerCase();
        return lowerContent.contains("<html") ||
               lowerContent.contains("<body") ||
               lowerContent.contains("<div") ||
               lowerContent.contains("<p>") ||
               lowerContent.contains("<br") ||
               lowerContent.contains("<table") ||
               lowerContent.contains("<a href=") ||
               lowerContent.contains("<img") ||
               hasInlineAttachment(content);
    }


    /**
     * Records the operation history for email transactions. This method is responsible
     * for logging the details of email operations and may throw a RuntimeException if it
     * encounters issues during the process.
     *
     * @throws RuntimeException if there is an error while writing the operation history.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected void writeOperationHistory() throws RuntimeException
    {
        try
        {
            long eventIndex = 0L;
            OperationsEvent operationsEvent = (OperationsEvent) DynamicQueryHelper.getObjectByColumnFilter("commandName", "sendEMAIL",
                    OperationsEvent.class);
            eventIndex = operationsEvent.getOperationsEventIndex();
            String commaWithSpace = ", ";
            logger.debug("Result Map " + resultMap);
            StringBuffer emailDesc = new StringBuffer(23);
            emailDesc.append("From : ").append(emailFrom.toString()).append(commaWithSpace);
            emailDesc.append("EMAIL_SUBJECT : ").append(subject).append(commaWithSpace);
            if (!adresses.isEmpty())
            {
                emailDesc.append("To : ").append(InternetAddress.toString(adresses.toArray(new InternetAddress[adresses.size()])))
                        .append(commaWithSpace);
            }
            if (!bccAdresses.isEmpty())
            {
                emailDesc.append("BCC : ").append(InternetAddress.toString(bccAdresses.toArray(new InternetAddress[bccAdresses.size()])))
                        .append(commaWithSpace);
            }
            if (!ccAdresses.isEmpty())
            {
                emailDesc.append("CC : ").append(InternetAddress.toString(ccAdresses.toArray(new InternetAddress[ccAdresses.size()])));
            }
            writeNotificationOperationHistory(eventIndex, emailDesc.toString(), sendStatus);
        }
        catch (RuntimeException re)
        {
            logger.error("Error while writting operation history [" + re.getMessage() + "]");
        }
        catch (Exception ex)
        {
            logger.error("Error while writting operation history [" + ex.getMessage() + "]");
        }
    }
}