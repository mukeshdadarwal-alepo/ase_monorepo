package com.alepo.se.crm.tt.utils;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * The TroubleTicketUtil class provides utility functions for managing Trouble Tickets
 * within the system. It includes methods for converting data, comparing JSON objects, and
 * handling references when deleting entities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TroubleTicketUtil
{

    private static Log logger = LogFactoryUtil.getLog(TroubleTicketUtil.class);
    private static TroubleTicketUtil troubleTicketUtil;


    /**
     * Provides the singleton instance of the TroubleTicketUtil class. This method
     * implements the Singleton design pattern to ensure that only one instance of
     * TroubleTicketUtil exists.
     *
     * @return The singleton instance of TroubleTicketUtil.
     *
     * @AIGeneratedComment.
     */
    public static TroubleTicketUtil getInstance()
    {
        if (troubleTicketUtil == null)
        {
            troubleTicketUtil = new TroubleTicketUtil();
        }
        return troubleTicketUtil;
    }


    /**
     * Removes all references to a standard reply in Trouble Tickets based on the provided
     * index. This is typically done before deleting a standard reply to avoid orphaned
     * references.
     *
     * @param ttStandardReplyIndex The index of the standard reply to delete references
     *            for.
     *
     * @AIGeneratedComment.
     */
    public void deleteReplyReferences(long ttStandardReplyIndex)
    {
        try
        {
            TTStandardReplyLocalServiceUtil.deleteTTStandardReply(TTStandardReplyLocalServiceUtil.getTTStandardReply(ttStandardReplyIndex));
            for (TTReplyDept ttReplyDept : TTReplyDeptLocalServiceUtil.getTTReplyDeptByStandardReplyIndex(ttStandardReplyIndex))
            {
                TTReplyDeptLocalServiceUtil.deleteTTReplyDept(TTReplyDeptLocalServiceUtil.getTTReplyDept(ttReplyDept.getTtReplyDeptIndex()));
            }
        }
        catch (PortalException e)
        {
            logger.error("Could not delete Standard reply : " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error("Could not delete Standard reply : " + e.getMessage());
        }
    }


    /**
     * Deletes references to a Trouble Ticket category or subcategory from the system
     * based on the provided index and type. This method ensures that the references are
     * removed to maintain data integrity when a category or subcategory is deleted.
     *
     * @param ttCategorySubcategoryIndex The index of the category or subcategory to
     *            delete references for.
     * @param type The type of reference to delete, which could be either 'category' or
     *            'subcategory'.
     *
     * @AIGeneratedComment.
     */
    public void deleteCategoryReferences(long ttCategorySubcategoryIndex, String type)
    {
        try
        {
            if (type.equalsIgnoreCase("Category"))
            {
                logger.info("Deleting Category, Subcategory and subcategory department");
                DynamicQuery getSubcategoryIndex = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("ttCategoryIndex").eq(ttCategorySubcategoryIndex));
                List<Object> subcategoryObjList = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery(getSubcategoryIndex);
                String deleteSubcategory = SqlQueriesUtil.getInstance().getQuery("TROUBLE_TICKET.SUBCATEGORY.DELETE_BY_CATEGORY");
                deleteSubcategory = deleteSubcategory.replace("${TT_CATEGORY_INDEX}", String.valueOf(ttCategorySubcategoryIndex));
                CustomQueryLocalServiceUtil.queryExecute(deleteSubcategory, null);
                if (!subcategoryObjList.isEmpty())
                {
                    for (Object object : subcategoryObjList)
                    {
                        TroubleTicketSubcategory subcategoryObj = (TroubleTicketSubcategory) object;
                        String deleteSubcategoryDept = SqlQueriesUtil.getInstance().getQuery("TROUBLE_TICKET.SUBCATEGORY_DEPT.DELETE_BY_SUBCATEGORY");
                        deleteSubcategoryDept = deleteSubcategoryDept.replace("${TT_SUBCATEGORY_INDEX}", String.valueOf(subcategoryObj.getTtSubcategoryIndex()));
                        CustomQueryLocalServiceUtil.queryExecute(deleteSubcategoryDept, null);
                    }
                }
            }
            else if (type.equalsIgnoreCase("Subcategory"))
            {
                logger.info("Deleting Subcategory and subcategory department");
                TroubleTicketSubcategoryLocalServiceUtil.deleteTroubleTicketSubcategory(
                        TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(ttCategorySubcategoryIndex));
                String deleteSubcategoryDept = SqlQueriesUtil.getInstance().getQuery("TROUBLE_TICKET.SUBCATEGORY_DEPT.DELETE_BY_SUBCATEGORY");
                deleteSubcategoryDept = deleteSubcategoryDept.replace("${TT_SUBCATEGORY_INDEX}", String.valueOf(ttCategorySubcategoryIndex));
                CustomQueryLocalServiceUtil.queryExecute(deleteSubcategoryDept, null);
            }
        }
        catch (SystemException e)
        {
            logger.error("Could not delete Category / Subcategory : " + e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error("Could not delete Category / Subcategory : " + e.getMessage());
        }
    }


    /**
     * Converts a string representation of a JSON object into a JSONObject. This method is
     * useful for parsing JSON data from a string source.
     *
     * @param inputString The string representation of the JSON object.
     * @return A JSONObject parsed from the input string.
     * @throws JSONException If the input string is not a valid JSON object.
     *
     * @AIGeneratedComment.
     */
    // This function uses for the conversion of the strng in the json
    public JSONObject convertStringToJSON(String inputString) throws JSONException
    {
        JSONObject jsonObject = new JSONObject();
        String[] pairs = inputString.substring(1, inputString.length() - 1).split(",");
        for (String pair : pairs)
        {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2)
            {
                jsonObject.put(keyValue[0].trim(), keyValue[1].trim());
            }
        }
        return jsonObject;
    }


    /**
     * Compares two JSONObjects and returns a set of keys where the associated values are
     * different. This method is useful for identifying changes between two versions of
     * data.
     *
     * @param oldjson The original JSONObject.
     * @param newjson The new JSONObject to compare against the original.
     * @return A Set of keys that have differing values in the two JSONObjects.
     *
     * @AIGeneratedComment.
     */
    // This function uses for the comparing two json object
    public Set<String> compareData(JSONObject oldjson, JSONObject newjson)
    {
        /**
         * Instantiates a new HashSet to store the keys where the associated values differ
         * between two JSONObjects.
         *
         * @AIGeneratedComment.
         */
        Set<String> differingKeys = new HashSet<>();
        try
        {
            String dateString = oldjson.getString("ticketDueDate");
            String newdateString = newjson.getString("ticketDueDate");
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
            Date date = new Date();
            date = inputFormat.parse(dateString);
            SimpleDateFormat outputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy");
            String formattedDate = outputFormat.format(date);
            // Update the original JSON object with the formatted date
            oldjson.put("ticketDueDate", formattedDate);
            Iterator<String> keys = newjson.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                if (!oldjson.has(key) || !oldjson.get(key).equals(newjson.get(key)))
                {
                    differingKeys.add(key);
                }
            }
        }
        catch (Exception e)
        {
            logger.info(e);
        }
        return differingKeys;
    }


    /**
     * Identifies the keys that have different values between two instances of
     * TroubleTickets. The differences are used for further processing or logging.
     *
     * @param troubleTicket The TroubleTicket object to compare with another instance.
     *
     * @AIGeneratedComment.
     */
    public void getkeyDifference(TroubleTickets troubleTicket)
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        Object oldTTObject = ctx.getValue("oldTTObject");
        Object newTTObject = troubleTicket;
        if (oldTTObject == null) {
            try {
                DynamicQuery ticketDynamicQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("troubleTicketIndex").eq(troubleTicket.getTroubleTicketIndex()));
                List<TroubleTickets> oldTicketList = (List) TroubleTicketsLocalServiceUtil.dynamicQuery(ticketDynamicQuery);
                if (!oldTicketList.isEmpty()) {
                    oldTTObject = (TroubleTickets) oldTicketList.get(0).clone();
                    ctx.setValue("oldTTObject", oldTTObject);
                }
            } catch (Exception e) {
                logger.error("Error while retrieving old TroubleTickets object: " + e.getMessage());
            }
        }
        try
        {
            JSONObject oldjson = convertStringToJSON(oldTTObject.toString());
            JSONObject newjson = convertStringToJSON(newTTObject.toString());
            /**
             * Initializes an empty HashSet to keep track of keys that should be ignored
             * during processing.
             *
             * @AIGeneratedComment.
             */
            Set<String> ignorekeyset = new HashSet<>();
            String[] elements = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "SkipTroubleTicketNotification")
                    .split(",");
            for (String element : elements)
            {
                ignorekeyset.add(element.trim());
            }
            Set<String> differingKeys = compareData(oldjson, newjson);
            if (differingKeys.contains("lastUpdatedFromIP"))
            {
                differingKeys.remove("lastUpdatedFromIP");
            }
            logger.info("Different keys : " + differingKeys);
            if (ignorekeyset.equals(differingKeys) || differingKeys.isEmpty())
            {
                ctx.setValue("skippingNotifications", true);
                logger.info("skipping notification send to the customer");
            }
            else
            {
                logger.info("sending notification to the customer");
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
    }
}
