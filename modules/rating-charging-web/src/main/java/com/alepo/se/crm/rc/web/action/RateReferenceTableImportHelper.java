package com.alepo.se.crm.rc.web.action;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class RateReferenceTableImportHelper is used to import the rate reference table
 * into the database.
 */
public class RateReferenceTableImportHelper
{

    /** The logger. */
    protected final static Log logger = LogFactoryUtil.getLog(RateReferenceTableImportHelper.class);


    public static RateReferenceTableImportHelper getInstance()
    {
        return new RateReferenceTableImportHelper();
    };


    /**
     * Imports the data.
     * 
     * @param req the req
     * @param tableName the table name
     * @return the action response class
     * @throws IOException Signals that an I/O exception has occurred.
     * @throws SystemException the system exception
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
        logger.info("Values for the following coulmn field " + templateStr
                + " are passed in the imported file. Value for rest of the columns will be set as per their default values.");
        boolean first = true;
        int importPass = 0;
        int importFail = 0;
        int recordsForImport = 0;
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
                String insertQuery1 = "select * from " + tableName + " where contentlabel='" + contentLabelValue + "'";
                List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(insertQuery1, 10);
                if (obj.isEmpty())
                {
                    importPass++;
                    for (int i = 0; i < dataRowArray.length; i++)
                    {
                        dataRowArray[i] = StringPool.APOSTROPHE + dataRowArray[i] + StringPool.APOSTROPHE;
                    }
                    String dataRowStr = StringUtils.join(dataRowArray, StringPool.COMMA);
                    String insertQuery = "Insert into " + tableName + StringPool.OPEN_PARENTHESIS + templateStr + ") values ( " + dataRowStr
                            + StringPool.CLOSE_PARENTHESIS;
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
     * Creates the content rate table.
     * 
     * @param referenceTableName the reference table name
     * @throws SystemException the system exception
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
            String _queryColums = "SERVICECATEGORYINDEX INT(11) NOT NULL AUTO_INCREMENT ," + "CONTENTLABEL VARCHAR(100) NOT NULL, "
                    + "CATEGORY VARCHAR(100) NOT NULL ," + "DESCRIPTION VARCHAR(400) ," + "RATE DOUBLE NOT NULL ,"
                    + "RATE2 DOUBLE NOT NULL DEFAULT 0," + "RATE3 DOUBLE NOT NULL DEFAULT 0," + "PRIMARY KEY (SERVICECATEGORYINDEX)";
            String _createQuery = "create table " + referenceTableName + " ( " + _queryColums + " );";
            CustomQueryLocalServiceUtil.queryExecute(_createQuery, null);
        }
    }


    /**
     * Creates the content rate table for Oracle.
     * 
     * @param referenceTableName the reference table name
     * @throws SystemException the system exception
     */
    private void createOracleContentRateTable(String referenceTableName) throws SystemException
    {
        try
        {
            String _queryColums = "SERVICECATEGORYINDEX NUMBER(10) NOT NULL, " + "CONTENTLABEL VARCHAR2(100) NOT NULL, "
                    + "CATEGORY VARCHAR2(100) NOT NULL, " + "DESCRIPTION VARCHAR2(400), " + "RATE NUMBER (38, 6) NOT NULL, "
                    + "RATE2 NUMBER (38, 6) NOT NULL DEFAULT 0, " + "RATE3 NUMBER (38, 6) NOT NULL DEFAULT 0, "
                    + "PRIMARY KEY (SERVICECATEGORYINDEX)";
            String _createQuery = "create table " + referenceTableName + " ( " + _queryColums + " )";
            logger.debug("create table query : " + _createQuery);
            CustomQueryLocalServiceUtil.queryExecute(_createQuery, null);
            String sequenceIdentifier = referenceTableName + "_seq";
            String sequenceQuery = "create sequence " + sequenceIdentifier + " start with 1 increment by 1";
            logger.debug("create secquence query : " + sequenceQuery);
            CustomQueryLocalServiceUtil.queryExecute(sequenceQuery, null);
            String triggerIdentifier = referenceTableName + "_trigger";
            String triggerQuery = "CREATE TRIGGER " + triggerIdentifier + " BEFORE INSERT OR UPDATE ON " + referenceTableName + " FOR EACH ROW "
                    + " DECLARE " + "    iCounter " + referenceTableName + ".SERVICECATEGORYINDEX%TYPE; " + "     cannot_change_counter EXCEPTION; "
                    + " BEGIN " + "     IF INSERTING THEN " + "         Select " + sequenceIdentifier + ".NEXTVAL INTO iCounter FROM Dual; "
                    + "         :percentageParams iCounter;" + "     END IF;" + " EXCEPTION" + "      WHEN cannot_change_counter THEN"
                    + "          raise_application_error(-20000, 'Cannot Change Counter Value');" + " END;";
            /*
             * String triggerQuery = "create or replace trigger " + triggerIdentifier +
             * " before insert on " +referenceTableName + " for each row " +
             * " when (new.SERVICECATEGORYINDEX is null)" + " begin " + " select " +
             * sequenceIdentifier + ".nextval into :new.SERVICECATEGORYINDEX from dual;"+
             * " end; ";
             */
            logger.debug("create trigger query : " + triggerQuery);
            Map<String, Object> filters = new HashMap<String, Object>();
            filters.put("percentageParams", ":new.SERVICECATEGORYINDEX :=");
            CustomQueryLocalServiceUtil.queryExecute(triggerQuery, filters);
            CustomQueryLocalServiceUtil.queryExecute("commit;", null);
        }
        catch (Exception e)
        {
            logger.error("Failed to create table/trigger -- " + e.getMessage());
            logger.trace(e);
        }
    }
}