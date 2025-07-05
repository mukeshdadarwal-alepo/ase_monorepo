// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: SMSConnectionFactory.java
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.model.SMPPConfiguration;
import com.alepo.se.notification.service.SMPPConfigurationLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.IOException;

import org.jsmpp.bean.BindType;
import org.jsmpp.bean.GSMSpecificFeature;
import org.jsmpp.bean.NumberingPlanIndicator;
import org.jsmpp.bean.TypeOfNumber;
import org.jsmpp.session.BindParameter;
import org.jsmpp.session.SMPPSession;


/**
 * The SMSConnectionFactory class is responsible for creating and managing connections to
 * the SMSC. It follows the singleton design pattern to ensure that only one factory
 * instance is used throughout the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class SMSConnectionFactory
{

    static SMSConnectionFactory instance;
    private SMPPSession session;
    private static Log _log = LogFactoryUtil.getLog(SMSConnectionFactory.class);
    private String sourceAddr;
    private String serviceType;
    private NumberingPlanIndicator sourceNPI;
    private TypeOfNumber destTON;
    private TypeOfNumber sourceTON;
    private NumberingPlanIndicator destNPI;
    private GSMSpecificFeature emsClass;

    /**
     * Private constructor for SMSConnectionFactory to prevent instantiation from outside
     * the class. This is a part of the singleton design pattern to control the creation
     * of the factory instance.
     *
     * @AIGeneratedComment.
     */
    private SMSConnectionFactory()
    {
    }

    /**
     * Static helper class that encapsulates the instantiation of the singleton instance
     * of SMSConnectionFactory. This leverages the classloading mechanism to ensure
     * thread-safe instantiation.
     *
     * @AIGeneratedComment.
     */
    private static class SMSConnectionFactorySingletonHelper
    {

        /**
         * The single instance of SMSConnectionFactory for the singleton pattern. It is
         * initialized on class loading to ensure thread safety.
         *
         * @AIGeneratedComment.
         */
        private static final SMSConnectionFactory INSTANCE = new SMSConnectionFactory();
    }

    /**
     * Provides the singleton instance of the SMSConnectionFactory. This method ensures
     * that there is only one instance of the factory used throughout the application,
     * following the singleton design pattern.
     *
     * @return The single instance of SMSConnectionFactory.
     *
     * @AIGeneratedComment.
     */
    public static SMSConnectionFactory getInstance()
    {
        return SMSConnectionFactorySingletonHelper.INSTANCE;
    }


    /**
     * Gets the current company ID from the thread local context. Returns 0 if no company
     * context is available.
     *
     * @return The current company ID or 0 if not available
     */
    private long getCurrentCompanyId()
    {
        try
        {
            return CompanyThreadLocal.getCompanyId();
        }
        catch (Exception e)
        {
            _log.debug("Unable to get company ID from thread local", e);
            return 0;
        }
    }


    /**
     * Creates a new session for communication with the SMSC. It sets up the necessary
     * resources and configurations to start a new session.
     *
     * @throws IOException if an I/O error occurs while creating a new session.
     *
     * @AIGeneratedComment.
     */
    private void newSession() throws IOException
    {
        try
        {
            SMPPConfiguration conf = null;
            try
            {
                // First check if we have a company-specific configuration ID in
                // properties
                // This allows different companies to use different SMPP configurations
                long currentCompanyId = getCurrentCompanyId();
                String companySpecificProp = "notification.smppconfiguration.id." + currentCompanyId;
                String defaultProp = "notification.smppconfiguration.id";
                // Try company-specific property first
                String configProp = PropsUtil.get(companySpecificProp);
                if (configProp != null && !configProp.isEmpty())
                {
                    int configId = GetterUtil.getInteger(configProp);
                    conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(configId);
                }
                else
                {
                    // Fall back to default property or company-based lookup
                    int defaultConfigId = GetterUtil.getInteger(PropsUtil.get(defaultProp), -1);
                    if (defaultConfigId > 0)
                    {
                        conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(defaultConfigId);
                    }
                    else
                    {
                        // Use company-specific configuration
                        conf = SMPPConfigurationLocalServiceUtil.getOrCreateSMPPConfigurationByCompanyId(currentCompanyId);
                    }
                }
            }
            catch (Exception ex)
            {
                _log.error("Failed to get configurations of SMSC with configured properties, trying fallback");
                try
                {
                    // Try to get/create default company configuration
                    conf = SMPPConfigurationLocalServiceUtil.getOrCreateSMPPConfigurationByCompanyId(0);
                }
                catch (Exception fallbackEx)
                {
                    _log.error("Failed to get default configuration", fallbackEx);
                    throw new IOException("Unable to retrieve SMPP configuration");
                }
            }
            String hostAddr = conf.getHost();
            int portNo = GetterUtil.getInteger(conf.getPort());
            String systemId = conf.getSystemid();
            String password = conf.getPassword();
            String bindSystemType = conf.getSystemtype();
            TypeOfNumber bindSystemTON = TypeOfNumber.valueOf(conf.getTypeofnumberbind());
            NumberingPlanIndicator bindSystemNPI = NumberingPlanIndicator.valueOf(conf.getPlanindicatorbind());
            sourceAddr = conf.getSourceaddress();
            emsClass = GSMSpecificFeature.valueOf(conf.getEsmclass());
            serviceType = conf.getServicetype();
            sourceNPI = NumberingPlanIndicator.valueOf(conf.getPlanindicatorsource());
            destTON = TypeOfNumber.valueOf(conf.getTypeofnumberdest());
            sourceTON = TypeOfNumber.valueOf(conf.getTypeofnumbersource());
            destNPI = NumberingPlanIndicator.valueOf(conf.getPlanindicatordest());
            BindType bindType = BindType.valueOf(PropertiesUtil.getInstance().getString("smpp.bind.type"));
            /**
             * Initializes a new BindParameter object with the provided parameters. This
             * object is used to establish a new bind (connection) to the SMSC with the
             * specified system credentials and parameters.
             *
             * @param bindType The type of the bind operation.
             * @param systemId The system identifier used for authentication.
             * @param password The password used for authentication.
             * @param bindSystemType The type of system initiating the bind.
             * @param bindSystemTON The Type of Number for the system.
             * @param bindSystemNPI The Numbering Plan Indicator for the system.
             * @param null Placeholder for address range, not used in this context.
             *
             * @AIGeneratedComment.
             */
            final BindParameter bindParam = new BindParameter(bindType, systemId, password, bindSystemType, bindSystemTON, bindSystemNPI, null);
            session = new SMPPSession(hostAddr, portNo, bindParam);
            session.setTransactionTimer(GetterUtil.getLong(PropertiesUtil.getInstance().getString("smpp.connection.timeout"), 1000));
            session.setEnquireLinkTimer(GetterUtil.getInteger(PropertiesUtil.getInstance().getString("smpp.response.timeout"), 2000));
            _log.info("SMPP session object created");
        }
        catch (Exception ex)
        {
            _log.error("Failed to get configations, please check configurations");
            _log.error(ex.getMessage(), ex);
        }
    }


    /**
     * Retrieves the current SMPP session, establishing a connection if necessary.
     *
     * @return The active SMPPSession.
     * @throws IOException If an input/output error occurs while establishing the session.
     *
     * @AIGeneratedComment.
     */
    public SMPPSession getSession() throws IOException
    {
        if (session == null)
        {
            _log.info("Session is not available. creating SMPP session object");
            newSession();
        }
        else if (!session.getSessionState().isBound())
        {
            _log.info("Session is not Bound. closing SMPP session object");
            closeSession();
            _log.info("Session is not Bound. creating SMPP session object");
            newSession();
        }
        return session;
    }


    /**
     * Closes the current SMPP session, safely terminating the connection.
     *
     * @AIGeneratedComment.
     */
    public void closeSession()
    {
        try
        {
            _log.info("Closing SMPP session object");
            if (session != null)
            {
                session.unbindAndClose();
            }
        }
        catch (Exception ex)
        {
            _log.debug("closing invalid SMPP Session");
            _log.debug(ex.getMessage(), ex);
        }
        session = null;
    }


    /**
     * Retrieves the source address of the message.
     *
     * @return The source address as a String.
     *
     * @AIGeneratedComment.
     */
    public String getSourceAddr()
    {
        return sourceAddr;
    }


    /**
     * Retrieves the service type of the message.
     *
     * @return The service type as a String.
     *
     * @AIGeneratedComment.
     */
    public String getServiceType()
    {
        return serviceType;
    }


    /**
     * Gets the numbering plan indicator for the source of the message.
     *
     * @return The NumberingPlanIndicator for the source.
     *
     * @AIGeneratedComment.
     */
    public NumberingPlanIndicator getSourceNPI()
    {
        return sourceNPI;
    }


    /**
     * Retrieves the type of number for the destination of the message.
     *
     * @return The TypeOfNumber for the destination.
     *
     * @AIGeneratedComment.
     */
    public TypeOfNumber getDestTON()
    {
        return destTON;
    }


    /**
     * Retrieves the type of number for the source of the message.
     *
     * @return The TypeOfNumber representing the source's type of number.
     *
     * @AIGeneratedComment.
     */
    public TypeOfNumber getSourceTON()
    {
        return sourceTON;
    }


    /**
     * Gets the numbering plan indicator for the destination of the message.
     *
     * @return The NumberingPlanIndicator for the destination.
     *
     * @AIGeneratedComment.
     */
    public NumberingPlanIndicator getDestNPI()
    {
        return destNPI;
    }


    /**
     * Retrieves the EMS class of the message.
     *
     * @return The GSMSpecificFeature representing the EMS class.
     *
     * @AIGeneratedComment.
     */
    public GSMSpecificFeature getEmsClass()
    {
        return emsClass;
    }


    /**
     * Sets the EMS class of the message to the specified GSMSpecificFeature value.
     *
     * @param value The GSMSpecificFeature representing the EMS class to set.
     *
     * @AIGeneratedComment.
     */
    public void setEmsClass(GSMSpecificFeature value)
    {
        emsClass = value;
    }
}