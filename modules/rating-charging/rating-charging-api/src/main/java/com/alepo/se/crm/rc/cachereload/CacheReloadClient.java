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
 * Manages the reloading of cache on the client side. This final class is responsible for
 * initiating cache reload requests to the server and handling the responses. It follows
 * the singleton design pattern to ensure that only one instance manages the cache reload
 * operations throughout the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class CacheReloadClient
{

    private static Log logger = LogFactoryUtil.getLog(CacheReloadClient.class);
    private static CacheReloadClient requestClientSocket;
    private static final String REQUEST_CLIENT_SOCK_EOL = "\r\n";
    private String responseCode = "-1";
    private String responseString = "";


    /**
     * The constructor for CacheReloadClient. It is private to prevent instantiation from
     * outside the class and to enforce the singleton pattern.
     *
     * @AIGeneratedComment.
     */
    private CacheReloadClient()
    {
    }


    /**
     * Provides a global access point to the singleton instance of the CacheReloadClient.
     * This method ensures that only one instance of the CacheReloadClient is created and
     * provides a way to access that instance throughout the application.
     *
     * @return The singleton instance of the CacheReloadClient.
     *
     * @AIGeneratedComment.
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
     * Establishes a socket connection to the server using the default port. This overload
     * of the getServerSocket method uses a predefined port number.
     *
     * @param serverIP The IP address of the server to connect to.
     * @return A Socket object representing the connection, or null if the connection
     *         fails.
     *
     * @AIGeneratedComment.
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
     * Establishes a socket connection to the specified server and port. This method
     * attempts to create a socket for communication with the server using the provided IP
     * address and port number.
     *
     * @param serverIP The IP address of the server.
     * @param serverPort The port number on the server to connect to.
     * @return A Socket object representing the connection, or null if the connection
     *         fails.
     *
     * @AIGeneratedComment.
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
     * Constructs an authenticator string for secure communication with the server. This
     * method combines the command, parameter, a random string, and a secret key to
     * generate a unique authenticator for each transaction.
     *
     * @param command The command to be executed on the server.
     * @param param The parameter associated with the command.
     * @param randomStr A random long value to ensure uniqueness.
     * @param serverNotifySecret The secret key used for generating the authenticator.
     * @return An authenticator string for the transaction.
     *
     * @AIGeneratedComment.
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
     * Sends a cache refresh request to the server with the specified command and
     * parameters. This is typically used to invalidate and refresh cached data.
     *
     * @param command The command indicating a cache refresh operation.
     * @param param Additional parameters related to the cache refresh.
     * @return True if the cache refresh request was successfully sent and processed,
     *         false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean sendCacheRefreshRequest(String command, String param)
    {
        boolean resp = true;
        try
        {
            List<ServerNode> targetServersList = ServerNodeLocalServiceUtil.getServerNodes(0, ServerNodeLocalServiceUtil.getServerNodesCount());
            for (Iterator<ServerNode> iterator = targetServersList.iterator(); iterator.hasNext();)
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
     * Sends a request to the server on the specified port with the given command and
     * parameters.
     *
     * @param command The command to send to the server.
     * @param param The parameters to accompany the command.
     * @param serverIP The IP address of the server to send the request to.
     * @param serverSecret The secret token to authenticate the request.
     * @param port The port number on which to send the request.
     * @return True if the request was sent and a response was received, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Sends a request to the server with the specified command and parameters.
     *
     * @param command The command to send to the server.
     * @param param The parameters to accompany the command.
     * @param serverIP The IP address of the server to send the request to.
     * @param serverSecret The secret token to authenticate the request.
     * @return True if the request was sent and a response was received, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Reads the response from the given socket and updates the internal response state.
     *
     * @param socket The socket from which to read the response.
     * @return True if the response was successfully read and processed, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Prepares a message for transmission by encoding the command, parameters, and secret
     * into a byte array.
     *
     * @param command The command to be sent.
     * @param param The parameters associated with the command.
     * @param paymentdNotifySecret The secret token used for message authentication.
     * @return The encoded message as a byte array ready for transmission.
     *
     * @AIGeneratedComment.
     */
    private byte[] prepareMessage(String command, String param, String paymentdNotifySecret)
    {
        logger.info("Execute prepareMessage");
        String accessCardTmplPath = paymentdNotifySecret;
        // Generate the random string
        long randomStr = Calendar.getInstance().getTimeInMillis();
        logger.info("Data send to authenticator: " + command + ":" + param + ":" + randomStr + ":" + accessCardTmplPath);
        String authenticationStr = getAuthenticator(command, param, randomStr, accessCardTmplPath);
        // Build the message
        String mesStr = command + CharPool.SEMICOLON + param + CharPool.SEMICOLON + randomStr + CharPool.SEMICOLON + authenticationStr
                + REQUEST_CLIENT_SOCK_EOL;
        logger.info("Command sent to Server:--" + mesStr);
        // Convert String message into byte[]
        byte[] mesByte = mesStr.getBytes(Charset.defaultCharset());
        return mesByte;
    }


    /**
     * Parses the raw response string into a structured format.
     *
     * @param response The raw response string received from an external source.
     * @return An array of strings representing the parsed elements of the response.
     *
     * @AIGeneratedComment.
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
     * Sets the response code with the provided value.
     *
     * @param responseCode The new response code to set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseCode(String responseCode)
    {
        this.responseCode = responseCode;
    }


    /**
     * Retrieves the current response code.
     *
     * @return The response code corresponding to the last operation result.
     *
     * @AIGeneratedComment.
     */
    public String getResponseCode()
    {
        return responseCode;
    }


    /**
     * Sets the response string with the provided value.
     *
     * @param responseString The new response string to set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseString(String responseString)
    {
        this.responseString = responseString;
    }


    /**
     * Retrieves the current response string.
     *
     * @return The response string set by the last operation.
     *
     * @AIGeneratedComment.
     */
    public String getResponseString()
    {
        return responseString;
    }
}
