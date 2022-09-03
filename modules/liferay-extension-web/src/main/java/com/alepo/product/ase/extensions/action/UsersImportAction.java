/*
 * Alepo Copyright
 */
package com.alepo.product.ase.extensions.action;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringEscapeUtils;

import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.extension.utils.UserImportUtil;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;


// TODO: Auto-generated Javadoc
/**
 * The class UsersImportAction is used to perform a user import data operation. 
 */
public class UsersImportAction extends GenericPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(UsersImportAction.class);


    /**
     * Processes the specific action request.
     *
     * @param req the req
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    /* (non-Javadoc)
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest, javax.portlet.PortletURL, java.lang.Class)
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
        try
        {
            ThemeDisplay themeDisplay = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
            String downloadRequest = themeDisplay.getURLPortal() + "/servlet/DownloadServlet?";
            String fileLocation = System.getProperty("catalina.base") + "/conf/ase/TPL/systemusers_ext.properties";
            logger.info("File Location defined in catalina.base : " + fileLocation);
            File f = new File(fileLocation);
            //FileUtils.remoteFileUpload(req, f, "dataFile");
            if (f.exists())
            {
            List<String> dataFileContent = FileUtils.readContents(f);
            int dataSize = dataFileContent.size();
            logger.info("dataSize====" + dataSize);
            if (dataSize > 1)
            {
                String columnListString = dataFileContent.get(0);
                String columnsNames[] = columnListString.split("\\|", -1);
                String columnsNamesArray[] = new String[columnsNames.length];
                List<String> columnList = new ArrayList<String>();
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
                int totalRecords = dataFileContent.size() - 1;
                int importCount = 0;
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
                            importCount++;
                        }
                    }
                }
                if (importCount != 0 && totalRecords == importCount)
                {
                    logger.debug("Data successfully imported.");
                    if (f.delete())
                    {
                        logger.debug("File deleted successfully");
                    }
                    else
                    {
                        logger.debug("File deletion failed. Please delete manually.");
                    }
                    return new ActionResponseClass(0, importCount + " records imported successfully.");
                }
                else
                {
                    logger.debug(importCount + " records successfully imported and " + (totalRecords - importCount)
                            + " records not imported sucessfully");
                    logger.info("adding errorlogs to log file");
                    String complete_path = "";
                    try
                    {
                        complete_path = LogWriterVO.writeLogFile(listLogWriterVO);
                    }
                    catch (Exception e)
                    {
                        logger.error("cannot write file for user import batch operation");
                        logger.error(e.getMessage(), e);
                    }
                    complete_path = " <a target='_blank' href='" + downloadRequest + complete_path.replace("\\", "//") + "'>" + "See Logs</a> ";
                    if (importCount == 0)
                    {
                        return new ActionResponseClass(99999, StringEscapeUtils.escapeHtml(totalRecords + " records are not imported. \n Please see "
                                + complete_path + " for more detail."));
                    }
                    else
                    {
                        return new ActionResponseClass(99999, StringEscapeUtils.escapeHtml(importCount + " records successfully imported and "
                                + (totalRecords - importCount) + " records not are imported. \n Please see " + complete_path + " for more detail."));
                    }
                }
            }
            else
            {
                return new ActionResponseClass(99999, "Nothing to import");
            }
        }
        else
        {
            logger.debug("System user import file is not present.");
            return new ActionResponseClass(99999, "System user import file is not present.");
        }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage(), e);
            return new ActionResponseClass(99999, "Import Failed " + e.getMessage());
        }
    }    
}
