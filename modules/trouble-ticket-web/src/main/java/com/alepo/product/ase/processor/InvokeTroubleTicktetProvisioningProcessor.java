package com.alepo.product.ase.processor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.BasicErrorCodes;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.TroubleTicketErrorKeys;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.pc.model.ServicesTransactions;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;
public class InvokeTroubleTicktetProvisioningProcessor extends RequestProcessor
{
    private String configurationString = StringPool.BLANK;
    public InvokeTroubleTicktetProvisioningProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        this.configurationString = configurationParam;
    }
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            JSONObject ConfigurationObj = (JSONObject) new JSONObject(configurationString);
            String[] arrayOfSubCategory = ConfigurationObj.getString("subCategory").split(",");
            List<String> listOfSubCategory = Arrays.asList(arrayOfSubCategory);
            Long troubleTicketIndex = GetterUtil.getLong(ctx.getStringValue("troubleTicketIndex")) != 0l
                    ? GetterUtil.getLong(ctx.getStringValue("troubleTicketIndex"))
                    : GetterUtil.getLong(ctx.getStringValue("primaryKey"));
            TroubleTickets troubleTicketObj = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicketIndex);
            String subCategoryName = TroubleTicketSubcategoryLocalServiceUtil
                    .getTroubleTicketSubcategory(GetterUtil.getLong(ctx.getStringValue("ttSubCategoryIndex"))).getTtSubcategoryName();
            if (listOfSubCategory.contains(subCategoryName))
            {
                Map<String, String> provisionConfMap = ConfUtil.getInstance().getKeyValues("Provision", "");
                String provisionLocation = provisionConfMap.get("ProvisionExecPath");
                String command = provisionLocation + "/" + ConfigurationObj.getString("file");
                long userIndex = 0l;
                Map<String, Object> inputParamterMap = (Map<String, Object>) ctx.getKeyparamMap();
                if (inputParamterMap == null)
                {
                    inputParamterMap = new ConcurrentHashMap<String, Object>();
                }
                command = command + " TROUBLETICKETINDEX=" + troubleTicketIndex;
                command = command + " TTSUBCATEGORYINDEX=" + ctx.getStringValue("ttSubCategoryIndex");
                if (troubleTicketObj.getRaisedFor().equals("Customer"))
                {
                    command = command + " RAISEDFOR=" + troubleTicketObj.getRaisedFor();
                    userIndex = troubleTicketObj.getSubscriberIndex();
                    command = command + " USERINDEX=" + troubleTicketObj.getSubscriberIndex();
                }
                else if (troubleTicketObj.getRaisedFor().equals("Affiliate"))
                {
                    command = command + " RAISEDFOR=" + troubleTicketObj.getRaisedFor();
                    command = command + " AFFILIATEINDEX=" + troubleTicketObj.getAffiliateIndex();
                    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(troubleTicketObj.getAffiliateIndex());
                    String userId = affiliate.getAffiliateName();
                    userIndex = SubscriberLocalServiceUtil.getSubscriber(userId).getSubscriberIndex();
                }
                inputParamterMap.put("operationCommand", ctx.getOperationCode());
                String columnName = ConfigurationObj.getString("commandName");
                String commandName = ConfigurationObj.getString("commandName");
                if (userIndex != 0)
                {
                    //TODO:provisioning handling
                    /*
                     * List<ServicesTransactions> servicesTransactions =
                     * ServicesTransactionsLocalServiceUtil
                     * .getServiceTransactionsBySubscriberIndex(userIndex); long
                     * serviceTransactionIndex =
                     * servicesTransactions.get(0).getServiceTransactionIndex();
                     * ProvisioningTargets provisioningTarget =
                     * ProvisioningTargetsLocalServiceUtil
                     * .getProvisioningTargets(ConfigurationObj.getString("externalSystem"
                     * )); ProvisioningLocalThreadObject.getThreadObject().queueCommand(
                     * userIndex, command, columnName, commandName,
                     * serviceTransactionIndex, inputParamterMap, ctx.getOperationCode(),
                     * provisioningTarget, null);
                     */}
                else
                {
                    logger_.info("Unable to fetch use rindex");
                }
            }
            else
            {
                logger_.info("Provisioning skipe for subcategory " + subCategoryName);
            }
        }
        catch (Exception e)
        {
            logger_.error("unable to provision ticket data " + e);
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_UNABLE_INVOKE_PROVISIONING);
        }
        return response;
    }
}