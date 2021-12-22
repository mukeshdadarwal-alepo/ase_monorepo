package com.alepo.se.administrator.util;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class Processor extends RequestProcessorAbstract
{

    public Processor(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        super(configurationParam, checkProperty);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return null;
    }
}
