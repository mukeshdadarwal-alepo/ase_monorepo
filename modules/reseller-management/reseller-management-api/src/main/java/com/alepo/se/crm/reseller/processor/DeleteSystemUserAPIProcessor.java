package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class DeleteSystemUserAPIProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(DeleteSystemUserAPIProcessor.class);
    private static final String SYSTEM_USER_ID = "systemUserId";
    private static final String SYSTEM_USER_EMAIL = "systemUserEmail";
    private final String GET_USER_ID_QUERY = "affiliatedetails.screenname";


    public DeleteSystemUserAPIProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return deleteSystemUser(ctx);
    }


    @SuppressWarnings("unchecked")
    private DelegateResponse deleteSystemUser(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        String userId = "";
        String query = "";
        if (!ctx.containsKey(SYSTEM_USER_ID) && !(ctx.containsKey(SYSTEM_USER_EMAIL)))
        {
            logger_.debug("Parameter " + SYSTEM_USER_ID + " or " + SYSTEM_USER_EMAIL + " missing");
            response.setStatusKey(operation, ResellerErrorCode.KEY_MANDATORY_PARAMETER_ID_OR_EMAIL_MISSING);
            return response;
        }
        else if (ctx.containsKey(SYSTEM_USER_ID) && ctx.containsKey(SYSTEM_USER_EMAIL))
        {
            logger_.debug("Please pass only one of the " + SYSTEM_USER_ID + " or " + SYSTEM_USER_EMAIL);
            response.setStatusKey(operation, ResellerErrorCode.KEY_EXTRA_PARAMETER_ID_OR_EMAIL_PASSED);
            return response;
        }
        else if (ctx.containsKey(SYSTEM_USER_ID))
        {
            query = SqlQueriesUtil.getInstance().getQuery(GET_USER_ID_QUERY);
            query = query.replace("WHERE_CLAUSE", "screenName='" + ctx.getValue(SYSTEM_USER_ID) + "'");
        }
        else if (ctx.containsKey(SYSTEM_USER_EMAIL))
        {
            query = SqlQueriesUtil.getInstance().getQuery(GET_USER_ID_QUERY);
            query = query.replace("WHERE_CLAUSE", "emailAddress='" + ctx.getValue(SYSTEM_USER_EMAIL) + "'");
        }
        try
        {
            List<Object> id = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            userId = String.valueOf(id.get(0));
            logger.info("Deleting system user for the user id " + userId);
            SystemUserExtendedLocalServiceUtil.deleteSystemUserExtended(Long.valueOf(userId));
            UserLocalServiceUtil.deleteUser(Long.valueOf(userId));
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_DELETING_SYSTEM_USER);
            logger.error("Error occurred in deleting system user: " + e.getMessage());
        }
        return response;
    }
}
