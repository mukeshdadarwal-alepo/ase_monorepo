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


@Component(service = RequestProcessorAbstract.class)
public class FandFListPostProcessor extends RequestProcessorAbstract
{

    public FandFListPostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getFandFListServices(ctx);
    }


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
