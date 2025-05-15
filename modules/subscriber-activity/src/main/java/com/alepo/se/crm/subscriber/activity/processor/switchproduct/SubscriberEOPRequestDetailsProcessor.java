package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import java.text.ParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class SubscriberEOPRequestDetailsProcessor extends RequestProcessor
{

    private static final Log LOGGER = LogFactoryUtil.getLog(SubscriberEOPRequestDetailsProcessor.class);
    private static final Set<String> MAIN_KEYS = new HashSet<>(
            Arrays.asList("userIndex", "planChangeRequestIndex", "planIndex", "createDate", "effectiveDate", "operationType"));


    public SubscriberEOPRequestDetailsProcessor() throws Exception
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    @Override
    protected DelegateResponse processRequest(DelegateContext context)
    {
        DelegateResponse response = getNewResponseObject();
        if (!context.containsKey("rowMap"))
        {
            LOGGER.info("No rowMap found in context, returning empty response");
            return response;
        }
        Map<String, String>[] planChangeDetailsArray = (Map<String, String>[]) context.getValue("rowMap");
        LOGGER.info("Processing plan change request with " + planChangeDetailsArray.length + " detail records");
        Map<String, JSONObject> groupedRequestData = new HashMap<>();
        for (Map<String, String> detailRecord : planChangeDetailsArray)
        {
            String planChangeRequestIndex = detailRecord.get("planChangeRequestIndex");
            try
            {
                if (!groupedRequestData.containsKey(planChangeRequestIndex))
                {
                    groupedRequestData.put(planChangeRequestIndex, createMainObject(detailRecord));
                }
                JSONObject mainRequestObject = groupedRequestData.get(planChangeRequestIndex);
                addServiceDetail(mainRequestObject, detailRecord);
            }
            catch (JSONException | ParseException e)
            {
                LOGGER.error("Error processing plan change request: " + planChangeRequestIndex, e);
            }
        }
        JSONArray consolidatedRequestsArray = new JSONArray(groupedRequestData.values());
        response.setValue("eopRequestDetails", consolidatedRequestsArray);
        response.setStatusKey(context.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        LOGGER.info("EOP request processing completed. Consolidated " + groupedRequestData.size() + " unique plan change requests.");
        return response;
    }


    private JSONObject createMainObject(Map<String, String> detailRecord) throws JSONException, java.text.ParseException
    {
        JSONObject mainRequestObject = new JSONObject();
        Set<String> dateFields = new HashSet<>(Arrays.asList("createDate", "effectiveDate"));
        for (String key : MAIN_KEYS)
        {
            if (detailRecord.containsKey(key))
            {
                String value = detailRecord.get(key);
                if (dateFields.contains(key) && value != null && !value.isEmpty())
                {
                    String formattedDate = AjaxHelper.formatDate(AjaxHelper.parseDate(value));
                    mainRequestObject.put(key, formattedDate);
                }
                else
                {
                    mainRequestObject.put(key, value);
                }
            }
        }
        mainRequestObject.put("serviceDetails", new JSONArray());
        return mainRequestObject;
    }


    @SuppressWarnings("unchecked")
    private void addServiceDetail(JSONObject mainRequestObject, Map<String, String> detailRecord)
    {
        try
        {
            long planChangeDetailsIndex = GetterUtil.getLong(detailRecord.get("PlanChangeDetailsIndex"), 0);
            JSONObject serviceDetailObject = new JSONObject(extractServiceParameters(planChangeDetailsIndex)).put("planChangeDetailsIndex",
                    String.valueOf(planChangeDetailsIndex));
            // Create a case-insensitive map of existing keys in serviceDetailObject. This
            // allows for efficient lookup of keys regardless of their case.
            Map<String, String> keyMap = new HashMap<>();
            Iterator<String> keys = serviceDetailObject.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                keyMap.put(key.toLowerCase(), key);
            }
            // Process each entry in detailRecord to add new keys to serviceDetailObject.
            // We only add keys that are not main keys and not already present in
            // serviceDetailObject.
            for (Map.Entry<String, String> entry : detailRecord.entrySet())
            {
                String key = entry.getKey();
                String lowercaseKey = key.toLowerCase();
                String value = entry.getValue();
                if (isNotMainKey(lowercaseKey) && !keyMap.containsKey(lowercaseKey))
                {
                    serviceDetailObject.put(key, value);
                    keyMap.put(lowercaseKey, key);
                    LOGGER.debug("Added new key-value pair: " + key + " = " + value);
                }
            }
            LOGGER.debug("Final service Details Object for the plan change detail index  " + planChangeDetailsIndex + " : "
                    + serviceDetailObject.toString());
            mainRequestObject.getJSONArray("serviceDetails").put(serviceDetailObject);
        }
        catch (Exception e)
        {
            LOGGER.error("Error processing plan change detail: " + detailRecord.get("PlanChangeDetailsIndex") + ". Error: " + e.getMessage(), e);
        }
    }


    private boolean isNotMainKey(String key)
    {
        return MAIN_KEYS.stream().noneMatch(mainKey -> mainKey.equalsIgnoreCase(key));
    }


    private String extractServiceParameters(long planChangeDetailsIndex) throws PortalException, SystemException, JSONException
    {
        LOGGER.debug("Extracting service parameters for index: " + planChangeDetailsIndex);
        SwitchProductConfigEOPDetails planChangeDetails = SwitchProductConfigEOPDetailsLocalServiceUtil
                .getSwitchProductConfigEOPDetails(planChangeDetailsIndex);
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions((long) planChangeDetails.getServiceOptionIndex());
        Map<String, Function<Object, Object>> fieldExtractors = createFieldExtractors(planChangeDetails);
        JSONObject serviceParametersObject = new JSONObject();
        for (Map.Entry<String, Function<Object, Object>> entry : fieldExtractors.entrySet())
        {
            String key = entry.getKey();
            Function<Object, Object> extractor = entry.getValue();
            Object value = key.equals("serviceAction") || key.equals("serviceTransactionIndex")
                    ? extractor.apply(planChangeDetails)
                    : extractor.apply(serviceOption);
            // Only add serviceTransactionIndex if it's not zero
            if (!key.equals("serviceTransactionIndex") || (Long) value != 0)
            {
                serviceParametersObject.put(key, value.toString());
            }
        }
        return serviceParametersObject.toString();
    }


    private Map<String, Function<Object, Object>> createFieldExtractors(SwitchProductConfigEOPDetails planChangeDetails)
    {
        Map<String, Function<Object, Object>> fieldExtractors = new HashMap<>();
        fieldExtractors.put("serviceOptionName", so -> ((ServiceOptions) so).getServiceOptionName());
        fieldExtractors.put("serviceOptionIndex", so -> ((ServiceOptions) so).getServiceOptionIndex());
        fieldExtractors.put("serviceName", so -> ((ServiceOptions) so).getServiceName());
        fieldExtractors.put("serviceIndex", so -> ((ServiceOptions) so).getServiceIndex());
        fieldExtractors.put("serviceAction", pcd -> ((SwitchProductConfigEOPDetails) pcd).getCommandState());
        fieldExtractors.put("serviceTransactionIndex", pcd -> ((SwitchProductConfigEOPDetails) pcd).getServiceTransactionIndex());
        fieldExtractors.put("serviceParameters", so -> buildServiceParametersString((ServiceOptions) so, planChangeDetails));
        return fieldExtractors;
    }


    private String buildServiceParametersString(ServiceOptions serviceOption, SwitchProductConfigEOPDetails planChangeDetails)
    {
        LOGGER.debug("Building service parameters string for service option: " + serviceOption.getServiceOptionName());
        StringBuilder serviceParametersBuilder = new StringBuilder();
        try
        {
            Map<String, ServiceParameters> allServiceParameters = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
            LOGGER.debug("Total service parameters: " + allServiceParameters.size());
            for (ServiceParameters parameter : allServiceParameters.values())
            {
                if (parameter.getDisplayType() == 4)
                {
                    continue; // Skip hidden parameters
                }
                String columnName = parameter.getServiceTransactionColumn();
                String parameterName = parameter.getParameterName();
                if (StringUtils.isNotEmpty(columnName))
                {
                    String parameterValue = UIHelper.getValue(planChangeDetails, columnName);
                    if (StringUtils.isNotEmpty(parameterValue))
                    {
                        if (serviceParametersBuilder.length() > 0)
                        {
                            serviceParametersBuilder.append(";");
                        }
                        serviceParametersBuilder.append(parameterName).append("=").append(parameterValue);
                    }
                }
            }
        }
        catch (SystemException e)
        {
            LOGGER.error("Error building service parameters string: " + e.getMessage(), e);
        }
        return serviceParametersBuilder.toString();
    }


    public Map<String, String> buildServiceParametersMap(SwitchProductConfigEOPDetails planChangeDetails) throws PortalException, SystemException
    {
        LOGGER.debug("Building service parameters map for plan change details: " + planChangeDetails.getPrimaryKey());
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions((long) planChangeDetails.getServiceOptionIndex());
        Map<String, String> serviceParametersMap = new HashMap<>();
        try
        {
            Map<String, ServiceParameters> allServiceParameters = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
            LOGGER.debug("Total service parameters: " + allServiceParameters.size());
            for (ServiceParameters parameter : allServiceParameters.values())
            {
                if (parameter.getDisplayType() == 4)
                {
                    continue; // Skip hidden parameters
                }
                String columnName = parameter.getServiceTransactionColumn();
                String parameterName = parameter.getParameterName();
                if (StringUtils.isNotEmpty(columnName))
                {
                    String parameterValue = UIHelper.getValue(planChangeDetails, columnName);
                    if (StringUtils.isNotEmpty(parameterValue))
                    {
                        serviceParametersMap.put(parameterName, parameterValue);
                    }
                }
            }
        }
        catch (SystemException e)
        {
            LOGGER.error("Error building service parameters map: " + e.getMessage(), e);
        }
        return serviceParametersMap;
    }
}
