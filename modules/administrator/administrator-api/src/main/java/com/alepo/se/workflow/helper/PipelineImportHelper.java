package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.FileUtil;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.json.JSONObject;


public class PipelineImportHelper
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(PipelineImportHelper.class);
    /** The ase home. */
    String ASE_HOME = "";


    /**
     * Instantiates a new pipeline workflow import hook.
     */
    public PipelineImportHelper()
    {
        ASE_HOME = System.getProperty("catalina.base");
    }


    public void importPipeline()
    {
        try
        {
            String exportFolder = getDBSpecificPipelineExportFolder();
            DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
            String dir = ASE_HOME + File.separator + "conf" + File.separator + "ase" + File.separator + "pipeline" + File.separator + exportFolder;
            String importedpipeline = dir + File.separator + "importedpipeline";
            File importedpipelineDir = new File(importedpipeline);
            boolean isCreated = importedpipelineDir.mkdirs();
            if (!isCreated)
            {
                _log.warn("Import directory is not present , it will create" + importedpipelineDir.getAbsolutePath());
            }
            _log.info("Searching pipeline files in folder :" + dir.toString());
            File directory = new File(dir);
            File[] listFiles = directory.listFiles();
            Arrays.sort(listFiles);
            for (File srcFile : listFiles)
            {
                _log.info("Pipeline files to be imported:" + srcFile.getName());
                if (srcFile.exists() && srcFile.isFile() && srcFile.getName().contains("operations"))
                {
                    boolean isFileAlreadyImported = false;
                    for (File alreadyImported : importedpipelineDir.listFiles())
                    {
                        if (alreadyImported.getName().split("__")[0].equals(srcFile.getName().split("\\.")[0]))
                        {
                            isFileAlreadyImported = true;
                        }
                    }
                    if (isFileAlreadyImported)
                    {
                        _log.fatal("The file " + srcFile.getName()
                                + " is already imported and present in importedpipeline folder. The import will be skipped!");
                        continue;
                    }
                    StringBuffer logBuffer = new StringBuffer();
                    List<String> dataFileContent = FileUtils.readContents(srcFile);
                    ActionResponseClass response = null;
                    if (dataFileContent.size() > 0)
                    {
                        PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineOperations.class);
                        PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineProcessors.class);
                        response = PipelineWorkflowUtil.getInstance().importOperations(dataFileContent);
                    }
                    else
                    {
                        response = new ActionResponseClass(9999, "No Contents to import");
                    }
                    JSONObject operationMap = (JSONObject) (response.getEntity() == null ? response.getAdditionalAttributes() : response.getEntity());
                    Iterator keys = operationMap.keys();
                    while (keys.hasNext())
                    {
                        String operationName = (String) keys.next();
                        String status = (String) operationMap.get(operationName);
                        logBuffer.append("OpertionName :" + operationName + " Status :" + status + "\n");
                    }
                    _log.fatal("Pipeline Import Logs :\n" + logBuffer.toString());
                    if (logBuffer.toString().contains("Failed to load"))
                    {
                        _log.fatal("The pipeline import operation failed because one of the operation failed to import, please see above logs");
                        throw new AlepoCustomException("PipelineWorkflowImport", BasicErrorCodes.KEY_FAILED_TO_IMPORT_PIPELINE);
                    }
                    else
                    {
                        _log.fatal(srcFile.getName() + " file imported successfully!");
                    }
                    if (response.getStatusCode() == 0)
                    {
                        FileUtil.move(srcFile, new File(importedpipeline + File.separator + srcFile.getName().split("\\.")[0] + "__"
                                + dateFormat.format(new Date()) + ".txt"));
                    }
                }
                else
                {
                    _log.fatal("No export*.txt file exist to import !");
                }
            }
        }
        catch (AlepoCustomException e)
        {
            _log.error("Failed to import file , Error Code : " + e.getErrorCode() + " Error Message : " + e.getErrorMessage());
        }
        catch (Throwable t)
        {
            _log.error(t);
        }
        _log.fatal("Pipeline Import ends here ________________________");
    }


    private String getDBSpecificPipelineExportFolder() throws Exception
    {
        DBType dbType = DBManagerUtil.getDB().getDBType();
        String folderName = StringPool.BLANK;
        if (dbType.equals(DBType.MARIADB) || dbType.equals(DBType.MYSQL))
        {
            folderName = "mysql";
        }
        else if (dbType.equals(DBType.ORACLE))
        {
            folderName = "oracle";
        }
        return folderName;
    }


    public void initializePipeline()
    {
        DelegateHandler.getInstance().initializePipeline();
    }
}
