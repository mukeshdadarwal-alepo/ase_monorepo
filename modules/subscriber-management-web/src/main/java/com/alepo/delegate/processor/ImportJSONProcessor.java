package com.alepo.delegate.processor;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberManagementErrorKeys;
import com.liferay.portal.security.auth.UserObjectThreadLocal;


public class ImportJSONProcessor extends RequestProcessor
{

    Map<String, String> workingMap = new HashMap<>();

    public ImportJSONProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        long companyId = UserObjectThreadLocal.getObject().getUser().getCompanyId();
        DelegateResponse response = new DelegateResponse();
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        try
        {
            APIImportHelper importHelper = new APIImportHelper(ctx, companyId);
            executorService.execute(importHelper);
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_REQUEST_INITIATED);
            response.setValue("batchImportLogsIndex", ctx.getStringValue("batchImportLogsIndex"));
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            response.setStatus(e);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED);
        }
        return response;
    }


    /**
     * Returns the import header.
     *
     * @return the import header
     */
    public Map<String, String> getImportData()
    {
        return workingMap;
    }
}
