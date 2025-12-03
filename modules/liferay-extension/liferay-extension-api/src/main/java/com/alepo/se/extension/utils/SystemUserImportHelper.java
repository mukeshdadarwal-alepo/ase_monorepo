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
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
    public ActionResponseClass importSystemUser(String fileLocation)
    {
        logger.info("SystemUserImportHelper.importSystemUser()");
        try
        {
            List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
            // code added to fetch compulsory services
            logger.debug("File Location defined in catalina.base : " + fileLocation);
            File f = new File(fileLocation);
            File importedFile = new File(f.getParentFile() + File.separator + "imported" + File.separator + f.getName());
            boolean isCreated = importedFile.getParentFile().mkdirs();
            if (!isCreated)
            {
                logger.warn("Imported directory is not present , it will create" + importedFile.getParentFile().getAbsolutePath());
            }
            if (f.exists())
            {
                List<String> dataFileContent = FileUtils.readContents(f);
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
                    if (FileUtil.move(f, importedFile))
                    {
                        logger.debug("File moved successfully");
                    }
                    if (returnCode != 0 && returnCode == dataSize)
                    {
                        logger.debug("Data successfully imported.");
                        return new ActionResponseClass(0, returnCode + " records imported successfully.");
                    }
                    else
                    {
                        logger.debug(
                                returnCode + " records successfully imported and " + (dataSize - returnCode) + " records not imported sucessfully");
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
            else
            {
                logger.debug("System user import file is not present.");
                return new ActionResponseClass(99999, "Nothing to import");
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
        return new ActionResponseClass(99999, "Unknown Error");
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

    private static final Log logger = LogFactoryUtil.getLog(SystemUserImportHelper.class);
}
