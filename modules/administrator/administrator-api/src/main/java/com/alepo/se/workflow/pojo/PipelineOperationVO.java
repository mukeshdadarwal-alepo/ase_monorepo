/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.pojo;

import java.util.LinkedList;


// TODO: Auto-generated Javadoc
/**
 * The class PipelineOperationVO is used to instantiate a pipeline operation and returns the operation index, name and description.
 */
public class PipelineOperationVO
{

    /** The operation name. */
    private String operationName;
    /** The operation index. */
    private long operationIndex;
    /** The processors. */
    private LinkedList<PipelineProcessorVO> processors;
    /** The operation description. */
    private String operationDescription;
    
    /** The field permission key. */
    private String fieldPermissionKey;


    /**
     * Instantiates a new pipeline operation VO.
     * 
     * @param operationName2 the operation name2
     * @param operationIndex2 the operation index2
     */
    public PipelineOperationVO(String operationName2, long operationIndex2)
    {
        this.operationName = operationName2;
        operationIndex = operationIndex2;
    }


    /**
     * Returns the operation name.
     * 
     * @return the operation name
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Returns the processor.
     * 
     * @return the processors
     */
    public LinkedList<PipelineProcessorVO> getProcessors()
    {
        return processors;
    }


    /**
     * Sets the operation name.
     * 
     * @param operationName the new operation name
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Sets the processor.
     * 
     * @param processors the new processors
     */
    public void setProcessors(LinkedList<PipelineProcessorVO> processors)
    {
        this.processors = processors;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        return "operation : {\"operationName\" :\"" + operationName + "\",\"operationIndex\" :\"" + operationIndex
                + "\",\"operationDescription\" :\"" + operationDescription + "\",\"fieldPermissionKey\" :\"" + fieldPermissionKey
                + "\", \"processors\":" + processors + "}";
    }


    /**
     * Sets the operation index.
     * 
     * @param operationIndex the new operation index
     */
    public void setOperationIndex(long operationIndex)
    {
        this.operationIndex = operationIndex;
    }


    /**
     * Returns the operation index.
     * 
     * @return the operation index
     */
    public long getOperationIndex()
    {
        return operationIndex;
    }


    /**
     * Sets the operation description.
     * 
     * @param operationDescription the new operation description
     */
    public void setOperationDescription(String operationDescription)
    {
        this.operationDescription = operationDescription;
    }


    /**
     * Returns the operation description.
     * 
     * @return the operation description
     */
    public String getOperationDescription()
    {
        return this.operationDescription;
    }


    /**
     * Returns the field permission key.
     *
     * @return the field permission key
     */
    public String getFieldPermissionKey()
    {
        return fieldPermissionKey;
    }


    /**
     * Sets the field permission key.
     *
     * @param fieldPermissionKey the new field permission key
     */
    public void setFieldPermissionKey(String fieldPermissionKey)
    {
        this.fieldPermissionKey = fieldPermissionKey;
    }
}
