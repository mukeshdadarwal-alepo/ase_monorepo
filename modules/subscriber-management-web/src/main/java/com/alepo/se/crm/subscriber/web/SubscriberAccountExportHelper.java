package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.batchjob.importutil.TemplateContentGenerator;
import com.alepo.se.batchjob.importutil.TemplateHelper;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ResourceRequest;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;


public class SubscriberAccountExportHelper extends SQLTableAjaxProcessor
{

    static String ASE_HOME = System.getProperty("catalina.base");
    static SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");


    protected SubscriberAccountExportHelper(String propertyFile) throws Exception
    {
        super();
    }


    protected SubscriberAccountExportHelper(String propertyFile, boolean blockMode) throws Exception
    {
        super();
    }


    public List<String> processExportRequest(HttpServletRequest request, String queryId)
    {
        List<String> returnList = new ArrayList<String>();
        try
        {
            String sColumnList = request.getParameter("sColumns") + ",dummy";
            String[] columnListArray = sColumnList.replaceAll("table.", "").split(",");
            String createBulkProcesingQuery = createBulkProcesingQuery(request);
            QueryContext queryContext = new QueryContextImpl(queryId);
            queryContext.setCustomQuery(createBulkProcesingQuery);
            queryContext.setStartCount(0);
            queryContext.setMaxCount(1000);
            List<Object> exportData = CustomQueryLocalServiceUtil.queryResultSet(queryContext);
            logger.debug("queryResultSet.size : " + exportData.size());
            for (Iterator iterator = exportData.iterator(); iterator.hasNext();)
            {
                Object valueString = (Object) iterator.next();
                List<String> forCommaIssue = new ArrayList<String>();
                if (valueString.getClass().isArray())
                {
                    Object[] values = (Object[]) valueString;
                    int i = 0;
                    for (Object object : values)
                    {
                        String columnName = columnListArray[i];
                        String stringValue = String.valueOf(object);
                        logger.debug("Column Name " + columnName + " Value : " + stringValue);
                        if (stringValue.contains(","))
                        {
                            stringValue = stringValue.replaceAll(",", " ");
                        }
                        stringValue = decryptValue(columnName, stringValue);
                        forCommaIssue.add(stringValue);
                        i++;
                    }
                    returnList.add(StringUtils.join(forCommaIssue, ","));
                }
                else
                {
                    String values = String.valueOf(valueString);
                    returnList.add(values);
                }
            }
        }
        catch (Exception e)
        {
            logger.debug("queryResultSet.size : " + e);
        }
        return returnList;
    }


    private static String decryptValue(String columnName, String stringValue)
    {
        try
        {
            if (columnName.equalsIgnoreCase("BLOGS.CF1") || columnName.equalsIgnoreCase("BLOGS.CF2") || columnName.equalsIgnoreCase("BLOGS.CF3")
                    || columnName.equalsIgnoreCase("BLOGS.CF4") || columnName.equalsIgnoreCase("BLOGS.CF5")
                    || columnName.equalsIgnoreCase("BLOGS.CF6") || columnName.equalsIgnoreCase("BLOGS.CF7")
                    || columnName.equalsIgnoreCase("BLOGS.CF8") || columnName.equalsIgnoreCase("BLOGS.CF9")
                    || columnName.equalsIgnoreCase("BLOGS.CF10") || columnName.equalsIgnoreCase("BLOGS.CF11")
                    || columnName.equalsIgnoreCase("BLOGS.CF12") || columnName.equalsIgnoreCase("BLOGS.CF13")
                    || columnName.equalsIgnoreCase("BLOGS.CF14") || columnName.equalsIgnoreCase("BLOGS.CF15"))
            {
                EncoderAlgo algo = EncoderFactory.createAlgoFactory("com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl");
                return algo.decrypt(stringValue);
            }
        }
        catch (Exception e)
        {
        }
        return stringValue;
    }


    private static String encryptValue(String columnValue)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory("com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl");
            return algo.encrypt(columnValue);
        }
        catch (Exception e)
        {
        }
        return columnValue;
    }


    public static File performExportOperation(ResourceRequest actionRequest) throws AlepoCustomException
    {
        File file = new File(
                ASE_HOME + File.separator + "Exportdata" + File.separator + "SUBSCRIBERACCOUNTDATA_" + format.format(new Date()) + ".csv");
        try
        {
            String queryId = "";
            List<String> resultValues = null;
            Map<String, String[]> templteGenerator = null;
            String templteGeneratorArray[] = null;
            int count = 0;
            String sColumnList = actionRequest.getParameter("sColumns");
            String columns = sColumnList.replaceAll("table.", "");
            FileUtils.writeContents(file, TemplateHelper.parseDataContent(Arrays.asList(columns), true, 1, "\n"), false);
            do
            {
                SubscriberAccountExportHelper subscriberAccountExportHelper = new SubscriberAccountExportHelper("", true);
                HttpServletRequest req = PortalUtil.getHttpServletRequest(actionRequest);
                List<String> resultList = subscriberAccountExportHelper.processExportRequest(req, queryId);
                templteGenerator = TemplateContentGenerator.parseInsertableData(sColumnList, resultList);
                templteGeneratorArray = templteGenerator.get("validDataValues");
                resultValues = TemplateHelper.parseDataContent(Arrays.asList(templteGeneratorArray), true, 1, "\n");
                count = count + resultValues.size();
                FileUtils.writeContents(file, resultValues, true);
            }
            while (resultValues.size() == 1000);
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("exportOperation", BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, e.getMessage());
        }
        return file;
    }


    public static JSONObject createZip(File exportFile, String password) throws AlepoCustomException
    {
        JSONObject additionalInfo = JSONFactoryUtil.createJSONObject();
        try
        {
            ZipFile zipFile = new ZipFile(exportFile.getAbsolutePath() + ".zip");
            ArrayList<File> filesToAdd = new ArrayList<File>();
            filesToAdd.add(exportFile);
            ZipParameters parameters = new ZipParameters();
            parameters.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
            parameters.setAesKeyStrength(256);
            parameters.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_NORMAL);
            parameters.setEncryptFiles(true);
            parameters.setEncryptionMethod(Zip4jConstants.ENC_METHOD_STANDARD);
            parameters.setPassword(password);
            zipFile.addFiles(filesToAdd, parameters);
            additionalInfo.put("fileName", zipFile.getFile().getAbsolutePath());
            // Deleting the source file.
            exportFile.deleteOnExit();
        }
        catch (ZipException e)
        {
            throw new AlepoCustomException("exportOperation", SubscriberManagementErrorKeys.KEY_FAILED_TO_GENERATE_ZIP, e.getMessage());
        }
        return additionalInfo;
    }


    protected String getAdvancedSearchCriteria(HttpServletRequest request, List<String> columns, String criteria) throws AlepoCustomException
    {
        String resultCriteria = criteria;
        String columnFilter = null;
        String aColumn = ParamUtil.getString(request, "searchColumns");
        String aValues = ParamUtil.getString(request, "searchValues");
        String aCondition = ParamUtil.getString(request, "searchConditions");
        List<String> searchColumns = Arrays.asList(aColumn.split(","));
        List<String> searchValues = Arrays.asList(aValues.split(","));
        List<String> searchConditions = Arrays.asList(aCondition.split(","));
        logger.info("searchColumns=" + searchColumns + "\n searchConditions=" + searchConditions + "\n" + "searchValues=" + searchValues);
        if (searchValues == null || searchValues.size() == 0)
        {
            logger.trace("Advanced Search Not Required.. Returning");
            return resultCriteria;
        }
        for (int i = 0; i < searchColumns.size(); i++)
        {
            String columnName = searchColumns.get(i);
            String entityAttr = columnName;
            String searchValue = "";
            if (searchValues.size() > i)
            {
                searchValue = searchValues.get(i);
            }
            if (columnName.startsWith("table.blogs.CF"))
            {
                searchValue = encryptValue(searchValue);
            }
            if (!StringUtils.isEmpty(columnName))
            {
                if (entityAttr.startsWith("table."))
                {
                    String searchCondition = "=";
                    if (searchConditions.size() > i)
                    {
                        searchCondition = searchConditions.get(i);
                    }
                    String value = valueToSearch(entityAttr, searchValue);
                    String searchKeys = "";
                    try
                    {
                        searchKeys = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "search Filters",
                                AjaxHelper.getActualEntity(entityAttr));
                    }
                    catch (SystemException e)
                    {
                        logger.debug("error accour in fetching fileter");
                    }
                    if (!StringUtils.isEmpty(searchKeys))
                    {
                        String[] orKeys = searchKeys.split(",");
                        if (orKeys.length > 0)
                        {
                            StringBuilder phoneFilter = new StringBuilder(" ( ");
                            for (int k = 0; k < orKeys.length; k++)
                            {
                                logger.debug("columnFilter : " + columnFilter);
                                if (!phoneFilter.toString().equals(" ( "))
                                {
                                    phoneFilter.append("OR");
                                }
                                phoneFilter.append(AjaxHelper.getValueWithCondition(orKeys[k], searchCondition, value));
                            }
                            phoneFilter.append(" ) ");
                            columnFilter = StringUtils.isBlank(columnFilter) ? phoneFilter.toString() : (columnFilter + " and " + phoneFilter);
                        }
                    }
                    else
                    {
                        columnFilter = StringUtils.isBlank(columnFilter)
                                ? AjaxHelper.getValueWithCondition(entityAttr, searchCondition, value)
                                : (columnFilter + " AND " + AjaxHelper.getValueWithCondition(entityAttr, searchCondition, value));
                    }
                }
            }
        }
        if (StringUtils.isNotBlank(columnFilter))
        {
            resultCriteria = resultCriteria + " and (" + columnFilter + ")";
        }
        logger.debug("Criteria ::" + resultCriteria);
        return resultCriteria;
    }
}