package com.alepo.se.administrator.server.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.ServerNode;
import com.alepo.se.administrator.service.ServerNodeLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.liferay.petra.string.CharPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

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


/**
 * Manages the reloading of cache across a distributed system.
 *
 * The CacheReloadClient class provides functionality to trigger cache reloading in
 * response to changes in data. It interfaces with server components to ensure cache
 * consistency across multiple nodes in a system.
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
     * Private constructor for CacheReloadClient. This constructor is private to prevent
     * direct instantiation and to enforce the singleton pattern. The getInstance() method
     * should be used to obtain an instance.
     *
     * @AIGeneratedComment.
     */
    private CacheReloadClient()
    {
    }


    /**
     * Provides the singleton instance of the CacheReloadClient. This method ensures that
     * only one instance of the CacheReloadClient is created and provides a global point
     * of access to that instance.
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
     * Establishes a socket connection to the specified server IP using a default port.
     * This method is a convenience wrapper that allows connecting to the server without
     * specifying a port, using a predefined default.
     *
     * @param serverIP The IP address of the server to connect to.
     * @return A Socket object representing the connection to the server, or null if the
     *         connection fails.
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
     * Establishes a socket connection to the specified server IP and port. This method is
     * used to create a low-level network connection for communication with the server.
     *
     * @param serverIP The IP address of the server to connect to.
     * @param serverPort The port number on the server to connect to.
     * @return A Socket object representing the connection to the server, or null if the
     *         connection fails.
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
                    GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Timeouts", "SocketConnectTimeout", "admin.conf"), 10000));
            socket.setSoTimeout(GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Timeouts", "SocketReadTimeout", "admin.conf"), 10000));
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
     * Generates an authenticator string for secure communication with the server. The
     * method combines the provided command, parameter, random string, and server secret
     * to create a unique authenticator. This can be used to validate requests and prevent
     * unauthorized access.
     *
     * @param command The command for which the authenticator is being generated.
     * @param param Additional parameter to be included in the authenticator.
     * @param randomStr A random string for entropy to ensure authenticator uniqueness.
     * @param serverNotifySecret The server's secret key used for generating the
     *            authenticator.
     * @return The generated authenticator string.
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
     * parameters.
     *
     * This method is specialized for sending cache refresh commands to the server. It is
     * typically used when there is a need to clear or update the server's cache based on
     * the provided parameters.
     *
     * @param command The cache refresh command to send.
     * @param param The parameters associated with the cache refresh command.
     * @return True if the cache refresh request was successfully sent, false otherwise.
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
     * Sends a request to the server on the specified port using the provided IP address
     * and secret.
     *
     * This method is an overloaded version of sendRequest that allows specifying the port
     * number for the connection. It is used when the server is listening on a non-default
     * port.
     *
     * @param command The command to execute on the server.
     * @param param The parameters for the command.
     * @param serverIP The IP address of the server.
     * @param serverSecret The secret key for authentication with the server.
     * @param port The port number on which the server is listening.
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
     * Sends a request to the server using the provided IP address and secret.
     *
     * This method is used for initiating a request to the server with the given command
     * and parameters. It handles the connection setup, message preparation, and sending
     * of the request. It also triggers the response reading mechanism.
     *
     * @param command The command to execute on the server.
     * @param param The parameters for the command.
     * @param serverIP The IP address of the server.
     * @param serverSecret The secret key for authentication with the server.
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
     * Reads the response from the socket's input stream.
     *
     * This method is responsible for receiving the response from the server after a
     * request has been sent. It reads the stream and stores the response for further
     * processing.
     *
     * @param socket The socket from which to read the response.
     * @return True if the response was successfully read, false otherwise.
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
     * Prepares the message to be sent over the network.
     *
     * This method constructs the message in a byte array format suitable for sending to
     * the server. It includes the command, parameters, and any necessary authentication
     * or security elements such as a secret key.
     *
     * @param command The command to send.
     * @param param The parameters for the command.
     * @param paymentdNotifySecret The secret key used for message authentication.
     * @return The byte array representing the fully constructed message.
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
     * Parses the response string into a more structured format.
     *
     * This method takes a raw response string and splits it into its constituent parts
     * for easier handling. This might involve extracting status codes, messages, or other
     * relevant data from the response.
     *
     * @param response The raw response string to parse.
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
     * Sets the response code for the current object.
     *
     * This method allows for the manual setting of the response code. Similar to
     * setResponseString, it may be used for testing or other scenarios where control over
     * the response code is required.
     *
     * @param responseCode The response code to set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseCode(String responseCode)
    {
        this.responseCode = responseCode;
    }


    /**
     * Retrieves the response code from the last executed request.
     *
     * This method is used to get the response code that indicates the status of the last
     * request. It is useful for checking if a request was successful or if there were
     * errors.
     *
     * @return The response code from the last request.
     *
     * @AIGeneratedComment.
     */
    public String getResponseCode()
    {
        return responseCode;
    }


    /**
     * Sets the response string for the current object.
     *
     * This method is used to manually update the response string. It might be used in
     * scenarios where the response needs to be mocked or preset for testing purposes.
     *
     * @param responseString The string to set as the response.
     *
     * @AIGeneratedComment.
     */
    public void setResponseString(String responseString)
    {
        this.responseString = responseString;
    }


    /**
     * Retrieves the response string from the last executed request.
     *
     * This method returns the raw response string received after executing a command. It
     * is typically used to get the result of a request after sendRequest method is
     * called.
     *
     * @return The response string from the last request.
     *
     * @AIGeneratedComment.
     */
    public String getResponseString()
    {
        return responseString;
    }
}
