package com.alepo.websevice.generic;

/**
 * The BusinessDomainServiceSoapServiceLocator class extends the Axis Service class to
 * provide a concrete implementation for locating the BusinessDomainServiceSoap web
 * service. It contains methods to retrieve service endpoints, configure service
 * properties, and manage the underlying Axis client engine configuration.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class BusinessDomainServiceSoapServiceLocator extends org.apache.axis.client.Service
        implements
            com.alepo.websevice.generic.BusinessDomainServiceSoapService
{

    /**
     * Default constructor for BusinessDomainServiceSoapServiceLocator. Initializes a new
     * instance of the service locator without any custom configuration, relying on the
     * default Axis client engine setup.
     *
     * @AIGeneratedComment.
     */
    public BusinessDomainServiceSoapServiceLocator()
    {
    }


    /**
     * Constructor for BusinessDomainServiceSoapServiceLocator with a specific engine
     * configuration. This constructor allows for custom configuration of the Axis client
     * engine, which can be used for advanced configuration scenarios like setting up SSL
     * parameters, proxies, and so on.
     *
     * @param config The EngineConfiguration object to be used for this service locator.
     *
     * @AIGeneratedComment.
     */
    public BusinessDomainServiceSoapServiceLocator(org.apache.axis.EngineConfiguration config)
    {
        super(config);
    }


    public BusinessDomainServiceSoapServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException
    {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for portlet_ase_BusinessDomainService
    private java.lang.String portlet_ase_BusinessDomainService_address = "http://172.17.10.90:7070/tunnel-web/axis/Portlet_ase_BusinessDomainService";


    /**
     * Gets the address of the Portlet_ase_BusinessDomainService. This method returns the
     * endpoint URL as a string, indicating where the service can be accessed.
     *
     * @return The service address as a String.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getPortlet_ase_BusinessDomainServiceAddress()
    {
        return portlet_ase_BusinessDomainService_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String portlet_ase_BusinessDomainServiceWSDDServiceName = "Portlet_ase_BusinessDomainService";


    /**
     * Retrieves the WSDD service name for the Portlet_ase_BusinessDomainService. This
     * method returns the name used in the Web Services Deployment Descriptor (WSDD) for
     * the service. This name is used by the Axis engine during service deployment.
     *
     * @return The WSDD service name as a String.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getPortlet_ase_BusinessDomainServiceWSDDServiceName()
    {
        return portlet_ase_BusinessDomainServiceWSDDServiceName;
    }


    /**
     * Sets the WSDD service name for the Portlet_ase_BusinessDomainService. This method
     * is used to configure the name used in the Web Services Deployment Descriptor (WSDD)
     * that the Axis engine will use to deploy the service.
     *
     * @param name The name to set for the WSDD service.
     *
     * @AIGeneratedComment.
     */
    public void setPortlet_ase_BusinessDomainServiceWSDDServiceName(java.lang.String name)
    {
        portlet_ase_BusinessDomainServiceWSDDServiceName = name;
    }


    public com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService() throws javax.xml.rpc.ServiceException
    {
        java.net.URL endpoint;
        try
        {
            endpoint = new java.net.URL(portlet_ase_BusinessDomainService_address);
        }
        catch (java.net.MalformedURLException e)
        {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getPortlet_ase_BusinessDomainService(endpoint);
    }


    /**
     * Obtains the Portlet_ase_BusinessDomainService interface for a given port address.
     * This method creates a proxy that implements the BusinessDomainServiceSoap
     * interface, allowing for interaction with the service at the specified URL.
     *
     * @param portAddress The URL of the port to connect to.
     * @return An instance of the BusinessDomainServiceSoap that can be used to interact
     *         with the service.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService(java.net.URL portAddress)
            throws javax.xml.rpc.ServiceException
    {
        try
        {
            com.alepo.websevice.generic.Portlet_ase_BusinessDomainServiceSoapBindingStub stub = new com.alepo.websevice.generic.Portlet_ase_BusinessDomainServiceSoapBindingStub(
                    portAddress, this);
            stub.setPortName(getPortlet_ase_BusinessDomainServiceWSDDServiceName());
            return stub;
        }
        catch (org.apache.axis.AxisFault e)
        {
            return null;
        }
    }


    /**
     * Sets the endpoint address for the Portlet_ase_BusinessDomainService. This method
     * updates the address where the service can be accessed. Typically called to point
     * the service locator to a new endpoint URL.
     *
     * @param address The new endpoint address as a String.
     *
     * @AIGeneratedComment.
     */
    public void setPortlet_ase_BusinessDomainServiceEndpointAddress(java.lang.String address)
    {
        portlet_ase_BusinessDomainService_address = address;
    }


    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException
    {
        try
        {
            if (com.alepo.websevice.generic.BusinessDomainServiceSoap.class.isAssignableFrom(serviceEndpointInterface))
            {
                com.alepo.websevice.generic.Portlet_ase_BusinessDomainServiceSoapBindingStub stub = new com.alepo.websevice.generic.Portlet_ase_BusinessDomainServiceSoapBindingStub(
                        new java.net.URL(portlet_ase_BusinessDomainService_address), this);
                stub.setPortName(getPortlet_ase_BusinessDomainServiceWSDDServiceName());
                return stub;
            }
        }
        catch (java.lang.Throwable t)
        {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  "
                + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }


    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException
    {
        if (portName == null)
        {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("Portlet_ase_BusinessDomainService".equals(inputPortName))
        {
            return getPortlet_ase_BusinessDomainService();
        }
        else
        {
            java.rmi.Remote stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) stub).setPortName(portName);
            return stub;
        }
    }


    /**
     * Gets the qualified name of the service. This method returns the QName object that
     * represents the name of the service being located. It is used to uniquely identify
     * the service within the system.
     *
     * @return The service's qualified name (QName).
     *
     * @AIGeneratedComment.
     */
    public javax.xml.namespace.QName getServiceName()
    {
        return new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "BusinessDomainServiceSoapService");
    }

    private java.util.HashSet ports = null;


    /**
     * Retrieves an iterator over the set of ports that this service has. This method can
     * be used to iterate through all the ports that are configured for this service
     * locator instance.
     *
     * @return An iterator of the ports available for this service.
     *
     * @AIGeneratedComment.
     */
    public java.util.Iterator getPorts()
    {
        if (ports == null)
        {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "Portlet_ase_BusinessDomainService"));
        }
        return ports.iterator();
    }


    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException
    {
        if ("Portlet_ase_BusinessDomainService".equals(portName))
        {
            setPortlet_ase_BusinessDomainServiceEndpointAddress(address);
        }
        else
        { // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }


    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException
    {
        setEndpointAddress(portName.getLocalPart(), address);
    }
}
