package com.alepo.product.ase.util;

import com.alepo.product.ase.generic.Request;
import com.alepo.product.ase.model.KeyParam;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.AuthException;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import javax.xml.soap.Node;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.Text;

import org.apache.axis.AxisFault;
import org.apache.axis.MessageContext;
import org.apache.axis.handlers.BasicHandler;
import org.w3c.dom.NodeList;


public class SoapHeaderParser extends BasicHandler
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The Constant LOGGER. */
    private static final Log LOGGER = LogFactoryUtil.getLog(SoapHeaderParser.class);


    /*
     * (non-Javadoc)
     * 
     * @see org.apache.axis.Handler#invoke(org.apache.axis.MessageContext)
     */
    @Override
    public void invoke(MessageContext messageContext) throws AxisFault
    {
        try
        {
            LOGGER.debug("Client IP Address: " + messageContext.getProperty(org.apache.axis.Constants.MC_REMOTE_ADDR));
            Map<String, String> headerKeys = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            SOAPHeader soapHeader = (SOAPHeader) messageContext.getMessage().getSOAPHeader();
            Iterator<SOAPHeaderElement> itr = soapHeader.examineAllHeaderElements();
            while (itr.hasNext())
            {
                SOAPHeaderElement ele = itr.next();
                parseSoapHeader(ele, headerKeys);
                // TODO:
                // ele.setProcessed(true);
            }
            // authenticateUser(headerKeys);
            addToSoapMessage(messageContext.getMessage().getSOAPBody(), headerKeys);
            messageContext.getMessage().saveChanges();
            if (LOGGER.isTraceEnabled())
            {
                LOGGER.trace("\nSoap Header:\n" + messageContext.getMessage().getSOAPHeader().toString());
                LOGGER.trace("\nNew Soap Body:\n" + messageContext.getMessage().getSOAPBody().toString());
            }
        }
        catch (Exception e)
        {
            LOGGER.debug(e.getMessage(), e);
            AxisFault fault = new AxisFault();
            fault.setFaultString(e.getMessage());
            throw fault;
        }
    }


    private void authenticateUser(Map<String, String> headerKeys) throws PortalException
    {
        if (headerKeys.containsKey("subSystemId") && headerKeys.containsKey("subSystemPassword"))
        {
            Request request = new Request();
            request.setSubSystemId(headerKeys.get("subSystemId"));
            request.setSubSystemPassword(headerKeys.get("subSystemPassword"));
            // Setting dummy key param
            request.setKeyParam(new KeyParam[0]);
            WSConverter.createRequestObject(request, StringPool.BLANK);
        }
        else
        {
            throw new AuthException("Failed to authenticate ");
        }
    }


    /**
     * Parses the soap header.
     *
     * @param element the element
     * @param headerKeys the header keys
     */
    private void parseSoapHeader(Node element, Map<String, String> headerKeys)
    {
        LOGGER.debug(element.getLocalName() + "=" + element.getValue());
        if (element.getParentElement().getLocalName().equalsIgnoreCase("UsernameToken"))
        {
            LOGGER.debug(element.getLocalName() + "=" + element.getValue());
            if (element.getLocalName().equalsIgnoreCase("Username"))
            {
                headerKeys.put("subSystemId", element.getValue());
            }
            else if (element.getLocalName().equalsIgnoreCase("Password"))
            {
                headerKeys.put("subSystemPassword", element.getValue());
            }
        }
        // Setting UserIpAddress manually is wrong so deprecated
        /*
         * else if (element.getLocalName().equalsIgnoreCase("UserIpAddress")) {
         * 
         * UserThreadObject obj = UserObjectThreadLocal.getObject();
         * obj.setSelfcareUserIp_(String.valueOf(element.getValue()));
         * 
         * }
         */
        else
        {
            NodeList list = element.getChildNodes();
            for (int index = 0; index < list.getLength(); index++)
            {
                parseSoapHeader((Node) list.item(index), headerKeys);
            }
        }
    }


    /**
     * Adds the key value map to soap message.
     *
     * @param soapElement the soap element
     * @param keyValMap the key val map
     * @throws SOAPException the SOAP exception
     */
    private void addToSoapMessage(Node soapElement, Map<String, String> keyValMap) throws SOAPException
    {
        if (keyValMap == null || keyValMap.isEmpty())
        {
            LOGGER.info("Authentication Parameter not found in Soap Header.. Returning");
            return;
        }
        LOGGER.debug(soapElement.getLocalName() + "=" + soapElement.getValue());
        if ("request".equalsIgnoreCase(soapElement.getLocalName()))
        {
            NodeList list = soapElement.getChildNodes();
            for (int index = 0; index < list.getLength(); index++)
            {
                LOGGER.debug("Checking if " + list.item(index).getLocalName() + " is present request node");
                String val = keyValMap.get(list.item(index).getLocalName());
                if (val != null)
                {
                    LOGGER.debug(list.item(index).getLocalName() + " is present.. updating value to " + val);
                    Node textNode = (Text) list.item(index).getChildNodes().item(0);
                    list.item(index).removeChild(textNode);
                    ((SOAPElement) list.item(index)).addTextNode(val);
                    keyValMap.remove(list.item(index).getLocalName());
                }
            }
            if (!keyValMap.isEmpty())
            {
                LOGGER.info("Adding remaining " + keyValMap + " to Soap Body");
                for (Entry<String, String> entry : keyValMap.entrySet())
                {
                    SOAPElement keyParam = ((SOAPElement) soapElement).addChildElement(entry.getKey());
                    keyParam.addTextNode(entry.getValue());
                }
            }
        }
        else
        {
            NodeList list = soapElement.getChildNodes();
            for (int index = 0; index < list.getLength(); index++)
            {
                addToSoapMessage((Node) list.item(index), keyValMap);
            }
        }
    }
}
