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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.json.JSONObject;


/**
 * The PipelineImportHelper class is responsible for assisting in the import of pipeline
 * configurations and data into the system.
 *
 * It provides methods to initialize the pipeline, import the pipeline, and retrieve
 * database-specific export folder paths. This class is intended to be used when there is
 * a need to import pipeline settings or data from external sources into the application's
 * environment.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineImportHelper
{

    private static final Log _log = LogFactoryUtil.getLog(PipelineImportHelper.class);
    String ASE_HOME;


    /**
     * Constructor for the PipelineImportHelper class. This constructor initializes a new
     * instance of the PipelineImportHelper, setting up any necessary internal structures
     * or variables needed for the import process.
     *
     * @AIGeneratedComment.
     */
    public PipelineImportHelper()
    {
        ASE_HOME = System.getProperty("catalina.base");
    }


    public void processStartUpPipelineImport()
    {
        _log.info("Starting pipeline import for all companies");
        List<Company> companies = CompanyLocalServiceUtil.getCompanies();
        CountDownLatch importLatch = new CountDownLatch(companies.size());
        AtomicInteger activeImports = new AtomicInteger(0);
        int MAX_CONCURRENT_IMPORTS = 1;
        for (Company company : companies)
        {
            try
            {
                while (activeImports.get() >= MAX_CONCURRENT_IMPORTS)
                {
                    Thread.sleep(5000);
                }
                _log.info("Starting pipeline import for company: " + company.getWebId());
                activeImports.incrementAndGet();
                processPipelineImport(company.getCompanyId(), () -> {
                    activeImports.decrementAndGet();
                    importLatch.countDown();
                    _log.info("Completed pipeline import for company: " + company.getWebId() + ". Remaining companies: " + importLatch.getCount());
                });
            }
            catch (InterruptedException e)
            {
                _log.error("Pipeline import interrupted for company: " + company.getWebId(), e);
                Thread.currentThread().interrupt();
                break;
            }
        }
        try
        {
            boolean allCompleted = importLatch.await(companies.size() * 30, TimeUnit.MINUTES);
            if (!allCompleted)
            {
                _log.warn("Not all pipeline imports completed within the timeout period");
            }
        }
        catch (InterruptedException e)
        {
            _log.error("Interrupted while waiting for pipeline imports to complete", e);
            Thread.currentThread().interrupt();
        }
    }


    private void processPipelineImport(long companyId, Runnable onComplete)
    {
        _log.info("Processing pipeline import for company: " + companyId);
        try
        {
            Thread thread = new Thread(() -> {
                try
                {
                    CompanyThreadLocal.setCompanyId(companyId);
                    _log.info("Starting pipeline import process");
                    PipelineImportHelper helper = new PipelineImportHelper();
                    helper.importPipeline();
                    _log.info("Pipeline import process completed successfully");
                }
                catch (Exception e)
                {
                    _log.error("Error during pipeline import process for company: " + companyId, e);
                }
                finally
                {
                    CompanyThreadLocal.setCompanyId(0L);
                    if (onComplete != null)
                    {
                        onComplete.run();
                    }
                }
            });
            thread.setName("Pipeline-Import-Thread-" + companyId);
            thread.start();
        }
        catch (Exception e)
        {
            _log.error("Failed to start pipeline import process for company: " + companyId, e);
            if (onComplete != null)
            {
                onComplete.run();
            }
        }
    }


    public void processImportPipeline(long companyId)
    {
        _log.info("Processing pipeline import for company: " + companyId);
        try
        {
            Thread thread = new Thread(() -> {
                try
                {
                    CompanyThreadLocal.setCompanyId(companyId);
                    _log.info("Starting pipeline import process");
                    PipelineImportHelper helper = new PipelineImportHelper();
                    helper.importPipeline();
                    _log.info("Pipeline import process completed successfully");
                }
                catch (Exception e)
                {
                    _log.error("Error during pipeline import process for company: " + companyId, e);
                }
            });
            thread.setName("Pipeline-Import-Thread-" + companyId);
            thread.start();
        }
        catch (Exception e)
        {
            _log.error("Failed to start pipeline import process for company: " + companyId, e);
        }
    }


    /**
     * Handles the import of a pipeline configuration or data into the system. This method
     * is responsible for reading from an external source or file and importing the
     * pipeline data into the application's context, ensuring that the pipeline is
     * correctly configured and ready to be executed.
     *
     * @AIGeneratedComment.
     */
    public void importPipeline()
    {
        try
        {
            String exportFolder = getDBSpecificPipelineExportFolder();
            Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
            boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            String dir = null;
            String importedpipeline = null;
            if (isDefaultTenant)
            {
                dir = ASE_HOME + File.separator + "conf" + File.separator + "ase" + File.separator + "pipeline" + File.separator + exportFolder;
                importedpipeline = dir + File.separator + "importedpipeline";
            }
            else
            {
                dir = ASE_HOME + File.separator + "conf" + File.separator + "ase" + File.separator + "pipeline" + File.separator + exportFolder
                        + File.separator + "tenant";
                importedpipeline = ASE_HOME + File.separator + "conf" + File.separator + "ase" + File.separator + company.getCompanyId()
                        + File.separator + "pipeline" + File.separator + exportFolder + File.separator + "importedpipeline";
            }
            File importedpipelineDir = new File(importedpipeline);
            boolean isCreated = importedpipelineDir.mkdirs();
            if (!isCreated)
            {
                _log.warn("Import directory is not present , it will create" + importedpipelineDir.getAbsolutePath());
            }
            _log.info("Searching pipeline files in folder :" + dir);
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
                    Iterator<?> keys = operationMap.keys();
                    while (keys.hasNext())
                    {
                        String operationName = (String) keys.next();
                        String status = (String) operationMap.get(operationName);
                        logBuffer.append("OpertionName :" + operationName + " Status :" + status + "\n");
                    }
                    _log.fatal("Pipeline Import Logs :\n" + logBuffer.toString());
                    if (response.getStatusCode() == 0)
                    {
                        moveFile(srcFile, importedpipeline);
                    }
                    else
                    {
                        _log.fatal("The pipeline import operation failed because one of the operation failed to import, please see above logs");
                        throw new AlepoCustomException("PipelineWorkflowImport", BasicErrorCodes.KEY_FAILED_TO_IMPORT_PIPELINE);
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
        _log.fatal("Pipeline Import Completed successfully !");
    }


    private void moveFile(File srcFile, String importedpipeline)
    {
        DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        _log.fatal(srcFile.getName() + " file imported successfully!");
        try
        {
            Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
            boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            if (isDefaultTenant)
            {
                FileUtil.move(srcFile, new File(
                        importedpipeline + File.separator + srcFile.getName().split("\\.")[0] + "__" + dateFormat.format(new Date()) + ".txt"));
            }
            else
            {
                FileUtil.copyFile(srcFile, new File(
                        importedpipeline + File.separator + srcFile.getName().split("\\.")[0] + "__" + dateFormat.format(new Date()) + ".txt"));
            }
            _log.fatal(srcFile.getName() + " file imported successfully!");
        }
        catch (PortalException e)
        {
            _log.debug("Error while marking the file imported", e);
        }
        catch (IOException e)
        {
            _log.debug("Error while marking the file imported during copy", e);
        }
    }


    /**
     * Retrieves the database-specific folder path where pipeline export files are stored.
     * This method constructs the path based on the database configuration and ensures
     * that the export files are organized in a manner specific to the database being
     * used.
     *
     * @return The folder path as a String where pipeline export files should be stored.
     *
     * @AIGeneratedComment.
     */
    private String getDBSpecificPipelineExportFolder()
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


    /**
     * Initializes the pipeline by setting up necessary configurations and pre-requisites
     * for pipeline operations. This method might involve tasks such as loading
     * configuration parameters, setting up connections, or ensuring that the environment
     * is ready for pipeline processing.
     *
     * @AIGeneratedComment.
     */
    public void initializePipeline()
    {
        DelegateHandler.getInstance().initializePipeline();
    }
}
