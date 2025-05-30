package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ValidateContractProcessor class extends the RequestProcessorAbstract to provide
 * contract validation logic specific to the application's requirements.
 *
 * This class is responsible for implementing the abstract methods defined in
 * RequestProcessorAbstract and providing the concrete logic for validating contracts as
 * part of the request processing lifecycle.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateContractProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(ValidateContractProcessor.class);


    /**
     * Default constructor for ValidateContractProcessor. Initializes the processor with
     * default settings. This may involve setting up default validation rules or
     * configurations.
     *
     * @throws Exception If there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ValidateContractProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a new ValidateContractProcessor with the specified configuration
     * parameter. This constructor initializes the processor with the necessary
     * configuration to perform validation.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateContractProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and provides a delegate response. This method
     * handles the specifics of processing a request within the context provided. It is
     * expected to be implemented by subclasses to provide the appropriate business logic.
     *
     * @param ctx The context of the delegate request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        logger_.info("contract response primarykey.... " + ctx.getStringValue("primaryKey"));
        String contractIndex = ctx.getStringValue("primaryKey");
        String query = "select count(*) from users where  companyId=${CompanyId} and contractIndex=" + contractIndex;
        String planQuery = "select count(*) from plancontractmapping where companyId=${CompanyId} and contractIndex=" + contractIndex;
        String sqlQuery = SqlQueriesUtil.getInstance().getQuery(query);
        try
        {
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(sqlQuery, 1);
            if (NumberUtils.toInt(obj.get(0).toString()) > 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_DELETE_CONTRACT);
                return response;
            }
            String planQueries = SqlQueriesUtil.getInstance().getQuery(planQuery);
            List<Object> plansMapping = CustomQueryLocalServiceUtil.queryResultSet(planQueries, 1);
            if (NumberUtils.toInt(plansMapping.get(0).toString()) > 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_DELETE_CONTRACT);
                return response;
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            logger_.info("contract response primarykey object.... " + obj.get(0).toString());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_EXECUTE_QUERY);
        }
        return response;
    }
}
