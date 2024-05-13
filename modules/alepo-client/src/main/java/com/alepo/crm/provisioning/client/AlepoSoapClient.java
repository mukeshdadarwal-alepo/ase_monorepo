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


public class AlepoSoapClient
{

    private String userId_;
    private String password_;
    private List<KeyParam> keyparams_;
    private Log logger = LogFactoryUtil.getLog(AlepoSoapClient.class);


    public AlepoSoapClient(String userId, String password)
    {
        keyparams_ = new ArrayList<KeyParam>();
        userId_ = userId;
        password_ = password;
    }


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


    public void addParameter(String key, String value)
    {
        KeyParam keyParam = new KeyParam(key, value);
        keyparams_.add(keyParam);
    }


    public void addAllParameter(Map<String, String> map)
    {
        List<KeyParam> list = map.entrySet().stream().map(mapper -> {
            return new KeyParam(mapper.getKey(), mapper.getValue());
        }).collect(Collectors.toList());
        keyparams_.addAll(list);
    }
}