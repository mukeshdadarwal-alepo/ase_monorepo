package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
@Component(service = RequestProcessorAbstract.class)
public class ImportJSONProcessor extends RequestProcessorAbstract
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