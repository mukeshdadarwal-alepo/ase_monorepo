package com.alepo.action;

import java.io.File;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.ase.action.ActionResponseClass;
import com.alepo.ase.utils.FileUtils;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.importutil.TemplateContentGenerator;
import com.alepo.product.importutil.TemplateHelper;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.struts.ActionConstants;
import com.liferay.portal.util.PortalUtil;


public class QueryBuilderAction extends GenericCRUDAction
{

    private static Log logger = LogFactoryUtil.getLog(QueryBuilderAction.class);


    public ActionForward render(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest req, RenderResponse res) throws Exception
    {
        String cmd = req.getParameter("CMD");
        logger.debug("CMD in Render : " + cmd);
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        if (cmd != null && "processAjax".equals(cmd))
        {
            // forward = req.getParameter("mode");
            JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
            String tableName = req.getParameter("tableName");
            logger.debug("Table Name : " + tableName);
            String[] splitTableNames = tableName.split("\\,", -1);
            for (int i = 0; i < splitTableNames.length; i++)
            {
                Map<String, String> columnMap = TemplateContentGenerator.columnNameList(splitTableNames[i]);
                for (Iterator iterator = columnMap.keySet().iterator(); iterator.hasNext();)
                {
                    String key = (String) iterator.next();
                    jsonArray.put(splitTableNames[i] + "." + key);
                }
            }
            logger.debug("Process Ajax Result : " + jsonArray.toString());
            jsonObject.put("columnList", jsonArray);
            PortalUtil.getHttpServletResponse(res).setContentType("application/json");
            PortalUtil.getHttpServletResponse(res).setHeader("Cache-Control", "no-store");
            PrintWriter pw = PortalUtil.getHttpServletResponse(res).getWriter();
            pw.write(jsonObject.toString());
            pw.close();
            setForward(req, ActionConstants.COMMON_NULL);
        }
        return super.render(mapping, form, config, req, res);
    }


    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = req.getParameter("CMD");
        logger.debug("CMD in Process Specific : " + cmd);
        Map<String, String[]> parameterMap = req.getParameterMap();
        if (cmd != null)
        {
            if ("export".equals(cmd))
            {
                logger.debug("Parameter Map : " + req.getParameterMap() + PortalUtil.getPortletNamespace(PortalUtil.getPortletId(req)));
                for (Map.Entry<String, String[]> entry : parameterMap.entrySet())
                {
                    logger.debug("Key : " + entry.getKey() + " Values : " + Arrays.toString(entry.getValue()));
                }
            }
            else
            {
                return super.processSpecific(req, url, entity);
            }
        }
        String tableNames = StringUtils.join(parameterMap.get("tplTables"), ',');
        String fileName =  StringUtils.join(parameterMap.get("templateName"), ',');
        String columnList = StringUtils.join(parameterMap.get("selectedFields"), ',');
        String whereClause = StringUtils.join(parameterMap.get("whereClause"), ',');
        // String fileLocation = ConfUtil.get("tpl.file.location");
        String ASE_HOME = System.getProperty("catalina.base");
        logger.info("Exported File Location  : " + ASE_HOME);
        /*
         * File fParent = new File(ASE_HOME); boolean flag = fParent.mkdirs();
         */
        SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");
        File f = new File(ASE_HOME + File.separator + "Exportdata" + File.separator + fileName.replaceAll(",", "_") + "_"
                + format.format(new Date()) + ".csv");
        boolean skipWrittingHeaders = GetterUtil.getBoolean(ConfUtil.get("tpl.file.skipheaders"));
        if (!skipWrittingHeaders)
        {
            FileUtils.writeContents(f, TemplateHelper.parseDataContent(Arrays.asList(columnList), true, 1, "\n"), false);
        }
        int count = 0;
        List<String> resultValues = null;
        Map<String, String[]> templteGenerator = null;
        String templteGeneratorArray[] = null;
        do
        {
            templteGenerator = TemplateContentGenerator.parseInsertableData(columnList,
                    TemplateHelper.exportData(tableNames, columnList, whereClause, count, 1000));
            templteGeneratorArray = templteGenerator.get("validDataValues");
            resultValues = TemplateHelper.parseDataContent(Arrays.asList(templteGeneratorArray), true, 1, "\n");
            count = count + resultValues.size();
            FileUtils.writeContents(f, resultValues, true);
        }
        while (resultValues.size() == 1000);
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        obj.put("fileName", f.getName());
        return new ActionResponseClass(0, count + " Records Exported Successfully <a id='fileToDownload'  >(Download File)</a>", obj);
    }
}