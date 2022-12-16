package com.alepo.se.workflow.utils;

import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.google.common.base.Equivalence;
import com.google.common.collect.MapDifference;
import com.google.common.collect.MapDifference.ValueDifference;
import com.google.common.collect.Maps;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.model.BaseModel;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.stream.Collectors;


public class LogHelper
{

    /**
     * Logs the context.
     * 
     * @param ctx the ctx
     * @param logger_
     */
    public static void logContext(DelegateContext ctx, Log logger_)
    {
        ConcurrentSkipListMap<String, Object> contextMap = cloneMap(ctx.getKeyparamMap());
        ConcurrentSkipListMap<String, Object> lastLoggedKeyParamMap = cloneMap(ctx.getLastLoggedKeyParamMap());
        JSONObject requestContext = JSONFactoryUtil.createJSONObject();
        JSONObject logContext = JSONFactoryUtil.createJSONObject();
        logContext.put("operationCode", ctx.getOperationCode());
        logContext.put("source", ctx.getSource());
        //
        JSONObject newValues = JSONFactoryUtil.createJSONObject();
        JSONObject changedValues = JSONFactoryUtil.createJSONObject();
        try
        {
            if (!lastLoggedKeyParamMap.isEmpty())
            {
                MapDifference<String, Object> diff = createDifferenceMap(contextMap, lastLoggedKeyParamMap);
                if (diff != null)
                {
                    newValues = appendMapString(diff.entriesOnlyOnLeft());
                    changedValues = appendMapDiffence(diff.entriesDiffering());
                }
                else
                {
                    newValues = appendMapString(contextMap);
                }
            }
            else
            {
                newValues = appendMapString(contextMap);
            }
        }
        catch (Exception ex)
        {
            logger_.error("Failed to log modifed context, because " + ex.getMessage() + ". logging complete context.");
            newValues = appendMapString(contextMap);
        }
        logContext.put("newValues", newValues);
        logContext.put("changedValues", changedValues);
        logContext.put("inputParameters", contextMap);
        requestContext.put("requestContext", logContext);
        logger_.debug(requestContext.toString());
        ctx.setLastLoggedKeyParamMap();
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private static ConcurrentSkipListMap<String, Object> cloneMap(Map<String, Object> keyparamMap)
    {
        ConcurrentSkipListMap<String, Object> contextMap = new ConcurrentSkipListMap<String, Object>();
        if (keyparamMap != null)
        {
            contextMap = new ConcurrentSkipListMap<String, Object>(keyparamMap);
            contextMap.computeIfPresent("password", (key, value) -> "*****");
            contextMap.computeIfPresent("encryptedPassword", (key, value) -> "*****");
            contextMap.computeIfPresent("pin", (key, value) -> "*****");
            contextMap.computeIfPresent("oldObjectList", (key, value) -> {
                List<Object> oldObjectList = (List<Object>) value;
                List<Map> collect = oldObjectList.stream().filter(item -> (item instanceof BaseModel))
                        .map(mapper -> ((BaseModel) mapper).getModelAttributes()).collect(Collectors.toList());
                System.out.println("EMSRestImpl.post()");
                return collect;
            });
            // Converting the model object and hiding sensitive information
            Map<String, Object> modelObjectMap = contextMap.entrySet().stream().filter(entry -> entry.getValue() instanceof BaseModel)
                    .collect(Collectors.toMap(Map.Entry::getKey, e -> {
                        Map map = ((BaseModel) e.getValue()).getModelAttributes();
                        map.values().removeAll(Collections.singleton(StringPoolExt.EMPTY));
                        map.computeIfPresent("password", (key, value) -> "*****");
                        map.computeIfPresent("encryptedPassword", (key, value) -> "*****");
                        map.computeIfPresent("pin", (key, value) -> "*****");
                        return map;
                    }));
            contextMap.putAll(modelObjectMap);
        }
        return contextMap;
    }


    /**
     * Logs the response.
     * 
     * @param response the response
     * @param logger_
     */
    public static void logResponse(DelegateResponse response, Log logger_)
    {
        ConcurrentSkipListMap<String, Object> responseMap = cloneMap(response.getKeyparamMap());
        JSONObject createJSONObject = JSONFactoryUtil.createJSONObject();
        createJSONObject.put("responseCode", response.getStatusCode());
        createJSONObject.put("responseMessage", response.getStatusMessage());
        createJSONObject.put("statusKey", response.getStatusKey());
        createJSONObject.put("outputParameters", responseMap);
        JSONObject contextResponse = JSONFactoryUtil.createJSONObject();
        contextResponse.put("ContextResponse", createJSONObject);
        logger_.debug(contextResponse.toString());
    }


    /**
     * Appends the map difference.
     * 
     * @param buff the buff
     * @param entriesDiffering the entries differing
     */
    private static JSONObject appendMapDiffence(Map<String, ValueDifference<Object>> entriesDiffering)
    {
        JSONObject changedValues = JSONFactoryUtil.createJSONObject();
        for (Entry<String, ValueDifference<Object>> entry : entriesDiffering.entrySet())
        {
            JSONObject changedValue = JSONFactoryUtil.createJSONObject();
            changedValue.put("oldValue", entry.getValue().leftValue());
            changedValue.put("newValue", entry.getValue().rightValue());
            changedValues.put(entry.getKey(), changedValue);
        }
        return changedValues;
    }


    /**
     * Appends the map string.
     * 
     * @param buff the buff
     * @param printMap the print map
     */
    private static JSONObject appendMapString(Map<String, Object> printMap)
    {
        return JSONFactoryUtil.createJSONObject(printMap);
    }


    /**
     * Creates the map difference.
     * 
     * @param left the left
     * @param right the right
     * @return the map difference
     */
    public static MapDifference<String, Object> createDifferenceMap(Map<String, Object> left, Map<String, Object> right)
    {
        try
        {
            MapDifference<String, Object> diff = Maps.difference(left, right, Equals.INSTANCE);
            return diff;
        }
        catch (Exception ex)
        {
            // logger.error(ex);
        }
        return null;
    }

    /**
     * The class Equals.
     */
    static final class Equals extends Equivalence<Object> implements Serializable
    {

        /** The Constant INSTANCE. */
        static final Equals INSTANCE = new Equals();
        /** The Constant serialVersionUID. */
        private static final long serialVersionUID = 1L;


        /*
         * (non-Javadoc)
         * 
         * @see com.google.common.base.Equivalence#doEquivalent(java.lang.Object,
         * java.lang.Object)
         */
        protected boolean doEquivalent(Object a, Object b)
        {
            return String.valueOf(a).equalsIgnoreCase(String.valueOf(b));
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.google.common.base.Equivalence#doHash(java.lang.Object)
         */
        public int doHash(Object o)
        {
            return System.identityHashCode(o);
        }


        /**
         * Reads and resolves.
         * 
         * @return the object
         */
        private Object readResolve()
        {
            return INSTANCE;
        }
    }
}
