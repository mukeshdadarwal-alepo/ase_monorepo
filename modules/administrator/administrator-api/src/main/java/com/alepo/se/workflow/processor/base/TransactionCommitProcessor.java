/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class TransactionCommitProcessor processes a transaction commit request.
 */
// TODO this class is not doing anything!
@Component(service = RequestProcessorAbstract.class)
public class TransactionCommitProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new transaction commit processor.
     * 
     * @throws Exception the exception
     */
    public TransactionCommitProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
