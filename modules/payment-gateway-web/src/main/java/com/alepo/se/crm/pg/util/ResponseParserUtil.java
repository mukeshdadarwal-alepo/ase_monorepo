/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;


public class ResponseParserUtil
{

    private static Log logger_ = LogFactoryUtil.getLog(ResponseParserUtil.class);


    private ResponseParserUtil()
    {
    }

    private static class ResponseParserUtilSingletonHelper
    {

        private static final ResponseParserUtil INSTANCE = new ResponseParserUtil();
    }


    public static ResponseParserUtil getInstance()
    {
        return ResponseParserUtilSingletonHelper.INSTANCE;
    }


    public Map<String, String> parseResponse(String retryResponseType, String response) throws AlepoCustomException
    {
        try
        {
            logger_.debug("Parsing response :: \n" + response);
            if (retryResponseType.equalsIgnoreCase("JSON"))
            {
                return jsonToMap(response);
            }
            else
            {
                return convertNodesFromXml(response);
            }
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Failed to parse Response.", ex);
        }
    }


    public static Map<String, String> convertNodesFromXml(String xml) throws SAXException, IOException, ParserConfigurationException
    {
        try
        {
            InputStream is = new ByteArrayInputStream(xml.getBytes(Charset.defaultCharset()));
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document document = db.parse(is);
            return createMap(document.getDocumentElement(), "");
        }
        catch (SAXException ex)
        {
            throw ex;
        }
        catch (IOException ex)
        {
            throw ex;
        }
        catch (ParserConfigurationException ex)
        {
            throw ex;
        }
    }


    public static Map<String, String> createMap(Node node, String parentNode)
    {
        Map<String, String> map = new HashMap<String, String>();
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++)
        {
            Node currentNode = nodeList.item(i);
            if (currentNode.hasAttributes())
            {
                for (int j = 0; j < currentNode.getAttributes().getLength(); j++)
                {
                    Node item = currentNode.getAttributes().item(i);
                    String localName = item.getLocalName();
                    if (!parentNode.equals(""))
                    {
                        localName = parentNode + "." + localName;
                    }
                    map.put(localName, item.getTextContent());
                }
            }
            if (node.getFirstChild() != null && node.getFirstChild().getNodeType() == Node.ELEMENT_NODE)
            {
                String localName = node.getLocalName();
                if (!parentNode.equals(""))
                {
                    localName = parentNode + "." + localName;
                }
                map.putAll(createMap(currentNode, localName));
            }
            else if (node.getFirstChild().getNodeType() == Node.TEXT_NODE)
            {
                String localName = node.getLocalName();
                if (!parentNode.equals(""))
                {
                    localName = parentNode + "." + localName;
                }
                map.put(localName, node.getTextContent());
            }
        }
        return map;
    }


    public static Map<String, String> jsonToMap(String response) throws JSONException
    {
        JSONObject json = JSONFactoryUtil.createJSONObject(response);
        return toMap(json, "");
    }


    public static Map<String, String> toMap(JSONObject object, String parentNode) throws JSONException
    {
        Map<String, String> map = new HashMap<String, String>();
        Iterator<String> keysItr = object.keys();
        while (keysItr.hasNext())
        {
            String key = keysItr.next();
            Object value = object.get(key);
            Map<String, String> returnedMap = null;
            String parentKey = key;
            if (!parentNode.equals(""))
            {
                parentKey = parentNode + "." + parentKey;
            }
            if (value instanceof JSONArray)
            {
                returnedMap = toList((JSONArray) value, parentKey);
                map.putAll(returnedMap);
            }
            else if (value instanceof JSONObject)
            {
                returnedMap = toMap((JSONObject) value, parentKey);
                map.putAll(returnedMap);
            }
            else
            {
                map.put(parentKey, value.toString());
            }
        }
        return map;
    }


    public static Map<String, String> toList(JSONArray array, String parentKey) throws JSONException
    {
        Map<String, String> map = new HashMap<String, String>();
        for (int i = 0; i < array.length(); i++)
        {
            String parentKey1 = parentKey + "." + i;
            Object value = array.get(i);
            Map<String, String> returnedMap = null;
            if (value instanceof JSONArray)
            {
                returnedMap = toList((JSONArray) value, parentKey1);
            }
            else if (value instanceof JSONObject)
            {
                returnedMap = toMap((JSONObject) value, parentKey1);
            }
            if (returnedMap != null)
            {
                map.putAll(returnedMap);
            }
        }
        return map;
    }
}