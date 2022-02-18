/*
 * Alepo Copyright
 */
package com.alepo.se.notification.portlet;

import javax.portlet.ActionRequest;
import javax.portlet.PortletPreferences;
import javax.portlet.PortletURL;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.liferay.mail.kernel.model.Account;
import com.liferay.mail.kernel.service.MailServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.util.PrefsPropsUtil;


// TODO: Auto-generated Javadoc
/**
 * The class EmailDataUpdateAction extend a generic action class request to update the
 * email data.
 */
@SuppressWarnings("serial")
public class EmailDataUpdateAction extends GenericPortlet
{

    /**
     * Processes the specific action request.
     *
     * @param actionRequest the action request
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if ("updateEmail".equals(cmd))
        {
            PortletPreferences preferences = PrefsPropsUtil.getPreferences();
            String advancedProperties = ParamUtil.getString(actionRequest, "advancedProperties");
            String pop3Host = ParamUtil.getString(actionRequest, "pop3Host");
            String pop3Password = ParamUtil.getString(actionRequest, "pop3Password");
            int pop3Port = ParamUtil.getInteger(actionRequest, "pop3Port");
            boolean pop3Secure = ParamUtil.getBoolean(actionRequest, "pop3Secure");
            String pop3User = ParamUtil.getString(actionRequest, "pop3User");
            String smtpHost = ParamUtil.getString(actionRequest, "smtpHost");
            String smtpPassword = ParamUtil.getString(actionRequest, "smtpPassword");
            int smtpPort = ParamUtil.getInteger(actionRequest, "smtpPort");
            boolean smtpSecure = ParamUtil.getBoolean(actionRequest, "smtpSecure");
            String smtpUser = ParamUtil.getString(actionRequest, "smtpUser");
            String storeProtocol = Account.PROTOCOL_POP;
            if (pop3Secure)
            {
                storeProtocol = Account.PROTOCOL_POPS;
            }
            String transportProtocol = Account.PROTOCOL_SMTP;
            if (smtpSecure)
            {
                transportProtocol = Account.PROTOCOL_SMTPS;
            }
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL, "true");
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_ADVANCED_PROPERTIES, advancedProperties);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_POP3_HOST, pop3Host);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_POP3_PASSWORD, pop3Password);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_POP3_PORT, String.valueOf(pop3Port));
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_POP3_USER, pop3User);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_HOST, smtpHost);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_PASSWORD, smtpPassword);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_PORT, String.valueOf(smtpPort));
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER, smtpUser);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_STORE_PROTOCOL, storeProtocol);
            preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_TRANSPORT_PROTOCOL, transportProtocol);
            preferences.store();
            MailServiceUtil.clearSession();
        }
        return new ActionResponseClass(0, "Request has been processed successfully.");
    }
}