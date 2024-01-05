package com.alepo.se.crm.subscriber.processor;

import java.util.Iterator;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.product.importutil.ImportExecutor;
import com.alepo.product.importutil.StatusReporter;
import com.alepo.product.importutil.vo.BatchImportData;
import com.liferay.portal.security.auth.CompanyThreadLocal;


public class ImportExecutorAPI implements Runnable
{

    /** The command_. */
    private final String command_;
    /** The logger. */
    private final Logger logger = Logger.getLogger(ImportExecutor.class);
    /** The company id. */
    private final long companyId;
    /** The status reporter_. */
    private StatusReporter statusReporter_;
    BatchImportData importDataObject;
    JSONObject importData;

    public ImportExecutorAPI(JSONObject importData, String command_, long companyId, BatchImportData importDataObject)
    {
        super();
        this.importData = importData;
        this.command_ = command_;
        this.companyId = companyId;
        this.importDataObject = importDataObject;
    }


    public String getCommand_()
    {
        return command_;
    }


    public Logger getLogger()
    {
        return logger;
    }


    public long getCompanyId()
    {
        return companyId;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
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
        catch (RuntimeException | JSONException e)
        {
            logger.error(e);
            statusReporter_.logFailure(-9999, e.getMessage(), logArray);
        }
    }
}