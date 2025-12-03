package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.io.File;


/**
 * The GenerateAirTimeReverseInvoicePostProcessor class extends RequestProcessorAbstract
 * to handle the post-processing of airtime reversal invoice generation. This includes
 * tasks such as generating transfer notes and updating transaction records.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeReverseInvoicePostProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GenerateAirTimeReverseInvoicePostProcessor. It initializes the
     * post-processor which is responsible for handling the business logic after an
     * airtime reversal operation. The constructor may throw an exception if
     * initialization fails.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GenerateAirTimeReverseInvoicePostProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and performs the necessary business logic. As a
     * protected method, it can be called within the class itself or by subclasses of
     * RequestProcessorAbstract. It typically involves steps like validation,
     * authorization, and triggering the generation of a transfer note.
     *
     * @param ctx The context providing details about the request to be processed.
     * @return DelegateResponse object with the outcome of processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }


    /**
     * Generates a transfer note based on the context provided. This private method is
     * used internally within the GenerateAirTimeReverseInvoicePostProcessor class to
     * create a document detailing the transfer of goods or services.
     *
     * @param ctx The context containing information required to generate the transfer
     *            note.
     * @return DelegateResponse object containing the result of the transfer note
     *         generation.
     *
     * @AIGeneratedComment.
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
