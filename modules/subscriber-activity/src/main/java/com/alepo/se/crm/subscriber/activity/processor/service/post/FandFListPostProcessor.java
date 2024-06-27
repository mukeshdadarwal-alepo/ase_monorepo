package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Handles post-processing of 'Friends and Family' list requests.
 *
 * This class extends RequestProcessorAbstract to provide specific post-processing logic
 * for 'Friends and Family' list operations, such as formatting the response and handling
 * any post-request actions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FandFListPostProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FandFListPostProcessor. Initializes a new instance of the
     * post-processor for 'Friends and Family' list operations. It may throw an
     * AlepoCustomException if initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an issue with initializing the
     *             post-processor.
     *
     * @AIGeneratedComment.
     */
    public FandFListPostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for 'Friends and Family' list operations. This
     * method is the entry point for handling requests and will typically invoke other
     * private methods to perform specific tasks such as fetching the service list.
     *
     * @param ctx The context of the current request, holding all necessary data to
     *            process the request.
     * @return A DelegateResponse with the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getFandFListServices(ctx);
    }


    /**
     * Retrieves the list of 'Friends and Family' services based on the provided context.
     * This private method is used internally to abstract the logic of fetching and
     * processing the list of services from the main request processing flow.
     *
     * @param ctx The context containing necessary information to fetch the services.
     * @return A DelegateResponse containing the list of services and relevant processing
     *         information.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getFandFListServices(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> parameterMap = new HashMap<String, String>();
                    Map<String, String> tempMap = maps[i];
                    String msisdnColumn = tempMap.get("msisdnColumn");
                    String serviceTxnIndex = tempMap.get("ServiceTransactionIndex");
                    ServicesTransactions serviceTxn = ServicesTransactionsLocalServiceUtil
                            .getServicesTransactions(GetterUtil.getLong(serviceTxnIndex));
                    String plpMember = (String) UIHelper.invokeMethod(serviceTxn, msisdnColumn, true);
                    parameterMap.put("msisdn", plpMember);
                    parameterMap.put("ServiceTransactionIndex", serviceTxnIndex);
                    parameterMap.put("serviceName", tempMap.get("serviceName"));
                    parameterMap.put("serviceOptionName", tempMap.get("serviceOptionName"));
                    parameterMap.put("setupFees", tempMap.get("setupFees"));
                    parameterMap.put("validitydays", tempMap.get("validitydays"));
                    parameterMap.put("serviceIndex", tempMap.get("serviceIndex"));
                    parameterMap.put("totalfee", tempMap.get("totalfee"));
                    parameterMap.put("description", tempMap.get("description"));
                    parameterMap.put("enableWebCancel", tempMap.get("enableWebCancel"));
                    mapObj.add(parameterMap);
                }
                response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred .." + e.getMessage());
            logger_.trace(e);
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred .." + e.getMessage());
            logger_.trace(e);
        }
        return response;
    }
}
