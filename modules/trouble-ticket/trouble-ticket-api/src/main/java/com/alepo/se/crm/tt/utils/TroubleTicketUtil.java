/*
 * Alepo Copyright
 */
package com.alepo.se.crm.tt.utils;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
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


public class TroubleTicketUtil
{

    private static Log logger = LogFactoryUtil.getLog(TroubleTicketUtil.class);
    private static TroubleTicketUtil troubleTicketUtil;


    public static TroubleTicketUtil getInstance()
    {
        if (troubleTicketUtil == null)
        {
            troubleTicketUtil = new TroubleTicketUtil();
        }
        return troubleTicketUtil;
    }


    /**
     * Deletes the reference record from ttstandardreply table if insert operation fails
     * on ttreplydept.
     * 
     * @param long ttStandardReplyIndex
     * @return void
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
     * Deletes the record from troubleticketcategory and reference record from
     * troubleticketsubcategory.
     *
     * @param long ttCategoryIndex
     * @return void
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
                String deleteSubcategory = "delete from troubleticketsubcategory where ttCategoryIndex = '" + ttCategorySubcategoryIndex + "'";
                CustomQueryLocalServiceUtil.queryExecute(deleteSubcategory, null);
                if (!subcategoryObjList.isEmpty())
                {
                    for (Object object : subcategoryObjList)
                    {
                        TroubleTicketSubcategory subcategoryObj = (TroubleTicketSubcategory) object;
                        String deleteSubcategoryDept = "delete from ttsubcategorydept where ttSubcategoryIndex = '"
                                + subcategoryObj.getTtSubcategoryIndex() + "'";
                        CustomQueryLocalServiceUtil.queryExecute(deleteSubcategoryDept, null);
                    }
                }
            }
            else if (type.equalsIgnoreCase("Subcategory"))
            {
                logger.info("Deleting Subcategory and subcategory department");
                TroubleTicketSubcategoryLocalServiceUtil.deleteTroubleTicketSubcategory(
                        TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(ttCategorySubcategoryIndex));
                String deleteSubcategoryDept = "delete from ttsubcategorydept where ttSubcategoryIndex = '" + ttCategorySubcategoryIndex + "'";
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


    // This function uses for the comparing two json object
    public Set<String> compareData(JSONObject oldjson, JSONObject newjson)
    {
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


    public void getkeyDifference(TroubleTickets troubleTicket)
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        Object oldTTObject = ctx.getValue("oldTTObject");
        Object newTTObject = troubleTicket;
        try
        {
            JSONObject oldjson = convertStringToJSON(oldTTObject.toString());
            JSONObject newjson = convertStringToJSON(newTTObject.toString());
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
