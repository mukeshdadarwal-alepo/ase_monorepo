/*
 * Alepo Copyright
 */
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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.IOException;

import org.jsmpp.bean.BindType;
import org.jsmpp.bean.GSMSpecificFeature;
import org.jsmpp.bean.NumberingPlanIndicator;
import org.jsmpp.bean.TypeOfNumber;
import org.jsmpp.session.BindParameter;
import org.jsmpp.session.SMPPSession;


// TODO: Auto-generated Javadoc
/**
 * The class SMSConnectionFactory acts as a factory for creating SMS connection objects.
 */
public final class SMSConnectionFactory
{

    /** The instance. */
    static SMSConnectionFactory instance;
    /** The session. */
    private SMPPSession session;
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(SMSConnectionFactory.class);
    /** The source addr. */
    private String sourceAddr;
    /** The service type. */
    private String serviceType;
    /** The source npi. */
    private NumberingPlanIndicator sourceNPI;
    /** The dest ton. */
    private TypeOfNumber destTON;
    /** The source ton. */
    private TypeOfNumber sourceTON;
    /** The dest npi. */
    private NumberingPlanIndicator destNPI;
    /** The ems class. */
    private GSMSpecificFeature emsClass;


    /** The bind type. */
    /**
     * Instantiates a new SMS connection factory.
     */
    private SMSConnectionFactory()
    {
    }

    /**
     * The Class SMSConnectionFactorySingletonHelper.
     */
    private static class SMSConnectionFactorySingletonHelper
    {

        /** The Constant INSTANCE. */
        private static final SMSConnectionFactory INSTANCE = new SMSConnectionFactory();
    }


    /**
     * Returns the single instance of SMS connection factory.
     * 
     * @return single instance of SMSConnectionFactory
     */
    public static SMSConnectionFactory getInstance()
    {
        return SMSConnectionFactorySingletonHelper.INSTANCE;
    }


    /**
     * Creates the new session.
     * 
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private void newSession() throws IOException
    {
        try
        {
            SMPPConfiguration conf = null;
            try
            {
                conf = SMPPConfigurationLocalServiceUtil
                        .getSMPPConfiguration(GetterUtil.getInteger(PropsUtil.get("notification.smppconfiguration.id"), 1));
            }
            catch (Exception ex)
            {
                _log.error("Failed to get configations of SMSC with configured properties, reading default");
                conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(1);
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
     * Returns the session.
     * 
     * @return the session
     * @throws IOException Signals that an I/O exception has occurred.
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
     * Closes the session.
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
     * Returns the source address.
     * 
     * @return the source addr
     */
    public String getSourceAddr()
    {
        return sourceAddr;
    }


    /**
     * Returns the service type.
     * 
     * @return the service type
     */
    public String getServiceType()
    {
        return serviceType;
    }


    /**
     * Returns the source NPI.
     * 
     * @return the source npi
     */
    public NumberingPlanIndicator getSourceNPI()
    {
        return sourceNPI;
    }


    /**
     * Returns the destination ton.
     * 
     * @return the dest ton
     */
    public TypeOfNumber getDestTON()
    {
        return destTON;
    }


    /**
     * Returns the source ton.
     * 
     * @return the source ton
     */
    public TypeOfNumber getSourceTON()
    {
        return sourceTON;
    }


    /**
     * Returns the destination NPI.
     * 
     * @return the dest npi
     */
    public NumberingPlanIndicator getDestNPI()
    {
        // TODO Auto-generated method stub
        return destNPI;
    }


    /**
     * Returns the EMS class.
     * 
     * @return the ems class
     */
    public GSMSpecificFeature getEmsClass()
    {
        // TODO Auto-generated method stub
        return emsClass;
    }

    /**
     * Set EMS Class.
     * @param value
     */
    public void setEmsClass(GSMSpecificFeature value)
    {
        emsClass = value;
    }
}