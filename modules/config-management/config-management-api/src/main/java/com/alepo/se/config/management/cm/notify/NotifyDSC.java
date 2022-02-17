/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.cm.notify;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.Iterator;

import org.json.JSONObject;


// TODO: Auto-generated Javadoc
/**
 * The class NotifyDSC is used to notify the port and display the data.
 *
 */
public final class NotifyDSC
{

    /** The instance. */
    private static NotifyDSC instance = new NotifyDSC();
    /** The log. */
    private static Log log = LogFactoryUtil.getLog(NotifyDSC.class);


    /**
     * Instantiates a new notify DSC.
     */
    private NotifyDSC()
    {
    }


    /**
     * Returns the single instance of Notify DSC.
     *
     * @return single instance of NotifyDSC
     */
    public static NotifyDSC getInstance()
    {
        return instance;
    }


    /**
     * Notifies and list the result.
     *
     * @param host the host
     * @param notifyPort the notify port
     * @param modifiedKeys the modified keys
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public void notify(String host, String notifyPort, JSONObject modifiedKeys) throws IOException
    {
        String resultHost = host.trim();
        try
        {
            Iterator<String> iter = modifiedKeys.keys();
            while (iter.hasNext())
            {
                String entityVal = (String) iter.next();
                JSONObject modified = modifiedKeys.getJSONObject(entityVal);
                JSONObject modifiedObject = (JSONObject) modified;
                Iterator<String> identifierIter = modifiedObject.keys();
                while (identifierIter.hasNext())
                {
                    String identifierString = identifierIter.next().trim();
                    String actionString = (String) modifiedObject.get(identifierString);
                    byte action = 0;
                    if (actionString.equalsIgnoreCase("Add"))
                    {
                        action = 1;
                    }
                    else if (actionString.equalsIgnoreCase("Delete"))
                    {
                        action = 3;
                    }
                    else if (actionString.equalsIgnoreCase("Update"))
                    {
                        action = 2;
                    }
                    byte entity = 0;
                    if (entityVal.equalsIgnoreCase("ConnectPeer"))
                    {
                        entity = 1;
                    }
                    else if (entityVal.equalsIgnoreCase("ResourcePool"))
                    {
                        entity = 2;
                    }
                    else if (entityVal.equalsIgnoreCase("RoutingRule"))
                    {
                        entity = 3;
                    }
                    log.info("Host Address " + resultHost);
                    InetAddress IPAddress = InetAddress.getByName(resultHost);
                    log.info("Ip Address " + IPAddress);
                    DatagramSocket clientSocket = new DatagramSocket();
                    log.info("Ip Address " + IPAddress);
                    byte[] sendData = new byte[6];
                    sendData[0] = entity;
                    sendData[1] = 0;
                    sendData[2] = action;
                    sendData[3] = 0;
                    sendData[4] = -1;
                    sendData[5] = 0;
                    clientSocket.connect(IPAddress, GetterUtil.getInteger(notifyPort));
                    log.info("Notifiying " + resultHost + " for " + identifierString + " to be " + actionString);
                    byte[] identifier = identifierString.getBytes(Charset.defaultCharset());
                    byte[] data = new byte[sendData.length + identifier.length];
                    System.arraycopy(sendData, 0, data, 0, sendData.length);
                    System.arraycopy(identifier, 0, data, sendData.length, identifier.length);
                    log.info("Sending data " + new String(data, Charset.defaultCharset()));
                    DatagramPacket sendPacket = new DatagramPacket(data, data.length);
                    clientSocket.send(sendPacket);
                }
            }
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            log.info("Failed to notify ==" + e.getMessage());
            log.error(e);
        }
    }
}
