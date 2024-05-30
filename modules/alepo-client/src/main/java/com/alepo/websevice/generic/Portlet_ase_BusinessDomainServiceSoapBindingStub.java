package com.alepo.websevice.generic;

/**
 * The Portlet_ase_BusinessDomainServiceSoapBindingStub class is a client-side
 * representation of a SOAP stub for the ASE Business Domain Service.
 *
 * This class extends the functionality of the Apache Axis client stub to provide business
 * domain services within a portlet environment. It manages the serialization and
 * deserialization of requests and responses and handles the communication with the web
 * service endpoint.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Portlet_ase_BusinessDomainServiceSoapBindingStub extends org.apache.axis.client.Stub
        implements
            com.alepo.websevice.generic.BusinessDomainServiceSoap
{

    /**
     * A cache for class objects used in serialization. This vector stores Class objects
     * that are used to serialize data types in web service requests.
     * 
     * @AIGeneratedComment.
     */
    /**
     * A cache for QName objects used in serialization. This vector holds QName instances
     * that are associated with the data types used in the service's request serialization
     * process.
     * 
     * @AIGeneratedComment.
     */
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    /**
     * A cache for serialization factories. This vector stores factories that are used
     * during the serialization process of web service requests.
     * 
     * @AIGeneratedComment.
     */
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    /**
     * A cache for deserialization factories. This vector stores factories that are used
     * during the deserialization process of web service responses.
     * 
     * @AIGeneratedComment.
     */
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();
    static org.apache.axis.description.OperationDesc[] operations;
    static
    {
        operations = new org.apache.axis.description.OperationDesc[1];
        _initOperationDesc1();
    }


    /**
     * Initializes the operation descriptors for the first operation. This method is part
     * of the service's internal setup and is typically called during service
     * initialization. It populates the service's internal structures with metadata about
     * the operation.
     * 
     * @AIGeneratedComment.
     */
    private static void _initOperationDesc1()
    {
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ASE_BusinessService");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("", "request"),
                org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Request"),
                com.alepo.websevice.generic.Request.class, false, false);
        oper.addParameter(param);
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("", "operation"),
                org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"),
                java.lang.String.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Response"));
        oper.setReturnClass(com.alepo.websevice.generic.Response.class);
        oper.setReturnQName(new javax.xml.namespace.QName("", "ASE_BusinessServiceReturn"));
        oper.setStyle(org.apache.axis.constants.Style.RPC);
        oper.setUse(org.apache.axis.constants.Use.ENCODED);
        operations[0] = oper;
    }


    public Portlet_ase_BusinessDomainServiceSoapBindingStub() throws org.apache.axis.AxisFault
    {
        this(null);
    }


    public Portlet_ase_BusinessDomainServiceSoapBindingStub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault
    {
        this(service);
        super.cachedEndpoint = endpointURL;
    }


    public Portlet_ase_BusinessDomainServiceSoapBindingStub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault
    {
        if (service == null)
        {
            super.service = new org.apache.axis.client.Service();
        }
        else
        {
            super.service = service;
        }
        ((org.apache.axis.client.Service) super.service).setTypeMappingVersion("1.2");
        java.lang.Class cls;
        javax.xml.namespace.QName qName;
        javax.xml.namespace.QName qName2;
        java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
        java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
        java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
        java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
        java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
        java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
        java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
        java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
        java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
        java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
        qName = new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "KeyParamArray");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.KeyParamArray.class;
        cachedSerClasses.add(cls);
        cachedSerFactories.add(beansf);
        cachedDeserFactories.add(beandf);
        qName = new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Request");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.Request.class;
        cachedSerClasses.add(cls);
        cachedSerFactories.add(beansf);
        cachedDeserFactories.add(beandf);
        qName = new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Response");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.Response.class;
        cachedSerClasses.add(cls);
        cachedSerFactories.add(beansf);
        cachedDeserFactories.add(beandf);
        qName = new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.KeyParam.class;
        cachedSerClasses.add(cls);
        cachedSerFactories.add(beansf);
        cachedDeserFactories.add(beandf);
        qName = new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "ArrayOf_tns2_KeyParamArray");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.KeyParamArray[].class;
        cachedSerClasses.add(cls);
        qName = new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "KeyParamArray");
        qName2 = null;
        cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
        cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());
        qName = new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "ArrayOf_tns3_KeyParam");
        cachedSerQNames.add(qName);
        cls = com.alepo.websevice.generic.KeyParam[].class;
        cachedSerClasses.add(cls);
        qName = new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam");
        qName2 = null;
        cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
        cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());
    }


    protected org.apache.axis.client.Call createCall() throws java.rmi.RemoteException
    {
        try
        {
            org.apache.axis.client.Call _call = super._createCall();
            if (super.maintainSessionSet)
            {
                _call.setMaintainSession(super.maintainSession);
            }
            if (super.cachedUsername != null)
            {
                _call.setUsername(super.cachedUsername);
            }
            if (super.cachedPassword != null)
            {
                _call.setPassword(super.cachedPassword);
            }
            if (super.cachedEndpoint != null)
            {
                _call.setTargetEndpointAddress(super.cachedEndpoint);
            }
            if (super.cachedTimeout != null)
            {
                _call.setTimeout(super.cachedTimeout);
            }
            if (super.cachedPortName != null)
            {
                _call.setPortName(super.cachedPortName);
            }
            java.util.Enumeration keys = super.cachedProperties.keys();
            while (keys.hasMoreElements())
            {
                java.lang.String key = (java.lang.String) keys.nextElement();
                _call.setProperty(key, super.cachedProperties.get(key));
            }
            // All the type mapping information is registered
            // when the first call is made.
            // The type mapping information is actually registered in
            // the TypeMappingRegistry of the service, which
            // is the reason why registration is only needed for the first call.
            synchronized (this)
            {
                if (firstCall())
                {
                    // must set encoding style before registering serializers
                    _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
                    _call.setEncodingStyle(org.apache.axis.Constants.URI_SOAP11_ENC);
                    for (int i = 0; i < cachedSerFactories.size(); ++i)
                    {
                        java.lang.Class cls = (java.lang.Class) cachedSerClasses.get(i);
                        javax.xml.namespace.QName qName = (javax.xml.namespace.QName) cachedSerQNames.get(i);
                        java.lang.Object x = cachedSerFactories.get(i);
                        if (x instanceof Class)
                        {
                            java.lang.Class sf = (java.lang.Class) cachedSerFactories.get(i);
                            java.lang.Class df = (java.lang.Class) cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                        else if (x instanceof javax.xml.rpc.encoding.SerializerFactory)
                        {
                            org.apache.axis.encoding.SerializerFactory sf = (org.apache.axis.encoding.SerializerFactory) cachedSerFactories.get(i);
                            org.apache.axis.encoding.DeserializerFactory df = (org.apache.axis.encoding.DeserializerFactory) cachedDeserFactories
                                    .get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                    }
                }
            }
            return _call;
        }
        catch (java.lang.Throwable _t)
        {
            throw new org.apache.axis.AxisFault("Failure trying to get the Call object", _t);
        }
    }


    /**
     * The method ASE_BusinessService processes a generic web service request and performs
     * the specified operation. It serves as an entry point for the business domain
     * service, handling the request based on the operation parameter.
     * 
     * @param request The generic request object containing necessary data for processing.
     * @param operation The operation to be performed on the request.
     * @return The response object encapsulating the result of the business
     *         operation. @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.Response ASE_BusinessService(com.alepo.websevice.generic.Request request, java.lang.String operation)
            throws java.rmi.RemoteException
    {
        if (super.cachedEndpoint == null)
        {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(operations[0]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("urn:http.service.ase.product.alepo.com", "ASE_BusinessService"));
        setRequestHeaders(_call);
        setAttachments(_call);
        try
        {
            java.lang.Object _resp = _call.invoke(new java.lang.Object[]{request, operation});
            if (_resp instanceof java.rmi.RemoteException)
            {
                throw (java.rmi.RemoteException) _resp;
            }
            else
            {
                extractAttachments(_call);
                try
                {
                    return (com.alepo.websevice.generic.Response) _resp;
                }
                catch (java.lang.Exception _exception)
                {
                    return (com.alepo.websevice.generic.Response) org.apache.axis.utils.JavaUtils.convert(_resp,
                            com.alepo.websevice.generic.Response.class);
                }
            }
        }
        catch (org.apache.axis.AxisFault axisFaultException)
        {
            throw axisFaultException;
        }
    }
}
