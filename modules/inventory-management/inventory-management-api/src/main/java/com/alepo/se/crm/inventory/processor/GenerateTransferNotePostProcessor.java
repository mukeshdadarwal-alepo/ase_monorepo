package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.io.File;
import org.osgi.service.component.annotations.Component;


/**
 * The GenerateTransferNotePostProcessor class extends the functionality of the
 * RequestProcessor to specifically handle the post-processing of requests that require
 * the generation of transfer notes. It encapsulates the logic for creating transfer notes
 * after certain transactions have been executed, ensuring that the notes are generated
 * consistently and accurately.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateTransferNotePostProcessor extends RequestProcessor
{

    /**
     * Constructor for GenerateTransferNotePostProcessor. Initializes a new instance of
     * the post-processor responsible for generating transfer notes after certain
     * transactions. It may throw an exception if the initialization fails due to issues
     * such as configuration errors or missing resources.
     *
     * @throws Exception If there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GenerateTransferNotePostProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and orchestrates the generation of a transfer note.
     * As a protected method, it can be accessed by subclasses and is intended to be
     * overridden to provide specific implementations for different types of requests. The
     * method leverages the generateTransferNote method to produce the final
     * DelegateResponse containing the transfer note.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }


    /**
     * Generates a transfer note based on the delegate context provided. This private
     * method is typically called within the processRequest method to create a transfer
     * note after a request has been validated and processed. It encapsulates the business
     * logic for transfer note creation, ensuring that all necessary information from the
     * context is included in the note.
     *
     * @param ctx The delegate context containing data required to generate the transfer
     *            note.
     * @return A DelegateResponse object containing the generated transfer note.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse generateTransferNote(DelegateContext ctx)
    {
        final DelegateResponse response = getNewResponseObject();
        String outputFile = ctx.getValue("outputfilePath").toString() + File.separator + ctx.getValue("outputfileName").toString();
        logger_.info("inventoryTransfer outputFile " + outputFile);
        File file = new File(outputFile);
        if (file.exists())
        {
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("pdfFile", outputFile);
            response.setValue("additionalAttributes", jsonObject);
        }
        else
        {
            logger_.info("un able to find the out put file " + outputFile);
        }
        response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        return response;
    }
}