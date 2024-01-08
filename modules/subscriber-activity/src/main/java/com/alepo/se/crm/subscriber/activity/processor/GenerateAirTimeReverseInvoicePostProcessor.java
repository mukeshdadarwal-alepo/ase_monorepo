/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.io.File;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;


// TODO: Auto-generated Javadoc
/**
 * The class GenerateAirTimeTransferInvoicePostProcessor is used to generate the airtime reverse invoice when an wallet is transferred from one place to another. 
 */
public class GenerateAirTimeReverseInvoicePostProcessor extends RequestProcessor
{

    /**
     * Instantiates a new generate transfer note from the post processor.
     *
     * @throws Exception the exception
     */
    public GenerateAirTimeReverseInvoicePostProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }
    
    /**
     * Generates the transfer note.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse generateTransferNote(DelegateContext ctx)
    {
        final DelegateResponse response = getNewResponseObject();
        String outputFile = ctx.getValue("outputfilePath").toString() + File.separator + ctx.getValue("outputfileName").toString();
        logger_.info("airtime Reversal Invoice outputFile " + outputFile);
        File file = new File(outputFile);
        if (file.exists())
        {
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("pdfFile", outputFile);
            response.setValue("additionalAttributes", jsonObject);
        }
        else
        {
            logger_.info("unable to find the output file " + outputFile);
        }
        response.setStatusKey(operation, KEY_SUCCESS);
        return response;
    }
}
