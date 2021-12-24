/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;


// TODO: Auto-generated Javadoc
/**
 * The class RequestProcessor instantiates a new request processor.
 */
public abstract class RequestProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new request processor.
     *
     * @param configurationParam the configuration param
     * @param checkProperty the check property
     * @throws AlepoCustomException the alepo custom exception
     */
    public RequestProcessor(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        super(configurationParam, checkProperty);
    }
}
