/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.batchjob.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ExportTemplate}.
 * </p>
 *
 * @author Jitendra Jaware
 * @see ExportTemplate
 * @generated
 */
public class ExportTemplateWrapper extends BaseModelWrapper<ExportTemplate> implements ExportTemplate, ModelWrapper<ExportTemplate>
{

    public ExportTemplateWrapper(ExportTemplate exportTemplate)
    {
        super(exportTemplate);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("templateIndex", getTemplateIndex());
        attributes.put("templateName", getTemplateName());
        attributes.put("templateDescription", getTemplateDescription());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("lastUpdatedBy", getLastUpdatedBy());
        attributes.put("lastUpdatedOn", getLastUpdatedOn());
        attributes.put("tplTables", getTplTables());
        attributes.put("selectedFields", getSelectedFields());
        attributes.put("whereClause", getWhereClause());
        attributes.put("outputFormat", getOutputFormat());
        attributes.put("queryType", getQueryType());
        attributes.put("queryId", getQueryId());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long templateIndex = (Long) attributes.get("templateIndex");
        if (templateIndex != null)
        {
            setTemplateIndex(templateIndex);
        }
        String templateName = (String) attributes.get("templateName");
        if (templateName != null)
        {
            setTemplateName(templateName);
        }
        String templateDescription = (String) attributes.get("templateDescription");
        if (templateDescription != null)
        {
            setTemplateDescription(templateDescription);
        }
        String createdBy = (String) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        String lastUpdatedBy = (String) attributes.get("lastUpdatedBy");
        if (lastUpdatedBy != null)
        {
            setLastUpdatedBy(lastUpdatedBy);
        }
        Date lastUpdatedOn = (Date) attributes.get("lastUpdatedOn");
        if (lastUpdatedOn != null)
        {
            setLastUpdatedOn(lastUpdatedOn);
        }
        String tplTables = (String) attributes.get("tplTables");
        if (tplTables != null)
        {
            setTplTables(tplTables);
        }
        String selectedFields = (String) attributes.get("selectedFields");
        if (selectedFields != null)
        {
            setSelectedFields(selectedFields);
        }
        String whereClause = (String) attributes.get("whereClause");
        if (whereClause != null)
        {
            setWhereClause(whereClause);
        }
        Integer outputFormat = (Integer) attributes.get("outputFormat");
        if (outputFormat != null)
        {
            setOutputFormat(outputFormat);
        }
        Integer queryType = (Integer) attributes.get("queryType");
        if (queryType != null)
        {
            setQueryType(queryType);
        }
        String queryId = (String) attributes.get("queryId");
        if (queryId != null)
        {
            setQueryId(queryId);
        }
    }


    /**
     * Returns the company ID of this export template.
     *
     * @return the company ID of this export template
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the created by of this export template.
     *
     * @return the created by of this export template
     */
    @Override
    public String getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the last updated by of this export template.
     *
     * @return the last updated by of this export template
     */
    @Override
    public String getLastUpdatedBy()
    {
        return model.getLastUpdatedBy();
    }


    /**
     * Returns the last updated on of this export template.
     *
     * @return the last updated on of this export template
     */
    @Override
    public Date getLastUpdatedOn()
    {
        return model.getLastUpdatedOn();
    }


    /**
     * Returns the output format of this export template.
     *
     * @return the output format of this export template
     */
    @Override
    public int getOutputFormat()
    {
        return model.getOutputFormat();
    }


    /**
     * Returns the primary key of this export template.
     *
     * @return the primary key of this export template
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the query ID of this export template.
     *
     * @return the query ID of this export template
     */
    @Override
    public String getQueryId()
    {
        return model.getQueryId();
    }


    /**
     * Returns the query type of this export template.
     *
     * @return the query type of this export template
     */
    @Override
    public int getQueryType()
    {
        return model.getQueryType();
    }


    /**
     * Returns the selected fields of this export template.
     *
     * @return the selected fields of this export template
     */
    @Override
    public String getSelectedFields()
    {
        return model.getSelectedFields();
    }


    /**
     * Returns the template description of this export template.
     *
     * @return the template description of this export template
     */
    @Override
    public String getTemplateDescription()
    {
        return model.getTemplateDescription();
    }


    /**
     * Returns the template index of this export template.
     *
     * @return the template index of this export template
     */
    @Override
    public long getTemplateIndex()
    {
        return model.getTemplateIndex();
    }


    /**
     * Returns the template name of this export template.
     *
     * @return the template name of this export template
     */
    @Override
    public String getTemplateName()
    {
        return model.getTemplateName();
    }


    /**
     * Returns the tpl tables of this export template.
     *
     * @return the tpl tables of this export template
     */
    @Override
    public String getTplTables()
    {
        return model.getTplTables();
    }


    /**
     * Returns the where clause of this export template.
     *
     * @return the where clause of this export template
     */
    @Override
    public String getWhereClause()
    {
        return model.getWhereClause();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this export template.
     *
     * @param companyId the company ID of this export template
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the created by of this export template.
     *
     * @param createdBy the created by of this export template
     */
    @Override
    public void setCreatedBy(String createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the last updated by of this export template.
     *
     * @param lastUpdatedBy the last updated by of this export template
     */
    @Override
    public void setLastUpdatedBy(String lastUpdatedBy)
    {
        model.setLastUpdatedBy(lastUpdatedBy);
    }


    /**
     * Sets the last updated on of this export template.
     *
     * @param lastUpdatedOn the last updated on of this export template
     */
    @Override
    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        model.setLastUpdatedOn(lastUpdatedOn);
    }


    /**
     * Sets the output format of this export template.
     *
     * @param outputFormat the output format of this export template
     */
    @Override
    public void setOutputFormat(int outputFormat)
    {
        model.setOutputFormat(outputFormat);
    }


    /**
     * Sets the primary key of this export template.
     *
     * @param primaryKey the primary key of this export template
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the query ID of this export template.
     *
     * @param queryId the query ID of this export template
     */
    @Override
    public void setQueryId(String queryId)
    {
        model.setQueryId(queryId);
    }


    /**
     * Sets the query type of this export template.
     *
     * @param queryType the query type of this export template
     */
    @Override
    public void setQueryType(int queryType)
    {
        model.setQueryType(queryType);
    }


    /**
     * Sets the selected fields of this export template.
     *
     * @param selectedFields the selected fields of this export template
     */
    @Override
    public void setSelectedFields(String selectedFields)
    {
        model.setSelectedFields(selectedFields);
    }


    /**
     * Sets the template description of this export template.
     *
     * @param templateDescription the template description of this export template
     */
    @Override
    public void setTemplateDescription(String templateDescription)
    {
        model.setTemplateDescription(templateDescription);
    }


    /**
     * Sets the template index of this export template.
     *
     * @param templateIndex the template index of this export template
     */
    @Override
    public void setTemplateIndex(long templateIndex)
    {
        model.setTemplateIndex(templateIndex);
    }


    /**
     * Sets the template name of this export template.
     *
     * @param templateName the template name of this export template
     */
    @Override
    public void setTemplateName(String templateName)
    {
        model.setTemplateName(templateName);
    }


    /**
     * Sets the tpl tables of this export template.
     *
     * @param tplTables the tpl tables of this export template
     */
    @Override
    public void setTplTables(String tplTables)
    {
        model.setTplTables(tplTables);
    }


    /**
     * Sets the where clause of this export template.
     *
     * @param whereClause the where clause of this export template
     */
    @Override
    public void setWhereClause(String whereClause)
    {
        model.setWhereClause(whereClause);
    }


    @Override
    protected ExportTemplateWrapper wrap(ExportTemplate exportTemplate)
    {
        return new ExportTemplateWrapper(exportTemplate);
    }
}