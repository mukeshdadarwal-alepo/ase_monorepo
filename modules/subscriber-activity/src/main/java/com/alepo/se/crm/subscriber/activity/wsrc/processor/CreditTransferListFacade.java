package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The CreditTransferListFacade class provides a facade pattern for simplifying the
 * interface when accessing credit transfer list functionalities.
 *
 * This class acts as an intermediary between the client code and the underlying systems
 * managing credit transfers, providing a simplified and unified interface.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CreditTransferListFacade
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private final static String ROWMAP = "rowMap";


    /**
     * Retrieves a list of credit transfer histories from the delegate context. This
     * method uses the context information to fetch and return the transfer history list
     * encapsulated in a DelegateResponse object.
     *
     * @param ctx The delegate context containing necessary information to retrieve the
     *            transfer history.
     * @return A DelegateResponse object containing the list of credit transfer histories.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse getTransferHistoryList(DelegateContext ctx)
    {
        BankInstanceListFacade facade = new BankInstanceListFacade();
        DelegateResponse response = DelegateResponse.createResponse();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        if (ctx.containsKey(ROWMAP))
        {
            Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue(ROWMAP);
            for (int i = 0; i < maps.length; i++)
            {
                Map<String, String> dataAllowance = new HashMap<String, String>();
                dataAllowance.put("balance", maps[i].get("dataAllowance"));
                Map<String, String> transferFee = new HashMap<String, String>();
                transferFee.put("balance", maps[i].get("transferFee"));
                Map<String, String> parameterMap = facade.createParameterMap();
                String bankName = facade.getBankName(maps[i]);
                String category = facade.getCategory(maps[i]);
                parameterMap.put("bankName", bankName);
                parameterMap.put("balance", facade.getConvertedBalance(maps[i], category));
                parameterMap.put("dataAllowance", facade.getConvertedBalance(dataAllowance, "0"));
                parameterMap.put("transferFee", String.valueOf(GetterUtil.getDouble(transferFee.get("balance"))));
                parameterMap.put("transactionDate", maps[i].get("transactionDate"));
                parameterMap.put("userID", maps[i].get("userID"));
                parameterMap.put("record", maps[i].get("record"));
                parameterMap.put("comments", maps[i].get("comments"));
                parameterMap.put("gifterSubscriptionIdentifier", maps[i].get("gifterSubscriptionIdentifier"));
                parameterMap.put("gifteeSubscriptionIdentifier", maps[i].get("gifteeSubscriptionIdentifier"));
                parameterMap.put("remark", maps[i].get("remark"));
                mapObj.add(parameterMap);
            }
        }
        response.setValue(ROWMAP, mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        logger_.debug("END CreditTransferList process request.");
        return response;
    }
}
