package com.alepo.se.hooks.custom;

public class TableauConfiguration
{

    /** The internetProtocol ip. */
    private String internetProtocol = "http";
    /** The server ip. */
    private String serverIP;
    /** The server port. */
    private String serverPort;
    /** The server user name. */
    private String serverUserName;
    /** The first load. */
    private boolean firstLoad = false;
    /** The timeout. */
    int TIMEOUT = 5000;
    /** The timeout. */
    private boolean enabled = false;


    public String getInternetProtocol()
    {
        return internetProtocol;
    }


    public void setInternetProtocol(String internetProtocol)
    {
        this.internetProtocol = internetProtocol;
    }


    public String getServerIP()
    {
        return serverIP;
    }


    public void setServerIP(String serverIP)
    {
        this.serverIP = serverIP;
    }


    public String getServerPort()
    {
        return serverPort;
    }


    public void setServerPort(String serverPort)
    {
        this.serverPort = serverPort;
    }


    public String getServerUserName()
    {
        return serverUserName;
    }


    public void setServerUserName(String serverUserName)
    {
        this.serverUserName = serverUserName;
    }


    public boolean isFirstLoad()
    {
        return firstLoad;
    }


    public void setFirstLoad(boolean firstLoad)
    {
        this.firstLoad = firstLoad;
    }


    public int getTIMEOUT()
    {
        return TIMEOUT;
    }


    public void setTIMEOUT(int tIMEOUT)
    {
        TIMEOUT = tIMEOUT;
    }


    public boolean isEnabled()
    {
        return enabled;
    }


    public void setEnabled(boolean enabled)
    {
        this.enabled = enabled;
    }
}
