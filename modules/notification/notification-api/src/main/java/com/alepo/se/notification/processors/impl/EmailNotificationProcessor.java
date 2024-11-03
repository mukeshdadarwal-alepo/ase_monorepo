package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.liferay.mail.kernel.model.FileAttachment;
import com.liferay.mail.kernel.model.MailMessage;
import com.liferay.petra.mail.MailEngine;
import com.liferay.petra.mail.MailEngineException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import javax.mail.internet.InternetAddress;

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
        subject = parseContents(event.getSubject());
        mailMessage.setSubject(subject);
        if (eventType.getHtmlcontents().equals("1"))
        {
            mailMessage.setHTMLFormat(true);
        }
        else
        {
            mailMessage.setHTMLFormat(false);
        }
        try
        {
            emailFrom = new InternetAddress(parseVariable(event.getSentfrom()));
            mailMessage.setFrom(emailFrom);
            String contents = parseContents(parseContents(event.getContents()));
            // dynamic message content replacement
            if (!StringUtils.isEmpty(event.getCustom1()))
            {
                processCustom1(mailMessage);
            }
            List<String> extraVariables = extractVariables(event.getCustom3());
            processExtraVariable(extraVariables);
            mailMessage.setCC(ccAdresses.toArray(new InternetAddress[ccAdresses.size()]));
            mailMessage.setBCC(bccAdresses.toArray(new InternetAddress[bccAdresses.size()]));
            mailMessage.setBody(contents);
            List<String> varList = extractVariables(event.getCustom2());
            mailMessage = getMailattachemeht(varList, mailMessage);
            response = processResponse(response, mailMessage);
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