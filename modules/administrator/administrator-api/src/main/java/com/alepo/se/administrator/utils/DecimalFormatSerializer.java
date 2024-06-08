package com.alepo.se.administrator.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.text.DecimalFormat;


/**
 * The DecimalFormatSerializer class is responsible for converting DecimalFormat objects
 * into their JSON representation.
 *
 * It implements the JsonSerializer interface provided by the Gson library, enabling it to
 * be used for custom serialization of DecimalFormat objects when converting Java objects
 * to JSON strings. This is particularly useful when the default serialization process
 * does not meet the requirements or when a specific format for numbers is needed in the
 * JSON output.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DecimalFormatSerializer implements JsonSerializer<DecimalFormat>
{

    /**
     * Serializes a DecimalFormat object into its JSON representation. This method takes a
     * DecimalFormat instance, the specific generic source type, and the serialization
     * context and returns the JSON element that can be used to represent the
     * DecimalFormat as a JSON object.
     * 
     * @param data The DecimalFormat object to be serialized to JSON.
     * @param typeOfSrc The specific generic source type for the serialization (not used
     *            in this implementation).
     * @param context The context of the JSON serialization process.
     * @return The serialized JSON element representing the
     *         DecimalFormat. @AIGeneratedComment.
     */
    public JsonElement serialize(DecimalFormat data, Type typeOfSrc, JsonSerializationContext context)
    {
        return new JsonPrimitive(data.toString());
    }
}