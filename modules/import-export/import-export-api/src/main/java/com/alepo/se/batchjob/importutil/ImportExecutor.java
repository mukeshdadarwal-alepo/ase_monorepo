/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The class ImportExecutor runs the executor in order to perform data import.
 */
public class ImportExecutor implements Runnable
{

    /** The import data_. */
    private final String[] importData_;
    /** The command_. */
    private final String command_;
    /** The import processor_. */
    private final ImportFileProcessor importProcessor_;
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(ImportExecutor.class);
    //
    UserThreadObject userThreadObject;
    private static final String DEFAULT_API_VERSION = "12.0";


    /**
     * Instantiates a new import executor.
     *
     * @param columns the columns
     * @param command the command
     * @param importFileProcessor the import file processor
     * @param userThreadObject the company id
     * @throws Exception the exception
     */
    public ImportExecutor(String[] columns, String command, ImportFileProcessor importFileProcessor, UserThreadObject userThreadObject)
            throws Exception
    {
        importData_ = columns.clone();
        command_ = command;
        importProcessor_ = importFileProcessor;
        this.userThreadObject = userThreadObject;
    };


    /**
     * Creates the import executor.
     *
     * @param columns the columns
     * @param command the command
     * @param importFileProcessor the import file processor
     * @param companyId the company id
     * @return the import executor
     * @throws Exception the exception
     */
    public static ImportExecutor createExcecutor(String[] columns, String command, ImportFileProcessor importFileProcessor,
            UserThreadObject userThreadObject) throws Exception
    {
        return new ImportExecutor(columns, command, importFileProcessor, userThreadObject);
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(userThreadObject.getUser().getCompanyId());
            UserObjectThreadLocal.setObject(userThreadObject);
            String IsOperationLimitNotConsider =  GetterUtil.getString(ConfUtil.get("SkipLimitRestrictionForBatchImport"), "true");
            DelegateContext ctx = new DelegateContext(StringPoolExt.SOURCE_IMPORT);
            ctx.setOperationCode(command_);
            // Sets the context value to indicate that the import operation is in progress.
            ctx.setValue("isImport", true);
            List<String> importHeader = importProcessor_.getImportHeader();
            for (int index = 0; index < importData_.length; index++)
            {
                String value = importData_[index];
                if (value.equals(StringPoolExt.NULL)) {
                    value = "";
                } else {
                    value = value.trim();
                }
                // call Method
                ctx = prepareContext(importHeader, value, ctx, index);
            }
            if (!ctx.containsKey("apiversion")) {
                ctx.setValue("apiversion", DEFAULT_API_VERSION);
            }
            if(IsOperationLimitNotConsider.equals("true")){
                ctx.setValue("skipOperationLimitCheck",true);
            }    
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            if (response.isSucceeded())
            {
                importProcessor_.logSuccess(importData_);
            }
            else
            {
                importProcessor_.logFailure(response.getStatusCode(), response.getStatusMessage(), importData_);
            }
        }
        catch (Exception e)
        {
            logger.error(e);
            importProcessor_.logFailure(-9999, e.getMessage(), importData_);
        }
    }


    /**
     * Sets the context according to import header.
     *
     * @param importHeader the import header
     * @param value the value
     * @param ctx the ctx
     * @param index the index
     * @return DelegateContext
     */
    private DelegateContext prepareContext(List<String> importHeader, String value, DelegateContext ctx, int index)
    {
        String serviceName = "";
        if (((String) importHeader.get(index)).equals("service_option"))
        {
            String[] array = value.split(",");
            for (String str : array)
            {
                String[] tempArray = str.split("=");
                serviceName = tempArray[0].trim();
                ctx.setValue("service_" + tempArray[0].trim(), tempArray[1].trim());
            }
        }
        else if (((String) importHeader.get(index)).equals("identifier"))
        {
            ctx.setValue(serviceName + "_identifier", value);
        }
        else if (((String) importHeader.get(index)).equals("service_parameters"))
        {
            String[] array = value.split("#");
            for (String str : array)
            {
                String[] tempArray = str.split("\\^");
                ctx.setValue(tempArray[0].trim() + "_parameters", tempArray[1].trim());
            }
        }
        else
        {
            ctx.setValue((String) importHeader.get(index), value);
        }
        return ctx;
    }
}
