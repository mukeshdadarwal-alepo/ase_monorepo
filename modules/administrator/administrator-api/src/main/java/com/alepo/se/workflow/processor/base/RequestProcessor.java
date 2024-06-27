package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;

import org.osgi.service.component.annotations.Component;


/**
 * The RequestProcessor class serves as an abstract base for handling various types of
 * requests.
 *
 * This class provides a framework for processing requests and defines common behaviors
 * that can be extended by concrete subclasses to implement specific request handling
 * logic. It extends the RequestProcessorAbstract class, leveraging shared methods and
 * properties of request processors within the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public abstract class RequestProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a RequestProcessor with specified configuration parameters and property
     * check flag. This constructor initializes the processor with given configuration
     * parameters and determines whether to perform a property check based on the boolean
     * flag provided.
     *
     * @param configurationParam the configuration parameter required for processor setup
     * @param checkProperty a boolean flag indicating if a property check should be
     *            performed during initialization
     * @throws AlepoCustomException if there is an issue with the configuration or
     *             property check
     *
     * @AIGeneratedComment.
     */
    public RequestProcessor(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        super(configurationParam, checkProperty);
    }
}
