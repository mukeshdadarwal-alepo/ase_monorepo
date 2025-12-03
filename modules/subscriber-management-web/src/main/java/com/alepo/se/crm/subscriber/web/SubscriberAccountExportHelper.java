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


/**
 * The SubscriberAccountExportHelper class extends the SQLTableAjaxProcessor to assist in
 * exporting subscriber account data. It provides functionality to process and export data
 * based on SQL queries and the provided properties file.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberAccountExportHelper extends SQLTableAjaxProcessor
{

    /**
     * Static formatter for date and time used across the SubscriberAccountExportHelper
     * class. The format is set to 'ddMMyyyy_HHmmssSSS' which includes the day, month,
     * year, hour, minute, second, and milliseconds.
     *
     * @AIGeneratedComment.
     */
    static SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");
    static String ASE_HOME = System.getProperty("catalina.base");


    /**
     * Constructs a new SubscriberAccountExportHelper with the specified properties file.
     * This constructor loads the properties from the given file and initializes the
     * helper accordingly.
     *
     * @param propertyFile The path to the properties file to load.
     * @throws Exception If there is an error reading from the properties file or
     *             initializing the helper.
     *
     * @AIGeneratedComment.
     */
    protected SubscriberAccountExportHelper(String propertyFile) throws Exception
    {
        super();
    }


    /**
     * Constructs a new SubscriberAccountExportHelper with specified property file and
     * block mode. This constructor initializes the helper with configuration settings and
     * determines whether to operate in block mode based on the provided flag.
     *
     * @param propertyFile The name of the property file containing configuration
     *            settings.
     * @param blockMode A flag indicating whether to operate in block mode or not.
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    protected SubscriberAccountExportHelper(String propertyFile, boolean blockMode) throws Exception
    {
        super();
    }


    /**
     * Processes an export request by generating a list of strings based on the query ID
     * and request parameters. This method is responsible for handling the logic of data
     * extraction for exports.
     *
     * @param request The HTTP request containing export parameters.
     * @param queryId The identifier of the query to be executed for data export.
     * @return A list of strings representing the exported data.
     *
     * @AIGeneratedComment.
     */
    public List<String> processExportRequest(HttpServletRequest request, String queryId)
    {
        /**
         * Initializes a list to store return values from a method or process. This list
         * is typically used to accumulate results that will be returned to the caller.
         *
         * @AIGeneratedComment.
         */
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
            for (Iterator<?> iterator = exportData.iterator(); iterator.hasNext();)
            {
                Object valueString = (Object) iterator.next();
                /**
                 * Initializes a list to handle issues related to commas in data entries.
                 * This list may be used to store data elements that need special handling
                 * for commas.
                 *
                 * @AIGeneratedComment.
                 */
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


    /**
     * Decrypts the given string value that corresponds to a specific column name. This
     * method is used to decrypt data that was previously encrypted by the application.
     *
     * @param columnName The name of the column associated with the value to decrypt.
     * @param stringValue The encrypted string to be decrypted.
     * @return The decrypted string value.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Encrypts the given column value using the application's encryption standards. This
     * method is used to secure sensitive data before storing or transmitting it.
     *
     * @param columnValue The value of the column to be encrypted.
     * @return The encrypted string.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Performs the export operation based on the parameters specified in the action
     * request. This method handles the extraction of data, file creation, and returns the
     * resulting export file.
     *
     * @param actionRequest The resource request containing export parameters.
     * @return The file created as a result of the export operation.
     * @throws AlepoCustomException if there is an error during the export process.
     *
     * @AIGeneratedComment.
     */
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
                templteGenerator = TemplateContentGenerator.parseInsertableData(sColumnList, resultList, 0);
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


    /**
     * Creates a password-protected ZIP file from the given export file. This method takes
     * an export file and compresses it into a ZIP format with the specified password.
     *
     * @param exportFile The file to be zipped.
     * @param password The password to protect the zip file.
     * @return A JSONObject containing details about the created ZIP file.
     * @throws AlepoCustomException if there is an error during the zip creation process.
     *
     * @AIGeneratedComment.
     */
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
            additionalInfo.put("fileName", zipFile.getFile().getName());
            // Deleting the source file.
            exportFile.deleteOnExit();
        }
        catch (ZipException e)
        {
            throw new AlepoCustomException("exportOperation", SubscriberManagementErrorKeys.KEY_FAILED_TO_GENERATE_ZIP, e.getMessage());
        }
        return additionalInfo;
    }


    /**
     * Constructs advanced search criteria based on the request parameters and predefined
     * columns. This method parses the request to extract filter conditions and combines
     * them with the provided criteria.
     *
     * @param request The HTTP request containing filter parameters.
     * @param columns The list of columns to be included in the search.
     * @param criteria The base search criteria to be extended.
     * @return A string representing the advanced search criteria.
     * @throws AlepoCustomException if there is an error in constructing the search
     *             criteria.
     *
     * @AIGeneratedComment.
     */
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
                            /**
                             * Initializes a StringBuilder with a starting parenthesis for
                             * constructing phone number filter queries.
                             *
                             * @AIGeneratedComment.
                             */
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