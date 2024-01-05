package com.alepo.product.ase.action;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.axis.utils.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.action.GenericAction;
import com.alepo.ase.action.ActionResponseClass;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.util.StringPoolExt;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;


public class SubscriberAccountExportAction extends GenericAction
{

    @Override
    public void serveResource(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, ResourceRequest actionRequest,
            ResourceResponse actionResponse) throws Exception
    {
        String CMD = ParamUtil.getString(actionRequest, StringPoolExt.CMD, StringPool.BLANK);
        try
        {
            if ("exportOperation".equalsIgnoreCase(CMD))
            {
                File exportFile = SubscriberAccountExportHelper.performExportOperation(actionRequest);
                String password = GetterUtil.getString(actionRequest.getParameter("password"), "");
                String fileName = SubscriberAccountExportHelper.createZip(exportFile, password).getString("fileName");
                // actionResponseClass.setAdditionalAttributes(additionalInfo);
                super.downloadFile(actionResponse, fileName);
            }
        }
        catch (AlepoCustomException e)
        {
            
        }

    }


    @Override
    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        String portletName = config.getPortletName();
        if (StringUtils.isEmpty(cmd))
        {
            Map<String, List<String>> entityFields = getEntityFields();
            return mapping.findForward("ase.bankaccountdetails.view");
        }
        else
        {
            return super.renderSpecific(mapping, form, config, renderRequest, renderResponse);
        }
    }


    private Map<String, List<String>> getEntityFields()
    {
        Map<String, List<String>> entityFields = new HashMap<String, List<String>>();
        // Map<String, Method> getterMethods = AjaxHelper.getGetterMethods(Users.class);
        // entityFields.put("Users", "");
        return entityFields;
    }
}
