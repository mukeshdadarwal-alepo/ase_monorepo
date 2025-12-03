package com.alepo.se.crm.subscriber.activity.processor.invoice;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The InvoiceDetailsProcessor class is responsible for processing invoice detail
 * requests.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * handling invoice-related requests. It includes methods for formatting dates, converting
 * data to JSON, and processing requests based on context.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InvoiceDetailsProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(InvoiceDetailsProcessor.class);


    /**
     * Constructs a new InvoiceDetailsProcessor instance. This constructor initializes the
     * processor and may throw an AlepoCustomException if the initialization fails due to
     * system-specific issues.
     *
     * @throws AlepoCustomException If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public InvoiceDetailsProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the provided delegate context. This method
     * is responsible for handling the request logic and returning a response that
     * encapsulates the result of the request processing.
     *
     * @param ctx The delegate context containing request information.
     * @return The response object representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        JSONObject jsonObject = new JSONObject();
        try
        {
            String billIndex = ctx.getStringValue("billIndex");
            String mainquery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.BILLS.SELECT_WITH_USER");
            mainquery = mainquery.replace("${BILL_INDEX}", billIndex);
            logger.debug("Executing query to fetch bills table data for bill index " + billIndex + " : " + mainquery);
            List<Object> billsobjectList = CustomQueryLocalServiceUtil.queryResultSet(mainquery, 1000);
            if (billsobjectList.size() == 0)
            {
                logger.info("No bill exists for the bill index " + billIndex);
                response.setStatusKey(ctx.getOperationCode(), BillingErrorKeys.KEY_NO_BILL_EXISTS_FOR_BILL_INDEX, billIndex);
                return response;
            }
            JSONObject billsjson = new JSONObject();
            for (Object item : billsobjectList)
            {
                Object[] values = (Object[]) item;
                billsjson.put("billindex", values[0] != null ? values[0] : "");
                billsjson.put("billtype", values[1] != null ? values[1] : "");
                billsjson.put("userindex", values[2] != null ? values[2] : "");
                billsjson.put("startdate", formatDate(values[3]));
                billsjson.put("enddate", formatDate(values[4]));
                billsjson.put("createdate", formatDate(values[5]));
                billsjson.put("emailed", values[6] != null ? values[6] : "");
                billsjson.put("charged", values[7] != null ? values[7] : "");
                billsjson.put("emailedsessions", values[8] != null ? values[8] : "");
                billsjson.put("paymentnumber", values[9] != null ? values[9] : "");
                billsjson.put("exported1", values[10] != null ? values[10] : "");
                billsjson.put("exported2", values[11] != null ? values[11] : "");
                billsjson.put("paymentbalance", values[12] != null ? values[12] : "");
                billsjson.put("total", values[13] != null ? values[13] : "");
                billsjson.put("subtotal", values[14] != null ? values[14] : "");
                billsjson.put("exported3", values[15] != null ? values[15] : "");
                billsjson.put("duedate", formatDate(values[16]));
                billsjson.put("invoicepath", values[17] != null ? values[17] : "");
                billsjson.put("preferredcurrency", values[18] != null ? values[18] : "");
                billsjson.put("totalforeigncurrencycharge", values[19] != null ? values[19] : "");
                billsjson.put("toforeignexchrate", values[20] != null ? values[20] : "");
                billsjson.put("fromforegincurrencyexchrate", values[21] != null ? values[21] : "");
                billsjson.put("foreigncurrencytotal", values[22] != null ? values[22] : "");
                billsjson.put("foreigncurrencysubtotal", values[23] != null ? values[23] : "");
                billsjson.put("externalrefno", values[24] != null ? values[24] : "");
                billsjson.put("usageperiodsstartdate", formatDate(values[25]));
                billsjson.put("usageperiodenddate", formatDate(values[26]));
                billsjson.put("sracctindex", values[27] != null ? values[27] : "");
                billsjson.put("destacctindex", values[28] != null ? values[28] : "");
                billsjson.put("unpaidamount", values[29] != null ? values[29] : "");
                billsjson.put("paybydate", formatDate(values[30]));
                billsjson.put("sendforallocation", values[31] != null ? values[31] : "");
                billsjson.put("billngfunctioncode", values[32] != null ? values[32] : "");
                billsjson.put("billtesttargetindex", values[33] != null ? values[33] : "");
                billsjson.put("status", values[34] != null ? values[34] : "");
                billsjson.put("referencebillindex:", values[35] != null ? values[35] : "");
                billsjson.put("customfield1", values[36] != null ? values[36] : "");
                billsjson.put("customfield2", values[37] != null ? values[37] : "");
                billsjson.put("customfield3", values[38] != null ? values[38] : "");
                billsjson.put("customfield4", values[39] != null ? values[39] : "");
                billsjson.put("customfield5", values[40] != null ? values[40] : "");
                billsjson.put("lastupdatedate", formatDate(values[41]));
                billsjson.put("subscriberid", values[42] != null ? values[42] : "");
            }
            jsonObject = billsjson;
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.BILLS_SECTIONS.SELECT_BY_BILL_INDEX");
            query = query.replace("${BILL_INDEX}", billIndex);
            JSONArray billSectionsArray = new JSONArray();
            logger.debug("Executing query to fetch bills sections table data for bill index " + billIndex + " : " + query);
            List<Object> objectList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
            billSectionsArray = convertDataInJsonArray(objectList);
            jsonObject.put("billssections", billSectionsArray);
        }
        catch (Exception e)
        {
            logger.debug(e.getCause());
            logger.error(e);
        }
        response.setValue("combinedData", jsonObject);
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }


    /**
     * Converts a list of objects into a JSON array. This method iterates over the
     * provided list, converting each object into a JSON object and adding it to the
     * resulting JSON array.
     *
     * @param objectList The list of objects to convert.
     * @return A JSONArray containing the converted objects.
     *
     * @AIGeneratedComment.
     */
    public JSONArray convertDataInJsonArray(List<Object> objectList)
    {
        JSONArray jsonArray = new JSONArray();
        try
        {
            for (Object item : objectList)
            {
                JSONObject json = new JSONObject();
                Object[] values = (Object[]) item;
                String[] keys = {"billindex", "billsectionindex", "serviceoptionindex", "type", "charge", "info1", "info2", "info3", "remark",
                        "glcode", "foreigncurrencycharge", "productindex", "serviceidentifier", "customfield1", "customfield2", "customfield3",
                        "customfield4", "customfield5", "servicetransactionindex"};
                for (int i = 0; i < keys.length; i++)
                {
                    json.put(keys[i], values[i] != null ? values[i] : "");
                }
                jsonArray.put(json);
            }
        }
        catch (Exception e)
        {
            logger.debug(e.getCause());
            logger.error(e);
        }
        return jsonArray;
    }


    /**
     * Formats the given date object into a string representation.
     *
     * @param dateObject The date object to format.
     * @return A string representation of the date object.
     *
     * @AIGeneratedComment.
     */
    private String formatDate(Object dateObject)
    {
        SimpleDateFormat outputDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
        try
        {
            if (dateObject != null && dateObject instanceof Date)
            {
                Date date = (Date) dateObject;
                return outputDateFormat.format(date);
            }
        }
        catch (Exception e)
        {
            logger.error("Error occurred in formatting date: " + e.getMessage());
        }
        return "";
    }
}
