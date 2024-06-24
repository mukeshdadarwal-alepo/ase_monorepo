package com.alepo.websevice.generic;

/**
 * The BusinessDomainServiceSoap interface defines the remote service methods that clients
 * can invoke via RMI (Remote Method Invocation) to perform business operations within a
 * specific domain.
 *
 * This interface specifies the contract for services related to a business domain,
 * allowing different clients to interact with the application's core functionalities
 * remotely. Implementing classes are expected to provide concrete behavior for these
 * service methods.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface BusinessDomainServiceSoap extends java.rmi.Remote
{

    com.alepo.websevice.generic.Response ASE_BusinessService(com.alepo.websevice.generic.Request request, java.lang.String operation)
            throws java.rmi.RemoteException;
}
