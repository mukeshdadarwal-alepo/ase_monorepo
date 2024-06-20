package com.alepo.se.workflow.processor.base;

import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Represents a value object for a context column within the application.
 *
 * This class provides the necessary properties and methods to manage the information
 * about a column such as its source column name and associated entity class. It acts as a
 * data transfer object between different layers of the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ContextColumnVo
{

    private String entityClass;
    private String sourceKey;
    private String sourceColumn;
    private String destinationColumn;
    private String destinationKey;
    private String configGroup;


    /**
     * Constructor for the ContextColumnVo class. Initializes a new instance of the
     * ContextColumnVo class, setting up the default state for the context column object.
     *
     * @AIGeneratedComment.
     */
    public ContextColumnVo()
    {
    }


    /**
     * Retrieves the name of the entity class associated with this context column. This
     * name helps in identifying which domain model the column is related to within the
     * application.
     *
     * @return The name of the associated entity class.
     *
     * @AIGeneratedComment.
     */
    public String getEntityClass()
    {
        return entityClass;
    }


    /**
     * Sets the name of the entity class associated with this context column. The entity
     * class name is used to link the context column to a specific domain model within the
     * application.
     *
     * @param entityClass The name of the entity class to associate with this context
     *            column.
     *
     * @AIGeneratedComment.
     */
    public void setEntityClass(String entityClass)
    {
        this.entityClass = entityClass;
    }


    /**
     * Retrieves the source column name for the context column. The source column name is
     * the identifier used in the data source from which the column value is obtained.
     *
     * @return The name of the source column.
     *
     * @AIGeneratedComment.
     */
    public String getSourceColumn()
    {
        return sourceColumn;
    }


    /**
     * Sets the name of the source column for data extraction. This column name is used to
     * specify from which column data should be extracted in the source.
     *
     * @param sourceColumn The name of the source column.
     *
     * @AIGeneratedComment.
     */
    public void setSourceColumn(String sourceColumn)
    {
        this.sourceColumn = sourceColumn;
    }


    /**
     * Gets the name of the destination column for data mapping. This column name
     * indicates where data will be placed in the destination.
     *
     * @return The name of the destination column.
     *
     * @AIGeneratedComment.
     */
    public String getDestinationColumn()
    {
        return destinationColumn;
    }


    /**
     * Sets the name of the destination column for data mapping. This column name is used
     * to specify where data should be placed in the destination.
     *
     * @param destinationColumn The name of the destination column.
     *
     * @AIGeneratedComment.
     */
    public void setDestinationColumn(String destinationColumn)
    {
        this.destinationColumn = destinationColumn;
    }


    /**
     * Creates a new ContextColumnVo instance from a given JSON object. This static method
     * parses the JSON object to extract relevant information and initializes a
     * ContextColumnVo object.
     *
     * @param jsonObject The JSON object containing context column data.
     * @return A new instance of ContextColumnVo populated with data from the JSON object.
     * @throws ClassNotFoundException If the class defined in the JSON object cannot be
     *             found.
     *
     * @AIGeneratedComment.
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
     * Retrieves the configuration group name for this context. Configuration groups help
     * in categorizing and managing related configurations.
     *
     * @return The name of the configuration group.
     *
     * @AIGeneratedComment.
     */
    public String getConfigGroup()
    {
        return configGroup;
    }


    /**
     * Sets the configuration group name for this context. The configuration group is a
     * categorization that can be used to group similar configurations together.
     *
     * @param configGroup The name of the configuration group to be set.
     *
     * @AIGeneratedComment.
     */
    public void setConfigGroup(String configGroup)
    {
        this.configGroup = configGroup;
    }


    /**
     * Gets the source key used in the data extraction process. This key is used to access
     * the source field or property from which data is being retrieved.
     *
     * @return The source key.
     *
     * @AIGeneratedComment.
     */
    public String getSourceKey()
    {
        return sourceKey;
    }


    /**
     * Assigns the source key used in the data extraction process. This key is used to
     * identify the source field or property from which data is retrieved.
     *
     * @param sourceKey The key representing the source field or property.
     *
     * @AIGeneratedComment.
     */
    public void setSourceKey(String sourceKey)
    {
        this.sourceKey = sourceKey;
    }


    /**
     * Retrieves the destination key used in the mapping process. This key corresponds to
     * the target location where the data is stored.
     *
     * @return The destination key.
     *
     * @AIGeneratedComment.
     */
    protected String getDestinationKey()
    {
        return destinationKey;
    }


    /**
     * Sets the destination key used in the mapping process. This key is used to identify
     * the target location where the data should be stored.
     *
     * @param destinationKey The key representing the destination field or identifier.
     *
     * @AIGeneratedComment.
     */
    protected void setDestinationKey(String destinationKey)
    {
        this.destinationKey = destinationKey;
    }
}
