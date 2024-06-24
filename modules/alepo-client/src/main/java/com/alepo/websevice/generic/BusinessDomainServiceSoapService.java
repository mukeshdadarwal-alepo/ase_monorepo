package com.alepo.websevice.generic;

/**
 * The BusinessDomainServiceSoapService interface defines the SOAP protocol-based web
 * services for the business domain. It extends the javax.xml.rpc.Service interface,
 * providing the necessary methods to create instances of the service endpoints which
 * handle the business logic operations exposed to the clients.
 *
 * This service interface is typically implemented by a server-side component that defines
 * the business logic for a specific domain, and it is used to generate the client stubs
 * that interact with the implemented service.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface BusinessDomainServiceSoapService extends javax.xml.rpc.Service
{

    java.lang.String getPortlet_ase_BusinessDomainServiceAddress();


    com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService() throws javax.xml.rpc.ServiceException;


    com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService(java.net.URL portAddress)
            throws javax.xml.rpc.ServiceException;
}
