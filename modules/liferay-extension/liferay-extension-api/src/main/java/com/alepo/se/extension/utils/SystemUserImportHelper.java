package com.alepo.se.extension.utils;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.*;

import java.io.File;
import java.io.IOException;
import java.util.*;

import org.apache.commons.lang.StringEscapeUtils;


/**
 * The SystemUserImportHelper class, assists with the import of system user data from
 * external sources.
 *
 * This class provides methods to validate and process the data contained in import files,
 * ensuring that system users are created and updated according to the data provided. It
 * is typically used in scenarios where bulk user data needs to be onboarded into the
 * system from spreadsheets or other structured data files.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SystemUserImportHelper
{

    public void processSystemUserImport(Company company)
    {
        boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
        String fileLocation = null;
        String importedFileLocation = null;
        if (isDefaultTenant)
        {
            fileLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator + "TPL"
                    + File.separator + "systemusers_ext.properties";
            importedFileLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator + "TPL"
                    + File.separator + "imported" + File.separator + "systemusers_ext.properties";
        }
        else
        {
            fileLocation = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator + "TPL"
                    + File.separator + "tenant" + File.separator + "systemusers_ext.properties";
            importedFileLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator
                    + company.getCompanyId() + File.separator + "TPL" + File.separator + "imported" + File.separator + "systemusers_ext.properties";
        }
        File importFile = new File(fileLocation);
        File importedFile = new File(importedFileLocation);
        if (importFile.exists() && !importedFile.exists())
        {
            Thread thread = new Thread(() -> {
                CompanyThreadLocal.setCompanyId(waitForDependencies(company));
                logger.info("Calling import System User ");
                importSystemUser(importFile, company, isDefaultTenant);
            });
            thread.setName("System-User-Import-" + company.getCompanyId());
            thread.start();
        }
        else
        {
            if (importedFile.exists())
            {
                logger.debug("System users have already been imported for company with Web ID:" + company.getWebId());
            }
            else
            {
                logger.debug("System user import file is not present.");
            }
        }
    }


    public ActionResponseClass importSystemUser(String fileLocation)
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyById(CompanyThreadLocal.getCompanyId());
            boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            File importFile = new File(fileLocation);
            return importSystemUser(importFile, company, isDefaultTenant);
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            return new ActionResponseClass(99999, "Import Failed " + e.getMessage());
        }
    }


    /**
     * Imports system users from a specified file location into the system. This method
     * reads the file, validates the data format, and creates system user records. It
     * returns a response object containing the result of the import operation.
     *
     * @param fileLocation The file path where the system user data is located.
     * @return An instance of ActionResponseClass containing the details of the import
     *         operation's success or failure.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass importSystemUser(File importFile, Company company, boolean isDefaultTenant)
    {
        logger.info("System User Import Started");
        try
        {
            List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
            // code added to fetch compulsory services
            logger.debug("File Location defined in catalina.base : " + importFile.getAbsolutePath());
            List<String> dataFileContent = FileUtils.readContents(importFile);
            int dataSize = dataFileContent.size();
            logger.debug("dataSize====" + dataSize);
            if (dataSize > 1)
            {
                String columnListString = dataFileContent.get(0);
                String[] columnsNames = columnListString.split("\\|", -1);
                List<String> columnList = new ArrayList<String>();
                String[] columnsNamesArray = new String[columnsNames.length];
                int j = 0;
                for (String str : columnsNames)
                {
                    columnList.add(str.replace("@", ""));
                    columnsNamesArray[j++] = str.replace("@", "");
                }
                Set<String> columnsSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                columnsSet.addAll(columnList);
                String[] mandatoryFieldarr = getSystemUserImportColumnArray();
                List<String> mandatoryFields = Arrays.asList(mandatoryFieldarr);
                logger.debug("mandatoryFields ====" + mandatoryFields);
                for (String mandatoryColumn : mandatoryFields)
                {
                    if (!columnsSet.contains(mandatoryColumn))
                    {
                        throw new RuntimeException("Missing mandatory field [" + mandatoryColumn + "] for user import.");
                    }
                }
                // start import here
                dataSize = dataFileContent.size() - 1;
                int returnCode = 0;
                for (int i = 1; i < dataFileContent.size(); i++)
                {
                    String dataString = dataFileContent.get(i);
                    String[] data = dataString.split("\\|", -1);
                    logger.debug("columns====" + dataString);
                    if (columnsSet.size() != data.length)
                    {
                        logger.debug("In If");
                        LogWriterVO logWriterVO = new LogWriterVO();
                        logWriterVO.setErrorCode("999");
                        logWriterVO.setErrorMessage("Template column size does not match with template data size.");
                        logWriterVO.setColumnList(columnListString);
                        listLogWriterVO.add(logWriterVO);
                    }
                    else
                    {
                        logger.debug("In ELSE");
                        User u = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId());
                        LogWriterVO logWriterVO = UserImportUtil.getInstance().importUser(columnsNamesArray, data, u.getUserId(),
                                CompanyThreadLocal.getCompanyId());
                        listLogWriterVO.add(logWriterVO);
                        if (logWriterVO.getErrorCode().equals("0"))
                        {
                            returnCode++;
                        }
                        else if (logWriterVO.getErrorCode().equals("9999") && logWriterVO.getErrorMessage()
                                .equalsIgnoreCase(LanguageUtil.get(LocaleUtil.getDefault(), "the-screen-name-you-requested-is-already-taken")))
                        {
                            returnCode++;
                        }
                    }
                }
                moveFile(importFile, company, isDefaultTenant);
                if (returnCode != 0 && returnCode == dataSize)
                {
                    logger.debug("Data successfully imported.");
                    return new ActionResponseClass(0, returnCode + " records imported successfully.");
                }
                else
                {
                    logger.debug(returnCode + " records successfully imported and " + (dataSize - returnCode) + " records not imported sucessfully");
                    String complete_path = "";
                    try
                    {
                        complete_path = LogWriterVO.writeLogFile(listLogWriterVO);
                        logger.debug("adding errorlogs to log file, log file written at :" + complete_path);
                    }
                    catch (Exception e)
                    {
                        logger.error("cannot write file for userImport/BatchOperation");
                        logger.error(e.getMessage(), e);
                    }
                    if (returnCode == 0)
                    {
                        return new ActionResponseClass(99999, StringEscapeUtils
                                .escapeHtml(dataSize + " records are not imported. \n Please see " + complete_path + " for more detail."));
                    }
                    else
                    {
                        return new ActionResponseClass(99999, StringEscapeUtils.escapeHtml(returnCode + " records successfully imported and "
                                + (dataSize - returnCode) + " records not are imported. \n Please see " + complete_path + " for more detail."));
                    }
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
            return new ActionResponseClass(99999, "Import Failed " + e.getMessage());
        }
        catch (PortalException | IOException e)
        {
            throw new RuntimeException(e);
        }
        return new ActionResponseClass(0, " records imported successfully.");
    }


    private void moveFile(File importFile, Company company, boolean isDefaultTenant)
    {
        logger.info("Moving System User Import file to imported location !");
        try
        {
            File destination;
            if (isDefaultTenant)
            {
                destination = new File(importFile.getParent() + File.separator + "imported" + File.separator + importFile.getName());
            }
            else
            {
                String suImportPath = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator
                        + company.getCompanyId() + File.separator + "TPL" + File.separator + "imported";
                destination = new File(suImportPath + File.separator + importFile.getName());
            }
            if (!destination.getParentFile().exists())
            {
                boolean dirCreated = destination.getParentFile().mkdirs();
                if (!dirCreated)
                {
                    logger.error("Failed to create destination directory: " + destination.getParentFile().getPath());
                    return;
                }
            }
            if (isDefaultTenant)
            {
                FileUtil.move(importFile, destination);
                logger.info("Successfully moved  System User Import file to: " + destination.getPath());
            }
            else
            {
                FileUtil.copyFile(importFile, destination);
                logger.info("Successfully copied  System User Import file to: " + destination.getPath());
            }
        }
        catch (Exception e)
        {
            logger.error("Error processing  System User Import file : " + importFile.getName(), e);
        }
    }


    /**
     * Retrieves an array of strings representing the column headers for system user
     * import. This array is used to validate and map the incoming data from the import
     * file to the system user's attributes.
     *
     * @return An array of strings corresponding to the expected column headers for system
     *         user import.
     *
     * @AIGeneratedComment.
     */
    private String[] getSystemUserImportColumnArray()
    {
        try
        {
            logger.debug("Trying to get system user column");
            String columnConfig = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PipelineConfig",
                    "addSystemUserMandatoryCheck");
            String[] array = columnConfig.split(",");
            logger.debug("System user columns : " + Arrays.toString(array));
            return array;
        }
        catch (RuntimeException e)
        {
            logger.warn("Failed to get system user column");
            String columnConfig = GetterUtil.getString(PropsUtil.get("system.user.import.column"),
                    "screenname,password,rolename,firstname,lastname,email,userActive,mobile");
            String[] array = columnConfig.split(",");
            logger.debug("System user columns : " + Arrays.toString(array));
            return array;
        }
    }


    /**
     * Waits for dependent system components to become available before proceeding. This
     * method checks for the availability of critical dependencies that must be
     * operational before the system user import action can safely execute. If
     * dependencies are not met within a certain timeout, the method will return an error
     * code or throw an exception.
     *
     * @return The time in milliseconds that the method waited for dependencies to be
     *         resolved.
     * @throws InterruptedException if the thread waiting for dependencies is interrupted.
     *
     * @AIGeneratedComment.
     */
    private long waitForDependencies(Company company)
    {
        long companyId = 0;
        long groupId = 0;
        try
        {
            while (companyId == 0)
            {
                logger.info("Waiting for the company creation...");
                Thread.sleep(5000);
                companyId = getCompanyId(company.getWebId());
            }
            logger.info("Company is exist, waiting for the group creation...");
            while (groupId == 0)
            {
                logger.info("Waiting for the group creation...");
                Thread.sleep(3000);
                groupId = getGroupId(companyId);
            }
            return companyId;
        }
        catch (RuntimeException | InterruptedException e)
        {
            logger.info("Error occurred..." + e.getMessage());
            return 0L;
        }
    }


    /**
     * Retrieves the company ID for the current context. This method is typically used to
     * obtain the company ID that is associated with the current user session or
     * operational context. It is a key part of multi-tenancy support.
     *
     * @return The company ID of the current context.
     *
     * @AIGeneratedComment.
     */
    private long getCompanyId(String webId)
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(webId);
            return company.getCompanyId();
        }
        catch (PortalException e)
        {
            logger.warn("Company does not yet exist with given webId:" + webId);
            return 0;
        }
    }


    /**
     * Retrieves the group ID associated with the specified company ID. This method is
     * used to find the group ID that corresponds to a given company ID, which is
     * essential for operations that are scoped to a specific group within the company.
     *
     * @param companyId The ID of the company for which the group ID is to be retrieved.
     * @return The group ID associated with the company ID, or -1 if no matching group is
     *         found.
     *
     * @AIGeneratedComment.
     */
    private long getGroupId(long companyId)
    {
        try
        {
            Group group = GroupLocalServiceUtil.getGroup(companyId, "admin");
            return group.getGroupId();
        }
        catch (PortalException e)
        {
            logger.warn("admin does not yet exist :" + companyId);
            return 0L;
        }
    }

    private static final Log logger = LogFactoryUtil.getLog(SystemUserImportHelper.class);
}