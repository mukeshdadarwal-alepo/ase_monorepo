package com.alepo.se.workflow.utils;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.google.common.base.Equivalence;
import com.google.common.collect.MapDifference;
import com.google.common.collect.MapDifference.ValueDifference;
import com.google.common.collect.Maps;
import com.liferay.portal.kernel.log.Log;

import java.io.Serializable;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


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
        if (logger_.isDebugEnabled())
        {
            String transactioId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            String subscriberId = UIHelper.getNonNullStringValue(MDC.get("subscriberId"));
            String subscriberIndex = UIHelper.getNonNullStringValue(MDC.get("subscriberIndex"));
            StringBuffer buff = new StringBuffer(
                    "\n-------- Input Parameters - " + transactioId + " - " + subscriberId + " - " + subscriberIndex + "   --------");
            buff.append("\nOperationCode=" + ctx.getOperationCode());
            buff.append("\nSource=" + ctx.getSource());
            try
            {
                if (ctx.getLastLoggedKeyParamMap() != null && !ctx.getLastLoggedKeyParamMap().isEmpty())
                {
                    MapDifference<String, Object> diff = createDifferenceMap(ctx.getKeyparamMap(), ctx.getLastLoggedKeyParamMap());
                    if (diff != null)
                    {
                        appendMapString(buff, diff.entriesOnlyOnLeft());
                        appendMapDiffence(buff, diff.entriesDiffering());
                    }
                    else
                    {
                        appendMapString(buff, ctx.getKeyparamMap());
                    }
                }
                else
                {
                    appendMapString(buff, ctx.getKeyparamMap());
                }
            }
            catch (Exception ex)
            {
                logger_.error("Failed to log modifed context, because " + ex.getMessage() + ". logging complete context.");
                appendMapString(buff, ctx.getKeyparamMap());
            }
            buff.append("\n--------------------------------");
            logger_.debug(buff.toString());
            ctx.setLastLoggedKeyParamMap();
        }
    }


    /**
     * Logs the response.
     * 
     * @param response the response
     * @param logger_
     */
    public static void logResponse(DelegateResponse response, Log logger_)
    {
        StringBuffer buff = new StringBuffer("\n----- Output Parameters for thread : " + Thread.currentThread().getName() + " starts--------");
        buff.append("\nResponse Code=" + response.getStatusCode());
        buff.append("\nResponse Message=" + response.getStatusMessage());
        for (Map.Entry<String, Object> mapEntry : response.getKeyparamMap().entrySet())
        {
            if (!StringUtils.isEmpty(String.valueOf(mapEntry.getValue())) && !mapEntry.getKey().toLowerCase().contains("password")
                    && !mapEntry.getKey().toLowerCase().contains("pin"))
            {
                buff.append("\n" + mapEntry.getKey() + "=" + mapEntry.getValue());
            }
        }
        buff.append("\n------------------ Output Parameters for thread : " + Thread.currentThread().getName() + " ends --------------");
        logger_.debug(buff.toString());
    }


    /**
     * Appends the map difference.
     * 
     * @param buff the buff
     * @param entriesDiffering the entries differing
     */
    private static void appendMapDiffence(StringBuffer buff, Map<String, ValueDifference<Object>> entriesDiffering)
    {
        if (!entriesDiffering.isEmpty())
        {
            buff.append("\n--- Changed Values ---");
            for (Entry<String, ValueDifference<Object>> mapEntry : entriesDiffering.entrySet())
            {
                if (!mapEntry.getKey().toLowerCase().equals("rowmap"))
                {
                    if (!mapEntry.getKey().toLowerCase().contains("password"))
                    {
                        if (mapEntry.getValue().rightValue() instanceof String && mapEntry.getValue().leftValue() instanceof String)
                        {
                            buff.append("\n" + mapEntry.getKey() + " = [Old Value : " + mapEntry.getValue().rightValue() + "] [New Value : "
                                    + mapEntry.getValue().leftValue() + "]");
                        }
                        else
                        {
                            buff.append("\n" + mapEntry.getKey() + " = \n[Old Value : " + mapEntry.getValue().rightValue() + "] \n[New Value : "
                                    + mapEntry.getValue().leftValue() + "]");
                        }
                    }
                }
                else
                {
                    buff.append("\n" + mapEntry.getKey() + " = \n[Old Value :");
                    Map<String, String>[] maps = (Map[]) mapEntry.getValue().rightValue();
                    if (maps != null)
                    {
                        for (Map<String, String> map : maps)
                        {
                            buff.append("[");
                            buff.append(map.toString());
                            buff.append("]");
                        }
                    }
                    buff.append("\n[New Value :");
                    maps = (Map[]) mapEntry.getValue().leftValue();
                    if (maps != null)
                    {
                        for (Map<String, String> map : maps)
                        {
                            buff.append("[");
                            buff.append(map.toString());
                            buff.append("]");
                        }
                    }
                }
            }
        }
    }


    /**
     * Appends the map string.
     * 
     * @param buff the buff
     * @param printMap the print map
     */
    private static void appendMapString(StringBuffer buff, Map<String, Object> printMap)
    {
        if (!printMap.isEmpty())
        {
            buff.append("\n--- Newly Added Values ---");
            for (Map.Entry<String, Object> mapEntry : printMap.entrySet())
            {
                if (!mapEntry.getKey().toLowerCase().startsWith("rollback"))
                {
                    if (!mapEntry.getKey().toLowerCase().equals("rowmap"))
                    {
                        if (!StringUtils.isEmpty(String.valueOf(mapEntry.getValue())) && !mapEntry.getKey().toLowerCase().contains("password")
                                && !mapEntry.getKey().toLowerCase().contains("pin"))
                        {
                            buff.append("\n" + mapEntry.getKey() + " = " + mapEntry.getValue());
                        }
                    }
                    else
                    {
                        buff.append("\n" + mapEntry.getKey() + " = ");
                        Map<String, String>[] maps = (Map[]) mapEntry.getValue();
                        for (Map<String, String> map : maps)
                        {
                            buff.append("[");
                            buff.append(map.toString());
                            buff.append("]");
                        }
                    }
                }
            }
        }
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
