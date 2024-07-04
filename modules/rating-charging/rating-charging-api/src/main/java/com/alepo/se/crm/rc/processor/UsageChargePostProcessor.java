package com.alepo.se.crm.rc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.utils.BankTypesHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the post-processing of usage charge requests.
 *
 * This class extends the RequestProcessor and is responsible for performing additional
 * operations on usage charge data after the initial processing is complete.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UsageChargePostProcessor extends RequestProcessor
{

    /**
     * Constructs a new UsageChargePostProcessor and initializes any necessary resources.
     * It may throw an exception if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the post processor's
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public UsageChargePostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by extracting usage charge information from the
     * delegate context. This method orchestrates the retrieval and processing of usage
     * charges.
     *
     * @param ctx The delegate context containing the request data to be processed.
     * @return A DelegateResponse with the result of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getUsageChargeList(ctx);
    }


    /**
     * Retrieves a list of usage charges based on the provided delegate context. The
     * method processes the context to extract relevant usage charge data.
     *
     * @param ctx The delegate context containing information for usage charge retrieval.
     * @return A DelegateResponse containing the list of usage charges.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getUsageChargeList(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                /**
                 * Creates a new ArrayList to store maps of parameters related to multiple
                 * usage charges.
                 *
                 * @AIGeneratedComment.
                 */
                List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                for (int i = 0; i < maps.length; i++)
                {
                    /**
                     * Initializes a new HashMap to hold parameters for the usage charge
                     * processing.
                     *
                     * @AIGeneratedComment.
                     */
                    Map<String, String> parameterMap = new HashMap<String, String>();
                    Map<String, String> tempMap = maps[i];
                    parameterMap.put("ipaddress", tempMap.get("ipaddress"));
                    parameterMap.put("callTimeduration", tempMap.get("callTimeduration"));
                    parameterMap.put("timeCharged", tempMap.get("timeCharged"));
                    parameterMap.put("kbCharged", tempMap.get("kbCharged"));
                    parameterMap.put("callingTo", tempMap.get("callingTo"));
                    parameterMap.put("callCharge", tempMap.get("callCharge"));
                    parameterMap.put("BTSID", tempMap.get("BTSID"));
                    parameterMap.put("callingFrom", tempMap.get("callingFrom"));
                    parameterMap.put("callTimeTo", tempMap.get("callTimeTo"));
                    String chargeTotal = BankTypesHelper.getInstance().convertBanksDedcuted(tempMap.get("chargeTotal"));
                    parameterMap.put("chargeTotal", chargeTotal);
                    parameterMap.put("callDate", tempMap.get("callDate"));
                    parameterMap.put("alepoEdrId", tempMap.get("alepoEdrId"));
                    parameterMap.put("usageSectionCode", tempMap.get("usageSectionCode"));
                    mapObj.add(parameterMap);
                }
                response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error occurred .." + e);
        }
        return response;
    }
}