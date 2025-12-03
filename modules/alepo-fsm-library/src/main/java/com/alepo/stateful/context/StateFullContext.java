package com.alepo.stateful.context;

import java.util.Date;
import java.util.Map;

import com.liferay.portal.kernel.model.User;


/**
 * Do we need interface for Context? The object of this class is passed across the Guards,
 * Performers and OnExitPerformers for the consistent argument passing.
 * 
 * @author ManMohan Vyas
 * 
 */
public interface StateFullContext
{

    boolean isInternal();


    void setUser(User user);


    User getUser();


    Object getValue(String key);


    String getStringValue(String key);


    Object getValue(String key, String defaultValue);


    boolean containsKey(String key);


    void setValue(String key, Object value);


    void overRideOldObjectValue(String key, Object value);


    void setOperationCode(String operationCode);


    String getOperationCode();


    Map<String, Object> getKeyparamMap();


    void setSource(String source);


    String getSource();


    Date getDateStamp() throws Exception;


    void setDateStamp(Date date) throws Exception;


    Map<String, String[]> getHTTPParameterMap();


    void putHTTPParameterMap(Map<String, String[]> parameterMap);
}
