package com.alepo.se.crm.provisioning.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;


/**
 * The ProvisioningTargetsImpl class extends the functionality of
 * ProvisioningTargetsBaseImpl. It provides implementation for the provisioning targets
 * specific to a certain environment or system. This class may override base methods and
 * include additional properties and methods to cater to specific provisioning
 * requirements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningTargetsImpl extends ProvisioningTargetsBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.provisioning.model.ProvisioningTargetsImpl} instead.
     */

    private static final long serialVersionUID = 1L;


    /**
     * Constructor for the ProvisioningTargetsImpl class. This constructor initializes the
     * instance with default settings or performs any necessary setup required. It might
     * be part of the initialization process of a larger system where provisioning targets
     * are managed.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningTargetsImpl()
    {
    }


    /**
     * Sets the password for the web service endpoint authentication. This password is
     * stored securely and used during communication with the web service.
     *
     * @param password_ The password String to set for the web service endpoint.
     *
     * @AIGeneratedComment.
     */
    public void setWebServiceEndPointPassword(String password_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedPassword = algo.encrypt(password_);
            if (encryptedPassword != null && !encryptedPassword.equals(algo.getAlgoConstantString()))
            {
                setEncryptedWebServiceEndPointPassword(encryptedPassword);
                setPasswordEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
            // _log.info("Error while setting the encrypted password"+e.getMessage());
        }
    }


    /**
     * Retrieves the password used for authenticating with the web service endpoint. This
     * method is typically used when establishing a secure connection with the web
     * service.
     *
     * @return The password as a String used for the web service endpoint authentication.
     *
     * @AIGeneratedComment.
     */
    public String getWebServiceEndPointPassword()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedWebServiceEndPointPassword());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Overrides the standard toString method to provide a string representation of the
     * ProvisioningTargetsImpl object. This may include important state information useful
     * for logging or debugging purposes.
     *
     * @return A string representation of the ProvisioningTargetsImpl instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{provisioningTargetIndex=" + this.getProvisioningTargetIndex() + ", provisioningTargetName=" + this.getProvisioningTargetName()
                + ", provisioningTargetLabel=" + this.getProvisioningTargetLabel() + ", targetDescription=" + this.getTargetDescription()
                + ", executionOrder=" + this.getExecutionOrder() + ", webServiceEndPoint=" + this.getWebServiceEndPoint() + ""
                + ", webServiceEndPointUser=" + this.getWebServiceEndPointUser() + ", active " + this.isActive() + ", async " + this.isAsync() + "}";
    }
}
