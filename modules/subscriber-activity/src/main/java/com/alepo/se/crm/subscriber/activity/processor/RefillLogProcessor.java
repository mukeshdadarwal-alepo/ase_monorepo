package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


/**
 * The RefillLogProcessor class is responsible for processing refill logs. It extends the
 * RequestProcessorAbstract class, inheriting its request processing capabilities. This
 * class may include methods for handling refill-related data and generating logs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillLogProcessor extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(RefillLogProcessor.class.getName());


    /**
     * Constructs a new RefillLogProcessor with the provided show PC offer value. The
     * constructor may throw an AlepoCustomException if the initialization fails.
     *
     * @param showPcOfferValue A string value used to determine how PC offers should be
     *            displayed.
     * @throws AlepoCustomException If any error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public RefillLogProcessor(String showPcOfferValue) throws AlepoCustomException
    {
        super(showPcOfferValue, false);
    }


    /**
     * Processes the incoming request encapsulated in the delegate context. This method
     * orchestrates the steps involved in handling a refill request.
     *
     * @param ctx The delegate context containing request data and environment.
     * @return A DelegateResponse representing the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return refillLogMap(ctx);
    }


    /**
     * Populates the log map with data extracted from the delegate context. This method is
     * used for logging purposes during the refill operation.
     *
     * @param ctx The delegate context containing the necessary data to log.
     * @return A DelegateResponse containing the outcome of the log map population.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse refillLogMap(DelegateContext ctx)
    {
        String showPcOfferValue = getConfigurationParamName().split("=")[1];
        DelegateResponse response = new DelegateResponse();
        JSONParser parser = new JSONParser();
        Map<String, String> bankCategory = ConfUtil.getConfiguration("admin", null, "BankCategory");
        Map<String, String> constantsMap = ConfUtil.getConfiguration("admin", null, "Constants");
        String currencySymbol = constantsMap.get("CurrencySymbol");
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                logger_.debug("refill query response :  rowMap : " + Arrays.toString(maps));
                String dateFormat = ConfUtil.getInstance().getKeyValue("Misc", "admin.date.format", "admin");
                String timeFormat = ConfUtil.getInstance().getKeyValue("Misc", "admin.time.format", "admin");
                DateTimeFormatter dateTimeformat = DateTimeFormatter.ofPattern(dateFormat + " " + timeFormat);
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    Map<String, String> parameterMap = new HashMap<String, String>();
                    String voucherId = "-";
                    Locale locale = CommonUtils.getUserLocale();
                    LocalDateTime eventDate = LocalDateTime.parse(tempMap.get("eventdate"), dateTimeformat);
                    if (!tempMap.get("summary").isEmpty())
                    {
                        String summary = tempMap.get("summary").split(":", 2)[1].toLowerCase();
                        String allowanceStr = StringPool.BLANK;
                        if (showPcOfferValue.equals("false") && summary.contains("allowances="))
                        {
                            allowanceStr = summary.substring(summary.indexOf("allowances="), summary.indexOf("}]") + 2).split("=")[1];
                        }
                        else if (summary.contains("pcofferdetails="))
                        {
                            String newsummary = summary.substring(summary.indexOf("pcofferdetails=") + 15, summary.length());
                            allowanceStr = newsummary.substring(0, newsummary.indexOf("}]") + 2);
                        }
                        logger_.info("allowanceStrs" + allowanceStr);
                        StringBuilder summaryVal = new StringBuilder(summary);
                        summary = summaryVal.substring(summaryVal.indexOf("{") + 1);
                        Map<String, String> summaryMap = Arrays.asList(summary.toString().split(",")).stream().map(element -> element.split("="))
                                .collect(Collectors.toMap((summeryKey) -> {
                                    if (summeryKey != null && summeryKey.length >= 2)
                                        return summeryKey[0].trim();
                                    return summeryKey[0].trim();
                                }, (summeryValue) -> {
                                    if (summeryValue != null && summeryValue.length >= 2)
                                        return summeryValue[1].trim();
                                    return "";
                                }, (summeryKey, summeryKeyValue) -> summeryKey + "|" + summeryKeyValue));
                        logger_.info("summeryJson" + summaryMap);
                        //
                        String validity = StringPool.BLANK;
                        String status = StringPool.BLANK;
                        if (StringUtils.isNotEmpty(allowanceStr))
                        {
                            Object allowancesObj = parser.parse(allowanceStr);
                            JSONArray allowancesArray = (JSONArray) allowancesObj;
                            List<JsonObject> offerings = new ArrayList<>();
                            for (int j = 0; j < allowancesArray.size(); j++)
                            {
                                JsonObject allowancesJson = new JsonParser().parse(allowancesArray.get(j).toString()).getAsJsonObject();
                                if (!allowancesJson.entrySet().isEmpty())
                                {
                                    JsonObject offeringObject = new JsonObject();
                                    String bankName = StringPool.BLANK;
                                    String value = StringPool.BLANK;
                                    String label = StringPool.BLANK;
                                    String category = StringPool.BLANK;
                                    for (Object allowances : allowancesJson.entrySet())
                                    {
                                        String[] allowance = allowances.toString().split("=");
                                        if (allowance[0].equalsIgnoreCase("validity"))
                                        {
                                            validity = allowance[1].replaceAll("\"", "");
                                        }
                                        else if (allowance[0].equalsIgnoreCase("bank"))
                                        {
                                            bankName = allowance[1].replaceAll("\"", "");
                                        }
                                        else
                                        {
                                            label = allowance[0].replaceAll("\"", "");
                                            value = allowance[1].replaceAll("\"", "");
                                        }
                                    }
                                    if (!validity.isEmpty() && !validity.equalsIgnoreCase("0"))
                                    {
                                        status = getStatus(validity, eventDate, locale);
                                    }
                                    if (label.equalsIgnoreCase("PCRFDataBank") && value.equalsIgnoreCase("0 bytes"))
                                    {
                                        continue;
                                    }
                                    else if (label.equalsIgnoreCase("PCRFDataBank"))
                                    {
                                        category = "Data";
                                    }
                                    else
                                    {
                                        try
                                        {
                                            String categoryKey = String.valueOf(BankTypesLocalServiceUtil.getBankType(bankName).getBankCategory());
                                            category = bankCategory.get(categoryKey);
                                            if (category.equalsIgnoreCase("3"))
                                            {
                                                category = "Data";
                                            }
                                            if (category.equalsIgnoreCase("wallet"))
                                            {
                                                String[] offeringdetails = value.split(" ");
                                                value = currencySymbol + " " + offeringdetails[0];
                                            }
                                        }
                                        catch (Exception e)
                                        {
                                            logger_.warn("No bank instance found with given identifier!");
                                        }
                                    }
                                    //
                                    offeringObject.addProperty("value", value);
                                    offeringObject.addProperty("label", label);
                                    offeringObject.addProperty("bank", bankName);
                                    offeringObject.addProperty("category", category);
                                    offerings.add(offeringObject);
                                    //
                                }
                            }
                            parameterMap.put("offering", offerings.toString());
                        }
                        parameterMap.put("status", status);
                        parameterMap.put("validity", validity);
                        //
                        parameterMap.put("performedBy", getValueFromMap("actor", summaryMap));
                        parameterMap.put("offerName", getValueFromMap("offername", summaryMap));
                        parameterMap.put("offerCost", getValueFromMap("offercost", summaryMap));
                        parameterMap.put("voucherId", getValueFromMap("voucherid", summaryMap));
                        parameterMap.put("transactionId", getValueFromMap("transactionid", summaryMap));
                        parameterMap.put("type",
                                (summaryMap.containsKey("voucherid")
                                        ? LanguageUtil.get(locale, "REFILL_PHYSICAL")
                                        : LanguageUtil.get(locale, "REFILL_EREFILL")));
                        parameterMap.put("dateOfRefill", dateTimeformat.format(eventDate));
                        mapObj.add(parameterMap);
                    }
                }
                response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (RuntimeException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        }
        catch (ParseException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        return response;
    }


    /**
     * Determines the status of an event based on its validity period and the event date
     * in relation to the current time. The status is localized based on the provided
     * locale.
     *
     * @param validity The validity period for the event.
     * @param eventDate The date and time of the event.
     * @param locale The locale to use for localizing the status message.
     * @return A localized string representing the status of the event.
     *
     * @AIGeneratedComment.
     */
    private String getStatus(String validity, LocalDateTime eventDate, Locale locale)
    {
        long validityVal = (long) GetterUtil.getDouble(validity.split("\\s")[0]);
        LocalDateTime event = eventDate;
        if (validity.contains("mins"))
        {
            event = event.plusMinutes(validityVal);
        }
        if (validity.contains("hrs"))
        {
            event = event.plusHours(validityVal);
        }
        if (validity.contains("days"))
        {
            event = event.plusDays(validityVal);
        }
        return (event.isAfter(LocalDateTime.now()) == true || event.isEqual(LocalDateTime.now()) == true)
                ? LanguageUtil.get(locale, "REFILL_IN_USE")
                : LanguageUtil.get(locale, "REFILL_USED");
    }


    /**
     * Retrieves the value associated with the specified key from the provided map. If the
     * key is not found, returns null.
     *
     * @param key The key whose associated value is to be returned.
     * @param summaryJson The map containing key-value pairs.
     * @return The value to which the specified key is mapped, or null if the map contains
     *         no mapping for the key.
     *
     * @AIGeneratedComment.
     */
    private String getValueFromMap(String key, Map<String, String> summaryJson)
    {
        return summaryJson.containsKey(key) ? summaryJson.get(key).toString().replaceAll("\"", "") : "";
    }
}
