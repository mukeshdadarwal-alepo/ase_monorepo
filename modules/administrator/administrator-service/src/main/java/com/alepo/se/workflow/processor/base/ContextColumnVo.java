/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class ContextColumnVo is used to instantiate a context column VO and return the source column and destination key.
 */
public class ContextColumnVo
{

    /** The entity class. */
    private String entityClass;
    /** The source key. */
    private String sourceKey;
    /** The source column. */
    private String sourceColumn;
    /** The destination column. */
    private String destinationColumn;
    /** The destination key. */
    private String destinationKey;
    /** The config group. */
    private String configGroup;


    /**
     * Instantiates a new context column vo.
     */
    public ContextColumnVo()
    {
    }


    /**
     * Returns the entity class.
     * 
     * @return the entity class
     */
    public String getEntityClass()
    {
        return entityClass;
    }


    /**
     * Sets the entity class.
     * 
     * @param entityClass the new entity class
     */
    public void setEntityClass(String entityClass)
    {
        this.entityClass = entityClass;
    }


    /**
     * Returns the source column.
     * 
     * @return the source column
     */
    public String getSourceColumn()
    {
        return sourceColumn;
    }


    /**
     * Sets the source column.
     * 
     * @param sourceColumn the new source column
     */
    public void setSourceColumn(String sourceColumn)
    {
        this.sourceColumn = sourceColumn;
    }


    /**
     * Returns the destination column.
     * 
     * @return the destination column
     */
    public String getDestinationColumn()
    {
        return destinationColumn;
    }


    /**
     * Sets the destination column.
     * 
     * @param destinationColumn the new destination column
     */
    public void setDestinationColumn(String destinationColumn)
    {
        this.destinationColumn = destinationColumn;
    }


    /**
     * Creates the context vo.
     * 
     * @param jsonObject the json object
     * @return the context column vo
     * @throws ClassNotFoundException the class not found exception
     */
    public static ContextColumnVo createContextVO(JSONObject jsonObject) throws ClassNotFoundException
    {
        ContextColumnVo contextVO = new ContextColumnVo();
        contextVO.setEntityClass(jsonObject.getString("entityClass"));
        contextVO.setSourceColumn(GetterUtil.getString(jsonObject.getString("sourceColumn"), ""));
        contextVO.setDestinationColumn(GetterUtil.getString(jsonObject.getString("destinationColumn"), ""));
        contextVO.setConfigGroup(GetterUtil.getString(jsonObject.getString("configGroup"), ""));
        if (jsonObject.has("sourceKey"))
        {
            contextVO.setSourceKey(GetterUtil.getString(jsonObject.getString("sourceKey"), ""));
        }
        else
        {
            contextVO.setSourceKey(contextVO.getSourceColumn());
        }
        if (jsonObject.has("destinationKey"))
        {
            contextVO.setDestinationKey(GetterUtil.getString(jsonObject.getString("destinationKey"), ""));
        }
        else
        {
            contextVO.setDestinationKey(contextVO.getDestinationColumn());
        }
        return contextVO;
    }


    /**
     * Returns the config group.
     * 
     * @return the config group
     */
    public String getConfigGroup()
    {
        return configGroup;
    }


    /**
     * Sets the config group.
     * 
     * @param configGroup the new config group
     */
    public void setConfigGroup(String configGroup)
    {
        this.configGroup = configGroup;
    }


    public String getSourceKey()
    {
        return sourceKey;
    }


    public void setSourceKey(String sourceKey)
    {
        this.sourceKey = sourceKey;
    }


    /**
     * @return the destinationKey
     */
    protected String getDestinationKey()
    {
        return destinationKey;
    }


    /**
     * @param destinationKey the destinationKey to set
     */
    protected void setDestinationKey(String destinationKey)
    {
        this.destinationKey = destinationKey;
    }
}
