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
 * The ImportExecutor class is responsible for executing import tasks. It implements the
 * Runnable interface, allowing instances of this class to be executed by a thread. The
 * class handles the logic of importing data from files and applying business rules during
 * the import.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ImportExecutor implements Runnable
{

    private final String[] importData_;
    private final String command_;
    private final ImportFileProcessor importProcessor_;
    private static Log logger = LogFactoryUtil.getLog(ImportExecutor.class);
    //
    UserThreadObject userThreadObject;
    private static final String DEFAULT_API_VERSION = "12.0";


    /**
     * Constructor for ImportExecutor. Initializes the executor with the given parameters
     * necessary for the import operation.
     *
     * @param columns The columns to be used during the import process.
     * @param command The command that dictates the import operation.
     * @param importFileProcessor The processor responsible for handling the import file.
     * @param userThreadObject An object containing user and thread information.
     *
     * @AIGeneratedComment.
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
     * Factory method to create an instance of ImportExecutor. It sets up the executor
     * with the necessary parameters to process the import.
     *
     * @param columns The columns to be used during the import process.
     * @param command The command that dictates how the import should be handled.
     * @param importFileProcessor The processor responsible for handling the import file.
     * @param userThreadObject An object containing user and thread information.
     * @return An instance of ImportExecutor configured with the provided parameters.
     * @throws Exception if there is an error during the creation of the executor.
     *
     * @AIGeneratedComment.
     */
    public static ImportExecutor createExcecutor(String[] columns, String command, ImportFileProcessor importFileProcessor,
            UserThreadObject userThreadObject) throws Exception
    {
        return new ImportExecutor(columns, command, importFileProcessor, userThreadObject);
    }


    /**
     * Triggers the execution of the import process. This method is the entry point when
     * the executor is run as a thread. It usually involves reading data, processing it,
     * and handling the import logic.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(userThreadObject.getUser().getCompanyId());
            UserObjectThreadLocal.setObject(userThreadObject);
            String IsOperationLimitNotConsider = GetterUtil.getString(ConfUtil.get("SkipLimitRestrictionForBatchImport"), "true");
            DelegateContext ctx = new DelegateContext(StringPoolExt.SOURCE_IMPORT);
            ctx.setOperationCode(command_);
            // Sets the context value to indicate that the import operation is in
            // progress.
            ctx.setValue("isImport", true);
            List<String> importHeader = importProcessor_.getImportHeader();
            for (int index = 0; index < importData_.length; index++)
            {
                String value = importData_[index];
                if (value.equals(StringPoolExt.NULL))
                {
                    value = "";
                }
                else
                {
                    value = value.trim();
                }
                // call Method
                ctx = prepareContext(importHeader, value, ctx, index);
            }
            if (!ctx.containsKey("apiversion"))
            {
                ctx.setValue("apiversion", DEFAULT_API_VERSION);
            }
            if (IsOperationLimitNotConsider.equals("true"))
            {
                ctx.setValue("skipOperationLimitCheck", true);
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
     * Prepares the context for delegate execution by setting up the necessary attributes.
     * It processes the import headers and the current value to update the context at the
     * given index.
     *
     * @param importHeader The list of import headers to be processed.
     * @param value The current value to be set in the context.
     * @param ctx The existing delegate context to be updated.
     * @param index The index at which the context should be updated.
     * @return The updated delegate context.
     *
     * @AIGeneratedComment.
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
