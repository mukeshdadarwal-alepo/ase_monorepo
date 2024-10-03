package com.alepo.se.workflow.pojo;

import java.util.LinkedList;


/**
 * Represents a single operation within a pipeline of operations.
 *
 * The PipelineOperationVO class encapsulates the details of an individual operation
 * within a larger processing pipeline. It stores information such as the name of the
 * operation and its index within the sequence of operations. This class is often used in
 * systems where operations need to be managed and executed in a specific order.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineOperationVO
{

    private String operationName;
    private long operationIndex;
    private LinkedList<PipelineProcessorVO> processors;
    private String operationDescription;
    private String fieldPermissionKey;


    /**
     * Constructs a new PipelineOperationVO with the specified name and index.
     *
     * This constructor initializes a new instance of PipelineOperationVO with the given
     * operation name and index. The operation name is used to identify the operation,
     * while the index represents its position within a sequence of operations.
     *
     * @param operationName2 The name of the pipeline operation.
     * @param operationIndex2 The index of the pipeline operation within a
     *            sequence. 
 *
 * @AIGeneratedComment.
     */
    public PipelineOperationVO(String operationName2, long operationIndex2)
    {
        this.operationName = operationName2;
        operationIndex = operationIndex2;
    }


    /**
     * Retrieves the name of the pipeline operation.
     *
     * This method is used to obtain the operation name associated with the current
     * instance of PipelineOperationVO. It is typically used for logging, display
     * purposes, or when referencing the operation in a collection.
     *
     * @return The name of the pipeline operation. 
 *
 * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Retrieves the list of processors associated with this operation. Each processor in
     * the list is responsible for a specific task within the operation's workflow.
     *
     * @return A LinkedList of PipelineProcessorVO objects representing the
     *         processors. 
 *
 * @AIGeneratedComment.
     */
    public LinkedList<PipelineProcessorVO> getProcessors()
    {
        return processors;
    }


    /**
     * Sets the name for this operation. The operation name is used to uniquely identify
     * and reference the operation within a system.
     *
     * @param operationName The name of the operation. 
 *
 * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Assigns a list of processors to this operation. The processors are responsible for
     * executing tasks associated with the operation in a defined sequence.
     *
     * @param processors A LinkedList of PipelineProcessorVO objects representing the
     *            sequence of processors. 
 *
 * @AIGeneratedComment.
     */
    public void setProcessors(LinkedList<PipelineProcessorVO> processors)
    {
        this.processors = processors;
    }


    /**
     * Provides a string representation of the object. This method overrides the default
     * toString method and is used to give a textual snapshot of the object's current
     * state.
     *
     * @return A string description of the object. 
 *
 * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "operation : {\"operationName\" :\"" + operationName + "\",\"operationIndex\" :\"" + operationIndex + "\",\"operationDescription\" :\""
                + operationDescription + "\",\"fieldPermissionKey\" :\"" + fieldPermissionKey + "\", \"processors\":" + processors + "}";
    }


    /**
     * Sets the index for this operation. The operation index specifies the position of
     * this operation within a sequence or process.
     *
     * @param operationIndex The numerical index representing the order of the
     *            operation. 
 *
 * @AIGeneratedComment.
     */
    public void setOperationIndex(long operationIndex)
    {
        this.operationIndex = operationIndex;
    }


    /**
     * Retrieves the index of the operation. The operation index is used to determine the
     * order of operations within a sequence or process.
     *
     * @return The index representing the order of this operation. 
 *
 * @AIGeneratedComment.
     */
    public long getOperationIndex()
    {
        return operationIndex;
    }


    /**
     * Sets the description for this operation. The description should provide a clear
     * understanding of the operation's purpose and functionality.
     *
     * @param operationDescription A human-readable string describing the
     *            operation. 
 *
 * @AIGeneratedComment.
     */
    public void setOperationDescription(String operationDescription)
    {
        this.operationDescription = operationDescription;
    }


    /**
     * Gets the description of the operation. The operation description provides a
     * human-readable explanation of what the operation does.
     *
     * @return A string containing the description of the operation. 
 *
 * @AIGeneratedComment.
     */
    public String getOperationDescription()
    {
        return this.operationDescription;
    }


    /**
     * Retrieves the field permission key associated with this operation. The field
     * permission key is a unique identifier used to check access permissions.
     *
     * @return The field permission key. 
 *
 * @AIGeneratedComment.
     */
    public String getFieldPermissionKey()
    {
        return fieldPermissionKey;
    }


    /**
     * Sets the field permission key for this operation. The field permission key is used
     * to determine the access permissions for the associated field.
     *
     * @param fieldPermissionKey The key representing the field's
     *            permissions. 
 *
 * @AIGeneratedComment.
     */
    public void setFieldPermissionKey(String fieldPermissionKey)
    {
        this.fieldPermissionKey = fieldPermissionKey;
    }
}
