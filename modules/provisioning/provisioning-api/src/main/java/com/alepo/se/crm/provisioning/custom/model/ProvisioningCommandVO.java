package com.alepo.se.crm.provisioning.custom.model;

import com.google.common.base.Objects;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;


public class ProvisioningCommandVO implements Cloneable
{

    /** The user index. */
    private long subscriberIndex;
    /** The command. */
    private String provisioningHook;
    /** The service transaction index. */
    private long serviceTransactionIndex;
    /** The operation name. */
    private String operationName;
    /** The provisioning target index. */
    private long provisioningTargetIndex;
    /** The provisioning target Name. */
    private String provisioningTargetName;
    /** The input paramter map. */
    private Map<String, String> provisioningParameterMap = new LinkedHashMap<>();
    /** The provisioning log index. */
    private long provisioningLogIndex;
    /** The provisioning Transaction ID. */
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


    public ProvisioningCommandVO(long subscriberIndex, String provisioningHook, long serviceTransactionIndex, String operationName,
            long provisioningTargetIndex, String provisioningTargetName)
    {
        this.subscriberIndex = subscriberIndex;
        this.provisioningHook = provisioningHook;
        this.serviceTransactionIndex = serviceTransactionIndex;
        this.operationName = operationName;
        this.provisioningTargetIndex = provisioningTargetIndex;
        this.provisioningTargetName = provisioningTargetName;
    }


    public long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }


    public String getProvisioningHook()
    {
        return provisioningHook;
    }


    public void setProvisioningHook(String provisioningHook)
    {
        this.provisioningHook = provisioningHook;
    }


    public long getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    public String getOperationName()
    {
        return operationName;
    }


    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    public long getProvisioningLogIndex()
    {
        return provisioningLogIndex;
    }


    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        this.provisioningLogIndex = provisioningLogIndex;
    }


    public String getProvisioningTransactionID()
    {
        return provisioningTransactionID;
    }


    public void setProvisioningTransactionID(String provisioningTransactionID)
    {
        this.provisioningTransactionID = provisioningTransactionID;
    }


    public long getProvisioningTargetIndex()
    {
        return provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        this.provisioningTargetIndex = provisioningTargetIndex;
    }


    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    public Map<String, String> getProvisioningParameterMap()
    {
        return provisioningParameterMap;
    }


    public void setProvisioningParameterMap(Map<String, String> provisioningParameterMap)
    {
        this.provisioningParameterMap = provisioningParameterMap;
    }


    public boolean isAsync()
    {
        return async;
    }


    public void setAsync(boolean async)
    {
        this.async = async;
    }


    public boolean isBasicAuth()
    {
        return basicAuth;
    }


    public void setBasicAuth(boolean basicAuth)
    {
        this.basicAuth = basicAuth;
    }


    public String getScriptFilePath()
    {
        return scriptFilePath;
    }


    public void setScriptFilePath(String scriptFilePath)
    {
        this.scriptFilePath = scriptFilePath;
    }


    public String getProvisioningTargetName()
    {
        return provisioningTargetName;
    }


    public void setProvisioningTargetName(String provisioningTargetName)
    {
        this.provisioningTargetName = provisioningTargetName;
    }


    public Date getDateOfProvisioning()
    {
        return dateOfProvisioning;
    }


    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        this.dateOfProvisioning = dateOfProvisioning;
    }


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


    public boolean compareObjectWithoutMap(Object objPassed)
    {
        if (objPassed instanceof ProvisioningCommandVO)
        {
            ProvisioningCommandVO obj = (ProvisioningCommandVO) objPassed;
            return compareObject(obj);
        }
        return false;
    }


    public boolean compareObject(ProvisioningCommandVO objPassed)
    {
        return subscriberIndex == objPassed.getSubscriberIndex() && provisioningHook.equals(objPassed.getProvisioningHook())
                && serviceTransactionIndex == objPassed.getServiceTransactionIndex()
                && provisioningTargetIndex == objPassed.getProvisioningTargetIndex() && scriptFilePath.equalsIgnoreCase(objPassed.getScriptFilePath())
                && provisioningTargetName.equalsIgnoreCase(objPassed.getProvisioningTargetName())
                && dateOfProvisioning.equals(objPassed.getDateOfProvisioning());
    }


    private boolean isParameterMapEqualOrSubset(Map<String, String> secondParameterMap)
    {
        // TODO Auto-generated method stub
        // return provisioningParameterMap.equals(obj.getProvisioningParameterMap());
        return provisioningParameterMap.entrySet().stream().allMatch(e -> e.getValue().equals(secondParameterMap.get(e.getKey())));
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode()
    {
        return Objects.hashCode(this.subscriberIndex, this.serviceTransactionIndex, this.provisioningTargetIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        StringBuffer buff = new StringBuffer();
        buff.append("{ provisioningTargetName: " + provisioningTargetName + ", subscriberIndex: " + subscriberIndex + ", provisioningHook: "
                + provisioningHook + ", serviceTransactionIndex: " + serviceTransactionIndex + ", provisioningParameterMap: "
                + provisioningParameterMap + ", operationName: " + operationName + ", provisioningTargetIndex : " + provisioningTargetIndex
                + ", provisioningTransactionID : " + provisioningTransactionID + ", async : " + async + ", basicAuth : " + basicAuth
                + ", targetServerUser : " + targetServerUser + ", targetServerPassword : " + targetServerPassword + ", scriptFilePath: "
                + scriptFilePath + " }");
        return buff.toString();
    }


    @Override
    public ProvisioningCommandVO clone() throws CloneNotSupportedException
    {
        /*
         * Map<String, String> provisioningParameterMapCloned = new
         * ConcurrentHashMap<>(this.provisioningParameterMap);
         */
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
        return provisioningItem;
    }


    public boolean isSkipProvisioning()
    {
        return skipProvisioning;
    }


    public void setSkipProvisioning(boolean skipProvisioning)
    {
        this.skipProvisioning = skipProvisioning;
    }


    public int getRetryCount()
    {
        return retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        this.retryCount = retryCount;
    }
}
