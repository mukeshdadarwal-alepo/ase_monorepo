package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.batchjob.importutil.StatusReporter;
import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Iterator;

import org.json.JSONObject;


/**
 * The ImportExecutorAPI class is designed to handle the import of data into the system.
 * It implements the Runnable interface, allowing instances of this class to be executed
 * by a thread. The class is responsible for processing the import data, executing
 * commands, and managing the import operation within the context of a specified company.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ImportExecutorAPI implements Runnable
{

    private final String command_;
    private final Log logger = LogFactoryUtil.getLog(this.getClass().getName());
    private final long companyId;
    private StatusReporter statusReporter_;
    BatchImportData importDataObject;
    JSONObject importData;


    /**
     * Constructs a new ImportExecutorAPI instance, initializing it with the necessary
     * context for performing a data import operation. This includes the import data to be
     * processed, the command to execute, the company identifier, and a data object for
     * batch import operations.
     *
     * @param importData The JSON data that needs to be imported.
     * @param command_ The command that dictates how the import should be processed.
     * @param companyId The identifier of the company for which data is being imported.
     * @param importDataObject The object that facilitates batch import operations.
     *
     * @AIGeneratedComment.
     */
    public ImportExecutorAPI(JSONObject importData, String command_, long companyId, BatchImportData importDataObject)
    {
        super();
        this.importData = importData;
        this.command_ = command_;
        this.companyId = companyId;
        this.importDataObject = importDataObject;
    }


    /**
     * Gets the command string that was used to initiate the import operation. This
     * command may contain specific instructions or flags that alter the behavior of the
     * import process. It is an integral part of the execution context.
     *
     * @return The command string associated with the current import operation.
     *
     * @AIGeneratedComment.
     */
    public String getCommand_()
    {
        return command_;
    }


    /**
     * Provides access to the logger instance used by the ImportExecutorAPI. The logger is
     * used to record the progress and any issues encountered during the data import
     * process. It facilitates debugging and audit trails.
     *
     * @return The Log instance used for logging import operation activities.
     *
     * @AIGeneratedComment.
     */
    public Log getLogger()
    {
        return logger;
    }


    /**
     * Retrieves the company identifier associated with the current import operation. This
     * identifier is used to segregate data and ensure that the import process is scoped
     * to a specific company within the system.
     *
     * @return The company ID associated with this import operation.
     *
     * @AIGeneratedComment.
     */
    public long getCompanyId()
    {
        return companyId;
    }


    /**
     * The run method is the entry point of execution for the ImportExecutorAPI when run
     * as a thread. It encapsulates the primary business logic for importing data,
     * handling exceptions, and ensuring data consistency. This method should be invoked
     * when the ImportExecutorAPI is scheduled to execute its import operation in a
     * separate thread.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        String[] logArray = new String[1];
        try
        {
            statusReporter_ = new StatusReporter(importDataObject);
            CompanyThreadLocal.setCompanyId(companyId);
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode(command_);
            Iterator iterator = importData.keys();
            while (iterator.hasNext())
            {
                String key = String.valueOf(iterator.next());
                ctx.setValue(key, importData.get(key));
            }
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.info("Response:" + response);
            logArray = new String[]{importData.toString()};
            if (response.getStatusCode() == 0)
            {
                statusReporter_.logSuccess(logArray);
            }
            else
            {
                statusReporter_.logFailure(response.getStatusCode(), response.getStatusMessage(), logArray);
            }
        }
        catch (RuntimeException e)
        {
            logger.error(e);
            statusReporter_.logFailure(-9999, e.getMessage(), logArray);
        }
    }
}