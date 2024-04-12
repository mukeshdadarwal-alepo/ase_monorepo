/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.cachereload;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.ServerNode;
import com.alepo.se.administrator.service.ServerNodeLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.liferay.petra.string.CharPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class CacheReloadClient is used to reload the cache client request while connecting to server via socket.
 */
public final class CacheReloadClient
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CacheReloadClient.class);
    /** The request client socket. */
    private static CacheReloadClient requestClientSocket;
    /** The Constant REQUEST_CLIENT_SOCK_EOL. */
    private static final String REQUEST_CLIENT_SOCK_EOL = "\r\n";
    /** The response code. */
    private String responseCode = "-1";
    /** The response string. */
    private String responseString = "";


    /**
     * Instantiates a new cache reload client.
     */
    private CacheReloadClient()
    {
    }


    /**
     * Returns the single instance of cache reload client.
     *
     * @return single instance of CacheReloadClient
     */
    public static CacheReloadClient getInstance()
    {
        if (requestClientSocket == null)
        {
            requestClientSocket = new CacheReloadClient();
        }
        return requestClientSocket;
    }


    /**
     * Returns the server socket.
     *
     * @param serverIP the server ip
     * @return the server socket
     */
    private Socket getServerSocket(String serverIP)
    {
        logger.info("Execute isServerConnected");
        int serverPort = 0;
        Socket socket = null;
        try
        {
            Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[ServerControl]", "rbs.conf");
            String hostStr = configMap.get("ServerNotifyPort");
            serverPort = Integer.parseInt(hostStr);
            socket = getServerSocket(serverIP, serverPort);
            logger.info("Socket connection has been made with Server: " + serverIP);
        }
        catch (Exception e)
        {
            logger.error("Error While connecting to server through socket - {serverIp=" + serverIP + ", serverPort=" + serverPort + "}");
            logger.debug(e);
        }
        return socket;
    }


    /**
     * Returns the server socket.
     *
     * @param serverIP   the server ip
     * @param serverPort the server port
     * @return the server socket
     */
    private Socket getServerSocket(String serverIP, int serverPort)
    {
        logger.info("Execute isServerConnected");
        Socket socket = null;
        try
        {
            SocketAddress sockaddr = new InetSocketAddress(serverIP, serverPort);
            socket = new Socket();
            socket.connect(sockaddr,
                    GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("[Timeouts]", "SocketConnectTimeout", "admin.conf"), 10000));
            socket.setSoTimeout(GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("[Timeouts]", "SocketReadTimeout", "admin.conf"), 10000));
            logger.info("Socket connection has been made with Server: " + serverIP);
        }
        catch (Exception e)
        {
            logger.error("Error While connecting to server through socket - {serverIp=" + serverIP + ", serverPort=" + serverPort + "}");
            logger.debug(e);
        }
        return socket;
    }


    /**
     * Returns the authenticator.
     *
     * @param command            the command
     * @param param              the param
     * @param randomStr          the random str
     * @param serverNotifySecret the server notify secret
     * @return the authenticator
     */
    // Get the MD5 digest of (command+parameter+random_str+shared-secret)
    private String getAuthenticator(String command, String param, long randomStr, String serverNotifySecret)
    {
        logger.info("Execute getAuthenticator");
        String appStr = command + param + randomStr + serverNotifySecret;
        MessageDigest messageDigest = null;
        try
        {
            messageDigest = MessageDigest.getInstance("MD5");
        }
        catch (NoSuchAlgorithmException e)
        {
            logger.error("Unable to get MessageDigest instance " + e.getMessage());
            logger.debug(e);
        }
        if (messageDigest != null)
        {
            byte[] data = appStr.getBytes(Charset.defaultCharset());
            messageDigest.update(data, 0, data.length);
            BigInteger digestInt = new BigInteger(1, messageDigest.digest());
            logger.info("MD5 digest value:-" + String.format("%1$032x", digestInt));
            return String.format("%1$032x", digestInt);
        }
        else
        {
            return null;
        }
    }


    /**
     * Sends the cache refresh request.
     *
     * @param command the command
     * @param param   the param
     * @return true, if successful
     */
    public boolean sendCacheRefreshRequest(String command, String param)
    {
        boolean resp = true;
        try
        {
            List<ServerNode> targetServersList = ServerNodeLocalServiceUtil.getServerNodes(0, ServerNodeLocalServiceUtil.getServerNodesCount());
            for (Iterator<ServerNode> iterator = targetServersList.iterator(); iterator.hasNext(); )
            {
                ServerNode targetServerVO = iterator.next();
                String ip = String.valueOf(CommonUtils.getInstance().convertIpToString(targetServerVO.getServerIp()));
                try
                {
                    String notifySecret = targetServerVO.getSecret();
                    boolean isRequested = getInstance().sendRequest(command, param, ip, notifySecret, targetServerVO.getPort());
                    if (!isRequested)
                    {
                        logger.error("failed to refresh cache for " + ip);
                    }
                }
                catch (Exception e)
                {
                    logger.error("failed to refresh cache for " + ip);
                    logger.debug(e);
                }
            }
        }
        catch (Exception ex)
        {
            resp = false;
        }
        return resp;
    }


    /**
     * Sends the server socket request.
     *
     * @param command      the command
     * @param param        the param
     * @param serverIP     the server ip
     * @param serverSecret the server secret
     * @param port         the port
     * @return true, if successful
     */
    public boolean sendRequest(String command, String param, String serverIP, String serverSecret, int port)
    {
        boolean isRequested = false;
        logger.info("Execute sendRequest");
        Socket socket = getServerSocket(serverIP, port);
        if (socket != null && socket.isConnected())
        {
            OutputStream socketOutputStream = null;
            try
            {
                socketOutputStream = socket.getOutputStream();
                logger.info("Index send with command:" + param);
                byte[] messageByte = prepareMessage(command, param, serverSecret);
                socketOutputStream.write(messageByte);
                logger.info("byte message sent to server :" + new String(messageByte, Charset.defaultCharset().name()));
                logger.info("byte message length :" + messageByte.length);
                boolean isReaded = readResponse(socket);
                if (isReaded)
                {
                    logger.info("Read response from server...");
                }
                isRequested = true;
            }
            catch (IOException e)
            {
                logger.error("Error while sending/receving a request to server" + e.getMessage());
                logger.debug(e);
            }
            finally
            {
                try
                {
                    socketOutputStream.close();
                }
                catch (Exception e)
                {
                    logger.error("error while closeing/shutdown socket");
                }
                try
                {
                    socket.close();
                }
                catch (Exception e)
                {
                    logger.error("error while closeing/shutdown socket");
                }
            }
        }
        else
        {
            logger.error("Not able to establish connection to " + serverIP);
        }
        return isRequested;
    }


    /**
     * Sends the request.
     *
     * @param command      the command
     * @param param        the param
     * @param serverIP     the server ip
     * @param serverSecret the server secret
     * @return true, if successful
     */
    public boolean sendRequest(String command, String param, String serverIP, String serverSecret)
    {
        boolean isRequested = false;
        logger.info("Execute sendRequest");
        Socket socket = getServerSocket(serverIP);
        if (socket != null)
        {
            OutputStream socketOutputStream = null;
            try
            {
                socketOutputStream = socket.getOutputStream();
                logger.info("Index send with command:" + param);
                byte[] messageByte = prepareMessage(command, param, serverSecret);
                socketOutputStream.write(messageByte);
                logger.info("byte message sent to server :" + new String(messageByte, Charset.defaultCharset().name()));
                logger.info("byte message length :" + messageByte.length);
                boolean isReaded = readResponse(socket);
                if (isReaded)
                {
                    logger.info("Read response from server...");
                }
                isRequested = true;
            }
            catch (IOException e)
            {
                logger.error("Error while sending/receving a request to server" + e.getMessage());
                logger.debug(e);
            }
            finally
            {
                try
                {
                    socketOutputStream.close();
                }
                catch (Exception e)
                {
                    logger.error("error while closeing/shutdown socket");
                }
                try
                {
                    socket.close();
                }
                catch (Exception e)
                {
                    logger.error("error while closeing/shutdown socket");
                    logger.debug(e);
                }
            }
        }
        return isRequested;
    }


    /**
     * Reads the response.
     *
     * @param socket the socket
     * @return true, if successful
     */
    private boolean readResponse(Socket socket)
    {
        logger.info("Execute readResponse");
        if (socket != null)
        {
            boolean isReaded = false;
            byte resSize[] = new byte[1024];
            InputStream inputStream = null;
            try
            {
                inputStream = socket.getInputStream();
                int resLength = inputStream.read(resSize);
                logger.info("response size:::" + resLength);
                logger.info("response value pass for parsing:::" + new String(resSize, Charset.defaultCharset()).substring(0, resLength));
                String[] resArray = parseResponse(new String(resSize, Charset.defaultCharset()).substring(0, resLength));
                /*
                 * The response status field. This parameter may have one of the following values: 0 = Success. 1 = Authentication failure. 2 =
                 * Application reported failure.
                 */
                String responseStatus = resArray[0];
                logger.info("Response status: " + responseStatus);
                // The application response string.
                String responseString = resArray[1];
                logger.info("Response String: " + responseString);
                // The random-string part of the request.
                String randomString = resArray[2];
                logger.info("Random String: " + randomString);
                isReaded = true;
            }
            catch (Exception e)
            {
                logger.error("Error while reading response from server" + e.getMessage());
                logger.debug(e);
            }
            finally
            {
                if (inputStream != null)
                {
                    try
                    {
                        inputStream.close();
                    }
                    catch (IOException e)
                    {
                        logger.error("Error while closing input stream.");
                        logger.debug(e);
                    }
                }
            }
            return isReaded;
        }
        return false;
    }


    /**
     * Prepares the message.
     *
     * @param command              the command
     * @param param                the param
     * @param paymentdNotifySecret the paymentd notify secret
     * @return the byte[]
     */
    private byte[] prepareMessage(String command, String param, String paymentdNotifySecret)
    {
        logger.info("Execute prepareMessage");
        String accessCardTmplPath = paymentdNotifySecret;
        // Generate the random string
        long randomStr = Calendar.getInstance().getTimeInMillis();
        /*
         * Generate the authentication string. It is the MD5 digest of (command+parameter+random_str+shared-secret).
         */
        logger.info("Data send to authenticator: " + command + ":" + param + ":" + randomStr + ":" + accessCardTmplPath);
        String authenticationStr = getAuthenticator(command, param, randomStr, accessCardTmplPath);
        // Build the message
        String mesStr = command + CharPool.SEMICOLON + param + CharPool.SEMICOLON + randomStr + CharPool.SEMICOLON + authenticationStr + REQUEST_CLIENT_SOCK_EOL;
        logger.info("Command sent to Server:--" + mesStr);
        // Convert String message into byte[]
        byte[] mesByte = mesStr.getBytes(Charset.defaultCharset());
        return mesByte;
    }


    /**
     * Parses the response.
     *
     * @param response the response
     * @return the string[]
     */
    private String[] parseResponse(String response)
    {
        logger.info("Execute parseResponse");
        String resArray[] = null;
        if (null != response)
        {
            resArray = response.split(";");
        }
        return resArray;
    }


    /**
     * Sets the response code.
     *
     * @param responseCode the new response code
     */
    public void setResponseCode(String responseCode)
    {
        this.responseCode = responseCode;
    }


    /**
     * Returns the response code.
     *
     * @return the response code
     */
    public String getResponseCode()
    {
        return responseCode;
    }


    /**
     * Sets the response string.
     *
     * @param responseString the new response string
     */
    public void setResponseString(String responseString)
    {
        this.responseString = responseString;
    }


    /**
     * Returns the response string.
     *
     * @return the response string
     */
    public String getResponseString()
    {
        return responseString;
    }
}
