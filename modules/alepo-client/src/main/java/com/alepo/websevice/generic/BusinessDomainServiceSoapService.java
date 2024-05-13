/**
 * BusinessDomainServiceSoapService.java
 *
 * This file was auto-generated from WSDL by the Apache Axis 1.4 Apr 22, 2006 (06:55:48
 * PDT) WSDL2Java emitter.
 */
package com.alepo.websevice.generic;

public interface BusinessDomainServiceSoapService extends javax.xml.rpc.Service
{

    java.lang.String getPortlet_ase_BusinessDomainServiceAddress();


    com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService() throws javax.xml.rpc.ServiceException;


    com.alepo.websevice.generic.BusinessDomainServiceSoap getPortlet_ase_BusinessDomainService(java.net.URL portAddress)
            throws javax.xml.rpc.ServiceException;
}
