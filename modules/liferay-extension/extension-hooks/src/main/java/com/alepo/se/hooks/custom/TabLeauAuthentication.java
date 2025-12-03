package com.alepo.se.hooks.custom;

import com.alepo.se.administrator.model.LogedInTableauClientIp;
import com.alepo.se.administrator.model.impl.LogedInTableauClientIpImpl;
import com.alepo.se.administrator.service.LogedInTableauClientIpLocalServiceUtil;
import com.alepo.se.workflow.helper.TabLeauUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * Manages the authentication process for Tableau users within a web application. This
 * class implements the LifecycleAction interface to ensure that authentication is handled
 * at appropriate times during the application's lifecycle. It provides methods for
 * initializing the authentication process, running the authentication workflow, and
 * handling related lifecycle events.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "key=login.events.post", service = LifecycleAction.class)
public class TabLeauAuthentication implements LifecycleAction
{

    TableauConfiguration tableauConfiguration;


    /**
     * Activates the Tableau authentication mechanism. This method is typically called
     * when the application is starting up and is ready to begin processing authentication
     * requests.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _log.info("activate");
    }


    /**
     * Handles lifecycle events for the Tableau authentication process. This method is
     * called during different phases of the application lifecycle and ensures that
     * authentication is handled appropriately during these phases.
     *
     * @param lifecycleEvent The event that triggers the lifecycle method call.
     * @throws ActionException if there is an error processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("TabLeauAuthentication Action");
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /**
     * Entry point for processing Tableau authentication requests. This method is
     * triggered when a client requests authentication and handles the entire process,
     * including initializing the Tableau session and handling any exceptions.
     *
     * @param request The HTTP request object containing client information.
     * @param response The HTTP response object used to communicate with the client.
     * @throws ActionException if there is an error during the authentication process.
     *
     * @AIGeneratedComment.
     */
    public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException
    {
        tableauConfiguration = TableauConfigurationFactory.getConfiguration();
        if (tableauConfiguration.isEnabled())
        {
            initializeTableau(request, response);
            _log.debug("Tableau initilization done...");
        }
    }


    /**
     * Initializes the Tableau session by authenticating the client and setting up
     * necessary session variables. This method orchestrates the entire process of client
     * authentication with Tableau, including retrieving and storing the authentication
     * ticket.
     *
     * @param request The HTTP request object containing client information.
     * @param response The HTTP response object used to communicate with the client.
     *
     * @AIGeneratedComment.
     */
    private void initializeTableau(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            HttpSession session = request.getSession();
            String tabLeauAuthenticatedClientIp = GetterUtil.getString((String) session.getAttribute("tabLeauAuthenticatedClientIp"));
            String clientIp = PortalUtil.getOriginalServletRequest(request).getRemoteAddr();
            _log.info("Client Ip address : " + clientIp);
            if ("0:0:0:0:0:0:0:1".equals(clientIp))
            {
                try
                {
                    clientIp = PropsUtil.get("alepo.tableau.serverIP");
                }
                catch (Exception excep)
                {
                    _log.debug(excep.getMessage());
                    _log.trace(excep);
                }
            }
            if (!isClientIpInSession(tabLeauAuthenticatedClientIp, clientIp))
            {
                String authenticationTicket = "-1";
                authenticationTicket = getTableauAuthTicket(clientIp);
                _log.info("first authenticationTicket : " + authenticationTicket);
                if (!tableauConfiguration.isFirstLoad())
                {
                    tableauConfiguration.setFirstLoad(true);
                    if ("-1".equals(authenticationTicket))
                    {
                        authenticationTicket = getTableauAuthTicket(clientIp);
                    }
                }
                _log.debug("authenticationTicket : " + authenticationTicket);
                if (!"-1".equalsIgnoreCase(authenticationTicket))
                {
                    _log.info("Tableau Authentication Done.");
                    tabLeauAuthenticatedClientIp = TabLeauUtil.addUniqueSearchString(tabLeauAuthenticatedClientIp, clientIp);
                    addClientTicket(clientIp, authenticationTicket);
                    session.setAttribute("tabLeauAuthenticatedClientIp", tabLeauAuthenticatedClientIp);
                    String tabURL = getTableauURL();
                    session.setAttribute("tabLeauURL", tabURL);
                    _log.info("Client Ip Sessions : " + tabLeauAuthenticatedClientIp);
                }
            }
        }
        catch (SystemException systemException)
        {
            _log.debug(systemException.getMessage());
            _log.trace(systemException);
        }
        catch (Exception exception)
        {
            _log.debug(exception.getMessage());
            _log.trace(exception);
        }
    }


    /**
     * Adds the client IP and corresponding authentication ticket to the session. This is
     * used to maintain a mapping of authenticated clients and their tickets.
     *
     * @param clientIp The IP address of the client to add to the session.
     * @param authenticationTicket The authentication ticket associated with the client
     *            IP.
     * @throws SystemException if there is an issue updating the session data.
     *
     * @AIGeneratedComment.
     */
    private void addClientTicket(String clientIp, String authenticationTicket) throws SystemException
    {
        LogedInTableauClientIp logedInTableauClientIp = null;
        String updatedClientIp = clientIp;
        try
        {
            logedInTableauClientIp = LogedInTableauClientIpLocalServiceUtil.getLogedInTableauClientIp(updatedClientIp);
        }
        catch (PortalException e)
        {
            _log.debug("Client IP not found.");
        }
        catch (SystemException e)
        {
            _log.debug("Client IP not found.");
        }
        if (null == logedInTableauClientIp)
        {
            _log.debug("New IP address found " + clientIp);
            logedInTableauClientIp = new LogedInTableauClientIpImpl();
            logedInTableauClientIp.setClientIp(clientIp);
            logedInTableauClientIp.setTableauTicket(authenticationTicket);
            LogedInTableauClientIpLocalServiceUtil.addLogedInTableauClientIp(logedInTableauClientIp);
        }
        else
        {
            _log.debug("IP address present in Table so we will modify auth Ticket and set access count to 0 : " + clientIp);
            logedInTableauClientIp.setTableauTicket(authenticationTicket);
            logedInTableauClientIp.setAccessCount(0);
            LogedInTableauClientIpLocalServiceUtil.updateLogedInTableauClientIp(logedInTableauClientIp);
        }
    }


    /**
     * Checks if the provided client IP is the same as the one stored in the session. This
     * method is used to validate that the client making the request is the same as the
     * one that was authenticated.
     *
     * @param tabLeauAuthenticatedClientIp The client IP stored in the session.
     * @param clientIp The client IP to validate against the session.
     * @return true if the client IPs match, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isClientIpInSession(String tabLeauAuthenticatedClientIp, String clientIp)
    {
        if (StringUtils.isNotBlank(tabLeauAuthenticatedClientIp) && StringUtils.isNotBlank(clientIp))
        {
            if (tabLeauAuthenticatedClientIp.indexOf(clientIp) == -1)
            {
                return false;
            }
            return true;
        }
        return false;
    }


    /**
     * Retrieves an authentication ticket for a given client IP from the Tableau server.
     * This ticket is used to authenticate the client with Tableau for subsequent
     * requests.
     *
     * @param clientIp The IP address of the client requesting authentication.
     * @return A string containing the authentication ticket for the client IP.
     *
     * @AIGeneratedComment.
     */
    private String getTableauAuthTicket(String clientIp)
    {
        String responseString = "-1";
        HttpClient client = new HttpClient();
        try
        {
            String tabUrl = getTableauURL() + "/trusted";
            PostMethod request = new PostMethod(tabUrl);
            request.addParameter("username", tableauConfiguration.getServerUserName());
            request.addParameter("client_ip", clientIp);
            HttpConnectionManagerParams params = client.getHttpConnectionManager().getParams();
            params.setSoTimeout(tableauConfiguration.getTIMEOUT());
            params.setConnectionTimeout(tableauConfiguration.getTIMEOUT());
            int status = client.executeMethod(request);
            _log.debug("Status: " + status);
            responseString = request.getResponseBodyAsString();
        }
        catch (MalformedURLException malformedURLException)
        {
            _log.debug(malformedURLException.getMessage());
            _log.trace(malformedURLException);
        }
        catch (URISyntaxException uriSyntaxException)
        {
            _log.debug(uriSyntaxException.getMessage());
            _log.trace(uriSyntaxException);
        }
        catch (IOException ioException)
        {
            _log.debug(ioException.getMessage());
            _log.trace(ioException);
        }
        return responseString.toString();
    }


    /**
     * Constructs the URL used to access Tableau services. This method creates a
     * well-formed URI that is used to establish a connection with the Tableau server.
     *
     * @return A string representation of the Tableau server URL.
     * @throws URISyntaxException if the constructed URI is not syntactically correct.
     * @throws MalformedURLException if the URL is not in a valid format.
     *
     * @AIGeneratedComment.
     */
    private String getTableauURL() throws URISyntaxException, MalformedURLException
    {
        String tabLeauURL = "";
        if (StringUtils.isEmpty(tableauConfiguration.getServerPort()))
            tabLeauURL = tableauConfiguration.getInternetProtocol() + "://" + tableauConfiguration.getServerIP();
        else
        {
            tabLeauURL = tableauConfiguration.getInternetProtocol() + "://" + tableauConfiguration.getServerIP() + ":"
                    + tableauConfiguration.getServerPort();
        }
        _log.trace("Tableau Auth URL : " + tabLeauURL);
        return tabLeauURL;
    }

    private static final Log _log = LogFactoryUtil.getLog(TabLeauAuthentication.class);
}