package com.alepo.se.crm.provisioning.custom.model;

import com.google.common.base.Objects;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * The ProvisioningCommandVO class represents a value object for provisioning commands. It
 * encapsulates all the necessary information required to execute a provisioning
 * operation, such as subscriber details, provisioning parameters, and transaction
 * information. It implements Cloneable to allow for the cloning of instances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningCommandVO implements Cloneable
{

    private long subscriberIndex;
    private String provisioningHook;
    private long serviceTransactionIndex;
    private String operationName;
    private long provisioningTargetIndex;
    private String provisioningTargetName;
    /**
     * A map that holds the provisioning parameters and their corresponding values. The
     * LinkedHashMap ensures that the insertion order of parameters is maintained, which
     * can be important for the processing order of the parameters in certain provisioning
     * systems.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> provisioningParameterMap = new LinkedHashMap<>();
    private long provisioningLogIndex;
    private String provisioningTransactionID;
    private Date dateOfProvisioning;
    private boolean async = true;
    private boolean basicAuth = false;
    private String targetServerUser;
    private String targetServerPassword;
    private String targetServerURL;
    private String scriptFilePath;
    private boolean skipProvisioning;
    private int retryCount = -1;
    private long companyId = 0;


    /**
     * Constructs a new ProvisioningCommandVO with the specified details of the
     * provisioning operation. This includes information about the subscriber, the
     * provisioning hook, transaction details, and the target of the provisioning.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param provisioningHook The provisioning hook that identifies the provisioning
     *            logic.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param operationName The name of the operation to be performed.
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param provisioningTargetName The name of the provisioning target.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningCommandVO(long subscriberIndex, String provisioningHook, long serviceTransactionIndex, String operationName,
            long provisioningTargetIndex, String provisioningTargetName, long companyId)
    {
        this.subscriberIndex = subscriberIndex;
        this.provisioningHook = provisioningHook;
        this.serviceTransactionIndex = serviceTransactionIndex;
        this.operationName = operationName;
        this.provisioningTargetIndex = provisioningTargetIndex;
        this.provisioningTargetName = provisioningTargetName;
        this.companyId = companyId;
    }


    /**
     * Retrieves the subscriber index associated with this provisioning command. The
     * subscriber index is a unique identifier used within the provisioning system to
     * reference a specific subscriber.
     *
     * @return The subscriber index as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    /**
     * Sets the index of the subscriber to which the provisioning command will be applied.
     * This index is used to uniquely identify the subscriber within the provisioning
     * system.
     *
     * @param subscriberIndex The unique index of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberIndex(long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }


    /**
     * Retrieves the provisioning hook value which is a string identifier used to
     * determine the provisioning logic. The provisioning hook often corresponds to a
     * specific configuration or action within the provisioning system.
     *
     * @return The provisioning hook as a String.
     *
     * @AIGeneratedComment.
     */
    public String getProvisioningHook()
    {
        return provisioningHook;
    }


    /**
     * Assigns a hook to the current provisioning operation. This method is used to set a
     * specific hook, which is a callback or an event trigger, associated with the
     * provisioning operation. It can be used to execute custom logic at certain points in
     * the provisioning process.
     *
     * @param provisioningHook The hook to be set for the provisioning operation.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningHook(String provisioningHook)
    {
        this.provisioningHook = provisioningHook;
    }


    /**
     * Retrieves the index of the current service transaction. This method is used to
     * obtain the index that uniquely identifies a service transaction within a set of
     * transactions.
     *
     * @return The service transaction index as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    /**
     * Sets the index for the current service transaction. This method is used to assign a
     * unique index to a service transaction, which can be used to reference the
     * transaction in various operations or logs.
     *
     * @param serviceTransactionIndex The index to be set for the service transaction.
     *
     * @AIGeneratedComment.
     */
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    /**
     * Retrieves the name of the operation for the current provisioning action. This
     * method is used to get the operation name that describes or identifies the type of
     * provisioning action being performed.
     *
     * @return The name of the operation as a string.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Sets the name of the operation for the current provisioning action. This method is
     * used to define the operation name, which can be used for display purposes or for
     * identifying the type of provisioning action being performed.
     *
     * @param operationName The name of the operation to set.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Retrieves the index of the provisioning log entry for the current operation. This
     * method is used to fetch the index that identifies the position or order of a log
     * entry within the sequence of provisioning operations.
     *
     * @return The provisioning log index as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getProvisioningLogIndex()
    {
        return provisioningLogIndex;
    }


    /**
     * Assigns an index to the provisioning log entry for the current operation. This
     * method is used to set a specific index that can be used to order or reference
     * provisioning log entries.
     *
     * @param provisioningLogIndex The index to be set for the provisioning log entry.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        this.provisioningLogIndex = provisioningLogIndex;
    }


    /**
     * Retrieves the transaction ID associated with the current provisioning operation.
     * This method is used to obtain the identifier that uniquely represents the
     * provisioning transaction, allowing for tracking and correlation with other
     * operations.
     *
     * @return The transaction ID as a string.
     *
     * @AIGeneratedComment.
     */
    public String getProvisioningTransactionID()
    {
        return provisioningTransactionID;
    }


    /**
     * Sets the transaction ID for the current provisioning operation. This method is used
     * to associate a unique identifier with a provisioning transaction, which can be used
     * for tracking and auditing purposes.
     *
     * @param provisioningTransactionID The unique identifier for the provisioning
     *            transaction.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningTransactionID(String provisioningTransactionID)
    {
        this.provisioningTransactionID = provisioningTransactionID;
    }


    /**
     * Retrieves the index of the target provisioning entry. This method is typically used
     * to fetch the unique identifier that points to a specific provisioning action in a
     * sequence of provisioning operations.
     *
     * @return The index of the provisioning target as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getProvisioningTargetIndex()
    {
        return provisioningTargetIndex;
    }


    /**
     * Assigns an index to the provisioning target.
     * 
     * This method sets a unique index for the provisioning target which can be used to
     * identify it among multiple targets. It is useful in scenarios where multiple
     * provisioning endpoints are available and need to be distinguished.
     * 
     * @param provisioningTargetIndex The unique index for the provisioning target.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        this.provisioningTargetIndex = provisioningTargetIndex;
    }


    /**
     * Gets the username for the target server.
     * 
     * This method returns the username that is configured for authentication with the
     * target server. It is used in conjunction with the password to access the server for
     * provisioning tasks.
     * 
     * @return The username for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    /**
     * Sets the username for the target server.
     * 
     * This method configures the username that will be used to authenticate with the
     * target server. It is an essential part of the credentials needed to perform
     * provisioning operations.
     * 
     * @param targetServerUser The username for the target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    /**
     * Retrieves the password for the target server.
     * 
     * This method returns the password that is used for authentication with the target
     * server. It is a part of the security credentials required for provisioning
     * operations.
     * 
     * @return The password for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    /**
     * Sets the password for the target server.
     * 
     * This method is used to configure the password for authenticating with the target
     * server. It is part of the security credentials needed to establish a connection to
     * the server.
     * 
     * @param targetServerPassword The password for the target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    /**
     * Gets the URL of the target server used for provisioning.
     * 
     * This method returns the URL of the target server that has been configured for
     * sending provisioning requests.
     * 
     * @return The URL of the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    /**
     * Sets the URL of the target server for provisioning.
     * 
     * This method configures the URL of the server where provisioning requests will be
     * sent. It is a crucial configuration step in setting up the provisioning process.
     * 
     * @param targetServerURL The URL of the target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    /**
     * Retrieves the map of provisioning parameters.
     * 
     * This method returns a map containing all the provisioning parameters that have been
     * set. Each parameter is represented as a key-value pair within the map.
     * 
     * @return A map of provisioning parameters.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getProvisioningParameterMap()
    {
        return provisioningParameterMap;
    }


    /**
     * Sets the provisioning parameters for the current operation.
     * 
     * This method allows the setting of various provisioning parameters that may be
     * required during the provisioning process. The parameters are provided as a map of
     * key-value pairs.
     * 
     * @param provisioningParameterMap A map containing provisioning parameter keys and
     *            their corresponding values.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningParameterMap(Map<String, String> provisioningParameterMap)
    {
        this.provisioningParameterMap = provisioningParameterMap;
    }


    /**
     * Determines whether the provisioning process is asynchronous.
     * 
     * This method checks if the provisioning process should be executed asynchronously.
     * It returns a boolean value indicating the process mode.
     * 
     * @return true if the provisioning is set to be asynchronous, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAsync()
    {
        return async;
    }


    /**
     * Sets whether the provisioning process should be performed asynchronously. If set to
     * true, the provisioning will be executed in a separate thread, allowing other
     * processes to continue without waiting for the provisioning to complete.
     *
     * @param async The boolean flag indicating whether to perform provisioning
     *            asynchronously.
     *
     * @AIGeneratedComment.
     */
    public void setAsync(boolean async)
    {
        this.async = async;
    }


    /**
     * Indicates whether basic authentication is enabled for provisioning. If true, basic
     * authentication is required for the provisioning process.
     *
     * @return true if basic authentication is enabled; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isBasicAuth()
    {
        return basicAuth;
    }


    /**
     * Configures whether basic authentication should be used. If set to true, the system
     * will use basic authentication for the associated provisioning actions.
     *
     * @param basicAuth The boolean flag indicating whether to use basic authentication.
     *
     * @AIGeneratedComment.
     */
    public void setBasicAuth(boolean basicAuth)
    {
        this.basicAuth = basicAuth;
    }


    /**
     * Retrieves the file path of the provisioning script. This script includes the set of
     * commands or instructions used during the provisioning process.
     *
     * @return The file path of the provisioning script.
     *
     * @AIGeneratedComment.
     */
    public String getScriptFilePath()
    {
        return scriptFilePath;
    }


    /**
     * Sets the file path of the script used for provisioning. This script contains the
     * necessary commands or instructions to provision the target entity.
     *
     * @param scriptFilePath The file path of the provisioning script to set.
     *
     * @AIGeneratedComment.
     */
    public void setScriptFilePath(String scriptFilePath)
    {
        this.scriptFilePath = scriptFilePath;
    }


    /**
     * Retrieves the name of the provisioning target. This name represents the end entity
     * which has been provisioned, such as a user or a device.
     *
     * @return The provisioning target name.
     *
     * @AIGeneratedComment.
     */
    public String getProvisioningTargetName()
    {
        return provisioningTargetName;
    }


    /**
     * Sets the name of the target entity for provisioning. This could be a user, device,
     * or system that is the end point for the provisioning process.
     *
     * @param provisioningTargetName The name of the target to set for provisioning.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningTargetName(String provisioningTargetName)
    {
        this.provisioningTargetName = provisioningTargetName;
    }


    /**
     * Retrieves the date of provisioning. This date signifies when the service or product
     * was provided to the customer.
     *
     * @return The date of provisioning.
     *
     * @AIGeneratedComment.
     */
    public Date getDateOfProvisioning()
    {
        return dateOfProvisioning;
    }


    /**
     * Sets the date when provisioning was done. This is the date when the service or
     * product was actually provided to the customer.
     *
     * @param dateOfProvisioning The date to set for the provisioning.
     *
     * @AIGeneratedComment.
     */
    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        this.dateOfProvisioning = dateOfProvisioning;
    }


    /**
     * Compares this object with the specified object for equality. The method checks if
     * the objPassed is of the same class and then compares the relevant fields for
     * equivalence.
     *
     * @param objPassed The object to be compared for equality with this object.
     * @return true if the specified object is equal to this object; false otherwise.
     *
     * @AIGeneratedComment.
     */
    @Override
    public boolean equals(Object objPassed)
    {
        if (objPassed instanceof ProvisioningCommandVO)
        {
            ProvisioningCommandVO obj = (ProvisioningCommandVO) objPassed;
            //
            return compareObject(obj)
                    // &&
                    // provisioningParameterMap.equals(obj.getProvisioningParameterMap());
                    && isParameterMapEqualOrSubset(obj.getProvisioningParameterMap());
        }
        return false;
    }


    /**
     * Compares this object with another object while ignoring the parameter map. This
     * method is useful when only the core attributes of the objects need to be compared.
     *
     * @param objPassed The object to compare with.
     * @return A boolean indicating whether the objects are equal, excluding the parameter
     *         map.
     *
     * @AIGeneratedComment.
     */
    public boolean compareObjectWithoutMap(Object objPassed)
    {
        if (objPassed instanceof ProvisioningCommandVO)
        {
            ProvisioningCommandVO obj = (ProvisioningCommandVO) objPassed;
            return compareObject(obj);
        }
        return false;
    }


    /**
     * Compares this ProvisioningCommandVO object with another to determine equality. The
     * comparison includes all fields of the object to ensure they are identical.
     *
     * @param objPassed The ProvisioningCommandVO object to compare with.
     * @return A boolean indicating whether the objects are equal.
     *
     * @AIGeneratedComment.
     */
    public boolean compareObject(ProvisioningCommandVO objPassed)
    {
        return subscriberIndex == objPassed.getSubscriberIndex() && provisioningHook.equals(objPassed.getProvisioningHook())
                && serviceTransactionIndex == objPassed.getServiceTransactionIndex()
                && provisioningTargetIndex == objPassed.getProvisioningTargetIndex() && scriptFilePath.equalsIgnoreCase(objPassed.getScriptFilePath())
                && provisioningTargetName.equalsIgnoreCase(objPassed.getProvisioningTargetName())
                && dateOfProvisioning.equals(objPassed.getDateOfProvisioning());
    }


    /**
     * Determines if the current parameter map is equal to or a subset of the provided
     * parameter map. This can be used to verify if all required parameters are present
     * and match when comparing two maps.
     *
     * @param secondParameterMap The parameter map to compare against.
     * @return A boolean indicating if the current parameter map is equal to or a subset
     *         of the provided map.
     *
     * @AIGeneratedComment.
     */
    private boolean isParameterMapEqualOrSubset(Map<String, String> secondParameterMap)
    {
        // return provisioningParameterMap.equals(obj.getProvisioningParameterMap());
        return provisioningParameterMap.entrySet().stream().allMatch(e -> e.getValue().equals(secondParameterMap.get(e.getKey())));
    }


    /**
     * Generates a hash code for the ProvisioningCommandVO object. This is used in hashing
     * based collections like HashMap, HashSet etc. to improve data retrieval performance.
     *
     * @return An integer hash code for the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int hashCode()
    {
        return Objects.hashCode(this.subscriberIndex, this.serviceTransactionIndex, this.provisioningTargetIndex);
    }


    /**
     * Provides a string representation of the ProvisioningCommandVO object. This can be
     * useful for logging or debugging purposes, as it provides a way to inspect the
     * contents of the object in a human-readable format.
     *
     * @return A string representation of the ProvisioningCommandVO object.
     *
     * @AIGeneratedComment.
     */
    public String toString()
    {
        StringBuffer buff = new StringBuffer();
        buff.append("{ provisioningTargetName: " + provisioningTargetName + ", subscriberIndex: " + subscriberIndex + ", provisioningHook: "
                + provisioningHook + ", serviceTransactionIndex: " + serviceTransactionIndex + ", provisioningParameterMap: "
                + provisioningParameterMap + ", operationName: " + operationName + ", provisioningTargetIndex : " + provisioningTargetIndex
                + ", provisioningTransactionID : " + provisioningTransactionID + ", async : " + async + ", basicAuth : " + basicAuth
                + ", targetServerUser : " + targetServerUser + ", targetServerPassword : " + targetServerPassword + ", scriptFilePath: "
                + scriptFilePath + ", companyId = " + companyId + "}");
        return buff.toString();
    }


    /**
     * Creates a deep copy of the ProvisioningCommandVO object. This method is used to
     * create a completely separate copy of the object with the same properties.
     *
     * @return A new ProvisioningCommandVO object that is a deep copy of the original.
     * @throws CloneNotSupportedException if the object's class does not support the
     *             Cloneable interface.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ProvisioningCommandVO clone() throws CloneNotSupportedException
    {
        ProvisioningCommandVO provisioningItem = (ProvisioningCommandVO) super.clone();
        // provisioningCommandVO.setUser(user);
        // provisioningItem.setParsedCommad(null);
        provisioningItem.setAsync(async);
        provisioningItem.setBasicAuth(basicAuth);;
        provisioningItem.setSubscriberIndex(subscriberIndex);
        provisioningItem.setProvisioningHook(provisioningHook);
        provisioningItem.setServiceTransactionIndex(serviceTransactionIndex);
        provisioningItem.setOperationName(operationName);
        provisioningItem.setProvisioningTargetIndex(provisioningTargetIndex);
        provisioningItem.setProvisioningTargetName(provisioningTargetName);
        provisioningItem.setProvisioningLogIndex(provisioningLogIndex);
        provisioningItem.setProvisioningTransactionID(provisioningTransactionID);
        provisioningItem.setTargetServerUser(targetServerUser);
        provisioningItem.setTargetServerPassword(targetServerPassword);
        provisioningItem.setTargetServerURL(targetServerURL);
        provisioningItem.setScriptFilePath(scriptFilePath);
        provisioningItem.setCompanyId(companyId);
        return provisioningItem;
    }


    /**
     * Checks if the provisioning process should be skipped.
     *
     * @return A boolean value indicating whether provisioning is set to be skipped.
     *
     * @AIGeneratedComment.
     */
    public boolean isSkipProvisioning()
    {
        return skipProvisioning;
    }


    /**
     * Configures the provisioning command to skip the provisioning process.
     *
     * @param skipProvisioning A boolean value indicating whether to skip provisioning.
     *
     * @AIGeneratedComment.
     */
    public void setSkipProvisioning(boolean skipProvisioning)
    {
        this.skipProvisioning = skipProvisioning;
    }


    /**
     * Retrieves the current retry count for a provisioning command.
     *
     * @return The number of retry attempts configured for the provisioning command.
     *
     * @AIGeneratedComment.
     */
    public int getRetryCount()
    {
        return retryCount;
    }


    /**
     * Sets the number of retry attempts for a provisioning command.
     *
     * @param retryCount The number of times to retry the provisioning command in case of
     *            failure.
     *
     * @AIGeneratedComment.
     */
    public void setRetryCount(int retryCount)
    {
        this.retryCount = retryCount;
    }


    public long getCompanyId()
    {
        return companyId;
    }


    public void setCompanyId(long companyId)
    {
        this.companyId = companyId;
    }
}
