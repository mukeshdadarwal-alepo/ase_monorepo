package com.alepo.crm.provisioning.client;

import com.alepo.websevice.generic.BusinessDomainServiceSoap;
import com.alepo.websevice.generic.BusinessDomainServiceSoapServiceLocator;
import com.alepo.websevice.generic.KeyParam;
import com.alepo.websevice.generic.Request;
import com.alepo.websevice.generic.Response;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.axis.AxisFault;


/**
 * The AlepoSoapClient class, provides functionality to create and send SOAP requests to
 * an Alepo service.
 *
 * This class encapsulates the details of constructing SOAP requests, setting parameters,
 * handling authentication, and parsing the SOAP responses. It is designed to simplify the
 * interaction with Alepo's SOAP-based web services.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoSoapClient
{

    private String userId_;
    private String password_;
    private List<KeyParam> keyparams_;
    private Log logger = LogFactoryUtil.getLog(AlepoSoapClient.class);


    /**
     * The constructor for AlepoSoapClient, initializes a new instance with the provided
     * user credentials. These credentials are used for authenticating SOAP requests made
     * by this client.
     * 
     * @param userId The user identifier to be used for authentication.
     * @param password The password associated with the userId for authentication.
     *
     * @AIGeneratedComment.
     */
    public AlepoSoapClient(String userId, String password)
    {
        keyparams_ = new ArrayList<KeyParam>();
        userId_ = userId;
        password_ = password;
    }


    /**
     * The method commit, sends a SOAP request to the specified URL with the given command
     * and returns the SOAP response. It constructs the request using the parameters
     * previously set by addParameter or addAllParameter methods. This method is typically
     * called after all necessary parameters have been added to the client.
     * 
     * @param url The endpoint URL to which the SOAP request is to be sent.
     * @param command The SOAP command to be executed on the remote service.
     * @return The SoapResponse object containing the response from the server.
     *
     * @AIGeneratedComment.
     */
    public SoapResponse commit(String url, String command)
    {
        try
        {
            logger.debug("Sending SOAP Request [URL=" + url + ", Command=" + command + "]");
            Request request = new Request();
            request.setKeyParam(keyparams_.toArray(new KeyParam[]{}));
            request.setSubSystemId(userId_);
            request.setSubSystemPassword(password_);
            log(request);
            BusinessDomainServiceSoapServiceLocator serviceSoap = new BusinessDomainServiceSoapServiceLocator();
            BusinessDomainServiceSoap service = serviceSoap.getPortlet_ase_BusinessDomainService(new URL(url));
            Response response = service.ASE_BusinessService(request, command);
            log(response);
            keyparams_.clear();
            return new SoapResponse(response);
        }
        catch (AxisFault e)
        {
            logger.fatal(e);
            Response response = new Response("9001", e.getFaultReason(), null, null);
            return new SoapResponse(response);
        }
        catch (Exception e)
        {
            logger.fatal(e);
            Response response = new Response("9000", e.getMessage(), null, null);
            return new SoapResponse(response);
        }
    }


    /**
     * The method log, provides a centralized logging mechanism for the AlepoSoapClient
     * class. It is used internally to log information, warnings, and errors during the
     * SOAP request handling process.
     * 
     * @param obj The object containing the information to be logged. This could be a
     *            message, exception, or any other relevant data.
     *
     * @AIGeneratedComment.
     */
    private void log(Object obj)
    {
        StringBuffer buff = new StringBuffer(
                "\n------------------------------- SOAP " + obj.getClass().getSimpleName() + "--------------------------------\n");
        KeyParam items[] = null;
        if (obj instanceof Response)
        {
            Response response = (Response) obj;
            items = response.getKeyParam();
            buff.append("[Return Code:" + response.getErrorCode() + ", Error Message:" + response.getErrorMessage() + "]");
        }
        else if (obj instanceof Request)
        {
            Request request = (Request) obj;
            buff.append("[Webservice UserID:" + request.getSubSystemId() + "]");
            items = request.getKeyParam();
        }
        else
        {
            buff.append(obj.toString());
        }
        if (items != null)
        {
            for (int i = 0; i < items.length; i++)
            {
                if (items[i] != null)
                {
                    buff.append("\nKeyParam [").append(items[i].getKey()).append("=").append(String.valueOf(items[i].getValue())).append("]");
                }
            }
        }
        buff.append("\n--------------------------------------------------------------------------------");
        logger.debug(buff.toString());
    }


    /**
     * The method addParameter, stores a single key-value pair to be used as a parameter
     * in the SOAP request. If the key already exists, the value is updated with the new
     * value provided.
     * 
     * @param key The parameter key to add to the SOAP request.
     * @param value The value associated with the key to add to the SOAP request.
     *
     * @AIGeneratedComment.
     */
    public void addParameter(String key, String value)
    {
        KeyParam keyParam = new KeyParam(key, value);
        keyparams_.add(keyParam);
    }


    /**
     * The method addAllParameter, adds all the key-value pairs from the provided map to
     * the internal parameter storage used for the SOAP request. This is useful when
     * multiple parameters need to be set at once. Existing parameters with the same keys
     * will be overwritten.
     * 
     * @param map The map containing key-value pairs to add to the SOAP request
     *            parameters.
     *
     * @AIGeneratedComment.
     */
    public void addAllParameter(Map<String, String> map)
    {
        List<KeyParam> list = map.entrySet().stream().map(mapper -> {
            return new KeyParam(mapper.getKey(), mapper.getValue());
        }).collect(Collectors.toList());
        keyparams_.addAll(list);
    }
}