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


/**
 * The LogHelper class provides static utility methods for logging.
 * 
 * This class contains methods for logging various types of information and is typically
 * used throughout the application to maintain a consistent logging approach. It may
 * include methods for logging exceptions, context states, and general debug information.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LogHelper
{
    private static final String MASK_VALUE = "*****";

    /**
     * Logs the current state of the DelegateContext to the provided logger instance. This
     * method is typically used for debugging or auditing purposes, where the internal
     * state of the DelegateContext needs to be recorded.
     * 
     * @param ctx The DelegateContext whose state is to be logged.
     * @param logger_ The logger instance where the context state will be logged.
     *
     * @AIGeneratedComment.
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
        // TODO: NEED to fix the memory leak issue in line ctx.setLastLoggedKeyParamMap();
       // ctx.setLastLoggedKeyParamMap();
    }


    /**
     * Creates a clone of the provided map using a ConcurrentSkipListMap to ensure
     * thread-safe access. This method is used to duplicate the contents of a given map
     * into a new ConcurrentSkipListMap, which is a concurrent variant of TreeMap. The
     * resulting map is sorted according to the natural ordering of its keys and can be
     * safely accessed by multiple threads.
     * 
     * @param keyparamMap the map to be cloned.
     * @return a ConcurrentSkipListMap containing all entries from the input map.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static ConcurrentSkipListMap<String, Object> cloneMap(Map<String, Object> keyparamMap)
    {
        ConcurrentSkipListMap<String, Object> contextMap = new ConcurrentSkipListMap<String, Object>();
        if (keyparamMap != null)
        {
            contextMap = new ConcurrentSkipListMap<String, Object>(keyparamMap);

            // Find and process case-insensitive matches
            for (String key : contextMap.keySet()) {
                if ("password".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("encryptedPassword".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("pin".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("confirmPassword".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("nasSecret".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("encryptedSecret".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("secret".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> MASK_VALUE);
                }
                if ("oldObjectList".equalsIgnoreCase(key)) {
                    contextMap.computeIfPresent(key, (k, v) -> {
                        if (v instanceof List) {
                            List<Object> oldObjectList = (List<Object>) v;
                            List<Map> collect = oldObjectList.stream().filter(item -> (item instanceof BaseModel))
                                    .map(mapper -> ((BaseModel) mapper).getModelAttributes()).collect(Collectors.toList());
                            System.out.println("EMSRestImpl.post()");
                            return collect;
                        }
                        return v;
                    });
                }
            }

            // Converting the model object and hiding sensitive information
            Map<String, Object> modelObjectMap = contextMap.entrySet().stream()
                    .filter(entry -> entry.getValue() instanceof BaseModel)
                    .collect(Collectors.toMap(Map.Entry::getKey, e -> {
                        Map map = ((BaseModel) e.getValue()).getModelAttributes();
                        map.values().removeAll(Collections.singleton(StringPoolExt.EMPTY));

                        // Process the model attributes
                        for (Object mapKey : map.keySet()) {
                            String keyStr = String.valueOf(mapKey);
                            if ("password".equalsIgnoreCase(keyStr) ||
                                "encryptedPassword".equalsIgnoreCase(keyStr) ||
                                "pin".equalsIgnoreCase(keyStr) ||
                                "confirmPassword".equalsIgnoreCase(keyStr) ||
                                "nasSecret".equalsIgnoreCase(keyStr) ||
                                "secret".equalsIgnoreCase(keyStr) ||
                                "encryptedSecret".equalsIgnoreCase(keyStr)) {
                                map.put(mapKey, MASK_VALUE);
                            }
                        }
                        return map;
                    }));
            contextMap.putAll(modelObjectMap);
        }
        return contextMap;
    }


    /**
     * Logs the provided DelegateResponse using the given Log instance. This method is
     * responsible for outputting the contents of a DelegateResponse object to a log,
     * allowing for monitoring and debugging of responses in the system. It utilizes the
     * provided logger to perform the actual logging.
     * 
     * @param response the DelegateResponse object to log.
     * @param logger_ the Log instance to use for logging the response.
     *
     * @AIGeneratedComment.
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
     * Creates a JSON object that represents the differences between entries in two maps.
     * This method takes a map of differences, where each entry contains the differing
     * values from two original maps, and converts it into a JSON object. This can be
     * useful for highlighting changes or inconsistencies between two data sets.
     * 
     * @param entriesDiffering the map containing the differences to be appended to the
     *            JSON object.
     * @return a JSONObject representing the differences between map entries.
     *
     * @AIGeneratedComment.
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
     * Converts a map into a JSON object by appending each map entry as a key-value pair.
     * This method is used to serialize a map into a JSON format, which can be useful for
     * logging or transferring data in a structured form.
     * 
     * @param printMap the map to be converted to JSON.
     * @return a JSONObject representing the contents of the map.
     *
     * @AIGeneratedComment.
     */
    private static JSONObject appendMapString(Map<String, Object> printMap)
    {
        return JSONFactoryUtil.createJSONObject(printMap);
    }


    /**
     * Creates a map that contains the differences between two other maps. This method
     * compares the entries of two maps and produces a MapDifference object that
     * encapsulates the differences between them, including entries that are only present
     * in one map or the other, and entries that are present in both but differ in value.
     * 
     * @param left the first map to compare.
     * @param right the second map to compare.
     * @return a MapDifference object representing the differences between the two input
     *         maps.
     *
     * @AIGeneratedComment.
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
     * A subclass of Equivalence that provides a basic equivalence strategy for any
     * Object. This class defines the strategy for determining the equivalence of two
     * objects and calculating their hash code. It is marked as Serializable to allow
     * instances of this class to be serialized.
     *
     * @AIGeneratedComment.
     */
    static final class Equals extends Equivalence<Object> implements Serializable
    {

        /**
         * The singleton instance of the Equals class which provides a basic object
         * equivalence strategy. This instance is used to provide a standard object
         * equivalence check, typically based on the equals method of the objects being
         * compared.
         *
         * @AIGeneratedComment.
         */
        static final Equals INSTANCE = new Equals();
        private static final long serialVersionUID = 1L;


        /**
         * Determines whether two objects are considered equivalent under this equivalence
         * strategy. This method is called to compare two objects for equivalence. The
         * actual equivalence logic is implemented here and can vary between different
         * implementations of the Equivalence class.
         * 
         * @param a the first object to compare.
         * @param b the second object to compare.
         * @return true if the objects are considered equivalent; false otherwise.
         *
         * @AIGeneratedComment.
         */
        protected boolean doEquivalent(Object a, Object b)
        {
            return String.valueOf(a).equalsIgnoreCase(String.valueOf(b));
        }


        /**
         * Computes the hash code for the provided object according to the equivalence
         * strategy. This method is used to calculate the hash code for an object in a way
         * that is consistent with the equivalence relation defined by the Equivalence
         * class.
         * 
         * @param o the object to compute the hash code for.
         * @return the computed hash code.
         *
         * @AIGeneratedComment.
         */
        public int doHash(Object o)
        {
            return System.identityHashCode(o);
        }


        /**
         * Ensures that the serialization mechanism always returns the same instance,
         * maintaining the singleton property. This method is invoked when the Equals
         * instance is deserialized to ensure that the deserialized instance replaces
         * itself with the static INSTANCE to maintain the singleton pattern.
         * 
         * @return the instance corresponding to the serialized object.
         *
         * @AIGeneratedComment.
         */
        private Object readResolve()
        {
            return INSTANCE;
        }
    }
}
