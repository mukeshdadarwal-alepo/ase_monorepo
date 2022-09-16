package com.alepo.se.hooks.custom;

import com.alepo.se.administrator.conf.ConfUtil;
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
import java.util.Map;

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
        try
        {
            initConfiguration();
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
                if (!getFirstLoad())
                {
                    setFirstLoad(true);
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
     * Returns the first load.
     * 
     * @return the first load
     */
    private boolean getFirstLoad()
    {
        return firstLoad;
    }


    /**
     * Sets the first load.
     * 
     * @param loadVal the new first load
     */
    private void setFirstLoad(boolean loadVal)
    {
        firstLoad = loadVal;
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
        int timeout = 5;
        HttpClient client = new HttpClient();
        try
        {
            String tabUrl = getTableauURL() + "/trusted";
            PostMethod request = new PostMethod(tabUrl);
            request.addParameter("username", getTableau_serverUserName());
            request.addParameter("client_ip", clientIp);
            HttpConnectionManagerParams params = client.getHttpConnectionManager().getParams();
            params.setSoTimeout(TIMEOUT);
            params.setConnectionTimeout(TIMEOUT);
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
        URL authenticationURL = null;
        String tabLeauURL = "";
        if (StringUtils.isEmpty(getTableau_serverPort()))
            tabLeauURL = getTableau_internetProtocol() + "://" + getTableau_serverIP();
        else
        {
            tabLeauURL = getTableau_internetProtocol() + "://" + getTableau_serverIP() + ":" + getTableau_serverPort();
        }
        _log.trace("Tableau Auth URL : " + tabLeauURL);
        return tabLeauURL;
    }


    /**
     * Initializes the configuration.
     * 
     * @throws Exception the exception
     */
    private void initConfiguration() throws Exception
    {
        Map<String, String> tableauSettingsConfigMap = ConfUtil.getInstance().getKeyValues("[TableauSettings]", "admin.conf");
        if (tableauSettingsConfigMap != null && !tableauSettingsConfigMap.isEmpty())
        {
            _log.debug("Tableau initilization start...");
            if (tableauSettingsConfigMap.containsKey("internetProtocol") && tableauSettingsConfigMap.get("internetProtocol") != null)
            {
                setTableau_internetProtocol(tableauSettingsConfigMap.get("internetProtocol"));
            }
            if (tableauSettingsConfigMap.containsKey("serverIP") && tableauSettingsConfigMap.get("serverIP") != null)
            {
                setTableau_serverIP(tableauSettingsConfigMap.get("serverIP"));
            }
            if (tableauSettingsConfigMap.containsKey("serverPort") && tableauSettingsConfigMap.get("serverPort") != null)
            {
                setTableau_serverPort(tableauSettingsConfigMap.get("serverPort"));
            }
            if (tableauSettingsConfigMap.containsKey("serverUserName") && tableauSettingsConfigMap.get("serverUserName") != null)
            {
                setTableau_serverUserName(tableauSettingsConfigMap.get("serverUserName"));
            }
            _log.debug("Tableau initilization done...");
        }
    }


    /**
     * Returns the tableau_server ip.
     * 
     * @return the tableau_server ip
     */
    private String getTableau_serverIP()
    {
        return tableau_serverIP;
    }


    /**
     * Sets the tableau_server ip.
     * 
     * @param tableau_serverIP the new tableau_server ip
     */
    private void setTableau_serverIP(String tableau_serverIP)
    {
        this.tableau_serverIP = tableau_serverIP;
    }


    /**
     * Returns the tableau_server port.
     * 
     * @return the tableau_server port
     */
    private String getTableau_serverPort()
    {
        return tableau_serverPort;
    }


    /**
     * Sets the tableau_server port.
     * 
     * @param tableau_serverPort the new tableau_server port
     */
    private void setTableau_serverPort(String tableau_serverPort)
    {
        this.tableau_serverPort = tableau_serverPort;
    }


    /**
     * Returns the tableau_server user name.
     * 
     * @return the tableau_server user name
     */
    private String getTableau_serverUserName()
    {
        return tableau_serverUserName;
    }


    /**
     * Sets the tableau_server user name.
     * 
     * @param tableau_serverUserName the new tableau_server user name
     */
    private void setTableau_serverUserName(String tableau_serverUserName)
    {
        this.tableau_serverUserName = tableau_serverUserName;
    }


    private String getTableau_internetProtocol()
    {
        return tableau_internetProtocol;
    }


    private void setTableau_internetProtocol(String tableau_internetProtocol)
    {
        this.tableau_internetProtocol = tableau_internetProtocol;
    }

    /** The tableau_internetProtocol ip. */
    private String tableau_internetProtocol = "http";
    /** The tableau_server ip. */
    private String tableau_serverIP;
    /** The tableau_server port. */
    private String tableau_serverPort;
    /** The tableau_server user name. */
    private String tableau_serverUserName;
    /** The first load. */
    private boolean firstLoad = false;
    /** The timeout. */
    int TIMEOUT = 5000;
    /** */
    private static final Log _log = LogFactoryUtil.getLog(TabLeauAuthentication.class);
}