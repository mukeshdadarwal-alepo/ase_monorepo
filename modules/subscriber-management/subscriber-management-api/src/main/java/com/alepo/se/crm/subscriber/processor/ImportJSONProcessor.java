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


/**
 * The ImportJSONProcessor class extends the RequestProcessorAbstract to provide specific
 * functionality for processing JSON import requests. It is responsible for parsing JSON
 * data, validating its content, and converting it into a suitable format for internal
 * processing or storage. This class plays a crucial role in the data import workflow by
 * ensuring data integrity and proper handling of JSON structures.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ImportJSONProcessor extends RequestProcessorAbstract
{

    Map<String, String> workingMap = new HashMap<>();


    /**
     * Constructor for ImportJSONProcessor. Initializes the processor for handling JSON
     * import operations. This may involve setting up resources, validating initial state,
     * or pre-fetching configuration data. The constructor ensures that the processor is
     * ready to handle import requests.
     *
     * @throws AlepoCustomException If initialization fails due to configuration errors or
     *             other issues.
     *
     * @AIGeneratedComment.
     */
    public ImportJSONProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes an incoming request encapsulated within a DelegateContext object. This
     * method acts as a central point for handling requests and may involve parsing JSON,
     * validating data, and preparing responses. The business logic for processing the
     * request is encapsulated within this method.
     *
     * @param ctx The DelegateContext containing request information and necessary context
     *            for processing.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     * @throws AlepoCustomException If an error occurs during request processing.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves a map containing the import data from a JSON source. The keys represent
     * the unique identifiers, while the values are the corresponding data in String
     * format. This method is used to extract data after parsing a JSON structure into a
     * more manageable format for further processing.
     *
     * @return A Map with keys as String representing unique identifiers and values as
     *         String containing the data.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getImportData()
    {
        return workingMap;
    }
}