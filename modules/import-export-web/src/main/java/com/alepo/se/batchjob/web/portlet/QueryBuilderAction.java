package com.alepo.se.batchjob.web.portlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.batchjob.importutil.TemplateContentGenerator;
import com.alepo.se.batchjob.importutil.TemplateHelper;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;


public class QueryBuilderAction extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(QueryBuilderAction.class);


    @Override
    public void renderSpecific(RenderRequest req, RenderResponse res) throws IOException, PortletException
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
                Map<String, String> columnMap = null;
                try
                {
                    columnMap = TemplateContentGenerator.columnNameList(splitTableNames[i]);
                }
                catch (Exception e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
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
        }
        super.renderSpecific(req, res);
    }


    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws SystemException, Exception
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
                try
                {
                    return super.processSpecific(req, url, entity);
                }
                catch (Exception e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
        String tableNames = StringUtils.join(parameterMap.get("tplTables"), ',');
        String fileName = StringUtils.join(parameterMap.get("templateName"), ',');
        String columnList = StringUtils.join(parameterMap.get("selectedFields"), ',');
        String whereClause = StringUtils.join(parameterMap.get("whereClause"), ',');
        // String fileLocation = ConfUtil.get("tpl.file.location");
        String ASE_HOME = System.getProperty("catalina.base");
        logger.info("Exported File Location  : " + ASE_HOME);
        /*
         * File fParent = new File(ASE_HOME); boolean flag = fParent.mkdirs();
         */
        SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");
        File f = new File(
                ASE_HOME + File.separator + "Exportdata" + File.separator + fileName.replaceAll(",", "_") + "_" + format.format(new Date()) + ".csv");
        boolean skipWrittingHeaders = GetterUtil.getBoolean(ConfUtil.get("tpl.file.skipheaders"));
        if (!skipWrittingHeaders)
        {
            try
            {
                FileUtils.writeContents(f, TemplateHelper.parseDataContent(Arrays.asList(columnList), true, 1, "\n"), false);
            }
            catch (IOException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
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