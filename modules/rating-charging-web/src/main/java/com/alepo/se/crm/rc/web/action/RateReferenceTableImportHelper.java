package com.alepo.se.crm.rc.web.action;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The RateReferenceTableImportHelper class provides functionalities to import rate
 * reference data into database tables. It includes methods for creating content rate
 * tables and importing data based on action requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RateReferenceTableImportHelper
{

    protected final static Log logger = LogFactoryUtil.getLog(RateReferenceTableImportHelper.class);


    /**
     * Provides access to the singleton instance of the RateReferenceTableImportHelper
     * class. This method ensures that only one instance of the helper class is used
     * throughout the application.
     *
     * @return The singleton instance of the RateReferenceTableImportHelper.
     *
     * @AIGeneratedComment.
     */
    public static RateReferenceTableImportHelper getInstance()
    {
        return new RateReferenceTableImportHelper();
    };


    /**
     * Imports data into the specified table based on the action request details. This
     * method processes the request, extracts necessary data, and performs the import
     * operation into the given table name.
     *
     * @param req The action request containing data to be imported.
     * @param tableName The name of the table where data will be imported.
     * @return An instance of ActionResponseClass indicating the result of the import
     *         operation.
     * @throws IOException if there is an issue with input/output operations during
     *             import.
     * @throws SystemException if there is a system error while importing the data.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass importData(ActionRequest req, String tableName) throws IOException, SystemException
    {
        ActionResponseClass actionResposeClass = new ActionResponseClass();
        String fileLocation = System.getProperty("catalina.base");
        logger.info("File Location defined in catalina.base : " + fileLocation);
        File f = new File(fileLocation + "/temp.out");
        FileUtils.remoteFileUpload(req, f, "existingDataFile");
        List<String> dataFileContent;
        dataFileContent = FileUtils.readContents(f);
        dataFileContent.removeIf(String::isEmpty);
        String templateArray[] = dataFileContent.get(0).split("\\|");
        String templateStr = StringUtils.join(templateArray, ",").replace("@", "");
        templateStr = templateStr + ",companyId";
        logger.info("Values for the following coulmn field " + templateStr
                + " are passed in the imported file. Value for rest of the columns will be set as per their default values.");
        boolean first = true;
        int importPass = 0;
        int importFail = 0;
        int recordsForImport = 0;
        String companyId = Long.toString(CompanyThreadLocal.getCompanyId());
        for (Iterator iterator = dataFileContent.iterator(); iterator.hasNext();)
        {
            recordsForImport++;
            String columnList = (String) iterator.next();
            if (first)
            {
                first = false;
            }
            else
            {
                String[] dataRowArray = columnList.split("\\|", -1);
                String contentLabelValue = dataRowArray[0];
                String insertQuery1 = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.SELECT_BY_CONTENT_LABEL");
                insertQuery1 = insertQuery1.replace("${TABLE_NAME}", tableName);
                insertQuery1 = insertQuery1.replace("${CONTENT_LABEL}", "'" + contentLabelValue + "'");
                List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(insertQuery1, 10);
                if (obj.isEmpty())
                {
                    importPass++;
                    for (int i = 0; i < dataRowArray.length; i++)
                    {
                        dataRowArray[i] = StringPool.APOSTROPHE + dataRowArray[i] + StringPool.APOSTROPHE;
                    }
                    String dataRowStr = StringUtils.join(dataRowArray, StringPool.COMMA) + StringPool.COMMA + StringPool.APOSTROPHE + companyId
                            + StringPool.APOSTROPHE;
                    String insertQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.INSERT_RATE_DATA");
                    insertQuery = insertQuery.replace("${TABLE_NAME}", tableName);
                    insertQuery = insertQuery.replace("${COLUMNS}", templateStr);
                    insertQuery = insertQuery.replace("${VALUES}", dataRowStr);
                    CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
                }
                else
                {
                    importFail++;
                }
            }
        }
        if (recordsForImport - 1 == importFail)
        {
            actionResposeClass.setStatusKey("ImportContentRate", RatingErrorKeys.KEY_CONTENT_RATE_IMPORT_FAILED);
        }
        else if (recordsForImport - 1 == importPass)
        {
            actionResposeClass.setStatusKey("ImportContentRate", RatingErrorKeys.KEY_CONTENT_RATE_IMPORT_PASSED, importPass + StringPool.BLANK);
        }
        else if (importFail > 0 && importPass > 0)
        {
            actionResposeClass.setStatusKey("ImportContentRate", RatingErrorKeys.KEY_CONTENT_RATE_IMPORT_FAILED_PASSED, importFail + StringPool.BLANK,
                    importPass + StringPool.BLANK);
        }
        return actionResposeClass;
    }


    /**
     * Public method for creating a content rate table in the database. This method acts
     * as an entry point to initiate the creation process using the provided reference
     * table name.
     *
     * @param referenceTableName The name of the reference table to base the new content
     *            rate table on.
     * @throws SystemException if there is an error during the creation of the content
     *             rate table.
     *
     * @AIGeneratedComment.
     */
    public void createContentRateTable(String referenceTableName) throws SystemException
    {
        if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE)
        {
            logger.debug("creating oracel specific tables");
            createOracleContentRateTable(referenceTableName);
        }
        else
        {
            String _createQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.CREATE_CONTENT_RATE_TABLE");
            _createQuery = _createQuery.replace("${TABLE_NAME}", referenceTableName);
            CustomQueryLocalServiceUtil.queryExecute(_createQuery, null);
        }
    }


    /**
     * Creates a content rate table specific to Oracle databases using the provided
     * reference table name. This method constructs the necessary SQL for Oracle database
     * syntax and executes it.
     *
     * @param referenceTableName The name of the reference table to base the new content
     *            rate table on.
     * @throws SystemException if there is an error during the creation of the content
     *             rate table.
     *
     * @AIGeneratedComment.
     */
    private void createOracleContentRateTable(String referenceTableName) throws SystemException
    {
        try
        {
            String _createQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.CREATE_CONTENT_RATE_TABLE_ORACLE");
            _createQuery = _createQuery.replace("${TABLE_NAME}", referenceTableName);
            logger.debug("create table query : " + _createQuery);
            CustomQueryLocalServiceUtil.queryExecute(_createQuery, null);
            String sequenceIdentifier = referenceTableName + "_seq";
            String sequenceQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.CREATE_SEQUENCE_ORACLE");
            sequenceQuery = sequenceQuery.replace("${SEQUENCE_NAME}", sequenceIdentifier);
            logger.debug("create secquence query : " + sequenceQuery);
            CustomQueryLocalServiceUtil.queryExecute(sequenceQuery, null);
            String triggerIdentifier = referenceTableName + "_trigger";
            String triggerQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE.CREATE_TRIGGER_ORACLE");
            triggerQuery = triggerQuery.replace("${TRIGGER_NAME}", triggerIdentifier);
            triggerQuery = triggerQuery.replace("${TABLE_NAME}", referenceTableName);
            triggerQuery = triggerQuery.replace("${SEQUENCE_NAME}", sequenceIdentifier);
            logger.debug("create trigger query : " + triggerQuery);
            CustomQueryLocalServiceUtil.queryExecute(triggerQuery, null);
            CustomQueryLocalServiceUtil.queryExecute("commit;", null);
        }
        catch (Exception e)
        {
            logger.error("Failed to create table/trigger -- " + e.getMessage());
            logger.trace(e);
        }
    }
}