package com.alepo.se.extension.utils;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang.StringEscapeUtils;


public class SystemUserImportHelper
{

    public ActionResponseClass importSystemUser(String fileLocation) throws Exception
    {
        logger.info("SystemUserImportHelper.importSystemUser()");
        try
        {
            List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
            // code added to fetch compulsory services
            logger.info("File Location defined in catalina.base : " + fileLocation);
            File f = new File(fileLocation);
            if (f.exists())
            {
                List<String> dataFileContent = FileUtils.readContents(f);
                int dataSize = dataFileContent.size();
                logger.info("dataSize====" + dataSize);
                if (dataSize > 1)
                {
                    String columnListString = dataFileContent.get(0);
                    String columnsNames[] = columnListString.split("\\|", -1);
                    List<String> columnList = new ArrayList<String>();
                    String columnsNamesArray[] = new String[columnsNames.length];
                    int j = 0;
                    for (String str : columnsNames)
                    {
                        columnList.add(str.replace("@", ""));
                        columnsNamesArray[j++] = str.replace("@", "");
                    }
                    Set<String> columnsSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                    columnsSet.addAll(columnList);
                    String[] mandatoryFieldarr = DelegateHandler.getInstance().getProperty("addSystemUserMandatoryCheck").split(",");
                    List<String> mandatoryFields = Arrays.asList(mandatoryFieldarr);
                    logger.info("mandatoryFields ====" + mandatoryFields);
                    for (String mandatoryColumn : mandatoryFields)
                    {
                        if (!columnsSet.contains(mandatoryColumn))
                        {
                            throw new Exception("Missing mandatory field [" + mandatoryColumn + "] for user import.");
                        }
                    }
                    // start import here
                    dataSize = dataFileContent.size() - 1;
                    int returnCode = 0;
                    for (int i = 1; i < dataFileContent.size(); i++)
                    {
                        String dataString = dataFileContent.get(i);
                        String[] data = dataString.split("\\|", -1);
                        logger.info("columns====" + dataString);
                        if (columnsSet.size() != data.length)
                        {
                            LogWriterVO logWriterVO = new LogWriterVO();
                            logWriterVO.setErrorCode("999");
                            logWriterVO.setErrorMessage("Template column size does not match with template data size.");
                            logWriterVO.setColumnList(columnListString);
                            listLogWriterVO.add(logWriterVO);
                        }
                        else
                        {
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
                    if (f.delete())
                    {
                        logger.debug("File deleted successfully");
                    }
                    else
                    {
                        logger.debug("File deletion failed. Please delete manually.");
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
                            logger.info("adding errorlogs to log file, log file written at :" + complete_path);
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
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
            return new ActionResponseClass(99999, "Import Failed " + e.getMessage());
        }
        return new ActionResponseClass(99999, "Unknown Error");
    }

    private static final Log logger = LogFactoryUtil.getLog(SystemUserImportHelper.class);
}
