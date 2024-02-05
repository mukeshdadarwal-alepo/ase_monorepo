package com.alepo.se.administrator.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.text.DecimalFormat;


public class DecimalFormatSerializer implements JsonSerializer<DecimalFormat>
{

    public JsonElement serialize(DecimalFormat data, Type typeOfSrc, JsonSerializationContext context)
    {
        return new JsonPrimitive(data.toString());
    }
}