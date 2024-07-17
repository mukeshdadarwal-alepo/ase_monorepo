/*
 * Alepo Copyright
 */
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
 * The class EmailNotificationProcessor extends a Notification class to create and send
 * the email notifications.
 */
@Component(service = Notification.class)
public class EmailNotificationProcessor extends Notification
{

    /** The Constant BCC. */
    private static final String BCC = "BCC";
    /** The Constant CC. */
    private static final String CC = "CC";
    /** The send status. */
    private String sendStatus;
    /** The bcc adresses. */
    List<InternetAddress> bccAdresses = new ArrayList<InternetAddress>();
    /** The cc adresses. */
    List<InternetAddress> ccAdresses = new ArrayList<InternetAddress>();
    /** The adresses. */
    List<InternetAddress> adresses = new ArrayList<InternetAddress>();
    /** The subject. */
    String subject;
    /** The email from. */
    private InternetAddress emailFrom;
    /** Email Notification Logger */
    protected static final Log logger = LogFactoryUtil.getLog(EmailNotificationProcessor.class);


    /*
     * Processes the email trigger response.
     * 
     * @see com.alepo.notification.processors.vo.Notification#process()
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
     * Processes the custom1 mail message.
     *
     * @param mailMessage the mail message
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
     * Processes the extra variable.
     *
     * @param extraVariables the extra variables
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
     * Returns the mail attachment.
     *
     * @param varList the var list
     * @param mailMessage the mail message
     * @return the mailattachemeht
     */
    private MailMessage getMailattachemeht(List<String> varList, MailMessage mailMessage)
    {
        StringBuilder logCustomVar = new StringBuilder("custom2 variables: ");
        StringBuilder logAttachment = new StringBuilder("attachment file path is ");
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
     * Processes the response.
     *
     * @param response the response
     * @param mailMessage the mail message
     * @return the trigger response
     * @throws TriggerProcessException the trigger process exception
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
     * Retrieves and returns the file paths of attachments from a MailMessage.
     *
     * @param mailMessage The MailMessage object containing the attachments.
     * @return A string representing the file paths of attachments.
     */
    private String getAttachedFilePaths(MailMessage mailMessage)
    {
        List<FileAttachment> fileAttachments = mailMessage.getFileAttachments();
        List<String> attachedFilePaths = new ArrayList<String>();
        for (FileAttachment fileAttachment : fileAttachments)
        {
            attachedFilePaths.add(fileAttachment.getFile().toString());
        }
        return Arrays.toString(attachedFilePaths.toArray());
    }


    /**
     * Returns the attached file.
     *
     * @param mailMessage the mail message
     * @param path the path
     * @return the mail message
     */
    public MailMessage attachedFile(MailMessage mailMessage, String path)
    {
        mailMessage.addFileAttachment(new File(path));
        return mailMessage;
    }


    /**
     * Returns the prefix.
     * 
     * @param str the str
     * @return the pre fix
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
     * Sends the email.
     * 
     * @param mailMessage the mail message
     * @return true, if successful
     */
    /*
     * public String getPathVariable(String str) { return str.replaceAll("\\$(.+?)\\$",
     * ""); }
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
     * Adds the address.
     * 
     * @param address the address
     * @param varName the var name
     * @param addressList the address list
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


    /*
     * Writes the operation history.
     * 
     * @see com.alepo.notification.processors.vo.Notification#writeOperationHistory()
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