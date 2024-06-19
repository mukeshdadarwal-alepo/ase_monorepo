package com.alepo.se.hooks.custom;

/**
 * The TableauConfiguration class, manages the configuration settings for connecting to a
 * Tableau server.
 *
 * This class provides methods to set and retrieve configurations such as the server's IP
 * address and the Internet Protocol used. It is utilized by the system to maintain and
 * access the connection details required for interacting with Tableau services.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TableauConfiguration
{

    private String internetProtocol = "http";
    private String serverIP;
    private String serverPort;
    private String serverUserName;
    private boolean firstLoad = false;
    int TIMEOUT = 5000;
    private boolean enabled = false;


    /**
     * Gets the Internet Protocol used by the Tableau server.
     *
     * This method returns the internet protocol (e.g., 'http' or 'https') that is
     * currently configured for use when connecting to the Tableau server. It is useful
     * when constructing URLs or for display in configuration settings.
     *
     * @return The Internet Protocol used by the Tableau server.
     *
     * @AIGeneratedComment.
     */
    public String getInternetProtocol()
    {
        return internetProtocol;
    }


    /**
     * Sets the Internet Protocol used by the Tableau server.
     *
     * This method allows the configuration to be updated with a specific internet
     * protocol (e.g., 'http' or 'https') which is used for forming URLs when connecting
     * to the Tableau server.
     *
     * @param internetProtocol The Internet Protocol to set (e.g., 'http' or 'https').
     *
     * @AIGeneratedComment.
     */
    public void setInternetProtocol(String internetProtocol)
    {
        this.internetProtocol = internetProtocol;
    }


    /**
     * Retrieves the IP address of the Tableau server.
     *
     * This method returns the currently configured IP address used to connect to the
     * Tableau server. It is useful for verification and display purposes within the
     * system's configuration interface.
     *
     * @return The IP address of the Tableau server.
     *
     * @AIGeneratedComment.
     */
    public String getServerIP()
    {
        return serverIP;
    }


    /**
     * Sets the IP address of the Tableau server.
     *
     * This method updates the configuration with the new IP address to be used for
     * connecting to the Tableau server. It is essential when the server's IP address
     * changes and needs to be reflected in the system's configuration.
     *
     * @param serverIP The new IP address of the Tableau server.
     *
     * @AIGeneratedComment.
     */
    public void setServerIP(String serverIP)
    {
        this.serverIP = serverIP;
    }


    /**
     * Retrieves the port number on which the server is currently listening.
     *
     * @return The server port number as a String.
     *
     * @AIGeneratedComment.
     */
    public String getServerPort()
    {
        return serverPort;
    }


    /**
     * Sets the port number on which the server is listening.
     *
     * @param serverPort The port number to set as a String.
     *
     * @AIGeneratedComment.
     */
    public void setServerPort(String serverPort)
    {
        this.serverPort = serverPort;
    }


    /**
     * Retrieves the server username used for authentication.
     *
     * @return The server username.
     *
     * @AIGeneratedComment.
     */
    public String getServerUserName()
    {
        return serverUserName;
    }


    /**
     * Sets the username used for server authentication.
     *
     * @param serverUserName The server username to set.
     *
     * @AIGeneratedComment.
     */
    public void setServerUserName(String serverUserName)
    {
        this.serverUserName = serverUserName;
    }


    /**
     * Checks if this is the first load of the object.
     *
     * @return true if this is the first load, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isFirstLoad()
    {
        return firstLoad;
    }


    /**
     * Sets the flag indicating whether this is the first load of the object.
     *
     * @param firstLoad The flag indicating the first load status to set.
     *
     * @AIGeneratedComment.
     */
    public void setFirstLoad(boolean firstLoad)
    {
        this.firstLoad = firstLoad;
    }


    /**
     * Retrieves the current timeout value.
     *
     * @return The current timeout value in milliseconds.
     *
     * @AIGeneratedComment.
     */
    public int getTIMEOUT()
    {
        return TIMEOUT;
    }


    /**
     * Sets the timeout value for an operation or connection.
     *
     * @param tIMEOUT The timeout value in milliseconds to set.
     *
     * @AIGeneratedComment.
     */
    public void setTIMEOUT(int tIMEOUT)
    {
        TIMEOUT = tIMEOUT;
    }


    /**
     * Checks if the object is currently enabled.
     *
     * @return true if the object is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isEnabled()
    {
        return enabled;
    }


    /**
     * Sets the enabled state of an object.
     *
     * @param enabled The new enabled state to set.
     *
     * @AIGeneratedComment.
     */
    public void setEnabled(boolean enabled)
    {
        this.enabled = enabled;
    }
}
