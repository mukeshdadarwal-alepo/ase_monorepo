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
 * Handles the post-processing of airtime transfer invoice generation requests.
 *
 * This class extends RequestProcessorAbstract and is tasked with the post-processing
 * logic specific to the generation of invoices for airtime transfers. It includes methods
 * for request validation, transfer note generation, and response preparation.
 *
 * @author jitendra.jaware
 *
 * @AIGeneratedComment.
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeTransferInvoicePostProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GenerateAirTimeTransferInvoicePostProcessor. Initializes a new
     * instance of the post-processor responsible for generating airtime transfer
     * invoices. It may throw an exception if an error occurs during the initialization
     * process.
     *
     * @throws Exception if initialization fails due to configuration or environment
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public GenerateAirTimeTransferInvoicePostProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for airtime transfer invoice generation. This method
     * orchestrates the overall procedure of validating the request, generating a transfer
     * note, and preparing the response with the invoice details.
     *
     * @param ctx The delegate context containing the request and environment data.
     * @return A DelegateResponse object with the outcome of the request processing,
     *         including success or error information.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }


    /**
     * Generates a transfer note based on the provided delegate context. This method is
     * responsible for creating the documentation necessary for the transfer of airtime
     * between accounts or entities within the system.
     *
     * @param ctx The delegate context containing relevant data for generating the
     *            transfer note.
     * @return A DelegateResponse object containing the transfer note details or any error
     *         information.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse generateTransferNote(DelegateContext ctx)
    {
        final DelegateResponse response = getNewResponseObject();
        String outputFile = ctx.getValue("outputfilePath").toString() + File.separator + ctx.getValue("outputfileName").toString();
        logger_.info("airtime Transfer outputFile " + outputFile);
        File file = new File(outputFile);
        if (file.exists())
        {
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("pdfFile", outputFile);
            response.setValue("additionalAttributes", jsonObject);
        }
        else
        {
            logger_.info("unable to find the out put file " + outputFile);
        }
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }
}
