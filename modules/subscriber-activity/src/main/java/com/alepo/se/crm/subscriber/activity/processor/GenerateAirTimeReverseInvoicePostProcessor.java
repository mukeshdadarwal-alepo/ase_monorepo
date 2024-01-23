/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.io.File;


// TODO: Auto-generated Javadoc
/**
 * The class GenerateAirTimeTransferInvoicePostProcessor is used to generate the airtime
 * reverse invoice when an wallet is transferred from one place to another.
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeReverseInvoicePostProcessor extends RequestProcessorAbstract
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
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }
}
