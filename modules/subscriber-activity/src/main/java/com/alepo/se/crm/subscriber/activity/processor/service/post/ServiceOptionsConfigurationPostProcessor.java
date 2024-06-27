package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The ServiceOptionsConfigurationPostProcessor class extends the functionality of
 * RequestProcessorAbstract. It provides specific implementations for post-processing
 * service option configurations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceOptionsConfigurationPostProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ServiceOptionsConfigurationPostProcessor. Initializes a new
     * instance and may throw an exception if an error occurs during initialization.
     *
     * @throws Exception if initialization fails due to configuration errors or other
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionsConfigurationPostProcessor() throws Exception
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes the incoming request using the provided delegate context. This method is
     * responsible for handling the business logic associated with the request and
     * returning an appropriate response.
     *
     * @param ctx The context of the delegate containing request-specific information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        try
        {
            ServiceOptionContractFees contractDepositFee = null, contractSetupfee = null, contractPeriodfee = null;
            long contractIndex = 0;
            if (ctx.containsKey("contractIndex"))
                contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
            if (ctx.containsKey("rowMap"))
            {
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    List<ServiceParameters> serviceParamter = ServiceParametersLocalServiceUtil
                            .getAllParameters(Integer.valueOf(tempMap.get("serviceIndex")), Integer.valueOf(tempMap.get("serviceOptionIndex")));
                    /**
                     * Initializes a new StringBuilder with default capacity. This
                     * instance is used for constructing parameter strings efficiently.
                     *
                     * @AIGeneratedComment.
                     */
                    logger_.debug("service parameters:" + serviceParamter);
                    final StringBuilder parameter = new StringBuilder();
                    for (ServiceParameters sp : serviceParamter)
                    {
                        parameter.append("@@");
                        parameter.append("parameterName=").append(sp.getParameterName());
                        parameter.append(";defaultValue=").append(sp.getDefaultValue());
                        parameter.append(";accessMode=").append(sp.getAccessMode());
                        parameter.append(";inventoryType=").append(sp.getInventoryTypeIndex());
                        if (sp.getInventoryTypeIndex() != 0)
                        {
                            InventoryType inventoryItem = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(sp.getInventoryTypeIndex()));
                            parameter.append(";inventoryItem=").append(inventoryItem.getInventoryTypeName());
                        }
                        parameter.append(";valueInputControl=").append(sp.getValueInputControl());
                        parameter.append(";maxLength=").append("50");
                        parameter.append(";displayType=").append(sp.getDisplayType());
                        parameter.append(";validation=").append(sp.getValidation());
                        parameter.append(";externalProcessor=").append(sp.getExternalProcessor());
                        parameter.append(";isIdentifierForAddon=").append(sp.isIdentifierForAddon());
                        parameter.append(";packageName=").append(sp.getPackageName());
                        parameter.append(";regex=").append(sp.getRegex());
                    }
                    logger_.debug("service parameters appended in the output:" + serviceParamter);
                    if (serviceParamter.size() != 0)
                    {
                        tempMap.put("serviceParameters", parameter.substring(2));
                    }
                    else
                    {
                        tempMap.put("serviceParameters", "");
                    }
                    String serviceOptionIndex = GetterUtil.get(tempMap.get("serviceOptionIndex"), "");
                    // This method retrieves all service options fees within allowed
                    // fee categories. If a contract-specific fee exists for the same
                    // fee type index, it will override existing default fees.
                    ServiceConfigurationsFacade.getInstance().fetchCompleteServiceOptionFees(Long.valueOf(serviceOptionIndex), contractIndex,
                            tempMap);
                    if (contractIndex != 0)
                    {
                        String query = SqlQueriesUtil.getInstance().getQuery("ServiceOptionContractAssociation.list");
                        query = query.replace("[SELECT_CLAUSE]", "SERVICEOPTIONCONTRACTFEEINDEX");
                        query = query.replace("[WHERE_CLAUSE]",
                                "contractIndex = " + contractIndex + " AND " + "serviceOptionIndex = " + serviceOptionIndex);
                        logger_.info("Executing query to check the association of contract with Service Option" + query);
                        List<Object[]> checkContractAssociated = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0,
                                ServiceOptionContractFeesLocalServiceUtil.getServiceOptionContractFeesesCount());
                        if (checkContractAssociated.size() > 0)
                        {
                            mapObj.add(tempMap);
                        }
                    }
                    else
                    {
                        mapObj.add(tempMap);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
