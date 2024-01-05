/**
 * 
 */
package com.alepo.se.crm.subscriber.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;

import com.alepo.product.ase.NoSuchServicesTransactionsException;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.json.JSONObjectImpl;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.search.Document;
import com.liferay.portal.kernel.search.Field;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * @author alepo
 *
 */
public final class SubscriberIndexerHelper
{

    private static final Log logger = LogFactoryUtil.getLog(SubscriberIndexerHelper.class);
    /** The method map_. */
    private static Map<String, Method> methodSubscriberMap_ = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    private static Map<String, Method> methodSubscriberDetailMap_ = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    private static Map<String, Method> methodServicesTransactionsDetailMap_ = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    private static SubscriberIndexerHelper indexerHelper = null;
    private static final String PORTLET_ID = "subscriberdetails";
    private static Map<String, String> additionalIndexerFieldsMap = ConfUtil.getInstance().getKeyValues("[AdditionalIndexerFields]", "admin.conf");
    private static JSONObject configJSON = null;
    private static final String[] SEARCH_COLUMNS = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("Misc", "GlobalSearchColumns", ""), "")
            .split(",");


    private SubscriberIndexerHelper()
    {
    }


    public static SubscriberIndexerHelper getInstance()
    {
        if (indexerHelper == null)
        {
            indexerHelper = new SubscriberIndexerHelper();
            logger.debug("Subscriber indexer Helper created.");
            initializeProcessor();
        }
        return indexerHelper;
    }


    private static void initializeProcessor()
    {
        try
        {
            methodSubscriberMap_.putAll(AjaxHelper.getGetterMethods(Subscriber.class));
            methodSubscriberDetailMap_.putAll(AjaxHelper.getGetterMethods(SubscriberDetail.class));
            methodServicesTransactionsDetailMap_.putAll(AjaxHelper.getGetterMethods(ServicesTransactions.class));
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        if (additionalIndexerFieldsMap != null && !additionalIndexerFieldsMap.isEmpty() && additionalIndexerFieldsMap.containsKey(PORTLET_ID)
                && StringUtils.isNotBlank(additionalIndexerFieldsMap.get(PORTLET_ID)))
        {
            try
            {
                configJSON = new JSONObjectImpl(additionalIndexerFieldsMap.get(PORTLET_ID));
                logger.info("Config JSON : " + configJSON);
            }
            catch (JSONException e)
            {
                logger.fatal(e.getMessage());
                logger.debug(e);
            }
        }
    }


    public Document getUpdatedSubscriberDocument(Document doc, Subscriber subscriber, SubscriberDetail subscriberDetail)
    {
        Document tempdoc = doc;
        try
        {
            if (configJSON != null && !configJSON.isNull("entity") && StringUtils.isNotBlank(configJSON.getString("entity")))
            {
                String[] entities = getConfiguredEntities();
                for (String entity : entities)
                {
                    updateDocumentWithFieldValue(subscriber, subscriberDetail, tempdoc, entity);
                }
            }
        }
        catch (Exception exp)
        {
            logger.debug(exp.getMessage());
            logger.error(exp);
            logger.debug("Problem to update document with additional field. " + exp.getCause());
        }
        return tempdoc;
    }


    /**
     * @return
     */
    private String[] getConfiguredEntities()
    {
        if (configJSON != null && !configJSON.isNull("entity"))
        {
            String configEntity = configJSON.getString("entity");
            String[] entities = configEntity.split("\\|");
            return entities;
        }
        return new String[0];
    }


    /**
     * @param subscriber
     * @param subscriberDetail
     * @param tempdoc
     * @param entity
     * @throws SystemException
     * @throws NoSuchServicesTransactionsException
     * @throws ClassNotFoundException
     */
    private void updateDocumentWithFieldValue(Subscriber subscriber, SubscriberDetail subscriberDetail, Document tempdoc, String entity)
            throws SystemException, NoSuchServicesTransactionsException, ClassNotFoundException
    {
        if ("Subscriber".equalsIgnoreCase(entity))
        {
            String[] subscriberFileds = configJSON.getString("Subscriber").split(",");
            for (String field : subscriberFileds)
            {
                if (methodSubscriberMap_.containsKey(field))
                {
                    addFieldValue(methodSubscriberMap_, subscriber, tempdoc, field);
                }
            }
        }
        if ("SubscriberDetail".equalsIgnoreCase(entity))
        {
            String[] subscriberDetailFileds = configJSON.getString("SubscriberDetail").split(",");
            for (String field : subscriberDetailFileds)
            {
                if (methodSubscriberDetailMap_.containsKey(field))
                {
                    addFieldValue(methodSubscriberDetailMap_, subscriberDetail, tempdoc, field);
                }
            }
        }
        logger.info("search columns in system config " + Arrays.toString(SEARCH_COLUMNS));
        if (SEARCH_COLUMNS.length > 0)
        {
            List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil
                    .getServiceTransactionsBySubscriberIndex(subscriber.getSubscriberIndex());
            servicesTransactions = servicesTransactions.stream().filter(servicesTransaction -> servicesTransaction.getState() != 2)
                    .collect(Collectors.toList());
            Map<String, Set<String>> columnValues = new HashMap<>();
            for (String searchColumn : SEARCH_COLUMNS)
            {
                columnValues.put(searchColumn, new HashSet<String>());
            }
            for (ServicesTransactions servicesTransaction : servicesTransactions)
            {
                List<ServiceParameters> serviceParams = ServiceParametersLocalServiceUtil.getServiceParamters(servicesTransaction.getServiceIndex());
                for (ServiceParameters serviceParameters : serviceParams)
                {
                    String param = serviceParameters.getParameterName();
                    String columnName = serviceParameters.getServiceTransactionColumn();
                    String columnValue = Objects
                            .toString(invokeGetterMethod(methodServicesTransactionsDetailMap_.get(columnName), servicesTransaction), "");
                    String stringValue = Objects.toString(columnValue, "");
                    logger.info("" + columnValues + " : " + param + " : " + stringValue);
                    if (columnValues.get(param) != null)
                    {
                        columnValues.get(param).add(stringValue);
                    }
                    logger.info("After : " + columnValues + " : " + param + " : " + stringValue);
                }
            }
            for (String column : columnValues.keySet())
            {
                if (!columnValues.get(column).isEmpty())
                {
                    String actualValue = columnValues.get(column).toString();
                    actualValue = actualValue.substring(1, actualValue.length() - 1);
                    tempdoc.add(new Field(column, actualValue.split(","), true));
                }
            }
        }
    }


    /**
     * @param subscriberDetail
     * @param tempdoc
     * @param field
     */
    private void addFieldValue(Map<String, Method> methodMap_, Object object, Document tempdoc, String field)
    {
        Object value;
        Method getMethod = methodMap_.get(field);
        logger.trace("Method : " + getMethod);
        value = invokeGetterMethod(getMethod, object);
        logger.debug("Method return value : " + value);
        String stringValue = String.valueOf(value);
        if (StringUtils.isNotBlank(stringValue))
        {
            tempdoc.addText(field, String.valueOf(value));
        }
    }


    private Object invokeGetterMethod(Method getMethod, Object obj)
    {
        try
        {
            if (obj != null && getMethod != null)
            {
                return getMethod.invoke(obj);
            }
            else
            {
                return "";
            }
        }
        catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e)
        {
            logger.debug(e);
        }
        return "";
    }


    public List<String> getConfiguredFields()
    {
        List<String> fieldList = new ArrayList<String>();
        String[] entityArray = getConfiguredEntities();
        if (entityArray != null)
        {
            for (String entity : entityArray)
            {
                String[] fileds = configJSON.getString(entity).split(",");
                for (String field : fileds)
                {
                    fieldList.add(field);
                }
            }
        }
        return fieldList;
    }


    public static String[] getSearchColumns()
    {
        return SEARCH_COLUMNS.clone();
    }
}