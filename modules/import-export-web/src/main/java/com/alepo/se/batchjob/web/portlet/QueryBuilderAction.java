package com.alepo.se.batchjob.web.portlet;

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
import com.liferay.portal.kernel.portlet.PortletURLFactoryUtil;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.MimeResponse.Copy;
import javax.portlet.PortletException;
import javax.portlet.PortletRequest;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;


public class QueryBuilderAction extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(QueryBuilderAction.class);
    private static final String IMPORT_TEMPLATES = "ImportTemplates";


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


    // public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws SystemException, Exception
    // {
    //     String cmd = req.getParameter("CMD");
    //     logger.debug("CMD in Process Specific : " + cmd);
    //     Map<String, String[]> parameterMap = req.getParameterMap();
    //     if (cmd != null)
    //     {
    //         if ("export".equals(cmd))
    //         {
    //             logger.debug("Parameter Map : " + req.getParameterMap() + PortalUtil.getPortletNamespace(PortalUtil.getPortletId(req)));
    //             for (Map.Entry<String, String[]> entry : parameterMap.entrySet())
    //             {
    //                 logger.debug("Key : " + entry.getKey() + " Values : " + Arrays.toString(entry.getValue()));
    //             }
    //         }
    //         else
    //         {
    //             try
    //             {
    //                 return super.processSpecific(req, url, entity);
    //             }
    //             catch (Exception e)
    //             {
    //                 e.printStackTrace();
    //             }
    //         }
    //     }
    //     String tableNames = StringUtils.join(parameterMap.get("tplTables"), ',');
    //     String fileName = StringUtils.join(parameterMap.get("templateName"), ',');
    //     String columnList = StringUtils.join(parameterMap.get("selectedFields"), ',');
    //     String whereClause = StringUtils.join(parameterMap.get("whereClause"), ',');
    //     // String fileLocation = ConfUtil.get("tpl.file.location");
    //     String ASE_HOME = System.getProperty("catalina.base");
    //     /*
    //      * File fParent = new File(ASE_HOME); boolean flag = fParent.mkdirs();
    //      */
    //     SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");
    //     File f = new File(
    //             ASE_HOME + File.separator + "Exportdata" + File.separator + fileName.replaceAll(",", "_") + "_" + format.format(new Date()) + ".csv");
    //     logger.info("Exported File Location  : " + f.getAbsoluteFile());
    //     boolean skipWrittingHeaders = GetterUtil.getBoolean(ConfUtil.get("tpl.file.skipheaders"));
    //     if (!skipWrittingHeaders)
    //     {
    //         try
    //         {
    //             FileUtils.writeContents(f, TemplateHelper.parseDataContent(Arrays.asList(columnList), true, 1, "\n"), false);
    //         }
    //         catch (IOException e)
    //         {
    //             e.printStackTrace();
    //         }
    //     }
    //     int count = 0;
    //     List<String> resultValues = null;
    //     Map<String, String[]> templteGenerator = null;
    //     String templteGeneratorArray[] = null;
    //     do
    //     {
    //         templteGenerator = TemplateContentGenerator.parseInsertableData(columnList,
    //                 TemplateHelper.exportData(tableNames, columnList, whereClause, count, 1000));
    //         templteGeneratorArray = templteGenerator.get("validDataValues");
    //         resultValues = TemplateHelper.parseDataContent(Arrays.asList(templteGeneratorArray), true, 1, "\n");
    //         count = count + resultValues.size();
    //         FileUtils.writeContents(f, resultValues, true);
    //     }
    //     while (resultValues.size() == 1000);
    //     JSONObject obj = JSONFactoryUtil.createJSONObject();
    //     obj.put("fileName", f.getName());
    //     //
    //     ThemeDisplay themeDisplay = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
    //     PortletURL downloadResourceURL = PortletURLFactoryUtil.create(req, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
    //             PortletRequest.RESOURCE_PHASE, Copy.NONE);
    //     downloadResourceURL.setParameter("downloadRequest", "downloadRequest");
    //     downloadResourceURL.setParameter("fileName", f.getName());
    //     return new ActionResponseClass(0,
    //             count + " Records Exported Successfully <a id='fileToDownload' href='" + downloadResourceURL + "' >(Download File)</a>", obj);
    // }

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
                    e.printStackTrace();
                }
            }
        }
        String tableNames = StringUtils.join(parameterMap.get("tplTables"), ',');
        String fileName = StringUtils.join(parameterMap.get("templateName"), ',');
        String whereClause = StringUtils.join(parameterMap.get("whereClause"), ',');
        String entityTemplateMapping = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                                    IMPORT_TEMPLATES, "EntityTemplateMapping");
        String templateId = "";
        for (String mapping : entityTemplateMapping.split(",")) {
            String[] keyValue = mapping.split(":");
            if (keyValue[0].trim().equals(tableNames)){
                templateId = keyValue[1];
                break;
            } 
        }
        String entityHeaders = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                                    IMPORT_TEMPLATES, templateId);
        String columnList = entityHeaders.replace("@", "").replace("|", ",");
        // String fileLocation = ConfUtil.get("tpl.file.location");
        String ASE_HOME = System.getProperty("catalina.base");
        /*
         * File fParent = new File(ASE_HOME); boolean flag = fParent.mkdirs();
         */
        SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");
        File f = new File(
                ASE_HOME + File.separator + "Exportdata" + File.separator + fileName.replaceAll(",", "_") + "_" + format.format(new Date()) + ".txt");
        logger.info("Exported File Location  : " + f.getAbsoluteFile());
        boolean skipWrittingHeaders = GetterUtil.getBoolean(ConfUtil.get("tpl.file.skipheaders"));
        if (!skipWrittingHeaders)
        {
            try
            {    
                
                List<String> headersList = Arrays.asList(entityHeaders + "\n");
                FileUtils.writeContents(f, headersList, true);
            }
            catch (Exception e)
            {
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
        //
        ThemeDisplay themeDisplay = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
        PortletURL downloadResourceURL = PortletURLFactoryUtil.create(req, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
                PortletRequest.RESOURCE_PHASE, Copy.NONE);
        downloadResourceURL.setParameter("downloadRequest", "downloadRequest");
        downloadResourceURL.setParameter("fileName", f.getName());
        return new ActionResponseClass(0,
                count + " Records Exported Successfully <a id='fileToDownload' href='" + downloadResourceURL + "' >(Download File)</a>", obj);
    }


    @Override
    public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws IOException, PortletException
    {
        logger.info("serveResource...: ");
        if (StringUtils.isNotBlank(resourceRequest.getParameter("downloadRequest"))
                && StringUtils.isNotBlank(resourceRequest.getParameter("fileName")))
        {
            try (OutputStream outputStream = resourceResponse.getPortletOutputStream())
            {
                String fileName = ParamUtil.getString(resourceRequest, "fileName");
                File file = new File(System.getProperty("catalina.base") + File.separator + "Exportdata" + File.separator + fileName);
                resourceResponse.setContentType(MimeTypesUtil.getContentType(file));
                resourceResponse.addProperty(HttpHeaders.CACHE_CONTROL, "max-age=3600, must-revalidate");
                resourceResponse.setProperty("Content-disposition", "attachment; filename=\"" + file.getName() + "\"");
                InputStream in = new FileInputStream(file);
                IOUtils.copy(in, outputStream);
                outputStream.flush();
            }
            catch (Exception e)
            {
                throw new PortletException(e.getMessage());
            }
        }
        else
        {
            super.serveResource(resourceRequest, resourceResponse);
        }
    }
}