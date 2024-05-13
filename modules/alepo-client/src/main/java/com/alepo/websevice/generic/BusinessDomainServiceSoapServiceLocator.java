/**
 * The class BusinessDomainServiceSoapServiceLocator extends an apache axis client service
 * and implements the business domain service Soap locator to get the port name.
 * 
 */
package com.alepo.websevice.generic;

public class BusinessDomainServiceSoapServiceLocator extends org.apache.axis.client.Service
        implements
            com.alepo.websevice.generic.BusinessDomainServiceSoapService
{

    public BusinessDomainServiceSoapServiceLocator()
    {
    }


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


    public java.lang.String getPortlet_ase_BusinessDomainServiceAddress()
    {
        return portlet_ase_BusinessDomainService_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String portlet_ase_BusinessDomainServiceWSDDServiceName = "Portlet_ase_BusinessDomainService";


    public java.lang.String getPortlet_ase_BusinessDomainServiceWSDDServiceName()
    {
        return portlet_ase_BusinessDomainServiceWSDDServiceName;
    }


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


    public void setPortlet_ase_BusinessDomainServiceEndpointAddress(java.lang.String address)
    {
        portlet_ase_BusinessDomainService_address = address;
    }


    /**
     * Returns the port. If this service end point interface contains no port then service
     * exception is thrown.
     */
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


    /**
     * Returns the port. If this service end point interface contains no port then service
     * exception is thrown.
     */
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


    public javax.xml.namespace.QName getServiceName()
    {
        return new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "BusinessDomainServiceSoapService");
    }

    private java.util.HashSet ports = null;


    public java.util.Iterator getPorts()
    {
        if (ports == null)
        {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "Portlet_ase_BusinessDomainService"));
        }
        return ports.iterator();
    }


    /**
     * Sets the endpoint address for the specified port name.
     */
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


    /**
     * Sets the endpoint address for the specified port name.
     */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException
    {
        setEndpointAddress(portName.getLocalPart(), address);
    }
}
