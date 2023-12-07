package com.alepo.delegate.processor;

import java.util.List;

import org.apache.commons.lang.math.NumberUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class ValidateContractProcessor extends RequestProcessor
{

    private static Log logger_ = LogFactoryUtil.getLog(ValidateContractProcessor.class);

    public ValidateContractProcessor() throws Exception
    {
        super(null, false);
    }


    public ValidateContractProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        logger_.info("contract response primarykey.... " + ctx.getStringValue("primaryKey"));
        String contractIndex = ctx.getStringValue("primaryKey");
        String query = "select count(*) from users where contractIndex=" + contractIndex;
        String planQuery = "select count(*) from plancontractmapping where contractIndex=" + contractIndex;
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
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_EXECUTE_QUERY);
            e.printStackTrace();
        }
        return response;
    }
}
