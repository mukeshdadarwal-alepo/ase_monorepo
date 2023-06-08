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
import java.net.URL;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = "key=login.events.post", service = LifecycleAction.class)
public class TabLeauAuthentication implements LifecycleAction
{

    TableauConfiguration tableauConfiguration;


    @Activate
    public void activate()
    {
        _log.info("activate");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("TabLeauAuthentication Action");
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException
    {
        tableauConfiguration = TableauConfigurationFactory.getConfiguration();
        if (tableauConfiguration.isEnabled())
        {
            initializeTableau(request, response);
            _log.debug("Tableau initilization done...");
        }
    }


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
     * Adds the client ticket.
     * 
     * @param clientIp the client ip
     * @param authenticationTicket the authentication ticket
     * @throws SystemException the system exception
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
     * Checks whether the client ip is in session.
     * 
     * @param tabLeauAuthenticatedClientIp the tab leau authenticated client ip
     * @param clientIp the client ip
     * @return true, if is client ip in session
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
     * Creates the connection with tableau server and returns ticket which is used for
     * client ip authentication.
     * 
     * @param clientIp the client ip
     * @return the tableau auth ticket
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
     * Returns the tableau server URL.
     * 
     * @return the tableau url
     * @throws URISyntaxException the URI syntax exception
     * @throws MalformedURLException the malformed url exception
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

    /** */
    private static final Log _log = LogFactoryUtil.getLog(TabLeauAuthentication.class);
}